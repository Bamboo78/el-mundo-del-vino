# My Secret Wine 🍷

**My Secret Wine** es una aplicación educativa interactiva diseñada para guiarte en el fascinante mundo del vino. Desde su historia milenaria hasta la creación de tu propia bodega en casa, esta app te ofrece un curso completo estructurado en 22 temas esenciales.

## ✨ Características Principales

- � **Curso Estructurado**: 21 temas educativos que cubren historia, viticultura, elaboración, tipos de vino, cata y maridaje.
- � **Progresión Gamificada**: Desbloquea nuevos temas a medida que apruebas los tests de cada lección.
- 🧠 **Aprendizaje Interactivo**: Contenido teórico enriquecido con fichas de repaso y curiosidades.
- 📝 **Evaluación Continua**: Tests al final de cada tema para asegurar la comprensión.
- 🏆 **Prueba Final**: Un desafío integral al aprobar los 21 temas para demostrar todo lo aprendido.
- 🥂 **Recompensa Exclusiva**: Desbloquea una "Cata Guiada Final" al superar la Prueba Final.
- 🎵 **Experiencia Inmersiva**: Música de fondo relajante para acompañar tu lectura.
- 🎨 **Personalización**: Modo claro y oscuro, y control de música.
- 📊 **Seguimiento de Progreso**: Visualiza tus avances con indicadores de copas de vino.

## 📚 Contenido del Curso

El temario está diseñado para llevarte de principiante a experto:

1. **Historia del vino**: Del mito a la copa.
2. **La vid y sus secretos**: Entendiendo la materia prima.
3. **Proceso de elaboración**: Del campo a la botella.
4. **Vino Tinto**: Cuerpo y carácter.
5. **Vino Blanco**: Frescura y elegancia.
6. **Vino Rosado**: Equilibrio y versatilidad.
7. **Vino Espumoso**: Magia en las burbujas.
8. **Vino Dulce**: Placer en cada sorbo.
9. **La cata paso a paso**: Aprende a degustar.
10. **La temperatura perfecta**: El servicio ideal.
11. **La copa perfecta**: Importancia del cristal.
12. **Historia del arte y vino**: Cultura líquida.
13. **Maridajes que enamoran**: El arte de combinar.
14. **Vino y música**: Armonía perfecta.
15. **Rutas del vino del mundo**: Viajes enológicos.
16. **El vino como ritual social**: Compartir y celebrar.
17. **Cómo leer la etiqueta**: Entiende lo que compras.
18. **Conservación y servicio**: Cuida tus botellas.
19. **Cómo elegir el vino**: Consejos de compra.
20. **Vinos del futuro**: Sostenibilidad y tecnología.
21. **Cómo crear tu bodega en casa**: Tu colección personal.
**Última prueba**: Demuestra lo aprendido.

## Tecnologías Utilizadas

- **Flutter & Dart**: Framework principal para desarrollo multiplataforma.
- **audioplayers**: Reproducción de música de fondo ambiental.
- **shared_preferences**: Persistencia de datos local para guardar tu progreso (temas desbloqueados, puntuaciones).
- **google_fonts**: Tipografía elegante para una mejor experiencia de lectura.
- **flutter_svg**: Renderizado de gráficos vectoriales de alta calidad.

## Autenticación y Acceso

La aplicación cuenta con un sistema de acceso exclusivo mediante un código único vinculado al correo electrónico del usuario.

### Funcionamiento del Login

1. **Email**: El usuario introduce su dirección de correo electrónico.
2. **Código de Acceso**: Se debe introducir una contraseña de 6 caracteres generada específicamente para ese email.
3. **Validación**: La app verifica localmente que el código coincida con el algoritmo de generación.

### Algoritmo de Generación de Códigos

El código se genera utilizando un hash **HMAC-SHA256**:

- **Secreto**: `mi_secret_v1_2025`
- **Entrada**: Email normalizado (minúsculas y sin espacios).
- **Salida**: Una cadena alfanumérica de 6 caracteres.

#### Proceso detallado de generación

1. **Normalización del email**:
   - Se elimina espacios en blanco con `.trim()`
   - Se convierte a minúsculas con `.toLowerCase()`
   - Ejemplo: `Usuario@Email.com` → `usuario@email.com`

2. **Generación del HMAC**:
   - Se crea un HMAC usando SHA-256 como función hash
   - Se usa el secreto `mi_secret_v1_2025` como clave
   - Se procesa el email normalizado como mensaje
   - Resultado: Array de bytes del hash

3. **Conversión a código alfanumérico**:
   - Se usa el conjunto de caracteres: `A-Z`, `a-z`, `0-9` (62 caracteres)
   - Se toman los primeros 6 bytes del hash
   - Cada byte se convierte mediante módulo 62 en un índice del charset
   - Se construye una cadena de 6 caracteres

4. **Ejemplo**:

   ```text
   Email:     usuario@email.com
   Hash:      [147, 23, 198, 54, 89, 12, ...]
   Índices:   [147%62=23, 23%62=23, 198%62=12, ...]
   Código:    Xx4fN2
   ```

Este mecanismo asegura que:

- ✅ Cada email genera siempre el mismo código (determinista)
- ✅ Códigos únicos para cada usuario
- ✅ No se pueden predecir códigos sin conocer el secreto
- ✅ Validación local sin necesidad de servidor

### Código de Certificación

Al completar todos los temas y aprobar la última prueba, se genera un **código de certificado único** que demuestra que has finalizado exitosamente el curso.

#### Características del certificado

- **Formato**: ABC-XYZ (3-3 caracteres en mayúsculas y números)
- **Único**: Cada email genera un código de certificado diferente
- **Verificable**: Puedes comprobar la autenticidad del certificado
- **Ubicación**: Se muestra en la página de felicitaciones (Cata Final)
- **Funciones**: Copiar al portapapeles para compartir o guardar

Este código certifica oficialmente tu logro y puede usarse para:
- Demostrar la finalización del curso
- Acceder a contenido exclusivo futuro
- Obtener beneficios en la comunidad My Secret Wine

### Generar códigos (acceso y certificación)

Existen dos implementaciones del generador disponibles:

#### Opción 1: Dart (Recomendado)

1. Abre el archivo [`generate_code.dart`](generate_code.dart).

2. **Solo código de acceso:**

   ```bash
   dart run generate_code.dart "tu@email.com"
   ```

3. **Con código de certificado:**

   ```bash
   dart run generate_code.dart "tu@email.com" --certificate
   ```

4. El script mostrará:

   ```text
   ------------------------------------------------
   Email:            tu@email.com
   Código acceso:    Abc123
   Certificado:      ABC-XYZ
   ------------------------------------------------
   ```

#### Opción 2: Java

Para entornos Java o si prefieres usar esta alternativa:

1. Consulta la documentación completa en [`JAVA_GENERATOR.md`](JAVA_GENERATOR.md)

2. Compila y ejecuta:

   ```bash
   javac GenerateCode.java
   java GenerateCode "tu@email.com" --certificate
   ```

El archivo [`GenerateCode.java`](GenerateCode.java) implementa el mismo algoritmo HMAC-SHA256, garantizando códigos idénticos para el mismo email en ambas versiones.

> **Nota**: Ambas implementaciones generan exactamente los mismos códigos para facilitar la integración en diferentes entornos.

## �📄 Licencia

Este proyecto es de uso educativo y personal.

---
¡Disfruta aprendiendo y conviértete en un experto en vinos con...

**My Secret Wine**! 🍷✨
