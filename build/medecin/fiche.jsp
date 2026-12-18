<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.Medecin, model.Specialite" %>
<%
    Medecin medecin = (Medecin) request.getAttribute("medecin");
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Fiche médecin</title>

    <script defer>

        // Ajoute une cellule <td> à une ligne (textContent évite d'injecter du HTML)
        function ajouterCellule(ligne, valeur) {
            const td = document.createElement("td");
            td.textContent = (valeur === null || valeur === undefined) ? "" : valeur;
            ligne.appendChild(td);
        }

        function afficherConsultations(consultations) {
            const table = document.getElementById("table");
            const message = document.getElementById("message");
            table.innerHTML = "";
            message.textContent = "";

            if (consultations.length === 0) {
                message.textContent = "Aucune consultation pour ce patient.";
                return;
            }

            // En-tête
            const entete = document.createElement("tr");
            ["Id", "Date", "ID patient", "ID établissement", "Poids", "Température",
 "Systole", "Diastole", "Cœur", "Symptôme", "Diagnostic"].forEach(titre => {
                const th = document.createElement("th");
                th.textContent = titre;
                entete.appendChild(th);
            });
            table.appendChild(entete);

            consultations.forEach(c => {
                const ligne = document.createElement("tr");
                ajouterCellule(ligne, c.id);
                ajouterCellule(ligne, c.date);
                ajouterCellule(ligne, c.patient);
                ajouterCellule(ligne, c.etablissement);
                ajouterCellule(ligne, c.poids);
                ajouterCellule(ligne, c.temperature);
                ajouterCellule(ligne, c.systole);
                ajouterCellule(ligne, c.diastole);
                ajouterCellule(ligne, c.coeur);
                ajouterCellule(ligne, c.symptome);
                ajouterCellule(ligne, c.diagnostic);
                table.appendChild(ligne);
            });
        }

        async function sendData(form) {
            const message = document.getElementById("message");

            const params = new URLSearchParams(new FormData(form));

            try {
                const response = await fetch("<%= request.getContextPath() %>/consultation?action=A", {
                    method: "POST",
                    body: params
                });

                const data = await response.json();

                if (!response.ok) {
                    message.textContent = data.message || "Erreur serveur";
                    return;
                }

                afficherConsultations(data);
            } catch (error) {
                message.textContent = "Oups ! Quelque chose s'est mal passé : " + error.message;
            }
        }

        document.addEventListener("DOMContentLoaded", () => {
            const form = document.getElementById("myForm");

            form.addEventListener("submit", (event) => {
                event.preventDefault();
                sendData(form);
            });
        });

    </script>
</head>
<body>
    <h1>Fiche médecin</h1>
    <table border="1">
        <tr><th>Nom</th><td><%= medecin.getNom() %></td></tr>
        <tr><th>Prénom</th><td><%= medecin.getPrenom() %></td></tr>
        <tr><th>Date de naissance</th><td><%= medecin.getNaissanceDate() %></td></tr>
        <tr><th>Lieu de naissance</th><td><%= medecin.getNaissanceLieu() %></td></tr>
        <tr><th>Genre</th><td><%= medecin.getGenre() %></td></tr>
        <tr>
            <th>Spécialités</th>
            <td>
                <% if (medecin.getSpecialites() != null) {
                    for (Specialite specialite : medecin.getSpecialites()) { %>
                        <%= specialite.getLibelle() %><br>
                <%  }
                } %>
            </td>
        </tr>
    </table>

    <form id="myForm">
        <input type="hidden" name="idMedecin" value="<%= medecin.getId() %>">
        <button type="submit">Voir les consultations</button>
    </form>

    <p id="message"></p>

    <h2>Consultations</h2>
    <table id="table" border="1"></table>

    <p><a href="<%= request.getContextPath() %>/medecin">Retour à la liste</a></p>
</body>
</html>
