# Prueba técnica Inconcert 

Página https://sauce-demo.myshopify.com/

# Versiones de las herramientas usadas:
- Java: java 17
- Gradle: 8.10
- Serenity:4.1.12 
- Cucumber:7.4.0

- Sistema operativo: windows 10
- IDE: Intellij IDEA 2024.2.1 Ultimate Edition
- Navegador: Google Chrome Versión 128.0.6613.120

## comando para ejecutar escenario
./gradlew clean test


### Estructura del proyecto
El proyecto sigue la estructura estándar Serenity projects:

```Gherkin
src
  + main
  + test
    + java                        Test runners and supporting code
    + resources
      + features                  Feature files
    + search                  Feature file subdirectories
             add_Products_shopping_car.feature
```

### Forma como se desarrolló el proyecto de automatización

Se parte del proyecto base de la página oficial de serenity https://github.com/serenity-bdd/serenity-cucumber-page-objects-starter

El resultado de los test son guardados en el directorio 'target/site/serenity'


## Experiencia:
La experiencia fue muy enriquecedora, ya que me permitió aprender sobre herramientas para presentar informes de prueba,
además me permitió conocer otro tipo de arquitecturas de las que estoy acostumbrada.

Para la automatización del consumo de servicios de shopify pude aprender como maneja
la autenticación y como se pueden consumir los servicios.

Pude entender que hay escenarios que no se pueden automatizar, ya que dependen de la interacción del usuario y de la respuesta del sistema, por lo que es importante tener en cuenta esto 
al momento de planificar la automatización de pruebas, además es importante conocer la arquitectura y limitaciones que se tienen.


## Reflexiones:
- Conocer y entender la arquitectura de la aplicación es fundamental para poder automatizar pruebas de manera efectiva y 
evitar pérdidas de tiempo.
- Contar con un proyecto base que entendamos es muy importante ya que nos permite tener un punto de partida.
- La IA es una herramienta que nos puede servir de apoyo para generar código y resolver problemas complejos, pero es importante revisar y entender el código generado para poder adaptarlo a nuestras necesidades. 

## Decisiones tomadas:
- Trabajar bajo el patrón POM + una carpeta para las acciones ya que permite mejorar la legibilidad y matenibilidad del código.
- Dejar el código del consumo del método Post aunque no sea posible la automatización para tenerlo como referencia y prueba de concepto.









