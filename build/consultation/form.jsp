<%@ page import="java.util.List, model.Medecin, model.Patient, model.EtablissementMedical" %>
<% 
    List<Medecin> medecins = (List<Medecin>) request.getAttribute("medecins");
    List<Patient> patients = (List<Patient>) request.getAttribute("patients");
    List<EtablissementMedical> etablissements = (List<EtablissementMedical>) request.getAttribute("etablissements");

%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Document</title>
</head>
<body>
    <form action="<%= request.getContextPath() %>/consultation" method="post">

        <label for="medecin">Medecin: </label>
        <select name="medecin" required>
            <% for(Medecin m : medecins){%>
                <option value="<%= m.getId()%>"><%= m.getNom()%></option>
            <% }%>
        </select><br><br>

        <label for="patient">Patient: </label>
        <select name="patient" required>
            <% for(Patient p : patients){%>
                <option value="<%= p.getId()%>"><%= p.getNom()%></option>
            <% }%>
        </select><br><br>

        <label for="etablissement">Etablissement Medical: </label>
        <select name="etablissement" required>
            <% for(EtablissementMedical e : etablissements){%>
                <option value="<%= e.getId()%>"><%= e.getLibelle()%></option>
            <% }%>
        </select><br><br>

        <label for="date">Date: </label>
        <input type="date" name="date" required><br><br>

        <label for="poids">Poids: </label>
        <input type="number" name="poids" step="0.01" required><br><br>

        <label for="temperature">Temperature: </label>
        <input type="number" name="temperature" step="0.01" required><br><br>

        <label for="systol">Tension Systol: </label>
        <input type="number" name="systol" step="0.01" required><br><br>

        <label for="actol">Tension Actol: </label>
        <input type="number" name="actol" step="0.01" required><br><br>

        <label for="coeur">Batment de Coeur: </label>
        <input type="number" name="coeur" required><br><br>

        <label for="diagnostic">Diagnostic: </label>
        <textarea name="diagnostic" id=""></textarea><br><br>

        <label for="symptome">Symptome: </label>
        <textarea name="symptome" id=""></textarea><br><br>

        <button type="submit">Enregistrer</button>
    </form>
    
</body>
</html>