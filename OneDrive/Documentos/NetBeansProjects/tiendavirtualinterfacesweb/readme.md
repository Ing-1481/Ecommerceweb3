# SEM6 — Implementación de Interfaces y Clases Abstractas
Proyecto Tienda Virtual (Java + Servlets + JSP)



Este proyecto implementa **clases abstractas** e **interfaces** en un sistema de e-Commerce con Java y NetBeans, mostrando la aplicación de conceptos de **abstracción** y **contratos de comportamiento**.

---

## 📂 Estructura
- `com.ecommerce`
  - `GestorInventario` (abstracta)
  - `InventarioFisico`
  - `InventarioDigital`
  - `ProcesoPago` (interfaz)
  - `PagoTarjeta`
  - `PagoPayPal`
- `com.ecommerce.web`
  - `DemoServlet`
- JSP:
  - `index.jsp`
  - `resultado.jsp`

---

## ▶️ Ejecución
1. Abrir el proyecto en **NetBeans**.  
2. Configurar **Apache Tomcat 8.5/9**.  
3. Ejecutar el proyecto → abre `index.jsp`.  
4. Clic en **Ejecutar demo** → se muestra la salida en `resultado.jsp`.

---

## 🚧 Obstáculos encontrados y cómo los solucioné

### 1. Problema: **Mensaje “TODO write content” en el Servlet**
- **Causa:** NetBeans genera un servlet con código de ejemplo que no fue reemplazado.  
- **Solución:** Reemplacé todo el contenido de la clase `DemoServlet` con mi propio código, manteniendo solo el `package` y los `import`.

---

### 2. Problema: **Error con la letra `ñ` en el método `añadirProducto`**
- **Causa:** La codificación de caracteres en NetBeans no reconocía la “ñ”.  
- **Solución:** Cambié el nombre del método a `anadirProducto` y configuré el proyecto en **UTF-8** (Properties > Sources > Encoding).

---

### 3. Problema: **Error 404 al ejecutar `/demo`**
- **Causa:** El servlet no estaba mapeado correctamente o no se había desplegado en Tomcat.  
- **Solución:** Verifiqué la anotación `@WebServlet("/demo")` y que el proyecto se estaba ejecutando con Tomcat configurado en NetBeans.

---

### 4. Problema: **`javax.servlet` no existe**
- **Causa:** El proyecto se creó como aplicación de consola y no como aplicación web.  
- **Solución:** Creé un proyecto de tipo **Web Application** en NetBeans, lo cual agregó automáticamente la librería Servlet API.

---

### 5. Problema: **Confusión con la estructura de carpetas**
- **Causa:** No tenía claro dónde iban las clases de negocio y dónde los JSP.  
- **Solución:** Organicé el código en dos paquetes (`com.ecommerce` y `com.ecommerce.web`) y dejé las vistas en **Web Pages**.

---

## 📊 UML
![Diagrama UML](docs/uml_sem6.png)

---

## 📚 Referencias
- Booch, G. *Object-Oriented Analysis and Design with Applications*. Addison-Wesley.  
- Gamma, E., Helm, R., Johnson, R., Vlissides, J. *Design Patterns*. Addison-Wesley.  
- Oracle. *Java EE 7 Tutorial (Servlets/JSP)*. https://docs.oracle.com/javaee/7/tutorial/  
- Deitel, H. & Deitel, P. *Java: How to Program* (11ª Edición). Pearson.  

