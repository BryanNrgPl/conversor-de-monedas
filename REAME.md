# CONVERSOR DE MONEDAS

## Descripción

Permite al usuario transformar valores entre diferentes
monedas con tasas de cambio actualizadas en tiempo real.

Se obtiene las tasas de la API ExchangeRate API:

https://www.exchangerate-api.com/

## Características

- Conversión entre más de 100 monedas internacionales.
- Validacion de entradas:
    - Entradas vacias.
    - Monedas inválidas.
    - Monto inválido o menor que 0.
- Menú:
1. Conversion.
2. Códigos de monedas.
3. Salir
- Resultado con 2 decimales truncado (sin redondear).
## Instalación

1. Clonar el repositorio o descargar el proyecto.
2. Tener java 17 o superior.
3. Importar proyecto en tu IDE.
4. Añadir la dependencia

```xml
<dependency>
    <groupId>com.google.code.gson</groupId>
    <artifactId>gson</artifactId>
    <version>2.10.1</version>
</dependency>
```
**Gradle:**
```groovy
implementation 'com.google.code.gson:gson:2.10.1'
```
## Uso
1. Ejecutar clase Main.
2. Menu en consola:

```
Bienvenido al Conversor de monedas!
1) Conversion
2) Códigos de monedas
3) Salir
```
3. Convertir moneda:
    - Selecciona 1.
    - Ingresa moneda origen.
    - Ingresa moneda destino.
    - Ingresa el monto.
```
50.0 USD a PEN: 168.31 (PEN)
```
4. Ver códigos de monedas:
    - Selecciona 2
5. Para salir:
    - Selecciona 3

## Estructura

- Main.java -> Clase principal.
- ConversionMenu.java -> Menu de opciones.
- CalcularCambio.java -> Solicita datos, valida y realiza la conversión.
- Request.java -> Encargada de la comunicación con la API y obtiene tasas de cambio.
- ExchangeRates.java -> Clase modelo para mapear la respuesta JSON de la API.
