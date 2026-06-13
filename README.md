# Laboratorio 6 - BookFinder

Aplicación Android desarrollada en Kotlin que consume la Google Books API utilizando Retrofit para realizar búsquedas de libros y mostrar los resultados en una lista.

## Configuración de la API Key

Por razones de seguridad, la API Key no se incluye en este repositorio.

Para ejecutar correctamente la aplicación, es necesario:

1. Crear una API Key en Google Cloud Console.
2. Habilitar la Google Books API.
3. Agregar la siguiente línea al archivo `local.properties`:

```properties
GOOGLE_BOOKS_API_KEY=TU_API_KEY
```

Sin una API Key válida, la aplicación compilará correctamente, pero las búsquedas de libros no funcionarán.

## Tecnologías utilizadas

* Kotlin
* Retrofit
* Gson
* Coroutines
* RecyclerView
* Glide
* Google Books API
