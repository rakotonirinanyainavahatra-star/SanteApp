<%@ page import="java.util.List, model.Consultation, model.Patient, model.EtablissementMedical" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Liste des consultations</title>
</head>
<body>
    <table border="1">
        <thead>
            <tr>
                <th>Medecin</th>
                <th>Patient</th>
                <th>Etablissement</th>
                <th>Date</th>
                <th>Poids</th>
                <th>Temperature</th>
                <th>Systol</th>
                <th>Actol</th>
                <th>Coeur</th>
                <th>Diagnostic</th>
                <th>Symptome</th>
            </tr>
        </thead>
        <tbody>
            <% for(Consultation c : (List<Consultation>) request.getAttribute("consultations")) { %>
            <tr>
                <td><%= c.getMedecin().getNom() %></td>
                <td><%= c.getPatient().getNom() %></td>
                <td><%= c.getEtablissement().getLibelle() %></td>
                <td><%= c.getDate() %></td>
                <td><%= c.getPoids() %></td>
                <td><%= c.getTemperature() %></td>
                <td><%= c.getTensionSystol() %></td>
                <td><%= c.getTensionActol() %></td>
                <td><%= c.getBatCoeur() %></td>
                <td><%= c.getDiagnostic() %></td>
                <td><%= c.getSymptome() %></td>
            </tr>
            <% } %>
        </tbody>
    </table>
</body>
</html>