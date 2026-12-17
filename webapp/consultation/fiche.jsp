<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.Consultation" %>
<%
    Consultation consultation = (Consultation) request.getAttribute("consultation");
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Fiche consultation</title>
</head>
<body>
    <h1>Fiche consultation</h1>
    <table border="1">
        <tr><th>ID consultation</th><td><%= consultation.getId() %></td></tr>
        <tr><th>Médecin</th><td><%= consultation.getMedecin().getNom() %> <%= consultation.getMedecin().getPrenom() %></td></tr>
        <tr><th>ID médecin</th><td><%= consultation.getMedecin().getId() %></td></tr>
        <tr><th>Patient</th><td><%= consultation.getPatient().getNom() %> <%= consultation.getPatient().getPrenom() %></td></tr>
        <tr><th>ID patient</th><td><%= consultation.getPatient().getId() %></td></tr>
        <tr><th>Établissement</th><td><%= consultation.getEtablissement().getLibelle() %></td></tr>
        <tr><th>ID établissement</th><td><%= consultation.getEtablissement().getId() %></td></tr>
        <tr><th>Date</th><td><%= consultation.getDate() %></td></tr>
        <tr><th>Poids</th><td><%= consultation.getPoids() %></td></tr>
        <tr><th>Température</th><td><%= consultation.getTemperature() %></td></tr>
        <tr><th>Tension systolique</th><td><%= consultation.getTensionSystol() %></td></tr>
        <tr><th>Tension diastolique</th><td><%= consultation.getTensionActol() %></td></tr>
        <tr><th>Rythme cardiaque</th><td><%= consultation.getBatCoeur() %></td></tr>
        <tr><th>Diagnostic</th><td><%= consultation.getDiagnostic() %></td></tr>
        <tr><th>Symptôme</th><td><%= consultation.getSymptome() %></td></tr>
    </table>
    <p><a href="<%= request.getContextPath() %>/consultation">Retour à la liste</a></p>
</body>
</html>
