package com.citasmedicas.app;

import com.citasmedicas.dominio.Cita;
import com.citasmedicas.dominio.Medico;
import com.citasmedicas.dominio.Paciente;
import com.citasmedicas.eventos.CitaEventPublisher;
import com.citasmedicas.excepciones.CorreoNoConfirmadoException;
import com.citasmedicas.excepciones.HorarioNoDisponibleException;
import com.citasmedicas.notificaciones.ConsolaNotificacionService;
import com.citasmedicas.repositorio.CitaRepository;
import com.citasmedicas.repositorio.MedicoRepository;
import com.citasmedicas.repositorio.PacienteRepository;
import com.citasmedicas.seguridad.RelojSistema;
import com.citasmedicas.sprint1.AutenticacionService;
import com.citasmedicas.sprint1.RegistroService;
import com.citasmedicas.sprint2.GestorCitas;
import com.citasmedicas.sprint3.GestionCitasPacienteService;
import com.citasmedicas.sprint4.AgendaMedicaService;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

/**
 * DemoApp — punto de entrada ejecutable del proyecto.
 *
 * Simula, en orden, el recorrido completo de los 4 Sprints documentados en
 * sprints/*.md, usando exactamente los mismos servicios de negocio que las
 * pruebas unitarias y BDD ejercitan. Al finalizar imprime un resumen con el
 * resultado de cada Historia de Usuario (✅ / ❌), de modo que ejecutar:
 *
 *     javac -d out $(find src/main/java -name "*.java")
 *     java -cp out com.citasmedicas.app.DemoApp
 *
 * (o su equivalente `mvn compile exec:java`) produzca una respuesta
 * satisfactoria verificable en consola, sin dependencias externas.
 */
public final class DemoApp {

    private static int aprobados = 0;
    private static int total = 0;

    public static void main(String[] args) {
        imprimirEncabezado();

        // --- Infraestructura compartida (repos, notificaciones, reloj, eventos) ---
        PacienteRepository pacienteRepository = new PacienteRepository();
        MedicoRepository medicoRepository = new MedicoRepository();
        CitaRepository citaRepository = new CitaRepository();
        ConsolaNotificacionService notificacionService = new ConsolaNotificacionService();
        CitaEventPublisher eventPublisher = new CitaEventPublisher();

        RelojSistema reloj = new RelojSistema();
        LocalDateTime ahoraSimulada = proximoLunesA(LocalTime.of(8, 0));
        reloj.fijarEn(ahoraSimulada);

        Medico drRamirez = medicoRepository.guardar(new Medico("Ramírez", "Cardiología"));
        AgendaMedicaService agendaMedicaService = new AgendaMedicaService(citaRepository);
        eventPublisher.suscribir(agendaMedicaService); // HU-05 escucha eventos de HU-03/HU-04

        // ============================= SPRINT 1 =============================
        seccion("SPRINT 1 — Acceso al Sistema (HU-01, HU-02)");
        RegistroService registroService = new RegistroService(pacienteRepository, notificacionService);
        AutenticacionService autenticacionService =
                new AutenticacionService(pacienteRepository, notificacionService, reloj);

        Paciente paciente = registroService.registrar(
                "María Fernanda López", "maria.lopez@example.com", "Segura123",
                "70011223", "CI-1234567");
        verificar("HU-01 CA-1..CA-4: registro exitoso con cuenta inicialmente inactiva",
                !paciente.isCorreoVerificado());

        boolean bug002Prevenido = false;
        try {
            autenticacionService.iniciarSesion("maria.lopez@example.com", "Segura123");
        } catch (CorreoNoConfirmadoException e) {
            bug002Prevenido = true; // BUG-002 corregido: no debe permitir login sin confirmar
        }
        verificar("BUG-002 corregido: login rechazado antes de confirmar correo", bug002Prevenido);

        registroService.confirmarCorreo(paciente.getId(), paciente.getTokenVerificacion());
        verificar("HU-01 CA-5: cuenta activada tras confirmar el correo", paciente.isCorreoVerificado());

        String token = autenticacionService.iniciarSesion("maria.lopez@example.com", "Segura123");
        verificar("HU-02 CA-1, CA-5: login exitoso devuelve token de sesión", token != null && !token.isBlank());

        boolean bloqueoFunciona = false;
        for (int i = 0; i < 3; i++) {
            try {
                autenticacionService.iniciarSesion("maria.lopez@example.com", "password-incorrecta");
            } catch (Exception ignored) {
                // se espera CredencialesInvalidasException en los 3 intentos
            }
        }
        try {
            autenticacionService.iniciarSesion("maria.lopez@example.com", "Segura123");
        } catch (Exception e) {
            bloqueoFunciona = e.getClass().getSimpleName().equals("CuentaBloqueadaException");
        }
        verificar("HU-02 CA-2: cuenta bloqueada tras 3 intentos fallidos consecutivos", bloqueoFunciona);

        // ============================= SPRINT 2 =============================
        seccion("SPRINT 2 — Agendamiento de Citas Médicas (HU-03)");
        // Se registra y confirma un segundo paciente ya autenticable, sin arrastrar el bloqueo anterior
        Paciente paciente2 = registroService.registrar(
                "Carlos Andrés Pérez", "carlos.perez@example.com", "Clave2024",
                "70099887", "CI-7654321");
        registroService.confirmarCorreo(paciente2.getId(), paciente2.getTokenVerificacion());

        GestorCitas gestorCitas = new GestorCitas(citaRepository, notificacionService, eventPublisher, reloj);

        LocalDateTime horarioCita = ahoraSimulada.plusHours(3);
        Cita cita = gestorCitas.agendarCita(paciente2.getId(), paciente2.getCorreo(),
                drRamirez.getId(), "Cardiología", horarioCita);
        verificar("HU-03 CA-1, CA-3, CA-5: cita agendada y confirmación enviada", cita != null);

        boolean bug001Prevenido = false;
        try {
            gestorCitas.agendarCita(paciente2.getId(), paciente2.getCorreo(),
                    drRamirez.getId(), "Cardiología", horarioCita);
        } catch (HorarioNoDisponibleException e) {
            bug001Prevenido = true; // BUG-001 corregido: no permite doble agendamiento
        }
        verificar("BUG-001 corregido: rechaza doble agendamiento en el mismo horario", bug001Prevenido);

        boolean anticipacionValidada = false;
        try {
            gestorCitas.agendarCita(paciente2.getId(), paciente2.getCorreo(),
                    drRamirez.getId(), "Cardiología", ahoraSimulada.plusMinutes(30));
        } catch (Exception e) {
            anticipacionValidada = e.getClass().getSimpleName().equals("AnticipacionInsuficienteException");
        }
        verificar("HU-03 CA-4: rechaza agendamiento con menos de 2 horas de anticipación", anticipacionValidada);

        // ============================= SPRINT 3 =============================
        seccion("SPRINT 3 — Cancelación y Reprogramación de Citas (HU-04)");
        GestionCitasPacienteService gestionCitasPacienteService =
                new GestionCitasPacienteService(citaRepository, notificacionService, eventPublisher, reloj);

        List<Cita> citasActivas = gestionCitasPacienteService.listarCitasActivas(paciente2.getId());
        verificar("HU-04 CA-1: listado de citas activas del paciente", citasActivas.size() == 1);

        LocalDateTime nuevoHorario = ahoraSimulada.plusHours(6);
        gestionCitasPacienteService.reprogramarCita(cita.getId(), nuevoHorario);
        verificar("HU-04 CA-3: cita reprogramada correctamente", cita.getHorario().equals(nuevoHorario));

        boolean horarioOriginalLiberado = !citaRepository.existeCitaActivaParaMedico(
                drRamirez.getId(), horarioCita);
        verificar("BUG-004 corregido: el horario original queda liberado tras reprogramar",
                horarioOriginalLiberado);

        // ============================= SPRINT 4 =============================
        seccion("SPRINT 4 — Agenda Diaria del Médico (HU-05)");
        List<Cita> agendaDelDia = agendaMedicaService.obtenerAgendaDiaria(
                drRamirez.getId(), nuevoHorario.toLocalDate());
        verificar("HU-05 CA-1, CA-2, CA-5: agenda del médico muestra la cita reprogramada",
                agendaDelDia.size() == 1 && agendaDelDia.get(0).getId().equals(cita.getId()));

        boolean actualizacionTiempoReal = agendaMedicaService.getActualizacionesTiempoReal().stream()
                .anyMatch(evento -> evento.startsWith("REPROGRAMADA:" + cita.getId()));
        verificar("BUG-005 corregido: la agenda se actualiza en tiempo real sin refrescar manualmente",
                actualizacionTiempoReal);

        agendaMedicaService.marcarAtendida(drRamirez.getId(), cita.getId());
        verificar("HU-05 CA-3: el médico marca la cita como Atendida",
                cita.getEstado().name().equals("ATENDIDA"));

        // ============================= RESUMEN FINAL =============================
        imprimirResumenFinal();
    }

    private static LocalDateTime proximoLunesA(LocalTime hora) {
        LocalDate hoy = LocalDate.now();
        LocalDate lunes = hoy.plusDays((8 - hoy.getDayOfWeek().getValue()) % 7 == 0 ? 7 : (8 - hoy.getDayOfWeek().getValue()) % 7);
        return LocalDateTime.of(lunes, hora);
    }

    private static void imprimirEncabezado() {
        System.out.println("=".repeat(78));
        System.out.println(" SISTEMA DE CITAS MÉDICAS — Ejecución de Integración Continua (DemoApp)");
        System.out.println(" Scrum + Kanban + ATDD/BDD/TDD + Shift Left/Right + Git Flow + CI/CD");
        System.out.println("=".repeat(78));
    }

    private static void seccion(String titulo) {
        System.out.println();
        System.out.println("---- " + titulo + " ----");
    }

    private static void verificar(String descripcion, boolean condicion) {
        total++;
        if (condicion) {
            aprobados++;
            System.out.println("  ✅ " + descripcion);
        } else {
            System.out.println("  ❌ " + descripcion);
        }
    }

    private static void imprimirResumenFinal() {
        System.out.println();
        System.out.println("=".repeat(78));
        System.out.printf(" RESULTADO: %d/%d verificaciones aprobadas%n", aprobados, total);
        if (aprobados == total) {
            System.out.println(" ESTADO GENERAL: 🟢 VERDE — Los 4 Sprints se ejecutaron satisfactoriamente");
        } else {
            System.out.println(" ESTADO GENERAL: 🔴 ROJO — Revisar verificaciones fallidas");
        }
        System.out.println("=".repeat(78));

        if (aprobados != total) {
            System.exit(1);
        }
    }

    private DemoApp() { }
}
