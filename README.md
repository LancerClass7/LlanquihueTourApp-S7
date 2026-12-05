#  Semana 7 – Aplicando polimorfismo y colecciones genéricas – Desarrollo Orientado a Objetos I
 
##  Autor del proyecto
 
- **Nombre completo:** Claudio Jorge Muñoz Olivares
- **Sección:** 2026_204_OL_PRY2202_24684767_PCT
- **Carrera:** Analista Programador Computacional
- **Sede:** Sede Virtual
 
* * *
 
##  Descripción general del sistema
 
**LlanquihueTourApp** es un sistema orientado a objetos desarrollado en Java para la agencia de turismo **Llanquihue Tour**. En esta séptima semana se extendió la jerarquía de servicios turísticos (`ServicioTuristico`, `RutaGastronomica`, `PaseoLacustre` y `ExcursionCultural`) para gestionarlos de forma dinámica, aplicando polimorfismo, sobrescritura de métodos y colecciones genéricas.
 
**Lo desarrollado esta semana:**
 
- **Sobrescritura de métodos:** la superclase `ServicioTuristico` define `mostrarInformacion()` con una implementación base (nombre y duración). Cada subclase lo sobrescribe con `@Override`, reutiliza la base con `super.mostrarInformacion()` y agrega su información específica.
- **Colección polimórfica:** la clase `GestorServicios` declara una `List<ServicioTuristico>` (implementada con `ArrayList`) y carga cinco servicios que combinan las tres subclases.
- **Recorrido polimórfico:** `mostrarTodosLosServicios()` recorre la lista con un bucle `for-each` e invoca `mostrarInformacion()` desde una referencia de tipo `ServicioTuristico`, sin usar `instanceof`. Cada objeto responde según su tipo real.
- **Escalabilidad:** se pueden agregar nuevas subclases sin modificar el código de recorrido existente.
- **Punto de entrada:** la clase `Main` (paquete `ui`) crea el `GestorServicios` y muestra el catálogo por consola.
 
**Servicios cargados:**
 
| # | Tipo | Servicio |
|---|---|---|
| 1 | Ruta Gastronómica | Sabores de Frutillar y Kuchen Tradicional |
| 2 | Paseo Lacustre | Navegación Lago Todos los Santos |
| 3 | Excursión Cultural | Circuito Colonización Alemana |
| 4 | Ruta Gastronómica | Ruta del Salmón y Curanto en Angelmo |
| 5 | Paseo Lacustre | Travesía Bahía de Puerto Varas |
 
* * *
 
##  Estructura general del proyecto
 
```
 src/
├── model/   # Clases de dominio (ServicioTuristico, RutaGastronomica, PaseoLacustre, ExcursionCultural)
├── data/    # GestorServicios: colección de servicios y recorrido polimórfico
└── ui/      # Clase principal con el método main
```
 
* * *
 
##  Instrucciones para clonar y ejecutar el proyecto
 
1. Clona el repositorio desde GitHub:
 
```
git clone [Pega aquí la URL de tu repositorio].git
```
<!--  COMPLETAR: reemplaza por la URL de tu repositorio -->
 
2. Abre el proyecto en tu IDE (IntelliJ IDEA o NetBeans).
3. Ejecuta el archivo `Main.java` desde el paquete `ui`.
4. Revisa en consola el catálogo de servicios.
 
**Alternativa por terminal** (requiere JDK 8 o superior), desde la carpeta `src`:
 
```
javac model/*.java data/*.java ui/*.java
java ui.Main
```
 
* * *
 
##  Salida esperada
 
```
========================================================================================================
                   LLANQUIHUE TOUR - CATALOGO DINAMICO DE SERVICIOS (SEMANA 7)
========================================================================================================
 
Servicio: Sabores de Frutillar y Kuchen Tradicional | Duracion : 4.5 horas | Tipo: Ruta Gastronomica | Paradas de degustacion : 4
Servicio: Navegacion Lago Todos los Santos | Duracion : 3.0 horas | Tipo: Paseo Lacustre | tipo de embarcacion :Catamaran
Servicio: Circuito Colonizacion Alemana | Duracion : 4.0 horas| Tipo: Excursion Cultural | Sitio Patrimonial :Museo Colonial Aleman
Servicio: Ruta del Salmon y Curanto en Angelmo | Duracion : 5.0 horas | Tipo: Ruta Gastronomica | Paradas de degustacion : 3
Servicio: Travesia Bahia de Puerto Varas | Duracion : 1.5 horas | Tipo: Paseo Lacustre | tipo de embarcacion :Lancha Techada
 
========================================================================================================
```
 
* * *
 
**Repositorio GitHub:** https://github.com/LancerClass7/LlanquihueTourApp-S7

**Fecha de entrega:** 05-12-2026
 
* * *
 
© Duoc UC | Escuela de Informática y Telecomunicaciones | Semana 7 – Desarrollo Orientado a Objetos I
