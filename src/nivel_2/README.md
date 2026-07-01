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
