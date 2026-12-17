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
    <title>Liste des consultations</title>
</head>
<body>
    <h1>Liste des consultations</h1>

    <form id="filtreConsultations">
        <label for="medecin">Médecin :</label>
        <select id="medecin" name="medecin">
            <option value="">Tous les médecins</option>
            <% if (medecins != null) { for (Medecin medecin : medecins) { %>
                <option value="<%= medecin.getId() %>">
                    <%= medecin.getNom() %> <%= medecin.getPrenom() %>
                </option>
            <% } } %>
        </select>

        <label for="patient">Patient :</label>
        <select id="patient" name="patient">
            <option value="">Tous les patients</option>
            <% if (patients != null) { for (Patient patient : patients) { %>
                <option value="<%= patient.getId() %>">
                    <%= patient.getNom() %> <%= patient.getPrenom() %>
                </option>
            <% } } %>
        </select>

        <label for="etablissement">Établissement :</label>
        <select id="etablissement" name="etablissement">
            <option value="">Tous les établissements</option>
            <% if (etablissements != null) {
                for (EtablissementMedical etablissement : etablissements) { %>
                <option value="<%= etablissement.getId() %>">
                    <%= etablissement.getLibelle() %>
                </option>
            <% } } %>
        </select>

        <button type="submit">Filtrer</button>
    </form>

    <p id="message" role="status"></p>
    <table border="1">
        <thead>
            <tr>
                <th>ID médecin</th>
                <th>ID patient</th>
                <th>ID établissement</th>
                <th>Fiche</th>
            </tr>
        </thead>
        <tbody id="consultations"></tbody>
    </table>

    <script>
        const form = document.getElementById("filtreConsultations");
        const tbody = document.getElementById("consultations");
        const message = document.getElementById("message");

        function ajouterCellule(ligne, valeur) {
            const cellule = document.createElement("td");
            cellule.textContent = valeur == null ? "" : valeur;
            ligne.appendChild(cellule);
        }

        function afficherConsultations(consultations) {
            tbody.replaceChildren();

            if (consultations.length === 0) {
                message.textContent = "Aucune consultation trouvée.";
                return;
            }

            message.textContent = "";
            consultations.forEach(consultation => {
                const ligne = document.createElement("tr");
                ajouterCellule(ligne, consultation.medecin ? consultation.medecin.id : "");
                ajouterCellule(ligne, consultation.patient ? consultation.patient.id : "");
                ajouterCellule(ligne, consultation.etablissement
                    ? consultation.etablissement.id : "");
                const celluleFiche = document.createElement("td");
                const lienFiche = document.createElement("a");
                lienFiche.href = "<%= request.getContextPath() %>/consultation?action=f&id="
                    + encodeURIComponent(consultation.id);
                lienFiche.textContent = "Voir fiche";
                celluleFiche.appendChild(lienFiche);
                ligne.appendChild(celluleFiche);
                tbody.appendChild(ligne);
            });
        }

        async function chargerConsultations() {
            message.textContent = "Chargement des consultations…";

            try {
                const response = await fetch(
                    "<%= request.getContextPath() %>/consultation?action=f",
                    {
                        method: "POST",
                        body: new URLSearchParams(new FormData(form))
                    }
                );
                const data = await response.json();

                if (!response.ok) {
                    throw new Error(data.message || "Erreur lors du chargement des consultations.");
                }

                afficherConsultations(data);
            } catch (error) {
                tbody.replaceChildren();
                message.textContent = error.message;
            }
        }

        form.addEventListener("submit", event => {
            event.preventDefault();
            chargerConsultations();
        });

        chargerConsultations();
    </script>
</body>
</html>
