import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class QuizRegistroPersona {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String nombre = leerNoVacio(scanner, "Ingrese nombre completo:");
        String id = leerNoVacio(scanner, "Ingrese identificación:");
        int edad = leerEnteroPositivo(scanner, "Ingrese edad:");
        String correo = leerEmailValido(scanner, "Ingrese correo electrónico:");
        String telefono = leerTelefonoValido(scanner, "Ingrese teléfono:");

        String fechaHora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        String linea = nombre + "|" + id + "|" + edad + "|" + correo + "|" + telefono + "|" + fechaHora;

        guardarLinea(linea);
        System.out.println("Registro guardado en personas.txt");
    }

    // Validación: campo no vacío
    public static String leerNoVacio(Scanner scanner, String prompt) {
        String entrada;
        do {
            System.out.print(prompt + " ");
            entrada = scanner.nextLine().trim();
            if (entrada.isEmpty()) {
                System.out.println("Error: el campo no puede estar vacío.");
            }
        } while (entrada.isEmpty());
        return entrada;
    }

    // Validación: entero positivo
    public static int leerEnteroPositivo(Scanner scanner, String prompt) {
        int numero = -1;
        while (numero <= 0) {
            System.out.print(prompt + " ");
            String entrada = scanner.nextLine();
            try {
                numero = Integer.parseInt(entrada);
                if (numero <= 0) {
                    System.out.println("Error: debe ser un número entero positivo.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: entrada inválida.");
            }
        }
        return numero;
    }

    // Validación: correo con @
    public static String leerEmailValido(Scanner scanner, String prompt) {
        String correo;
        do {
            System.out.print(prompt + " ");
            correo = scanner.nextLine().trim();
            if (!correo.contains("@")) {
                System.out.println("Error: el correo debe contener '@'.");
            }
        } while (!correo.contains("@"));
        return correo;
    }

    // Validación: teléfono con al menos 8 dígitos
    public static String leerTelefonoValido(Scanner scanner, String prompt) {
        String telefono;
        do {
            System.out.print(prompt + " ");
            telefono = scanner.nextLine().trim();
            if (!telefono.matches("\\d{8,}")) {
                System.out.println("Error: el teléfono debe tener al menos 8 dígitos y solo números.");
            }
        } while (!telefono.matches("\\d{8,}"));
        return telefono;
    }

    // Guardar línea en archivo personas.txt
    public static void guardarLinea(String linea) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("personas.txt", true))) {
            writer.write(linea);
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Error al guardar el archivo: " + e.getMessage());
        }
    }
}
