# Practica 1 - Aplicación de Bienvenida con Kotlin

Aplicación móvil Android desarrollada con Kotlin que implementa una interfaz de usuario moderna y funcional con animaciones, validaciones y Material Design 3.

## 📱 Descripción

Esta aplicación permite a los usuarios ingresar su nombre y recibir un saludo personalizado. Fue desarrollada como parte del curso práctico de aplicaciones móviles desde 0 con Kotlin, implementando componentes básicos de Android con un diseño profesional.

## ✨ Características

### Diseño Visual
- 🎨 **Gradiente de fondo** - Degradado morado/rosa moderno
- 🔲 **Material Card** - Contenedor elevado con sombras y bordes redondeados
- 🖼️ **Logo de Kotlin** - Ícono circular con los colores oficiales de Kotlin
- 🎯 **Material Design 3** - Componentes modernos y estilizados

### Funcionalidad
- ✅ **Validación inteligente** - Solo acepta letras (incluye acentos y ñ)
- ⌨️ **Gestión de teclado** - Cierre automático al presionar "Saludar"
- 🔄 **Botón Reset** - Limpia el formulario y restaura el estado inicial
- 💾 **Mensajes personalizados** - Saludo con el nombre del usuario

### Animaciones
- 🎬 **Fade in/out** - Transición suave al cambiar el mensaje
- 📏 **Efecto de escala** - Animación al actualizar el texto de bienvenida
- 🔔 **Shake effect** - Vibración visual en campos con error

### Experiencia de Usuario (UX)
- 🎯 **Focus automático** - El campo de texto recibe el foco al abrir la app
- 📝 **TextInputLayout** - Campo con ícono y manejo elegante de errores
- ⚠️ **Errores visuales** - Mensajes de error contextuales bajo el campo
- 🔘 **Íconos en botones** - Interfaz más intuitiva
- 💬 **Feedback visual** - Toast messages para confirmar acciones

## 🖼️ Capturas de Pantalla

![App Screenshot](screenshot.png)

*Interfaz principal mostrando el logo de Kotlin, campo de entrada y botones de acción*

## 🛠️ Tecnologías Utilizadas

- **Lenguaje:** Kotlin
- **SDK mínimo:** Android 13 (API 33)
- **SDK objetivo:** Android 14 (API 36)
- **IDE:** Android Studio
- **Librería de UI:** Material Design 3
- **Layout:** ConstraintLayout
- **Componentes:** Material Components

## 📋 Requisitos

- Android Studio Hedgehog | 2023.1.1 o superior
- JDK 11 o superior
- Dispositivo Android o emulador con API 33+
- Gradle 8.x

## 🚀 Instalación

1. **Clonar el repositorio**
```bash
git clone https://github.com/tuusuario/practica1-kotlin.git
cd practica1-kotlin
```

2. **Abrir en Android Studio**
   - File → Open
   - Seleccionar la carpeta del proyecto
   - Esperar a que Gradle sincronice las dependencias

3. **Ejecutar la aplicación**
   - Conectar un dispositivo Android o iniciar un emulador
   - Presionar el botón "Run" (▶️) o usar `Shift + F10`

## 📖 Uso

1. **Iniciar la aplicación** - Al abrir, el campo de texto recibe el foco automáticamente
2. **Ingresar nombre** - Escribir tu nombre en el campo "Ingresa tu nombre"
3. **Presionar "Saludar"** - El mensaje de bienvenida se personaliza con tu nombre
4. **Presionar "Reiniciar"** - Limpia el formulario y vuelve al estado inicial

### Validaciones
- El campo no puede estar vacío
- Solo se aceptan letras, espacios y caracteres acentuados
- No se permiten números ni caracteres especiales

## 📁 Estructura del Proyecto

```
Practica1/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/practica1/
│   │   │   │   └── MainActivity.kt          # Lógica principal
│   │   │   ├── res/
│   │   │   │   ├── drawable/
│   │   │   │   │   ├── kotlin_logo.xml      # Logo de Kotlin vectorial
│   │   │   │   │   ├── gradient_background.xml  # Fondo gradiente
│   │   │   │   │   ├── button_rounded.xml   # Estilo de botones
│   │   │   │   │   └── circle_background.xml    # Fondo circular
│   │   │   │   ├── layout/
│   │   │   │   │   └── activity_main.xml    # Diseño de interfaz
│   │   │   │   ├── values/
│   │   │   │   │   ├── colors.xml           # Paleta de colores
│   │   │   │   │   ├── strings.xml          # Textos de la app
│   │   │   │   │   └── themes.xml           # Temas y estilos
│   │   │   │   └── values-night/
│   │   │   │       └── themes.xml           # Tema oscuro
│   │   │   └── AndroidManifest.xml
│   │   ├── androidTest/                     # Tests instrumentados
│   │   └── test/                            # Tests unitarios
│   └── build.gradle.kts                     # Configuración de build
├── gradle/
└── build.gradle.kts
```

## 🎨 Componentes Principales

### MainActivity.kt
Contiene toda la lógica de la aplicación:
- Inicialización de vistas
- Validación de entrada
- Animaciones
- Gestión del teclado
- Listeners de eventos

### activity_main.xml
Define la interfaz de usuario:
- MaterialCardView principal
- ShapeableImageView para el logo
- TextInputLayout con EditText
- MaterialButtons para acciones

### Recursos (res/)
- **drawable/**: Gráficos vectoriales y fondos
- **values/**: Colores, strings y estilos
- **layout/**: Diseño de pantallas

## 🎯 Características del Código

### Validación de Nombre
```kotlin
if (!name.matches(Regex("^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$"))) {
    textInputLayout.error = getString(R.string.invalid_name_error)
    shakeView(textInputLayout)
    return@setOnClickListener
}
```

### Animaciones
```kotlin
private fun updateWelcomeMessage(message: String) {
    val fadeOut = ObjectAnimator.ofFloat(textViewWelcome, "alpha", 1f, 0f)
    val fadeIn = ObjectAnimator.ofFloat(textViewWelcome, "alpha", 0f, 1f)
    val scaleX = ObjectAnimator.ofFloat(textViewWelcome, "scaleX", 0.8f, 1f)
    val scaleY = ObjectAnimator.ofFloat(textViewWelcome, "scaleY", 0.8f, 1f)
    // ...
}
```

## 🎨 Paleta de Colores

| Color | Código HEX | Uso |
|-------|-----------|-----|
| Primary | `#6200EE` | Elementos principales |
| Primary Dark | `#3700B3` | Variante oscura |
| Primary Light | `#BB86FC` | Acentos claros |
| Accent | `#03DAC6` | Elementos destacados |
| Gradient Start | `#667eea` | Inicio del gradiente |
| Gradient Center | `#764ba2` | Centro del gradiente |
| Gradient End | `#f093fb` | Final del gradiente |

## 👨‍💻 Autor

**Tu Nombre**
- Curso: Práctico de Aplicaciones Móviles con Kotlin
- Práctica: 1 - Desarrollo de Interfaz de Usuario Básica

## 📝 Licencia

Este proyecto fue desarrollado con fines educativos como parte de un curso de desarrollo Android.

## 🙏 Agradecimientos

- Material Design Guidelines
- Kotlin Documentation
- Android Developers Community

## 📝 Conclusión

El desarrollo de esta aplicación ha sido una experiencia enriquecedora que permitió aplicar conceptos fundamentales del desarrollo Android con Kotlin. A través de esta práctica, se lograron cumplir todos los objetivos planteados:

**Objetivos Alcanzados:**
- ✅ Implementación exitosa de componentes básicos de Android (TextView, EditText, Button, ImageView)
- ✅ Diseño completo en XML utilizando ConstraintLayout
- ✅ Externalización correcta de recursos mediante strings.xml
- ✅ Funcionalidad completa en Kotlin con manejo de eventos
- ✅ Validación de datos de usuario y manejo de errores

**Mejoras Implementadas:**
Más allá de los requisitos básicos, se implementaron características avanzadas que elevan significativamente la calidad del proyecto:
- Material Design 3 con componentes modernos
- Animaciones fluidas que mejoran la experiencia de usuario
- Validación robusta de entrada de datos
- Gestión inteligente del teclado
- Feedback visual mediante animaciones y mensajes
- Paleta de colores personalizada y gradientes atractivos

**Aprendizajes Clave:**
1. **Diseño de UI:** Comprensión profunda de ConstraintLayout y Material Components
2. **Kotlin:** Manejo de eventos, validaciones con Regex, y programación funcional
3. **Animaciones:** Implementación de ObjectAnimator y AnimatorSet para transiciones suaves
4. **UX:** Importancia del feedback visual y validación en tiempo real
5. **Buenas Prácticas:** Código limpio, modular y bien documentado

**Reflexión Final:**
Esta práctica demuestra que una aplicación sencilla puede transformarse en una experiencia de usuario profesional mediante la aplicación de principios de diseño modernos, animaciones cuidadosamente implementadas y una atención especial a los detalles. El resultado es una aplicación que no solo cumple con los requisitos funcionales, sino que ofrece una interfaz atractiva y una experiencia de usuario fluida.

El proyecto sienta las bases sólidas para el desarrollo de aplicaciones Android más complejas, habiendo dominado los conceptos fundamentales de UI, lógica de negocio, y la integración entre diseño y funcionalidad en el ecosistema Android con Kotlin.

---

⭐ Si te gustó este proyecto, no olvides darle una estrella
