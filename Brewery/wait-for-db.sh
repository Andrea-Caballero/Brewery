#!/bin/sh
set -e

host="db"
port=3306

echo "Esperando a que la base de datos ($host:$port) esté lista..."

# Esperar a que MySQL responda en el puerto
until nc -z "$host" "$port"; do
  echo "Base de datos no disponible, reintentando en 2s..."
  sleep 2
done

echo "✅ Base de datos disponible. Iniciando aplicación..."
exec java -jar app.jar
