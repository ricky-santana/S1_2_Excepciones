# S1_02_Nivel_3
**Reservas cine**
## 📌 Enunciado
Una empresa de cines te pide que desarrolles una aplicación para gestionar la reserva de asientos en sus salas. 
Esta aplicación será utilizada por los vendedores/as a la hora de vender entradas.

Cuando la aplicación se ejecuta, primero pedirá cuántas filas y cuántos asientos por fila tiene la sala. 
Una vez inicializada, se mostrará el siguiente menú:

# Estructura de clases
» Main
Contiene el  main() del programa.
Pide al usuario el número de filas y asientos por fila.
Crea una instancia con  ReservationService estos datos.
Crea  ConsoleUI y le pasa el servicio.
Llamamiento  ui.start() para empezar el programa.
No contiene ninguna lógica de validación ni negocio.

- » ConsoleUI
Muestra el menú y lee las opciones del usuario/a.
Pide datos como nombre, fila y asiento, y llama a los métodos del servicio.
Sólo gestiona  entrada y salida por consola .
No contiene reglas de negocio ni validación lógica.

- » ReservationService
Contiene la  lógica principal del programa .
Atributos:


## 🧩 Explicaciones
- Existen 2 tipos de excepciones las que "saltan" en tiempo de compilación (y detecta el IDE por lo general) y las que "saltan" en tiempo de ejecución (no detecta el IDE).
- Las checked/ Exception -> tiempo de compilación
- No checked/ Runtime -> tiempo de ejecución
- Que la excepcion personalizada herede de Exception significa que debe ser controlada antes de compilar, si un método "throws" java obligará a hacer un catch al propagar el error. 
- Al cambiarla a Runtime ya no es obligatorio que sea controlada. Es decir el método puede hacer el throw sin necesidad de avisar en el método que "puede ser que lance una excepción" con throws para que a le vez te obligue a hacer un catch al propagar el error.