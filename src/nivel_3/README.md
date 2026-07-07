# S1_02_Nivel_3
**Reservas en el cine
Objetivos**
## 📌 Enunciado
Una empresa de cines te pide que desarrolles una aplicación para gestionar la reserva de asientos en sus salas. Esta aplicación será utilizada por los vendedores/as a la hora de vender entradas.

Cuando la aplicación se ejecuta, primero pedirá cuántas filas y cuántos asientos por fila tiene la sala. Una vez inicializada, se mostrará el siguiente menú:


        1.- Mostrar totes les butaques reservades.
        2.- Mostrar les butaques reservades per una persona.
        3.- Reservar una butaca.
        4.- Anul·lar la reserva d’una butaca.
        5.- Anul·lar totes les reserves d’una persona.
        0.- Sortir.

Estructura de classes
" Principal
Conté el main() del programa.
Pide al usuario el número de filas y asientos por fila.
Crea una instancia con  ReservationService estos datos.
Crea  ConsoleUI y le pasa el servicio.
Llamamiento  ui.start() para empezar el programa.
No contiene ninguna lógica de validación ni negocio.
» Interfaz de usuario de la consola
Muestra el menú y lee las opciones del usuario/a.
Pide datos como nombre, fila y asiento, y llama a los métodos del servicio.
Sólo gestiona  entrada y salida por consola .
No contiene reglas de negocio ni validación lógica.
» Servicio de Reservas
Contiene la  lógica principal del programa .
Atributos:
private int totalRows;
private int seatsPerRow;
private List seats;
Funciones principales:
reserveSeat(int row, int seat, String name)
cancelSeat(int row, int seat)
cancelAllByPerson(String name)
List<Seat> getAllSeats()
List<Seat> getSeatsByPerson(String name)
Valida la posición con un método privado  validateSeatPosition(row, seat).
Si se produce un error (posición fuera de rango, sillón ocupado, etc.), lanza una  excepción personalizada  ( RuntimeException).
" Asiento
Representa una reserva de un sillón.
Atributos:
int row
int seat
String personName
Dos sillones son iguales si tienen  misma fila y asiento  ( equals() y  hashCode()).
El método  toString()muestra la butaca y el nombre de la persona de forma legible.
Excepciones personalizadas

class SeatAlreadyTakenException extends RuntimeException { }
class SeatAlreadyEmptyException extends RuntimeException { }
class InvalidSeatException extends RuntimeException { }
class InvalidPersonNameException extends RuntimeException { }

Importante

Recomendaciones de validación

Todas las entradas deben ser validadas (con try-catch) para evitar errores comoInputMismatchException
El nombre no puede contener números
No se pueden reservar dos veces el mismo sillón
No se puede eliminar un sillón que no está reservado
El sistema debe ser resiliente : nunca debe romperse si el usuario introduce datos incorrectos
## 🧩 Explicaciones
- 