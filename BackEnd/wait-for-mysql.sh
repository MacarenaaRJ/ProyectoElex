#!/bin/sh

# Espera hasta que MySQL esté disponible
until mysqladmin ping -h mysql -u root -p"$MYSQL_ROOT_PASSWORD"; do
  echo "MySQL no está disponible todavía - esperando..."
  sleep 1
done

echo "MySQL está disponible, continuando..."
