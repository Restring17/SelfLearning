# 📊 Registro de Pasajes

Aplicación web para registrar y controlar pasajes diarios con exportación a Excel.

## 🚀 Instalación

1. Asegúrate de tener **Node.js** instalado (versión 18 o superior)
2. Abre una terminal en esta carpeta
3. Instala las dependencias:

```bash
npm install
```

## ▶️ Ejecutar la aplicación

Para iniciar el servidor de desarrollo:

```bash
npm run dev
```

Luego abre tu navegador en la URL que aparece (generalmente `http://localhost:5173`)

## 📦 Crear versión de producción

Para generar una versión optimizada para publicar:

```bash
npm run build
```

Los archivos estarán en la carpeta `dist/`

## 🛠️ Tecnologías usadas

- **React** - Framework de interfaz
- **Vite** - Herramienta de desarrollo
- **Tailwind CSS** - Estilos
- **Lucide React** - Iconos

## 📁 Estructura del proyecto

```
PasajesProyecto/
├── src/
│   ├── App.jsx          # Componente principal
│   ├── main.jsx         # Punto de entrada
│   └── index.css        # Estilos globales
├── index.html           # HTML base
├── package.json         # Dependencias
├── vite.config.js       # Configuración de Vite
└── tailwind.config.js   # Configuración de Tailwind
```

## ⚠️ Nota

El archivo `main.js` original fue movido a `src/App.jsx` para seguir las convenciones de React.
