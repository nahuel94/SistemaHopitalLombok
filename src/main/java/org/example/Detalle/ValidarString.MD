Explicación del Método validarString
Este método tiene un único objetivo: asegurarse de que una cadena de texto (String) sea válida, es decir, que no sea nula y que contenga caracteres significativos (no solo espacios en blanco).

1. Objects.requireNonNull(valor, mensajeError);
   ¿Qué hace? Esta es la primera línea de defensa. Verifica si el argumento valor es nulo (null).

Si es null: Lanza inmediatamente una java.lang.NullPointerException, utilizando mensajeError como el mensaje de la excepción.

Si no es null: El código continúa a la siguiente línea.

2. if(valor.trim().isEmpty()){...}
   ¿Qué hace? Esta es la segunda línea de defensa, la que maneja las cadenas vacías o con solo espacios.

valor.trim(): Elimina los espacios en blanco iniciales y finales de la cadena (ej. "   " se convierte en "").

.isEmpty(): Verifica si la cadena resultante está vacía.

Si está vacía (o era solo espacios): Lanza una java.lang.IllegalArgumentException, que es la excepción estándar para indicar que un argumento proporcionado a un método es incorrecto o inapropiado.

Si contiene caracteres: El if se salta.

3. return valor;
   Si el código llega a esta línea, significa que la cadena no fue nula y no estaba vacía (después de recortar los espacios).

El método devuelve la cadena original, confirmando que la validación ha sido exitosa.

Por Qué es una Buena Práctica
Característica	Beneficio
Separación de Errores	Utiliza la excepción correcta para cada fallo: NullPointerException si es nulo (un fallo fundamental) y IllegalArgumentException si está vacío (un fallo de datos).
Manejo de Espacios	El uso de .trim() es esencial. Garantiza que la cadena " " (solo un espacio) sea tratada como no válida, en lugar de ser aceptada.
Simplicidad	Mantiene la lógica de validación fuera de los constructores y métodos principales, haciendo que el código sea más limpio y legible.
