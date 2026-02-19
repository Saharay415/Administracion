import java.util.Scanner;

/**
 * Diagrama de Flujo – Proceso de Matrícula SINU
 * Implementación en Java del flujo de matrícula universitaria.
 */
public class MatriculaSINU {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║     SISTEMA DE MATRÍCULA SINU            ║");
        System.out.println("╚══════════════════════════════════════════╝");
        System.out.println();

        // ─── BLOQUE 1: Verificación de pago ───────────────────────────────
        boolean pagoRealizado = verificarPago();

        if (!pagoRealizado) {
            System.out.println("\n[!] No se ha registrado un pago.");
            hacerPago();
            boolean recibo = tenerReciboDePago();
            if (!recibo) {
                mostrarAvisoPagoNoReflejado();
                System.out.println("\n[FIN] Proceso terminado. Intente de nuevo más tarde.");
                return;
            }
        } else {
            mostrarCursosDisponibles();
        }

        // ─── BLOQUE 2: Acceso al SINU ─────────────────────────────────────
        ingresarAlSINU();

        boolean credencialesCorrectas = ingresarCredenciales();

        if (!credencialesCorrectas) {
            mostrarErrorCredenciales();
            System.out.println("\n[FIN] Proceso terminado. Verifique sus credenciales.");
            return;
        }

        entrarAlSINU();

        // ─── BLOQUE 3: Matrícula ──────────────────────────────────────────
        ingresarMatriculaIndividual();
        seleccionarPeriodo();
        mostrarCursosOfertados();

        boolean hayAlgunAsignaturaConCupo = verificarCuposAsignatura();

        if (!hayAlgunAsignaturaConCupo) {
            mostrarTodosCuposLlenos();
            System.out.println("\n[FIN] No hay cupos disponibles. Intente más tarde.");
            return;
        }

        mostrarCursosConCupos();
        seleccionarGrupo();

        // ─── BLOQUE 4: Registro y horario ─────────────────────────────────
        matricularAsignatura();
        registrarUsuario();
        ingresarHorarioEstudiante();
        ingresarAnioCursar();
        confirmarAsignaturas();
        imprimirHorario();

        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║   Matrícula completada exitosamente.     ║");
        System.out.println("║                    FIN                   ║");
        System.out.println("╚══════════════════════════════════════════╝");
    }

    // ─────────────────────────────────────────────────────────────────────────
    // MÉTODOS DEL DIAGRAMA
    // ─────────────────────────────────────────────────────────────────────────

    static boolean verificarPago() {
        System.out.print("¿Se realizó el pago en la plataforma? (s/n): ");
        String respuesta = scanner.nextLine().trim().toLowerCase();
        return respuesta.equals("s") || respuesta.equals("si") || respuesta.equals("sí");
    }

    static void hacerPago() {
        System.out.println("\n>> Redirigiendo a plataforma de pago...");
        System.out.println("   Por favor realice su pago y conserve el comprobante.");
    }

    static boolean tenerReciboDePago() {
        System.out.print("\n¿Tiene el recibo de pago? (s/n): ");
        String respuesta = scanner.nextLine().trim().toLowerCase();
        return respuesta.equals("s") || respuesta.equals("si") || respuesta.equals("sí");
    }

    static void mostrarAvisoPagoNoReflejado() {
        System.out.println("\n⚠  AVISO: El pago aún no se ha reflejado en el sistema.");
        System.out.println("   Por favor espere y vuelva a intentarlo.");
    }

    static void mostrarCursosDisponibles() {
        System.out.println("\n✔  Pago verificado.");
        System.out.println("─────────────────────────────────────────");
        System.out.println("   CURSOS DISPONIBLES:");
        System.out.println("   [1] Cálculo I          [2] Física I");
        System.out.println("   [3] Programación I     [4] Álgebra Lineal");
        System.out.println("─────────────────────────────────────────");
    }

    static void ingresarAlSINU() {
        System.out.println("\n>> Ingresando al portal SINU...");
    }

    static boolean ingresarCredenciales() {
        System.out.print("   Usuario: ");
        String usuario = scanner.nextLine().trim();
        System.out.print("   Contraseña: ");
        String contrasena = scanner.nextLine().trim();

        // Simulación: credenciales válidas si no están vacías
        boolean validas = !usuario.isEmpty() && !contrasena.isEmpty();
        System.out.println(validas
            ? "   ✔  Credenciales aceptadas."
            : "   ✗  Credenciales vacías o inválidas.");
        return validas;
    }

    static void mostrarErrorCredenciales() {
        System.out.println("\n✗  ERROR: Las credenciales ingresadas son incorrectas.");
        System.out.println("   Verifique su usuario y contraseña e intente de nuevo.");
    }

    static void entrarAlSINU() {
        System.out.println("\n✔  Acceso concedido. Bienvenido al SINU.");
        System.out.println("─────────────────────────────────────────");
    }

    static void ingresarMatriculaIndividual() {
        System.out.println("\n>> Ingresando a Matrícula Individual...");
    }

    static void seleccionarPeriodo() {
        System.out.print("   Seleccione el periodo a cursar (ej. 2025-1): ");
        String periodo = scanner.nextLine().trim();
        System.out.println("   Periodo seleccionado: " + (periodo.isEmpty() ? "2025-1" : periodo));
    }

    static void mostrarCursosOfertados() {
        System.out.println("\n── Cursos ofertados para el periodo ────────");
        System.out.println("   Cód.  Asignatura               Créditos");
        System.out.println("   MAT1  Cálculo I                   3");
        System.out.println("   FIS1  Física General I            3");
        System.out.println("   PRG1  Programación Básica         4");
        System.out.println("   ALG1  Álgebra Lineal              3");
        System.out.println("────────────────────────────────────────────");
    }

    static boolean verificarCuposAsignatura() {
        System.out.print("\n¿La asignatura seleccionada tiene cupos disponibles? (s/n): ");
        String respuesta = scanner.nextLine().trim().toLowerCase();
        return respuesta.equals("s") || respuesta.equals("si") || respuesta.equals("sí");
    }

    static void mostrarTodosCuposLlenos() {
        System.out.println("\n⚠  AVISO: Todos los cupos de la asignatura están llenos.");
        System.out.println("   No es posible realizar la matrícula en este momento.");
    }

    static void mostrarCursosConCupos() {
        System.out.println("\n── Cursos con cupos disponibles ─────────────");
        System.out.println("   Cód.  Asignatura               Cupos");
        System.out.println("   MAT1  Cálculo I                  12");
        System.out.println("   PRG1  Programación Básica         5");
        System.out.println("─────────────────────────────────────────────");
    }

    static void seleccionarGrupo() {
        System.out.print("   Seleccione el grupo (ej. A, B, C): ");
        String grupo = scanner.nextLine().trim().toUpperCase();
        System.out.println("   Grupo seleccionado: " + (grupo.isEmpty() ? "A" : grupo));
    }

    static void matricularAsignatura() {
        System.out.println("\n>> El usuario ingresa a matricular la asignatura...");
    }

    static void registrarUsuario() {
        System.out.println("   ✔  El sistema ha registrado al usuario en la asignatura.");
    }

    static void ingresarHorarioEstudiante() {
        System.out.println("\n>> Ingresando a Horario del Estudiante...");
    }

    static void ingresarAnioCursar() {
        System.out.print("   Ingrese el año a cursar (ej. 2025): ");
        String anio = scanner.nextLine().trim();
        System.out.println("   Año seleccionado: " + (anio.isEmpty() ? "2025" : anio));
    }

    static void confirmarAsignaturas() {
        System.out.println("\n── Resumen de asignaturas matriculadas ──────");
        System.out.println("   ✔  Cálculo I           – Grupo A – Lun/Mié 08:00");
        System.out.println("   ✔  Programación Básica – Grupo B – Mar/Jue 10:00");
        System.out.println("─────────────────────────────────────────────");
        System.out.print("   ¿Confirma sus asignaturas? (s/n): ");
        scanner.nextLine(); // Simula confirmación
        System.out.println("   ✔  Asignaturas confirmadas.");
    }

    static void imprimirHorario() {
        System.out.println("\n── Horario del estudiante ───────────────────");
        System.out.println("   DÍA        HORA       ASIGNATURA");
        System.out.println("   Lunes      08:00      Cálculo I");
        System.out.println("   Martes     10:00      Programación Básica");
        System.out.println("   Miércoles  08:00      Cálculo I");
        System.out.println("   Jueves     10:00      Programación Básica");
        System.out.println("─────────────────────────────────────────────");
        System.out.println("   ✔  Horario impreso exitosamente.");
    }
}