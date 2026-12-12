# 🧠 Evaluación Sumativa semana 8 – Desarrollo Orientado a Objetos I 

## 👤 Autor del proyecto 
- **Nombre completo:** Fernando Maturana Arquero 
- **Carrera:** Analista Programador Computacional 
- **Sede:** Online
- ## 📘 Descripción general del sistema

Este proyecto corresponde a la actividad sumativa de la Semana 8 de la asignatura **Desarrollo Orientado a Objetos I**. Se trata de un sistema orientado a objetos desarrollado en Java para la agencia **Llanquihue Tour**, cuyo objetivo es gestionar distintas entidades de la empresa (guías turísticos, vehículos y colaboradores externos) de forma unificada.

El sistema aplica los principios de **encapsulamiento, herencia, polimorfismo e interfaces**, además de utilizar una **colección genérica** (`ArrayList<Registrable>`) para almacenar los objetos y **`instanceof`** para diferenciar su tipo en tiempo de ejecución. Finalmente, se incorpora una **interfaz gráfica básica (JFrame)** que permite el ingreso y la visualización de los registros por parte de operadores internos.

## Estructura general del proyecto
```plaintext
src/
├── model/  # Clases de dominio e interfaz
│ ├── Registrable.java
│ ├── RecursoAgencia.java
│ ├── GuiaTuristico.java
│ ├── Vehiculo.java
│ └── ColaboradorExterno.java
├── data/   # Gestión de la colección de entidades
│ └── GestorEntidades.java
└── ui/     # Interfaz gráfica y clase principal
├── Graficos.java
└── Main.java

````

## ⚙️ Instrucciones para clonar y ejecutar el proyecto
1. Clona el repositorio desde GitHub:

```bash
git clone https://github.com/Matulink/LlanquihueTourS8.git
```

2. Abre el proyecto en IntelliJ IDEA.

3. Verifica que los archivos `.txt` estén correctamente ubicados.

4. Ejecuta el archivo `Main.java` desde el paquete `ui`.

5. Sigue las instrucciones en consola o en la interfaz gráfica (si corresponde).


---
**Repositorio GitHub:**  https://github.com/Matulink/LlanquihueTourS8.git
**Fecha de entrega:**  12/12/2026
