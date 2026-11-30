![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)
# 🧠 Actividad Formativa 4 – Desarrollo Orientado a Objetos I

## 👤 Autor del proyecto
- **Nombre completo:** Juan Carlos Gómez Rojas
- **Sección:** 4A
- **Carrera:** Programador Analista Computacional
- **Sede:** Online

---

## 📘 Descripción general del sistema
LlanquihueTourApp corresponde a la Actividad Formativa 4 de la asignatura *Desarrollo Orientado a Objetos I*.
Se trata de un sistema orientado a objetos desarrollado en Java, cuyo objetivo es crear una superclase 
ServicioTuristico con tres subclases que heredan de ella, llamadas RutaGastronomica, PaseoLacustre y 
ExcursionCultural, instanciarlas y mostrarlas usando métodos toString() sobrescritos.
Además de los requerimientos de esta actividad, el programa mantiene sus capacidades anteriores de leer
una lista de tours desde un archivo y mostrar todos o algunos de ellos mediante búsquedas de consola. Se agregó 
un menú principal de línea de comandos que permite acceder a todas las funciones. Se incluye uso de validaciones 
y excepciones.

---

## 🧱 Estructura general del proyecto

```plaintext
📁 src/
├── ui/         # Clase principal con el método main
├── model/      # Clases de dominio (ServicioTuristico, RutaGastronomica, PaseoLacustre, ExcursionCulturalTour y EstructuraCostos).
├── data/       # Gestión de datos (GestorDatos)
├── resources/  # Archivo txt con datos (tours.txt)
````
---

## ⚙️ Instrucciones para clonar y ejecutar el proyecto

1. Clona el repositorio desde GitHub:

```bash
git clone https://github.com/jcgomezrj/llanquihue-tour.git
```

2. Abre el proyecto en IntelliJ IDEA.

3. Ejecuta el archivo `src/main/java/cl/llanquihuetour/llanquihuetourapp/ui/Main.java` desde el paquete `ui`.

4. Sigue las instrucciones en consola o en la interfaz gráfica (si corresponde).

---

**Repositorio GitHub:** <https://github.com/jcgomezrj/llanquihue-tour>

**Fecha de entrega:** 30/11/2026

---

© Duoc UC | Escuela de Informática y Telecomunicaciones | Actividad Formativa 4