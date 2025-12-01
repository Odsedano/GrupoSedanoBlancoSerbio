public class Main {
    public static void main(String[] args) {

        // Uso del constructor con nombre, edad, ID y asignando notas luego
        Estudiante e1 = new Estudiante("Ana", 18, "A01");
        e1.agregarNota(0, 7.5);
        e1.agregarNota(1, 8.0);
        e1.agregarNota(2, 9.2);
        e1.agregarNota(3, 6.5);
        e1.agregarNota(4, 7.0);

        // Constructor con array completo
        Estudiante e2 = new Estudiante(
                "Luis", 19, "B12",
                new double[]{5.0, 4.0, 6.0, 5.5, 5.0}
        );

        Estudiante e3 = new Estudiante(
                "Marta", 20, "C25",
                new double[]{9.5, 8.5, 9.0, 9.0, 8.0}
        );

        // Mostrar boletines
        e1.mostrarBoletin();
        e2.mostrarBoletin();
        e3.mostrarBoletin();
    }
}
