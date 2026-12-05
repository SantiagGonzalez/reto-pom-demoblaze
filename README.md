# Reto Tecnico POM - SerenityBDD + Cucumber (DemoBlaze)

Proyecto de automatizacion web sobre DemoBlaze aplicando el patron **Page Object Model (POM)** con **SerenityBDD** y **Cucumber**.

## Estructura del Proyecto
* `src/test/java/co/sqasa/reto/pages`: Mapeo de elementos e interacciones (`DemoBlazeHomePage`).
* `src/test/java/co/sqasa/reto/steps`: Pasos de negocio anotados con `@Step` (`LoginSteps`).
* `src/test/java/co/sqasa/reto/stepdefinitions`: Definicion de pasos Gherkin (`LoginStepDefinitions`).
* `src/test/java/co/sqasa/reto/runners`: Ejecutor principal de Cucumber con Serenity (`LoginRunner`).
* `src/test/resources/features`: Escenario en lenguaje Gherkin (`login_demoblaze.feature`).

## Ejecucion
```bash
mvn clean test serenity:aggregate
```
