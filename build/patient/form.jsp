<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Document</title>
</head>
<body>
    <form action="../patient" method="post">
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

        <label for="contact">Contact:</label>
        <input type="tel" id="contact" name="contact"><br><br>

        <label for="cin">CIN:</label>
        <input type="number" id="cin" name="cin"><br><br>

        <label for="adresse">Adresse:</label>
        <input type="text" id="adresse" name="adresse" required><br><br>

        <input type="submit" value="Enregistrer">
    </form>
</body>
</html>