<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, model.Specialite, model.Medecin" %>
<%
    List<Specialite> specialites = (List<Specialite>) request.getAttribute("specialites");
    List<Medecin> medecins = (List<Medecin>) request.getAttribute("medecins");
%>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Filtre</title>
</head>
<body>

        <form action="<%= request.getContextPath() %>/medecin" method="get">
            <input type="hidden" name="action" value="F">
        
            <label for="nom">Nom :</label>
            <input type="text" id="nom" name="name">
        
            <% if (specialites != null) {
                   for (Specialite specialite : specialites) { %>
                <p>
                    <%= specialite.getLibelle() %>
                    <input type="checkbox" name="specialite" value="<%= specialite.getId() %>">
                </p>
                <%}
            } %>
           
            <button type="submit">Filtrer</button>
        </form>

    <table border="1">
        <tr>
            <th>Nom</th>
            <th>Prénom</th>
            <th>Date de naissance</th>
            <th>Lieu de naissance</th>
            <th>Genre</th>
            <th>Spécialités</th>
            <th></th>
        </tr>
        <% if (medecins != null) {
               for (Medecin m : medecins) { %>
        <tr>
            <td><%= m.getNom() %></td>
            <td><%= m.getPrenom() %></td>
            <td><%= m.getNaissanceDate() %></td>
            <td><%= m.getNaissanceLieu() %></td>
            <td><%= m.getGenre() %></td>
            <td>
                <% for (Specialite s : m.getSpecialites()) { %>
                    <%= s.getLibelle() %><br>
                <% } %>
            </td>
            <td><a href="<%= request.getContextPath() %>/medecin?id=<%= m.getId() %>&amp;action=f">Fiche</a></td>
        </tr>
        <%     }
           } %>
    </table>
</body>
</html>