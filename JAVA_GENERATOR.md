# Generador de Códigos en Java

Este documento explica cómo usar el generador de códigos de acceso implementado en Java para **My Secret Wine**.

## 📄 Archivo: GenerateCode.java

El archivo `GenerateCode.java` implementa el mismo algoritmo HMAC-SHA256 que la versión Dart, garantizando que ambos generen códigos idénticos para el mismo email.

## 🚀 Cómo Usar

### 1. Compilar el archivo

Abre una terminal en la carpeta del proyecto y ejecuta:

```bash
javac GenerateCode.java
```

Esto generará el archivo `GenerateCode.class`.

### 2. Ejecutar el generador

Para generar un código de acceso, ejecuta:

```bash
java GenerateCode "usuario@email.com"
```

### 3. Salida esperada

```text
------------------------------------------------
Email:  usuario@email.com
Código: Abc123
------------------------------------------------
```

## 📋 Ejemplos de Uso

### Generar código de acceso

```bash
java GenerateCode "angel@example.com"
```

### Generar código de acceso + certificado

```bash
java GenerateCode "angel@example.com" --certificate
```

Salida:
```text
------------------------------------------------
Email:            angel@example.com
Código acceso:    Abc123
Certificado:      XYZ-789
------------------------------------------------
```

### Generar múltiples códigos

```bash
java GenerateCode "user1@email.com" --certificate
java GenerateCode "user2@email.com" --certificate
java GenerateCode "user3@email.com" --certificate
```

## 🔧 Funciones Disponibles

### `generateCode(String email)`

Genera un código de acceso único de 6 caracteres para el email dado.

```java
String code = GenerateCode.generateCode("usuario@email.com");
System.out.println(code); // Ejemplo: "Abc123"
```

### `generateCertificateCode(String email)`

Genera un código de certificado único en formato ABC-XYZ que demuestra la finalización del curso.

```java
String certificate = GenerateCode.generateCertificateCode("usuario@email.com");
System.out.println(certificate); // Ejemplo: "XYZ-789"
```

### `verifyCode(String email, String code)`

Verifica si un código de acceso es válido para un email específico.

```java
boolean isValid = GenerateCode.verifyCode("usuario@email.com", "Abc123");
System.out.println(isValid); // true o false
```

### `verifyCertificateCode(String email, String certificateCode)`

Verifica si un código de certificado es válido para un email específico.

```java
boolean isValid = GenerateCode.verifyCertificateCode("usuario@email.com", "XYZ-789");
System.out.println(isValid); // true o false
```

## 🔐 Algoritmos

### Código de Acceso

1. **Normalización del email**: `.trim()` + `.toLowerCase()`
2. **HMAC-SHA256**: Usando el secreto `mi_secret_v1_2025`
3. **Conversión alfanumérica**: Módulo 62 sobre caracteres `A-Z`, `a-z`, `0-9`
4. **Resultado**: 6 caracteres únicos y deterministas

### Código de Certificado

1. **Normalización del email**: `.trim()` + `.toLowerCase()`
2. **HMAC-SHA256**: Usando el secreto `mi_secret_certificate_2025`
3. **Conversión alfanumérica**: Módulo 36 sobre caracteres `A-Z`, `0-9`
4. **Resultado**: 6 caracteres únicos y deterministas

## ⚠️ Nota Importante

**Los códigos generados en Java son idénticos a los generados en Dart** para el mismo email, ya que ambos implementan el mismo algoritmo HMAC-SHA256 con el mismo secreto.

## 🧪 Prueba de Equivalencia

Puedes verificar que ambas implementaciones generan el mismo código:

```bash
# En Dart
dart run generate_code.dart "test@email.com"

# En Java
java GenerateCode "test@email.com"
```

Ambos deben mostrar el mismo código de acceso.

## 📦 Requisitos

- **Java 8 o superior** (incluye `javax.crypto` por defecto)
- No requiere dependencias externas

## 💻 Integración en Proyectos

Si quieres integrar este generador en una aplicación Java más grande:

```java
import GenerateCode;

public class MiApp {
    public static void main(String[] args) {
        String email = "usuario@email.com";
        
        // Generar códigos
        String codigoAcceso = GenerateCode.generateCode(email);
        String certificado = GenerateCode.generateCertificateCode(email);
        
        System.out.println("Código de acceso: " + codigoAcceso);
        System.out.println("Certificado: " + certificado);
        
        // Verificar código de acceso
        if (GenerateCode.verifyCode(email, codigoAcceso)) {
            System.out.println("✅ Código de acceso válido");
        } else {
            System.out.println("❌ Código de acceso inválido");
        }
        
        // Verificar certificado
        if (GenerateCode.verifyCertificateCode(email, certificado)) {
            System.out.println("✅ Certificado válido");
        } else {
            System.out.println("❌ Certificado inválido");
        }
    }
}
```

## 🔍 Solución de Problemas

### Error: "javac: command not found"

Instala Java Development Kit (JDK):

- **macOS**: `brew install openjdk`
- **Linux**: `sudo apt install default-jdk`
- **Windows**: Descarga desde [oracle.com/java](https://www.oracle.com/java/technologies/downloads/)

### Error de codificación de caracteres

Asegúrate de que tu terminal use UTF-8:

```bash
export LANG=es_ES.UTF-8
```

### Verificar versión de Java

```bash
java -version
javac -version
```
