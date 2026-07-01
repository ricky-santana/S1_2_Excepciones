# S1_02_Nivel_2
**Lectura segura teclado**
## 📌 Enunciado
Crea una clase utilitaria llamada ConsoleReaderque permita leer distintos tipos de datos desde el teclado de forma segura. 
Esta clase debe gestionar los errores que pueden aparecer cuando el usuario introduce valores incorrectos, como por ejemplo texto en vez de números.

Para ello, crea un único objeto Scanner y define una serie de métodos estáticos para leer datos. 
Estos métodos deben mostrar un mensaje personalizado, leer el valor y validarlo. 
Si la entrada es incorrecta, se mostrará un mensaje de error (por ejemplo: “Error de formato” ) y se volverá a pedir el dato hasta que sea válido.

Requerimientos
Todos los métodos reciben como parámetro uno String con el mensaje que se desea mostrar.
Todos gestionan errores y sólo devuelven el dato cuando es válido.
El mensaje debe volver a mostrarse cada vez que haya un error.
Métodos a implementar
Con tratamiento de InputMismatchException:
Con una excepción personalizada:
- Consejo
Para no repetir código, puedes encapsular la lógica común (mostrar el mensaje, capturar excepciones, volver a intentarlo) dentro de bucles while, y utilizar excepciones personalizadas para los casos que no cubre InputMismatchException.

## 🧩 Explicaciones
- Existen 2 tipos de excepciones las que "saltan" en tiempo de compilación (y detecta el IDE por lo general) y las que "saltan" en tiempo de ejecución (no detecta el IDE).
- Las checked/ Exception -> tiempo de compilación
- No checked/ Runtime -> tiempo de ejecución
- Que la excepcion personalizada herede de Exception significa que debe ser controlada antes de compilar, si un método "throws" java obligará a hacer un catch al propagar el error. 
- Al cambiarla a Runtime ya no es obligatorio que sea controlada. Es decir el método puede hacer el throw sin necesidad de avisar en el método que "puede ser que lance una excepción" con throws para que a le vez te obligue a hacer un catch al propagar el error.