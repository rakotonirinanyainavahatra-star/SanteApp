<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.Patient" %>
<%
    Patient patient = (Patient) request.getAttribute("patient");
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Fiche patient</title>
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
            ["Date", "Médecin", "Établissement", "Poids", "Température",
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
                ajouterCellule(ligne, c.medecin ? c.medecin.id : "");
                ajouterCellule(ligne, c.etablissement ? c.etablissement.id : "");
                table.appendChild(ligne);
            });
        }

        async function sendData(form) {
            const message = document.getElementById("message");

            const params = new URLSearchParams(new FormData(form));

            try {
                const response = await fetch("<%= request.getContextPath() %>/consultation?action=C", {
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
    <h1>Fiche patient</h1>

    <table border="1">
        <tr><th>Nom</th><td><%= patient.getNom() %></td></tr>
        <tr><th>Prénom</th><td><%= patient.getPrenom() %></td></tr>
        <tr><th>Date de naissance</th><td><%= patient.getNaissanceDate() %></td></tr>
        <tr><th>Lieu de naissance</th><td><%= patient.getNaissanceLieu() %></td></tr>
        <tr><th>Genre</th><td><%= patient.getGenre() %></td></tr>
        <tr><th>Contact</th><td><%= patient.getContact() != null ? patient.getContact() : "" %></td></tr>
        <tr><th>CIN</th><td><%= patient.getCin() != null ? patient.getCin() : "" %></td></tr>
        <tr><th>Adresse</th><td><%= patient.getAdresse() %></td></tr>
    </table>
    <h2>QR code</h2>
    <img src="<%= request.getContextPath() %>/qrcode?id=<%= patient.getId() %>" alt="QR code du patient">

    <form id="myForm">
        <input type="hidden" name="idPatient" value="<%= patient.getId() %>">
        <button type="submit">Voir les consultations</button>
    </form>

    <p id="message"></p>

    <h2>Consultations</h2>
    <table id="table" border="1"></table>
</body>
</html>
