#!/bin/bash

# Script para ejecutar la versión de Producción
# Solo el primer tema desbloqueado

echo "🚀 Lanzando My Secret Wine - Versión Producción"
echo "🔒 Solo tema 1 desbloqueado inicialmente"
echo ""

flutter run --flavor production --target lib/main_production.dart
