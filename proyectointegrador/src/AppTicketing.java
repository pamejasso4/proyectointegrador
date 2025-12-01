import java.util.Scanner;

public class AppTicketing {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Laboratorio lab = new Laboratorio();

       int opcion;

        do {
            System.out.println("\n=== SISTEMA DE TICKETING ===");
            System.out.println("1. Registrar Nuevo Estudiante");
            System.out.println("2. Registrar Nuevo Equipo");
            System.out.println("3. Registrar Incidencia");
            System.out.println("4. Cambiar Estado de Incidencia");
            System.out.println("5. Ver todas las Incidencias");
            System.out.println("6. Asignar Técnico");
            System.out.println("7. Generar Reporte General");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                opcion = -1;
            }

            switch (opcion) {
                case 1: {
                    System.out.println("\n--- Registrar Estudiante ---");
                    System.out.print("Matrícula: ");
                    String mat = scanner.nextLine();
                    System.out.print("Nombre: ");
                    String nom = scanner.nextLine();
                    System.out.print("Correo: ");
                    String correo = scanner.nextLine();
                    lab.registrarEstudiante(mat, nom, correo);
                    break;

                }

                case 2: {
                    System.out.println("\n--- Registrar Equipo ---");
                    try {
                        System.out.print("ID equipo: ");
                        int idEq = Integer.parseInt(scanner.nextLine());
                        System.out.print("Código: ");
                        String cod = scanner.nextLine();
                        System.out.print("Ubicación: ");
                        String ubi = scanner.nextLine();
                        System.out.print("Descripción: ");
                        String desc = scanner.nextLine();
                        lab.registrarEquipo(idEq, cod, ubi, desc);
                    } catch (Exception e) {
                        System.out.println("Error en datos.");
                    }
                    break;
                }

                case 3: {
                    System.out.println("\n--- Nueva Incidencia ---");
                    System.out.print("Matrícula del estudiante: ");
                    String matricula = scanner.nextLine();
                    System.out.print("ID del equipo: ");
                    int idEquipo = Integer.parseInt(scanner.nextLine());
                    System.out.print("Descripción del problema: ");
                    String desc = scanner.nextLine();

                    System.out.println("Tipo: 1.HARDWARE  2.SOFTWARE  3.RED");
                    int tipoOp;
                    try { tipoOp = Integer.parseInt(scanner.nextLine()); } catch (Exception e) { tipoOp = 2; }

                    TipoIncidencia tipo = TipoIncidencia.SOFTWARE;
                    if (tipoOp == 1) tipo = TipoIncidencia.HARDWARE;
                    if (tipoOp == 3) tipo = TipoIncidencia.RED;

                    lab.registrarIncidencia(matricula, idEquipo, desc, tipo);
                    break;
                }

                case 4: {
                    System.out.println("\n--- Cambiar Estado ---");
                    try {
                        System.out.print("ID del Técnico: ");
                        int idTec = Integer.parseInt(scanner.nextLine());
                        System.out.print("ID de la Incidencia: ");
                        int idInc = Integer.parseInt(scanner.nextLine());

                        System.out.println("Nuevo estado: 1.ABIERTA  2.EN_PROGRESO  3.CERRADA");
                        int estOp = Integer.parseInt(scanner.nextLine());

                        EstadoIncidencia nuevo = EstadoIncidencia.ABIERTA;
                        if (estOp == 2) nuevo = EstadoIncidencia.EN_PROGRESO;
                        if (estOp == 3) nuevo = EstadoIncidencia.CONCLUIDA;

                        lab.cambiarEstadoIncidencia(idInc, idTec, nuevo);
                    } catch (Exception e) {
                        System.out.println("Error en datos.");
                    }
                    break;
                }

                case 5: {
                    System.out.println("\n--- LISTA DE INCIDENCIAS ---");
                    lab.listarIncidencias();
                    break;
                }

                case 6: {
                    System.out.println("\n--- Asignar Técnico ---");
                    System.out.print("ID de la Incidencia: ");
                    int idInc = Integer.parseInt(scanner.nextLine());

                    System.out.print("ID del Técnico: ");
                    int idTec = Integer.parseInt(scanner.nextLine());

                    lab.asignarTecnicoAIncidencia(idInc, idTec);
                    break;

                }

                case 7:
                    lab.imprimirReporteGeneral();
                    break;

                case 0:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 0);

        scanner.close();
    }
}
