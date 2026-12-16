#!/bin/bash

# Définition des variables
APP_NAME="SanteApp"
SRC_DIR="src"
WEB_DIR="webapp"
BUILD_DIR="build"
LIB_DIR="lib"
TOMCAT_WEBAPPS="/home/vahatra/Documents/apache-tomcat-9.0.118/webapps"

# Construction du classpath de compilation (séparateur ':' sous Linux)
CP=""
for jar in "$LIB_DIR"/*.jar; do
    if [ -e "$jar" ]; then
        if [ -z "$CP" ]; then
            CP="$jar"
        else
            CP="$CP:$jar"
        fi
    fi
done

# Nettoyage et création de la structure WAR
rm -rf "$BUILD_DIR"
mkdir -p "$BUILD_DIR/WEB-INF/classes"
mkdir -p "$BUILD_DIR/WEB-INF/lib"

# Compilation des fichiers Java
find "$SRC_DIR" -name "*.java" > sources.txt
if [ ! -s sources.txt ]; then
    echo "Aucun fichier .java trouvé dans $SRC_DIR"
    rm -f sources.txt
    exit 1
fi

javac -cp "$CP" -d "$BUILD_DIR/WEB-INF/classes" @sources.txt
STATUS=$?
rm -f sources.txt

if [ $STATUS -ne 0 ]; then
    echo "Échec de la compilation Java."
    exit 1
fi

# Copier les JARs nécessaires à l'exécution (sans servlet-api.jar)
for jar in "$LIB_DIR"/*.jar; do
    if [ -e "$jar" ] && [[ "$(basename "$jar")" != servlet-api* ]]; then
        cp "$jar" "$BUILD_DIR/WEB-INF/lib/"
    fi
done

# Copier les fichiers web (JSP, dossiers, WEB-INF/web.xml, etc.)
cp -r "$WEB_DIR"/* "$BUILD_DIR/"

# Générer le fichier .war dans le dossier build
(
    cd "$BUILD_DIR" || exit 1
    jar -cvf "$APP_NAME.war" .
)

# Déploiement dans Tomcat
cp -f "$BUILD_DIR/$APP_NAME.war" "$TOMCAT_WEBAPPS/"

echo ""
echo "Déploiement terminé ($APP_NAME.war). Redémarrez Tomcat si nécessaire."
echo ""