#!/bin/bash

URL="https://gitlab.univ-nantes.fr/iut.info1.dev.objets/sae201/sae201.2026/gitlab-profile/-/raw/main/resources/iut.info1.flip7-*.jar"
DEST="iut.info1.flip7-1.5.jar"


echo "Téléchargement de la dernière version..."
curl -L "$URL" -o "$DEST"

echo "Bibliothèque mise à jour : $DEST"
