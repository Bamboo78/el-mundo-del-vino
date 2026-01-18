# My Secret Wine - Configuración de Flavors

Este proyecto ahora soporta **dos versiones (flavors)** con características diferentes:

## 📱 Versiones Disponibles

### 1. 🔧 Versión Desarrollador

- **Nombre**: My Secret Wine (DEV)
- **Características**: Todos los temas desbloqueados desde el inicio
- **Uso**: Para desarrollo y pruebas
- **ID de paquete Android**: `com.example.my_secret_wine.developer`
- **ID de paquete iOS**: `com.example.mySecretWine.developer`

### 2. 🚀 Versión Producción

- **Nombre**: My Secret Wine
- **Características**: Solo el primer tema desbloqueado, los demás se desbloquean progresivamente
- **Uso**: Para usuarios finales
- **ID de paquete Android**: `com.example.my_secret_wine`
- **ID de paquete iOS**: `com.example.mySecretWine`

---

## 🎯 Cómo Ejecutar Cada Versión

### Opción 1: Scripts de lanzamiento (Recomendado para macOS/Linux)

```bash
# Versión Desarrollador
./run_developer.sh

# Versión Producción
./run_production.sh
```

### Opción 2: Comandos Flutter directos

```bash
# Versión Desarrollador
flutter run --flavor developer --target lib/main_developer.dart

# Versión Producción
flutter run --flavor production --target lib/main_production.dart
```

### Opción 3: Compilar APK/IPA

```bash
# Android - Desarrollador
flutter build apk --flavor developer --target lib/main_developer.dart

# Android - Producción
flutter build apk --flavor production --target lib/main_production.dart

# iOS - Desarrollador
flutter build ios --flavor developer --target lib/main_developer.dart

# iOS - Producción
flutter build ios --flavor production --target lib/main_production.dart
```

---

## 🛠️ Configuración Técnica

### Archivos creados

1. **`lib/flavors.dart`**: Configuración de flavors
2. **`lib/main_developer.dart`**: Punto de entrada para versión desarrollador
3. **`lib/main_production.dart`**: Punto de entrada para versión producción
4. **`run_developer.sh`**: Script para ejecutar versión desarrollador
5. **`run_production.sh`**: Script para ejecutar versión producción

### Archivos modificados

1. **`lib/pages/temario.dart`**: Lógica de desbloqueo de temas según flavor
2. **`android/app/build.gradle`**: Configuración de product flavors para Android
3. **`ios/Flutter/Developer.xcconfig`**: Configuración iOS para desarrollador
4. **`ios/Flutter/Production.xcconfig`**: Configuración iOS para producción

---

## 📝 Diferencias entre versiones

| Característica      | Desarrollador           | Producción       |
| ------------------- | ----------------------- | ---------------- |
| Temas desbloqueados | Todos (1-22)            | Solo tema 1      |
| Nombre de app       | My Secret Wine (DEV)    | My Secret Wine   |
| ID de paquete       | `.developer` sufijo     | Sin sufijo       |
| Uso                 | Testing/Debug           | Usuarios finales |

---

## 🔍 Para desarrollo en VS Code

Puedes crear tareas en `.vscode/launch.json` para facilitar el lanzamiento:

```json
{
  "version": "0.2.0",
  "configurations": [
    {
      "name": "Developer",
      "request": "launch",
      "type": "dart",
      "program": "lib/main_developer.dart",
      "args": ["--flavor", "developer"]
    },
    {
      "name": "Production",
      "request": "launch",
      "type": "dart",
      "program": "lib/main_production.dart",
      "args": ["--flavor", "production"]
    }
  ]
}
```

---

## ✅ Ventajas de este enfoque

- ✨ Ambas versiones pueden instalarse simultáneamente en el mismo dispositivo
- 🎯 Fácil cambio entre versiones durante el desarrollo
- 🔒 Control total sobre características desbloqueadas
- 📦 Compilaciones independientes para cada versión
- 🚀 Listo para publicar en tiendas con diferentes configuraciones

---

## 🆘 Solución de problemas

### Error: "FlavorConfig debe ser inicializado primero"

- Asegúrate de ejecutar con el target correcto (`main_developer.dart` o `main_production.dart`)

### Las versiones no tienen IDs diferentes

- Ejecuta `flutter clean` y vuelve a compilar

### Los temas no se desbloquean en versión desarrollador

- Verifica que estés ejecutando con `--flavor developer` y `--target lib/main_developer.dart`
