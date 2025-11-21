package main;

import entidades.*;

public class TP5_RelacionesUML {
    public static void main(String[] args) {

        // Declaracion de variables para ambito de bloque (scope)
        Titular2 t2 = null; 
        CuentaBancaria cb1 = null;
        
        // --- Prueba 1: Pasaporte – Foto – Titular ---
        Titular titular = new Titular("Juan Perez", "12345678");
        Pasaporte pasaporte = new Pasaporte("A12345", "01/01/2025", "foto.jpg", "jpg");
        pasaporte.setTitular(titular);

        System.out.println("=== Pasaporte / Titular ===");
        System.out.println("Titular del pasaporte: " + pasaporte.getTitular().getNombre());
        System.out.println("Foto del pasaporte: " + pasaporte.getFoto().getImagen());
        System.out.println("Pasaporte del titular: " + titular.getPasaporte().getNumero());

        // --- Prueba 2: Celular – Bateria – Usuario ---
        Bateria bateria = new Bateria("Litio-5000", 5000);
        Celular celular = new Celular("123456789012345", "Samsung", "Galaxy S21", bateria);
        Usuario usuario = new Usuario("Ana Gomez", "87654321");
        celular.setUsuario(usuario);

        System.out.println("\n=== Celular / Usuario ===");
        System.out.println("Usuario del celular: " + celular.getUsuario().getNombre());
        System.out.println("Celular del usuario: " + usuario.getCelular().getModelo());
        System.out.println("Modelo de la bateria: " + celular.getBateria().getModelo());
        
        // --- Prueba 3: Libro – Autor – Editorial ---
        Autor autor = new Autor("Julio Cortazar", "Argentino");
        Editorial editorial = new Editorial("Alfaguara", "Av. Corrientes 500");
        Libro libro = new Libro("Rayuela", "978-9870412850", autor, editorial);

        System.out.println("\n=== Libro / Autor / Editorial ===");
        System.out.println("Titulo del libro: " + libro.getTitulo());
        System.out.println("Autor: " + libro.getAutor().getNombre());
        System.out.println("Editorial (Agregacion): " + libro.getEditorial().getNombre());

        // --- Prueba 4: TarjetaDeCredito – Cliente – Banco ---
        Banco banco = new Banco("Santander", "30-11223344-5");
        Cliente cliente = new Cliente("Ricardo Darin", "99887766");
        TarjetaDeCredito tarjeta = new TarjetaDeCredito("4000-xxxx-xxxx-0001", "07/2030", banco);
        tarjeta.setCliente(cliente);

        System.out.println("\n=== Tarjeta / Cliente / Banco ===");
        System.out.println("Banco emisor (Agregacion): " + tarjeta.getBanco().getNombre());
        System.out.println("Titular de la tarjeta: " + tarjeta.getCliente().getNombre());
        System.out.println("Tarjeta del cliente: " + cliente.getTarjeta().getNumero());

        // --- Prueba 5: Computadora – PlacaMadre – Propietario ---
        Propietario propietario = new Propietario("Erika Nunez", "20-12345678-0");
        // La PlacaMadre se crea por Composicion dentro del constructor de Computadora
        Computadora computadora = new Computadora("HP", "X1A-2024", "ASUS-Z690", "Intel Z690");
        computadora.setPropietario(propietario);

        System.out.println("\n=== Computadora / Propietario ===");
        System.out.println("Modelo de la Placa Madre (Composicion): " + computadora.getPlacaMadre().getModelo());
        System.out.println("Propietario: " + computadora.getPropietario().getNombre());
        System.out.println("Computadora del propietario: " + propietario.getComputadora().getMarca());

        // --- Prueba 6: Reserva – Cliente2 – Mesa ---
        Mesa mesa = new Mesa(15, 6);
        Cliente2 cliente2 = new Cliente2("Pablo Marmol", "11-4567-8901");
        // Agregacion con Mesa, Unidireccional con Cliente2
        Reserva reserva = new Reserva("2025-12-24", "20:00", cliente2, mesa);

        System.out.println("\n=== Reserva / Mesa / Cliente2 ===");
        System.out.println("Reserva para: " + reserva.getCliente2().getNombre());
        System.out.println("Mesa reservada: " + reserva.getMesa().getNumero() + " (" + reserva.getMesa().getCapacidad() + " personas)");

        // --- Prueba 7: Vehiculo – Motor – Conductor ---
        Motor motor = new Motor("Diesel", "MN-7890");
        Vehiculo vehiculo = new Vehiculo("AA123BB", "Ford Ranger", motor);
        Conductor conductor = new Conductor("Romina Varela", "B1");
        vehiculo.setConductor(conductor);

        System.out.println("\n=== Vehiculo / Conductor / Motor ===");
        System.out.println("Vehiculo: " + vehiculo.getModelo() + " / Tipo Motor (Agregacion): " + vehiculo.getMotor().getTipo());
        System.out.println("Conductor: " + vehiculo.getConductor().getNombre());
        System.out.println("Vehiculo asignado al conductor: " + conductor.getVehiculo().getPatente());
        
        // --- Prueba 8: Documento – FirmaDigital – Usuario2 ---
        Usuario2 usuario2 = new Usuario2("Laura Fernandez", "laura@doc.com");
        // Composicion de FirmaDigital dentro de Documento (que usa Usuario2 por Agregacion)
        Documento documento = new Documento("Factura_001", "Detalle de compra", "XYZ-HASH-456", "2025-11-20", usuario2);

        System.out.println("\n=== Documento / FirmaDigital / Usuario2 ===");
        System.out.println("Documento: " + documento.getTitulo());
        System.out.println("Fecha de Firma Digital: " + documento.getFirmaDigital().getFecha());
        System.out.println("Usuario firmante: " + documento.getFirmaDigital().getUsuario2().getNombre());

        // --- Prueba 9: CitaMedica – Paciente – Profesional ---
        Paciente paciente = new Paciente("Martin Sosa", "Swiss Medical");
        Profesional profesional = new Profesional("Dr. Juan Lopez", "Cardiologia");
        CitaMedica cita = new CitaMedica("2025-11-28", "15:00", paciente, profesional);

        System.out.println("\n=== CitaMedica / Paciente / Profesional ===");
        System.out.println("Fecha y Hora: " + cita.getFecha() + " " + cita.getHora());
        System.out.println("Paciente: " + cita.getPaciente().getNombre() + " | Obra Social: " + cita.getPaciente().getObraSocial());
        System.out.println("Profesional: " + cita.getProfesional().getNombre() + " (" + cita.getProfesional().getEspecialidad() + ")");

        // --- Prueba 10: CuentaBancaria – ClaveSeguridad – Titular2 ---
        // Se inicializan las variables declaradas arriba para que esten accesibles en el bloque.
        t2 = new Titular2("Rocio Garcia", "27-87654321-0");
        cb1 = new CuentaBancaria("0000123456789", 50000.0, "KEY999", "2025-10-01", t2);
        
        System.out.println("\n=== CuentaBancaria (Verificacion de Titular2) ===");
        // Nota: Las variables t2 y cb1 deben ser declaradas fuera de cualquier bloque interno para esta linea
        System.out.println("Cuenta asignada a Rocio: " + t2.getCuentaBancaria().getCbu());

        // --- Prueba 11: Reproductor – Cancion – Artista (Dependencia de Uso) ---
        Artista artista = new Artista("Charly Garcia", "Rock Nacional");
        Cancion cancion = new Cancion("Clics Modernos", artista);
        Reproductor reproductor = new Reproductor();

        System.out.println("\n=== Reproductor (Dependencia de Uso) ===");
        // La Cancion se pasa como parametro: Dependencia de Uso
        reproductor.reproducir(cancion);

        // --- Prueba 12: Impuesto – Contribuyente – Calculadora (Dependencia de Uso) ---
        Contribuyente contribuyente = new Contribuyente("Acme S.A.", "30-11111111-2");
        Impuesto impuesto = new Impuesto(5000.0, contribuyente);
        Calculadora calculadora = new Calculadora();

        System.out.println("\n=== Calculadora (Dependencia de Uso) ===");
        // El Impuesto se pasa como parametro: Dependencia de Uso
        calculadora.calcular(impuesto);

        // --- Prueba 13: GeneradorQR – Usuario3 – CodigoQR (Dependencia de Creacion) ---
        Usuario3 usuario3 = new Usuario3("Lisa Simpson", "lisa@mail.com");
        GeneradorQR generador = new GeneradorQR();

        System.out.println("\n=== GeneradorQR (Dependencia de Creacion) ===");
        // GeneradorQR crea internamente el objeto CodigoQR: Dependencia de Creacion
        generador.generar("datos_sensibles_de_lisa", usuario3);

        // --- Prueba 14: EditorVideo – Proyecto – Render (Dependencia de Creacion) ---
        Proyecto proyecto = new Proyecto("Concierto", 12.8);
        EditorVideo editor = new EditorVideo();

        System.out.println("\n=== EditorVideo (Dependencia de Creacion) ===");
        // EditorVideo crea internamente el objeto Render: Dependencia de Creacion
        editor.exportar("MOV", proyecto);
    }
}