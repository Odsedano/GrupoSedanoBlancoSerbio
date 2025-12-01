
import java.util.InputMismatchException;
import java.util.Scanner;

public class GestionNotas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("¿Cuántas notas quiere ingresar? ");
            int cantidadNotas = scanner.nextInt();

            if (cantidadNotas <= 0) {
                throw new IllegalArgumentException("La cantidad de notas debe ser mayor a 0");
            }

            double[] notas = new double[cantidadNotas];

            for (int i = 0; i < cantidadNotas; i++) {
                try {
                    System.out.print("Ingrese la nota " + (i + 1) + " (0-20): ");
                    double nota = scanner.nextDouble();

                    if (nota < 0 || nota > 20) {
                        throw new IllegalArgumentException("La nota debe estar entre 0 y 20");
                    }
                    notas[i] = nota;
                } catch (InputMismatchException e) {
                    System.out.println("Error: Debe ingresar un número válido");
                    scanner.nextLine();
                    i--;
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                    i--;
                }
            }

            System.out.println("\n--- NOTAS INGRESADAS ---");
            for (int i = 0; i < notas.length; i++) {
                System.out.println("Nota " + (i + 1) + ": " + notas[i]);
            }

            double suma = 0;
            for (double nota : notas) {
                suma += nota;
            }
            double promedio = suma / notas.length;
            System.out.println("\nPromedio: " + String.format("%.2f", promedio));

            double notaMaxima = notas[0];
            for (int i = 1; i < notas.length; i++) {
                if (notas[i] > notaMaxima) {
                    notaMaxima = notas[i];
                }
            }
            System.out.println("Nota más alta: " + notaMaxima);

        } catch (InputMismatchException e) {
            System.out.println("Error: Debe ingresar un número entero válido para la cantidad de notas");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (NegativeArraySizeException e) {
            System.out.println("Error: No se puede crear un array con tamaño negativo");
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        } finally {
            scanner.close();
            System.out.println("Programa finalizado.");
        }
    }
}



Ejercicio 2: Búsqueda en Array
import java.util.InputMismatchException;
import java.util.Scanner;

public class BusquedaArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numeros = {10, 25, 8, 45, 12, 33, 17, 9, 41, 6};

        try {
            System.out.println("Array: " + java.util.Arrays.toString(numeros));

            System.out.print("Ingrese el número a buscar: ");
            int numeroBuscado = scanner.nextInt();

            boolean encontrado = false;
            int posicion = -1;

            for (int i = 0; i < numeros.length; i++) {
                if (numeros[i] == numeroBuscado) {
                    encontrado = true;
                    posicion = i;
                    break;
                }
            }

            if (encontrado) {
                System.out.println("✓ Número encontrado en la posición: " + posicion);
            } else {
                System.out.println("✗ Número no encontrado en el array");
            }

            int pares = 0;
            int impares = 0;

            for (int numero : numeros) {
                if (numero % 2 == 0) {
                    pares++;
                } else {
                    impares++;
                }
            }

            System.out.println("\n--- ESTADÍSTICAS ---");
            System.out.println("Números pares: " + pares);
            System.out.println("Números impares: " + impares);
            System.out.println("Total de elementos: " + numeros.length);

        } catch (InputMismatchException e) {
            System.out.println("Error: Debe ingresar un número entero válido");
        } catch (NullPointerException e) {
            System.out.println("Error: El array no está inicializado");
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}



Ejercicio 3: Ordenador de Arrays
import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class OrdenadorArrays {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            int[] numeros = {10, 25, 8, 45, 12, 33, 17, 9, 41, 6};

            if (numeros.length == 0) {
                throw new IllegalStateException("El array está vacío");
            }

            System.out.println("=== ORDENADOR DE ARRAYS ===");
            System.out.println("Array original: " + Arrays.toString(numeros));

            int[] numerosOrdenados = Arrays.copyOf(numeros, numeros.length);
            Arrays.sort(numerosOrdenados);

            System.out.println("Array ordenado: " + Arrays.toString(numerosOrdenados));

            System.out.println("\n--- INFORMACIÓN ADICIONAL ---");
            System.out.println("Elemento más pequeño: " + numerosOrdenados[0]);
            System.out.println("Elemento más grande: " + numerosOrdenados[numerosOrdenados.length - 1]);
            System.out.println("Cantidad de elementos: " + numerosOrdenados.length);

        } catch (NullPointerException e) {
            System.out.println("Error: El array no está inicializado");
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Índice fuera de los límites del array");
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}



Ejercicio 4: Piedra, Papel o Tijera
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class PiedraPapelTijera {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        String[] opciones = {"Piedra", "Papel", "Tijera"};

        int victoriasUsuario = 0;
        int victoriasMaquina = 0;
        int empates = 0;
        int rondasJugadas = 0;

        try {
            System.out.println("=== PIEDRA, PAPEL O TIJERA ===");
            System.out.println("Mejor de 5 rondas");
            System.out.println("Opciones: 1-Piedra, 2-Papel, 3-Tijera");

            while (rondasJugadas < 5) {
                System.out.println("\n--- Ronda " + (rondasJugadas + 1) + " ---");
                System.out.print("Tu elección (1-3): ");

                int eleccionUsuario;
                try {
                    eleccionUsuario = scanner.nextInt() - 1;

                    if (eleccionUsuario < 0 || eleccionUsuario > 2) {
                        throw new IllegalArgumentException("Debe elegir entre 1, 2 o 3");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Error: Debe ingresar un número (1, 2 o 3)");
                    scanner.nextLine();
                    continue;
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                    continue;
                }

                int eleccionMaquina = random.nextInt(3);

                System.out.println(" Tú elegiste: " + opciones[eleccionUsuario]);
                System.out.println(" La máquina eligió: " + opciones[eleccionMaquina]);

                if (eleccionUsuario == eleccionMaquina) {
                    System.out.println(" ¡Empate!");
                    empates++;
                } else if ((eleccionUsuario == 0 && eleccionMaquina == 2) ||
                        (eleccionUsuario == 1 && eleccionMaquina == 0) ||
                        (eleccionUsuario == 2 && eleccionMaquina == 1)) {
                    System.out.println(" ¡Ganaste esta ronda!");
                    victoriasUsuario++;
                } else {
                    System.out.println(" La máquina gana esta ronda");
                    victoriasMaquina++;
                }

                System.out.println(" Marcador: Tú " + victoriasUsuario + " - " + victoriasMaquina + " Máquina");
                rondasJugadas++;
            }

            System.out.println("\n========================================");
            System.out.println("=== RESULTADO FINAL ===");
            System.out.println("Tú: " + victoriasUsuario + " victorias");
            System.out.println("Máquina: " + victoriasMaquina + " victorias");
            System.out.println("Empates: " + empates);

            if (victoriasUsuario > victoriasMaquina) {
                System.out.println(" ¡FELICIDADES! Ganaste la partida 🎊");
            } else if (victoriasMaquina > victoriasUsuario) {
                System.out.println(" La máquina ganó la partida");
            } else {
                System.out.println(" La partida terminó en empate");
            }

        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}



Ejercicio 5: Generador de Tablas de Multiplicar
import java.util.InputMismatchException;
import java.util.Scanner;

public class TablasMultiplicar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Ingrese la decena para la tabla de multiplicar (10, 20, 30, etc.): ");
            int decena = scanner.nextInt();

            if (decena <= 0 || decena % 10 != 0) {
                throw new IllegalArgumentException("Debe ingresar una decena válida positiva (10, 20, 30, etc.)");
            }

            int[][] tabla = new int[10][3];

            for (int i = 0; i < 10; i++) {
                tabla[i][0] = decena;
                tabla[i][1] = i + 1;
                tabla[i][2] = decena * (i + 1);
            }

            System.out.println("\n==================================================");
            System.out.println("       TABLA DE MULTIPLICAR DEL " + decena);
            System.out.println("==================================================");
            System.out.println("|   NÚMERO    |  MULTIPLICAR  |   RESULTADO    |");
            System.out.println("|-------------|---------------|----------------|");

            for (int i = 0; i < 10; i++) {
                String num = String.valueOf(tabla[i][0]);
                String mult = String.valueOf(tabla[i][1]);
                String res = String.valueOf(tabla[i][2]);

                System.out.println("| " + padCenter(num, 11) + " | " +
                        padCenter(mult, 13) + " | " +
                        padCenter(res, 14) + " |");
            }
            System.out.println("==================================================");

            System.out.println("\n--- INFORMACIÓN ---");
            System.out.println("Rango: " + decena + " × 1 hasta " + decena + " × 10");
            System.out.println("Total de operaciones: 10");

        } catch (InputMismatchException e) {
            System.out.println("Error: Debe ingresar un número entero válido");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (NegativeArraySizeException e) {
            System.out.println("Error: Tamaño de array negativo");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Índice fuera de los límites de la tabla");
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }

    // Método auxiliar para centrar texto
    private static String padCenter(String text, int size) {
        if (text.length() >= size) {
            return text;
        }
        int padding = size - text.length();
        int leftPadding = padding / 2;
        int rightPadding = padding - leftPadding;

        return " ".repeat(leftPadding) + text + " ".repeat(rightPadding);
    }
}





public class GestionAulas {
    public static void main(String[] args) {
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes"};
        String[] aulas = {"Aula 101", "Aula 102", "Aula 103"};

        try {
            int[][] asistencia = new int[3][5];
            Random random = new Random();

            if (asistencia.length == 0 || dias.length == 0 || aulas.length == 0) {
                throw new IllegalStateException("Los arrays de días o aulas están vacíos");
            }

            if (asistencia.length != aulas.length) {
                throw new IllegalStateException("Inconsistencia en el número de aulas");
            }

            for (int i = 0; i < asistencia.length; i++) {
                for (int j = 0; j < asistencia[i].length; j++) {
                    asistencia[i][j] = random.nextInt(31);
                }
            }

            System.out.println("=== SISTEMA DE GESTIÓN DE AULAS ===");
            System.out.println("Distribución de asistencia por día");
            System.out.println("==============================================================");

            // Encabezado
            System.out.print(padRight("Aula/Día", 12));
            for (String dia : dias) {
                System.out.print("| " + padRight(dia, 10));
            }
            System.out.println("| " + padRight("Total Aula", 12));
            System.out.println("--------------------------------------------------------------");

            int[] totalPorDia = new int[dias.length];
            int totalGeneral = 0;

            for (int i = 0; i < asistencia.length; i++) {
                System.out.print(padRight(aulas[i], 12));
                int totalAula = 0;

                for (int j = 0; j < asistencia[i].length; j++) {
                    System.out.print("| " + padRight(String.valueOf(asistencia[i][j]), 10));
                    totalAula += asistencia[i][j];
                    totalPorDia[j] += asistencia[i][j];
                }

                System.out.println("| " + padRight(String.valueOf(totalAula), 12));
                totalGeneral += totalAula;
            }

            System.out.println("--------------------------------------------------------------");

            System.out.print(padRight("Total Día", 12));
            for (int j = 0; j < totalPorDia.length; j++) {
                System.out.print("| " + padRight(String.valueOf(totalPorDia[j]), 10));
            }
            System.out.println("| " + padRight(String.valueOf(totalGeneral), 12));

            System.out.println("\n==================================================");
            System.out.println("RESUMEN ESTADÍSTICO");
            System.out.println("==================================================");

            for (int i = 0; i < aulas.length; i++) {
                int totalAula = 0;
                for (int j = 0; j < dias.length; j++) {
                    totalAula += asistencia[i][j];
                }
                double promedioAula = (double) totalAula / dias.length;
                System.out.println(aulas[i] + ": " + totalAula + " estudiantes (promedio: " + String.format("%.1f", promedioAula) + " por día)");
            }

            System.out.println("\nTotal general de estudiantes: " + totalGeneral);
            System.out.println("Promedio general por aula: " + String.format("%.1f", (double) totalGeneral / aulas.length) + " estudiantes");

        } catch (NullPointerException e) {
            System.out.println("Error: Array nulo - " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Índice fuera de los límites de la matriz");
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (NegativeArraySizeException e) {
            System.out.println("Error: Tamaño de array negativo");
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        }
    }

    // Método auxiliar para alinear texto a la derecha
    private static String padRight(String text, int size) {
        if (text.length() >= size) {
            return text;
        }
        return text + " ".repeat(size - text.length());
    }
}