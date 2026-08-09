# Prueba técnica PFA_02_QAN

ID:PFA_02_QAN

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








