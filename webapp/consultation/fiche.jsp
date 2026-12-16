<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, model.Medecin, model.Patient, model.EtablissementMedical" %>
<%
    List<Medecin> medecins = (List<Medecin>) request.getAttribute("medecins");
    List<Patient> patients = (List<Patient>) request.getAttribute("patients");
    List<EtablissementMedical> etablissements =
            (List<EtablissementMedical>) request.getAttribute("etablissements");
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Fiche de Consultation</title>
</head>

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

            // Une ligne par consultation
            consultations.forEach(c => {
                const ligne = document.createElement("tr");
                ajouterCellule(ligne, c.date);
                ajouterCellule(ligne, c.medecin ? c.medecin.nom + " " + (c.medecin.prenom || "") : "");
                ajouterCellule(ligne, c.etablissement ? c.etablissement.libelle : "");
                ajouterCellule(ligne, c.poids);
                ajouterCellule(ligne, c.temperature);
                ajouterCellule(ligne, c.systol);
                ajouterCellule(ligne, c.actol);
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
                const response = await fetch("<%= request.getContextPath() %>/consultation?action=f", {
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
<body>
    <h1>Fiche de Consultation</h1>

    <form id="myForm">
        <label for="medecin">Medecin:</label>
        <select id="medecin" name="medecin" required>
            <option value="">-- Selectionnez un medecin --</option>
            <% if (medecins != null) { for (Medecin medecin : medecins) { %>
                <option value="<%= medecin.getId() %>">
                    <%= medecin.getNom() %> <%= medecin.getPrenom() %>
                </option>
            <% } } %>
        </select><br><br>

        <label for="patient">Patient:</label>
        <select id="patient" name="patient" required>
            <option value="">-- Selectionnez un patient --</option>
            <% if (patients != null) { for (Patient patient : patients) { %>
                <option value="<%= patient.getId() %>">
                    <%= patient.getNom() %> <%= patient.getPrenom() %>
                </option>
            <% } } %>
        </select><br><br>

        <label for="etablissement">Etablissement Medical:</label>
        <select id="etablissement" name="etablissement" required>
            <option value="">-- Selectionnez un etablissement --</option>
            <% if (etablissements != null) {
                for (EtablissementMedical etablissement : etablissements) { %>
                <option value="<%= etablissement.getId() %>">
                    <%= etablissement.getLibelle() %>
                </option>
            <% } } %>
        </select><br><br>

        <button type="submit">Filtrer</button>
    </form>

    <table id="table" border="1"></table>
    <p id="message" style="color: red;"></p>

</body>
</html>