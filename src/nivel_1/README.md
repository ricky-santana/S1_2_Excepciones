# S1_02_Nivel_1
**Excepciones**
## 📌 Enunciado
clase sale debe tener un calculateTotal()que:

Compruebe si la colección está vacía.
Si está vacía, tire una excepción personalizada llamada EmptySaleException, con el mensaje: "Para hacer una venta primero debes añadir productos" .
Si hay productos, sume los precios y guarde el total en el atributo totalPrice.

La clase EmptySaleExceptiondebe ser hija de Exception, y debe incluir este mensaje en su constructor.

Además, añade una prueba para generar una excepción  IndexOutOfBoundsException, por ejemplo intentando acceder a una posición inexistente de una lista, y capturarla mostrando el mensaje de error. Ésta es una excepción habitual en Java cuando se manipulan colecciones sin hacer las comprobaciones adecuadas.

Por último, cambia la clase EmptySaleException para que extienda de una excepción en tiempo de ejecución, como RuntimeException.

¿Sabes lo que esto significa? ¿Qué diferencia existe entre una excepción verificada (checked) y una no verificada (unchecked) como RuntimeException?

## 🧩 Explicaciones
- Existen 2 tipos de excepciones unas que son detectadas en tiempo de compilación y que el propio IDE te obliga a controlar. Y las que surgen en tiempo de ejecución, que no son detectadas en tiempo de compilación y que de no controlarse, rompen el programa.
- Las checked/ Exception -> tiempo de compilación
- No checked/ Runtime -> tiempo de ejecución
- Que la excepción personalizada herede de Exception significa que debe ser controlada antes de compilar, si un método "throws" java obligará a hacer un catch al propagar el error. 
- Al cambiarla a Runtime ya no es obligatorio que sea controlada. Es decir el método puede hacer el throw sin necesidad de avisar en el método que "puede ser que lance una excepción" con throws para que a le vez te obligue a hacer un catch al propagar el error.