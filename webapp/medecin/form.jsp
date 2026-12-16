<%@ page import="model.Specialite" %>
<%@ page import="java.util.List" %>
<% 
    List<Specialite> specialites = (List<Specialite>) request.getAttribute("specialites");
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Medecin</title>
</head>
<body>
    <form action="<%= request.getContextPath() %>/medecin" method="post">
        <label for="nom">Nom:</label>
        <input type="text" id="nom" name="nom" required><br><br>

        <label for="prenom">Prenom:</label>
        <input type="text" id="prenom" name="prenom" required><br><br>

        <label for="naissance_date">Date de naissance:</label>
        <input type="date" id="naissance_date" name="naissance_date" required><br><br>

        <label for="naissance_lieu">Lieu de naissance:</label>
        <input type="text" id="naissance_lieu" name="naissance_lieu" required><br><br>

        <label for="genre">Genre:</label>
        <select id="genre" name="genre" required>
            <option value="F">Feminin</option>
            <option value="M">Masculin</option>
        </select><br><br>

        <% for(Specialite specialite : specialites){%>
            <p> <%= specialite.getLibelle()%>
                <input type="checkbox" name="specialite" value="<%= specialite.getId()%>">
            </p>
        <% }%>
        <input type="submit" value="Enregistrer">
    </form>
</body>
</html>