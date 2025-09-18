# 🛒 Reto Automatización Servicios - Ejercicio 1  

## 📌 Descripción  
Este proyecto implementa una **prueba funcional automatizada (E2E)** del flujo de compra en la página [SauceDemo](https://www.saucedemo.com/) utilizando **Serenity BDD** con el patrón **Screenplay**.  

El flujo automatizado incluye:  
- Autenticarse con usuario válido.  
- Agregar dos productos al carrito.  
- Visualizar el carrito.  
- Completar el formulario de compra.  
- Finalizar la compra hasta confirmar el mensaje **"THANK YOU FOR YOUR ORDER"**.  

---

## 🚦 Casos cubiertos  

Feature: **compra_exitosa.feature**  

- `@flujo_compra` → Login + agregar productos + carrito + checkout + confirmación.  

---

## 📂 Estructura del proyecto  

```
/reto-automatizacion-servicios
├─ build.gradle
├─ README.md
├─ conclusiones.txt
└─ src
   └─ test
      ├─ java
      │  └─ com.co.reto
      │     ├─ enums
      │     │  ├─ Credenciales.java
      │     │  └─ DatosCompra.java
      │     ├─ questions
      │     │  └─ MensajeConfirmacion.java
      │     ├─ stepsdefinitions
      │     │  ├─ CompraStepDefinition.java
      │     │  └─ Hooks.java
      │     ├─ tasks
      │     │  ├─ IniciarSesion.java
      │     │  ├─ AgregarProductos.java
      │     │  └─ FinalizarCompra.java
      │     └─ userinterfaces
      │        ├─ PaginaInicioSesion.java
      │        ├─ PaginaProducto.java
      │        ├─ PaginaCarrito.java
      │        └─ PaginaCheckout.java
      └─ resources
         ├─ features
         │  └─ compra_exitosa.feature
         └─ serenity.conf
```

---

## ⚙️ Requisitos previos  

- **Java JDK 11** o superior  
- **Gradle 7+**  
- **Google Chrome** instalado  

---

## ▶️ Ejecución de la prueba  

1. Clonar el repositorio:  
   ```bash
   git clone https://github.com/bryven/RetoAutomatizacionWeb.git
   cd RetoAutomatizacionServicios
   ```

2. Ejecutar las pruebas con Gradle:  
   ```bash
   ./gradlew clean test
   ```

3. Generar el reporte de Serenity:  
   ```bash
   ./gradlew aggregate
   ```

4. Abrir el reporte en:  
   ```
   target/site/serenity/index.html
   ```

---

## 📸 Evidencias  

El archivo `serenity.conf` está configurado con:  

```conf
take.screenshots = AFTER_EACH_STEP
```

👉 Esto asegura que cada paso ejecutado en el flujo de pruebas quede registrado con una captura de pantalla en el reporte HTML.  

---

## 📝 Notas adicionales  

- Los datos de usuario y de compra están centralizados en los **Enums**:  
  - `Credenciales.java` → usuario y contraseña.  
  - `DatosCompra.java` → nombre, apellido, código postal.

---

## ✅ Resultado esperado  

Al finalizar la ejecución exitosa se valida que aparezca el mensaje:  

```
THANK YOU FOR YOUR ORDER
```
