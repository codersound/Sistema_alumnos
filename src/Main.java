import java.util.Scanner;
public class Main {

    static Scanner teclado = new Scanner(System.in);//scanner
    static String[] nombres = new String[100];//array
    static double[] notas = new double[100];//notas
    static int cantidadAlumnos = 0;// contador

    public static void main(String[] args) {


        int opcion;//?


        do {
            System.out.println("\n=== SISTEMA DE ALUMNOS ===");
            System.out.println("1. Agregar alumno");
            System.out.println("2. Mostrar todos");
            System.out.println("3. Buscar alumno");
            System.out.println("4. Promedio general");
            System.out.println("5. Mejor y peor alumno");
            System.out.println("6. Salir");
            System.out.println("Elige una opción: ");
            opcion = teclado.nextInt();


            switch (opcion) {

                case 1 -> agregarAlumno();
                case 2 -> mostrarAlumno();
                case 3 -> buscarAlumno();
                case 4 -> calcularPromedio();
                case 5 -> mejorYPeor();
                case 6 -> System.out.println("Hasta luego");
                default -> System.out.println("Ppción no válida");
            }

        } while (opcion != 6);


    }


    public static void agregarAlumno() {
        teclado.nextLine();//¿Que es esto?, limpieza

        System.out.println("Nombre del alumno");//
        String nombre = teclado.nextLine();


        System.out.println("Nota: ");
        double nota = teclado.nextDouble();

        nombres[cantidadAlumnos] = nombre;// nombres de la cantidad de alumnos
        notas[cantidadAlumnos] = nota;// notas de la cantidad de alumnos
        cantidadAlumnos++; //incremento


        System.out.println("Alumno agregado");
    }


    public static void mostrarAlumno(){
        if(cantidadAlumnos ==0){
            System.out.println("No hay alumnos registrados");
            return;//?
        }

        System.out.println("\n--- LISTA DE ALUMNOS ---");
        for (int i = 0; i < cantidadAlumnos; i++ ){
            System.out.println((i+1)+ "."+nombres[i]+" - " +notas[i]);
        }
    }


    public static void buscarAlumno(){
        teclado.nextLine();
        System.out.print("Nombre a buscar: ");
        String nombreBuscado = teclado.nextLine();


        for(int i = 0; i < cantidadAlumnos; i++){
            if(nombres[i].equalsIgnoreCase(nombreBuscado)){

                System.out.println("Alumno encontrado");
                System.out.println("  " + nombres[i] + " - " + notas[i]);
                return;

            }
        }
        System.out.println("Alumno no encontrado");
    }



    public static void calcularPromedio(){
        if (cantidadAlumnos == 0){
            System.out.println("No hay alumnos para calcular promedio");
            return;
        }

        double suma = 0;
        for (int i = 0; i < cantidadAlumnos; i++){
            suma = suma  + notas[i];
        }

        double promedio = suma/cantidadAlumnos;
        System.out.printf("Promedio general: %.2f\n", promedio);
    }


    public static void mejorYPeor(){
        if(cantidadAlumnos== 0){
            System.out.println("No hay alumnos registrados");
            return;
        }

        String mejor = nombres[0];
        String peor = nombres[0];
        double notasMax = notas[0];
        double notaMin = notas[0];

        for (int i= 0; i < cantidadAlumnos; i++){
            if (notas[i] > notasMax){
                notasMax= notas[i];
                mejor = nombres [i];
            }

            if(notas[i]< notaMin){
                notaMin= notas[i];
                peor = nombres[i];
            }
        }

        System.out.println("Mejor alumno: " + mejor + " - " + notasMax);
        System.out.println("Peor alumno: " + peor + " - " + notaMin);
    }



}