<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, model.Patient"%>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Liste des patients</title>

    <script>
        async function lireJson(response) {

            const texte = await response.text();
            try {
                return JSON.parse(texte);
            } catch (e) {
                console.log(texte);
                throw new Error("Réponse invalide : " + texte.substring(0, 200));
            }
        }

        async function supprimer(id, bouton) {
            const message = document.getElementById("message");
            message.textContent = "";

            if (!confirm("Supprimer ce patient ?")) return;

            try {
                const response = await fetch("/SanteApp/patient?id=" + id + "&action=D", {
                    method: "POST"
                });

                const data = await lireJson(response); 

                if (!data.success) {
                    throw new Error(data.message);
                }

                bouton.closest("tr").remove();
                message.style.color = "green";
                message.textContent = data.message;
            } catch (error) {
                message.style.color = "red";
                message.textContent = "Oups ! Quelque chose s'est mal passé : " + error.message;
            }
        }
    </script>
</head>
<body>
    <table border="1">
        <tr>
            <th>Nom</th>
            <th>Prénom</th>
            <th>Action</th>
            <th></th>
        </tr>
        <%
            List<Patient> patients = (List<Patient>) request.getAttribute("patients");
            for (Patient patient : patients) {
        %>
        <tr>
            <td><%= patient.getNom() %></td>
            <td><%= patient.getPrenom() %></td>
            <td>
                <button type="button" onclick="supprimer(<%= patient.getId() %>, this)">supprimer</button>
            </td>
            <td><a href="<%= request.getContextPath() %> /patient?id=<%= patient.getId() %>&action=F">fiche</a></td>
        </tr>
        <%
            }
        %>
    </table>

    <p id="message" style="color: red;"></p>
</body>
</html>