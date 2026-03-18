/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PRACTICA11;

/**
 *
 * @author josepfonmar
 */
import java.util.Scanner;

public class Practica11 {

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) throws InterruptedException {
        char opc;

        int num = 1;
//        demo(++num);
        System.out.println("num = " + ++num);

        do {

            menu();

            System.out.println("===== CHOSE AN EXERCISE =====");
            String inputLine = input.nextLine();

            if (inputLine.isEmpty()) {
                opc = ' ';
            } else {
                opc = inputLine.charAt(0);
            }

            switch (opc) {
                case '1':
                    runExercise1();
                    break;
                case '2':
                    runExercise2();
                    break;
                case '3':
                    runExercise3();
                    break;
                case '4':
                    runExercise4();
                    break;
                case '5':
                    runExercise5();
                    break;
                case '6':
                    runExercise6();
                    break;
                default:

                    if (opc != 'X' && opc != 'x') {
                        System.out.println("Invalid option, try again");
                    }
                    break;
            }

        } while (opc != 'X' && opc != 'x');

        input.close();
    }

    public static void demo(int x) {
        System.out.println("x = " + x);
    }

    public static void menu() {
        System.out.println("\n===== MENU =====");
        System.out.println("Exercise: 1");
        System.out.println("Exercise: 2");
        System.out.println("Exercise: 3");
        System.out.println("Exercise: 4");
        System.out.println("Exercise: 5");
        System.out.println("Exercise: 6");
        System.out.println("===== X =====");
    }

    public static void runExercise1() {

        //DEFINE UN ARRAY DE NUMEROS ENTEROS DE 3 FILAS POR COLUMNAS CON NOMBRE NUM Y ASIGNA LOS VALORES SEGUN LA SIGUIENTE TABLA.
        //muestra el contenido de todos los elementos del array dispuestos en forma de tabla como se muestra en la figura    
        System.out.println("\n===========================================");
        System.out.println("EXERCISE 1");
        System.out.println("===========================================");

        int num[][] = {{0, 30, 2, 0, 0, 5}, {75, 0, 0, 0, 0, 0}, {0, 0, -2, 9, 0, 11}};

        // 1. Imprimimos la cabecera con un ancho fijo de 12 caracteres por columna
        System.out.printf("%-12s", "Array num"); // %-12s alinea a la izquierda
        for (int col = 0; col < 6; col++) {
            System.out.printf("%-12s", "Columna " + col);
        }
        System.out.println();

        // 2. Recorremos el array
        for (int i = 0; i < num.length; i++) {
            // Imprimimos la etiqueta de la fila
            System.out.printf("%-12s", "Fila " + i);

            for (int j = 0; j < num[i].length; j++) {
                // Imprimimos cada número con el mismo ancho (12) que la cabecera
                System.out.printf("%-12d", num[i][j]);
            }
            System.out.println(); // Salto de línea al terminar cada fila
        }
    }

    public static void runExercise2() {

        System.out.println("\n===========================================");
        System.out.println("EXERCISE 2");
        System.out.println("===========================================");

        // 1. PREPARACIÓN Y DECLARACIÓN
        int[][] num = new int[4][5]; // Definimos la matriz: 4 filas (0-3) y 5 columnas (0-4).

        // 2. LECTURA DE DATOS (Bucle anidado)
        System.out.println("Introduce 20 numeros enteros:");
        // El bucle externo 'i' fija una fila y no cambia hasta que el bucle interno 'j' termina.
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                // Pedimos el dato indicando la posición exacta [fila][columna]
                System.out.printf("Fila %d, Columna %d: ", i, j);
                num[i][j] = input.nextInt(); // Guardamos el número en la celda correspondiente.
            }
        }

        System.out.println();

        // 3. IMPRESIÓN DE FILAS Y SUMAS HORIZONTALES
        int sumaTotal = 0; // Esta variable acumulará la suma de TODA la tabla.

        for (int i = 0; i < 4; i++) {
            int sumaFila = 0; // IMPORTANTE: Se pone a 0 cada vez que empezamos una fila nueva.

            for (int j = 0; j < 5; j++) {
                // Imprimimos el número actual con un ancho de 8 espacios para alinear.
                System.out.printf("%8d", num[i][j]);
                // Acumulamos el valor en el total de la fila actual.
                sumaFila += num[i][j];
            }

            // Al terminar el bucle de columnas (j), imprimimos el total de esa fila.
            System.out.printf(" | %8d\n", sumaFila);
            // Sumamos el resultado de esta fila al total general de la tabla.
            sumaTotal += sumaFila;
        }

        // 4. SEPARADOR
        System.out.println("----------------------------------------------------------");

        // 5. CÁLCULO DE SUMAS VERTICALES (Columnas)
        // Para sumar verticalmente, invertimos la lógica: el bucle externo recorre COLUMNAS.
        for (int j = 0; j < 5; j++) {
            int sumaColumna = 0; // Se pone a 0 cada vez que pasamos a la siguiente columna.

            for (int i = 0; i < 4; i++) {
                // Bajamos por las filas (i) manteniendo la misma columna (j).
                sumaColumna += num[i][j];
            }
            // Imprimimos el total de la columna con el mismo ancho (8) para que cuadre.
            System.out.printf("%8d", sumaColumna);
        }

        // 6. TOTAL GLOBAL (Esquina inferior derecha)
        // Finalmente, imprimimos la suma de todas las sumas.
        System.out.printf(" | %8d\n", sumaTotal);
    }

    public static void runExercise3() throws InterruptedException {
//Modifica el programa anterior de tal forma que las sumas parciales y la suma total aparezcan
//en la pantalla con un pequeño retardo, dando la impresión de que el ordenador se queda
//“pensando” antes de mostrar los números. (usa la función sleep)
        System.out.println("\n===========================================");
        System.out.println("EXERCISE 3");
        System.out.println("===========================================");
        int[][] num = new int[4][5]; // Definimos la matriz: 4 filas (0-3) y 5 columnas (0-4).

        System.out.println("Introduce 20 numeros enteros:");

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.printf("Fila %d, Columna %d: ", i, j);
                num[i][j] = input.nextInt();
            }
        }

        System.out.println();

        int sumaTotal = 0;

        for (int i = 0; i < 4; i++) {
            int sumaFila = 0;
            for (int j = 0; j < 5; j++) {
                System.out.printf("%8d", num[i][j]);
                sumaFila += num[i][j];
            }
            Thread.sleep(1000);
            System.out.printf(" | %8d\n", sumaFila);
            sumaTotal += sumaFila;
        }

        System.out.println("----------------------------------------------------------");

        for (int j = 0; j < 5; j++) {
            int sumaColumna = 0;
            for (int i = 0; i < 4; i++) {
                sumaColumna += num[i][j];
            }
            Thread.sleep(2000);
            System.out.printf("%8d", sumaColumna);
        }
        Thread.sleep(2000);
        System.out.printf(" | %8d\n", sumaTotal);

    }

    public static void runExercise4() {
//Crea un programa que:
//• Solicite el número de filas y el número de columnas
//• A partir de esos datos construye un array de 2 dimensiones.
//• Rellena el array anterior con valores aleatorios entre 0 y 9.
//• Muestra el array resultante
//• Reordena las filas de forma que la fila cuya suma de valores dé el valor más alto, sea
//la primera.
//• Muestra el array reordenado. La primera fila se mostrará en color.
        System.out.println("\n===========================================");
        System.out.println("EXERCISE 4");
        System.out.println("===========================================");

        int filas;
        int columnas;

        System.out.println("Introduzca el numero de filas que desea");
        filas = input.nextInt();
        System.out.println("Introduzca el numero de columnas que desea");
        columnas = input.nextInt();

        int[][] tabla = new int[filas][columnas];

        for (int i = 0; i < filas; i++) {

            for (int j = 0; j < columnas; j++) {
                int fill = (int) (Math.random() * 10);
                tabla[i][j] = fill;
                System.out.print(tabla[i][j] + " ");
            }
            System.out.println("");
        }

        int sumMax = Integer.MIN_VALUE;
        int filaWin = 0;

        for (int i = 0; i < filas; i++) {
            int sumaActu = 0;
            for (int j = 0; j < columnas; j++) {
                sumaActu = sumaActu + tabla[i][j];
            }
            if (sumaActu > sumMax) {
                sumMax = sumaActu;
                filaWin = i;
            }
        }

        System.out.println("===========");

        int[] filaPrime = tabla[0];
        tabla[0] = tabla[filaWin];
        tabla[filaWin] = filaPrime;

        for (int i = 0; i < filas; i++) {
            if (i == 0) {
                System.out.print("\u001B[32m");
            }
            for (int j = 0; j < columnas; j++) {
                System.out.print(tabla[i][j] + " ");
            }
            if (i == 0) {
                System.out.print("\u001B[0m");
            }
            System.out.println("");
        }

    }

    public static void runExercise5() {
        System.out.println("\n===========================================");
        System.out.println("EXERCISE 5");
        System.out.println("===========================================");

        int filas;
        int columnas;

        System.out.println("Introduzca el numero de filas que desea");
        filas = input.nextInt();
        System.out.println("Introduzca el numero de columnas que desea");
        columnas = input.nextInt();

        int[][] tabla = new int[filas][columnas];

        for (int i = 0; i < filas; i++) {

            for (int j = 0; j < columnas; j++) {
                int fill = (int) (Math.random() * 10);
                tabla[i][j] = fill;
                System.out.print(tabla[i][j] + " ");
            }
            System.out.println("");
        }

//        HASTA AQUI LO QUE HACEMOS ES PEDIR AL USUARIO QUE NOS DE LAS PROPORCIONES DEL ARRAY
//        RELLENAMOS ESTA CON UN MATH.RANDOM QUE NOS DARA NUMEROS ALEATORIOS DEL 0 AL 9

        int sumMax = Integer.MIN_VALUE;
        int columnaWin = 0;

        for (int j = 0; j < columnas; j++) {
            int sumaActu = 0;
            for (int i = 0; i < filas; i++) {
                sumaActu = sumaActu + tabla[i][j];
            }
            if (sumaActu > sumMax) {
                sumMax = sumaActu;
                columnaWin = j;
            }
        }

        System.out.println("===========");

//        EN ESTE CASO NO PODEMOS INTERCAMBIAR COLUMNAS POR FILAS Y ESPERAR QUE FUNCIONE
//        YA QUE JAVA NO PUEDE TRABAJAR CON COLUMNAS COMO SI FUERAN UN OBJETO EN SI, HAY QUE ENTENDERLO COMO UNA CAJONERA 
//        DONDE CADA FILA ES UN CAJON ( PUEDES QUITAR EL CAJON ENTERO Y TRABAJAR CON EL)
//        PERO NO PUEDES QUITAR/SELECCIONAR Y TRABAJAR CON CADA PRIMERA PARTE DE UN CAJON (SERIA LA COLUMNA)
        
//        int[] columnaPrime = tabla[0];
//        tabla[0] = tabla[columnaWin];
//        tabla[columnaWin] = columnaPrime;

//        EN ESTE EJERCICIO PARA PODER TRABAJAR CON COLUMNAS HAY QUE RECORRER CADA FILA Y DECIRLE AL PROGRAMA QUE SE QUEDE CON CADA POSICION DE LA COLUMNA
//        EMPEZANDO POR LA 0 Y ACABANDO CUANDO LLEGAMOS AL NUMERO MAX DE COLUMNAS INDICADO POR EL USUARIO

        for (int i = 0; i < filas; i++) {
            int temporal = tabla[i][0]; //GUARDAMOS DE MANERA TEMPORAL EL VALOR DE LA PRIMERA COLUMNA (COLUMNA 0) DE LA FILA ACTUAL
            tabla[i][0] = tabla[i][columnaWin]; //SOBREESCRIBIMOS EL VALOR DE LA PRIMERA COLUMNA CON EL DE LA COLUMNA "GANADORA"
            tabla[i][columnaWin] = temporal; //PONEMOS EL VALOR QUE TENIAMOS EN "TEMPORAL" DENTRO DEL HUECO DE LA COLUMNA GANADORA
        }

//        for (int i = 0; i < filas; i++) {
//            if (i == 0) {
//                System.out.print("\u001B[32m");
//            }
//            for (int j = 0; j < columnas; j++) {
//                System.out.print(tabla[i][j] + " ");
//            }
//            if (i == 0) {
//                System.out.print("\u001B[0m");
//            }
//            System.out.println("");
//        }
      //RECORREMOS CADA FILA (CADA CAJON DE NUESTRA CAJONERA)
        for (int i = 0; i < filas; i++) {
            //DENTRO DE CADA FILA RECORREMOS CADA COLUMNA ( CADA COMPARTIMENTO DEL CAJON )
            for (int j = 0; j < columnas; j++) {
              //SI ESTAMOS EN LA COLUMNA 0 ( LA PRIMERA, QUE AHORA TIENE LOS DATOS  "GANADORES") 
                if (j == 0) {
                  //IMPRIMIMOS EL NUMERO EN COLOR VERDE (\u001B[32m) Y LUEGO RESETEAMOS EL COLOR (\u001B[0m)
                    System.out.print("\u001B[32m" + tabla[i][j] + " \u001B[0m");
                } else {
                  //SI NO ES LA PRIMERA COLUMNA, IMPRIMIMOS EL NUMERO DE FORMA NORMAL
                    System.out.print(tabla[i][j] + " ");
                }
            }
          //UNA VEZ QUE HEMOS TERMINADO DE MOSTRAR TODOS LOS OBJETOS DE UN CAJON (FILA)
          //SALTAMOS A LA SIGUIENTE LINEA PARA EMPEZAR CON EL SIGUIENTE CAJON
            System.out.println("");
        }

    }

    public static void runExercise6() {
//    
//Crea una versión fácil del juego de hundir la flota para que funcione de la siguiente manera:
//
//• Se mostrará el siguiente tablero
//        
//• Se debe usar una matriz de 5 x 5 para localizar y destruir un barco enemigo
//Monlau Curs 2021-2022
//
//M3-UF1-P13
//4
//• Debes asignar de forma aleatoria un barco enemigo de 2 x 2 en el tablero sin
//mostrarlo (puedes tener un array para mostrar al usuario y otro para controlar la
//posición de los barcos)
//
//• A continuación, se le pedirá al usuario que haga su jugada especificando la fila (1-5)
//y la columna (A-E). Ej.: 4B
//        
//• Si el disparo impacta en alguna de las posiciones que ocupa el barco enemígo,
//entonces en el tablero aparecerá un ’X’ en esa posición. Si el disparo falla, entonces
//se mostrará un 'A’
//• No hay límite de intentos

        System.out.println("\n===========================================");
        System.out.println("BIENVENIDO AL ARRECIFE DE LOS TRAIDORES");
        System.out.println("===========================================");

        //Array que muestra lo que ve el usuario
        char[][] tableroVista = new char[5][5];

        //Array con la logica del juego.
        char[][] tableroLogica = new char[5][5];

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {

                //Los char '0' representan una niebla de guerra para los spots que el usuario aun no ha disparado.
                tableroVista[i][j] = '0';

                //los char 'A' representan agua para los spots que el usuario ha disparado y no se encontraba el barco.
                tableroLogica[i][j] = 'A';
            }
        }

        //En este bucle for con otro for anidado construimos lo que el usuario va a ver.
//        System.out.println("   A B C D E");
//
//        for (int i = 0; i < 5; i++) {
//
//            //Imprime el número y un espacio
//            System.out.print((i + 1) + "  ");
//
//            //Imprime las 5 casillas de esa fila
//            for (int j = 0; j < 5; j++) {
//                System.out.print(tableroVista[i][j] + " ");
//            }
//            System.out.println();
//        }

        int fila = (int) (Math.random() * 4);
        int col = (int) (Math.random() * 4);

        tableroLogica[fila][col] = 'X';
        tableroLogica[fila][col + 1] = 'X';
        tableroLogica[fila + 1][col] = 'X';
        tableroLogica[fila + 1][col + 1] = 'X';

        int hit = 0;

        while (hit < 4) {
            
            System.out.println("   A B C D E");

            for (int i = 0; i < 5; i++) {

                //Imprime el número y un espacio
                System.out.print((i + 1) + "  ");

                //Imprime las 5 casillas de esa fila
                for (int j = 0; j < 5; j++) {
                    System.out.print(tableroVista[i][j] + " ");
                }
                System.out.println();
            }
            
            System.out.println("Atacad mientras escupefuego siga caliente!");
            String shoot = input.next().toUpperCase();

            int filaUsuario = Character.getNumericValue(shoot.charAt(0)) - 1;
            int colUsuario = shoot.charAt(1) - 'A';

            if (tableroLogica[filaUsuario][colUsuario] == 'X') {
                System.out.println("Grabare mi nombre en sus huesos!");
                hit++;
                tableroVista[filaUsuario][colUsuario] = 'X';
                tableroLogica[filaUsuario][colUsuario] = 'H';

            } else {
                System.out.println("El fuego te encontrara a su tiempo!");
                tableroVista[filaUsuario][colUsuario] = 'A';
            }

        }

        System.out.println("\n===========================================");
        System.out.println("VICTORIA! El arrecife vuelve a ser nuestro.");
        System.out.println("===========================================");

    }
    
}
