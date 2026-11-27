package cl.duoc.veterinaria.config;

import cl.duoc.veterinaria.model.*;
import cl.duoc.veterinaria.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Configuration
public class DatosDemo {

    @Bean
    public CommandLineRunner cargarDatosIniciales(
            UsuarioRepository usuarioRepo,
            ClienteRepository clienteRepo,
            MascotaRepository mascotaRepo,
            ServicioRepository servicioRepo,
            ProductoRepository productoRepo,
            CitaRepository citaRepo,
            FichaClinicaRepository fichaRepo,
            PasswordEncoder encoder) {
        return args -> {

            // 1. USUARIOS DEMO (RBAC)
            if (usuarioRepo.count() == 0) {
                var admin = new Usuario();
                admin.setUsername("admin");
                admin.setPassword(encoder.encode("Admin123!"));
                admin.setRol(Usuario.Rol.ADMIN);
                admin.setNombre("Dra. Carolina Morales");
                admin.setEmail("admin@sanmarcos.cl");
                admin.setTelefono("+56 9 9123 4567");
                admin.setRut("14.567.890-2");
                admin.setActivo(true);
                usuarioRepo.save(admin);

                var recep = new Usuario();
                recep.setUsername("recep");
                recep.setPassword(encoder.encode("Recep123!"));
                recep.setRol(Usuario.Rol.RECEPCIONISTA);
                recep.setNombre("Valeria Muñoz");
                recep.setEmail("recepcion@sanmarcos.cl");
                recep.setTelefono("+56 9 8456 7890");
                recep.setRut("17.345.678-K");
                recep.setActivo(true);
                usuarioRepo.save(recep);

                var cliente = new Usuario();
                cliente.setUsername("cliente");
                cliente.setPassword(encoder.encode("Cliente123!"));
                cliente.setRol(Usuario.Rol.CLIENTE);
                cliente.setNombre("Carlos González");
                cliente.setEmail("cliente@gmail.com");
                cliente.setTelefono("+56 9 7654 3210");
                cliente.setRut("18.987.654-3");
                cliente.setActivo(true);
                usuarioRepo.save(cliente);
            }

            // 2. CLIENTE Y MASCOTAS DEMO
            if (clienteRepo.count() == 0) {
                var c = new Cliente();
                c.setNombre("Carlos González");
                c.setEmail("cliente@gmail.com");
                c.setTelefono("+56 9 7654 3210");
                c.setRut("18.987.654-3");
                c.setDireccion("Av. Millán 450, Depto 302");
                c.setComuna("Rancagua");
                c.setRegion("Región del Libertador Bernardo O'Higgins");
                clienteRepo.save(c);

                var m1 = new Mascota();
                m1.setNombre("Max");
                m1.setEspecie("Perro");
                m1.setRaza("Golden Retriever");
                m1.setEdad(3);
                m1.setSexo("Macho");
                m1.setPeso("28 kg");
                m1.setChipNumero("981098102384756");
                m1.setCliente(c);
                mascotaRepo.save(m1);

                var m2 = new Mascota();
                m2.setNombre("Luna");
                m2.setEspecie("Gato");
                m2.setRaza("Siamés");
                m2.setEdad(2);
                m2.setSexo("Hembra");
                m2.setPeso("3.8 kg");
                m2.setChipNumero("981098105554321");
                m2.setCliente(c);
                mascotaRepo.save(m2);

                // Fichas Clínicas demo
                var f1 = new FichaClinica();
                f1.setMascotaId(m1.getId());
                f1.setMascotaNombre("Max");
                f1.setVeterinario("Dra. Carolina Morales");
                f1.setMotivo("Control anual y Vacuna Sextuple");
                f1.setDiagnostico("Paciente en excelente condición nutricional.");
                f1.setTratamiento("Vacuna sextuple aplicada (VA002). Próxima antirrábica en 30 días.");
                fichaRepo.save(f1);

                var f2 = new FichaClinica();
                f2.setMascotaId(m2.getId());
                f2.setMascotaNombre("Luna");
                f2.setVeterinario("Dra. Carolina Morales");
                f2.setMotivo("Esterilización programada");
                f2.setDiagnostico("Ovariohisterectomía sin complicaciones.");
                f2.setTratamiento("Reposo relativo 7 días, Meloxicam 1mg (ME009) por 3 días.");
                fichaRepo.save(f2);

                // Citas demo
                var cita1 = new Cita();
                cita1.setMascotaNombre("Max");
                cita1.setMascotaEspecie("Perro");
                cita1.setServicioCodigo("VA005");
                cita1.setServicioNombre("Vacuna Bordetella canina");
                cita1.setTutorNombre("Carlos González");
                cita1.setTutorEmail("cliente@gmail.com");
                cita1.setTutorTelefono("+56 9 7654 3210");
                cita1.setFecha("2026-11-28");
                cita1.setHora("11:00");
                cita1.setNotas("Refuerzo anual antes de salir a parque canino.");
                cita1.setEstado(Cita.EstadoCita.CONFIRMADA);
                citaRepo.save(cita1);

                var cita2 = new Cita();
                cita2.setMascotaNombre("Luna");
                cita2.setMascotaEspecie("Gato");
                cita2.setServicioCodigo("VA004");
                cita2.setServicioNombre("Vacuna triple felina");
                cita2.setTutorNombre("Carlos González");
                cita2.setTutorEmail("cliente@gmail.com");
                cita2.setTutorTelefono("+56 9 7654 3210");
                cita2.setFecha("2026-11-30");
                cita2.setHora("16:30");
                cita2.setNotas("Control de refuerzo.");
                cita2.setEstado(Cita.EstadoCita.PENDIENTE);
                citaRepo.save(cita2);
            }

            // 3. CATÁLOGO OFICIAL DE SERVICIOS (26 SERVICIOS FORMA A)
            if (servicioRepo.count() == 0) {
                servicioRepo.saveAll(List.of(
                    // Consultas
                    crearServicio("SV001", "Consultas", "Consulta general", "Perro / Gato", "30 min", 15000, "Evaluación clínica preventiva o por síntomas."),
                    crearServicio("SV002", "Consultas", "Consulta urgencia", "Perro / Gato", "30 min", 25000, "Fuera de horario +$10.000"),
                    crearServicio("SV003", "Consultas", "Control postoperatorio", "Perro / Gato", "20 min", 10000, "Revisión de suturas y evolución"),
                    crearServicio("SV004", "Consultas", "Consulta ave / conejo", "Ave / Conejo", "30 min", 18000, "Atención animales exóticos"),
                    crearServicio("SV005", "Consultas", "Segunda opinión médica", "Todas", "40 min", 20000, "Requiere ficha previa"),

                    // Vacunación
                    crearServicio("VA001", "Vacunación", "Vacuna antirrábica canina", "Perro", "10 min", 12000, "Obligatoria por ley"),
                    crearServicio("VA002", "Vacunación", "Vacuna sextuple canina", "Perro", "10 min", 18000, "Refuerzo anual"),
                    crearServicio("VA003", "Vacunación", "Vacuna bivalente felina", "Gato", "10 min", 15000, "Refuerzo anual"),
                    crearServicio("VA004", "Vacunación", "Vacuna triple felina", "Gato", "10 min", 17000, "Refuerzo anual"),
                    crearServicio("VA005", "Vacunación", "Vacuna Bordetella canina", "Perro", "10 min", 14000, "Tos de las perreras"),
                    crearServicio("VA006", "Vacunación", "Vacuna antirrábica felina", "Gato", "10 min", 12000, "Inmunización felina"),

                    // Cirugía
                    crearServicio("CI001", "Cirugía", "Esterilización hembra canina", "Perra", "90 min", 80000, "Incluye anestesia y hospitalización 24h"),
                    crearServicio("CI002", "Cirugía", "Esterilización macho canino", "Perro", "60 min", 60000, "Incluye anestesia"),
                    crearServicio("CI003", "Cirugía", "Esterilización hembra felina", "Gata", "60 min", 65000, "Incluye anestesia y hospitalización 12h"),
                    crearServicio("CI004", "Cirugía", "Esterilización macho felino", "Gato", "45 min", 50000, "Incluye anestesia"),
                    crearServicio("CI005", "Cirugía", "Extirpación de tumor cutáneo", "Perro / Gato", "60 min", 120000, "Precio referencial; varía según tamaño"),
                    crearServicio("CI006", "Cirugía", "Cesárea de urgencia", "Perra / Gata", "120 min", 180000, "Procedimiento obstétrico"),

                    // Desparasitación
                    crearServicio("DE001", "Desparasitación", "Desparasitación interna pequeños (<10 kg)", "Perro", "5 min", 8000, "Dosis calibrada"),
                    crearServicio("DE002", "Desparasitación", "Desparasitación interna medianos (10-25 kg)", "Perro", "5 min", 9500, "Dosis calibrada"),
                    crearServicio("DE003", "Desparasitación", "Desparasitación interna grandes (>25 kg)", "Perro", "5 min", 11000, "Dosis calibrada"),
                    crearServicio("DE004", "Desparasitación", "Desparasitación interna felina", "Gato", "5 min", 8000, "Pasta palatable"),
                    crearServicio("DE005", "Desparasitación", "Antiparasitario externo (pipeta)", "Perro / Gato", "5 min", 7500, "Incluye aplicación"),

                    // Exámenes
                    crearServicio("EX001", "Exámenes", "Hemograma completo", "Perro / Gato", "30 min", 22000, "Resultado en 24-48 h"),
                    crearServicio("EX002", "Exámenes", "Perfil bioquímico completo", "Perro / Gato", "30 min", 35000, "Resultado en 24-48 h"),
                    crearServicio("EX003", "Exámenes", "Radiografía (1 proyección)", "Perro / Gato", "20 min", 28000, "Imagen digital"),
                    crearServicio("EX004", "Exámenes", "Ecografía abdominal", "Perro / Gato", "30 min", 45000, "Evaluación en tiempo real"),
                    crearServicio("EX005", "Exámenes", "Test de leishmaniasis", "Perro", "20 min", 18000, "Prueba serológica rápida"),

                    // Otros
                    crearServicio("OT001", "Otros", "Corte de uñas", "Perro / Gato", "15 min", 5000, "Higiene preventiva"),
                    crearServicio("OT002", "Otros", "Limpieza dental", "Perro / Gato", "45 min", 55000, "Requiere anestesia"),
                    crearServicio("OT003", "Otros", "Microchip identificación", "Perro / Gato", "10 min", 15000, "Incluye registro oficial"),
                    crearServicio("OT004", "Otros", "Hospitalización (por día)", "Perro / Gato", "24 h", 30000, "Incluye monitoreo y alimentación básica")
                ));
            }

            // 4. CATÁLOGO OFICIAL DE PRODUCTOS (22 MEDICAMENTOS Y VACUNAS FORMA A)
            if (productoRepo.count() == 0) {
                productoRepo.saveAll(List.of(
                    crearProducto("ME001", "Antibióticos", "Amoxibay 250mg", "Amoxicilina", "Blíster 10 comp.", "Perro / Gato", 45, 20, 4200, null, "https://images.unsplash.com/photo-1584308666744-24d5c474f2ae?w=500", "Antibiótico bactericida de amplio espectro."),
                    crearProducto("ME002", "Antibióticos", "Enrox 50mg", "Enrofloxacino", "Blíster 10 comp.", "Perro / Gato", 30, 20, 6800, 5990, "https://images.unsplash.com/photo-1471864190281-a93a3070b6de?w=500", "Fluoroquinolona potente para afecciones bacterianas."),
                    crearProducto("ME003", "Antibióticos", "Metrobay 250mg", "Metronidazol", "Blíster 10 comp.", "Perro / Gato", 28, 20, 3900, null, "https://images.unsplash.com/photo-1550572017-edd951aa8f72?w=500", "Antiprotozoario y antibacteriano."),
                    crearProducto("ME004", "Antiparasitarios", "Nexgard Masticable", "Afoxolaner", "Masticable 1 unid.", "Perro", 60, 25, 9500, 8490, "https://images.unsplash.com/photo-1576201836106-db1758fd1c97?w=500", "Comprimido masticable sabor a carne contra pulgas y garrapatas."),
                    crearProducto("ME005", "Antiparasitarios", "Bravecto Masticable", "Fluralaner", "Masticable 1 unid.", "Perro", 40, 20, 18900, null, "https://images.unsplash.com/photo-1583511655857-d19b40a7a54e?w=500", "Protección continua de 12 semanas."),
                    crearProducto("ME006", "Antiparasitarios", "Revolution Plus", "Selamectina + Sarolaner", "Pipeta 1 unid.", "Gato", 35, 15, 14500, 12990, "https://images.unsplash.com/photo-1514888286974-6c03e2ca1dba?w=500", "Solución tópica de amplio espectro felina."),
                    crearProducto("ME007", "Antiparasitarios", "Drontal Plus Perro", "Praziquantel + Pamoato", "Comprimido 1 unid.", "Perro", 80, 30, 3200, null, "https://images.unsplash.com/photo-1601758228041-f3b2795255f1?w=500", "Antiparasitario interno oral."),
                    crearProducto("ME008", "Antiparasitarios", "Milbemax Gato", "Milbemicina + Praziq.", "Comprimido 2 unid.", "Gato", 50, 20, 6800, null, "https://images.unsplash.com/photo-1533738363-b7f9aef128ce?w=500", "Comprimidos pequeños de fácil deglución."),
                    crearProducto("ME009", "Antiinflamatorios", "Meloxicam 1mg", "Meloxicam", "Blíster 10 comp.", "Perro / Gato", 55, 20, 4500, null, "https://images.unsplash.com/photo-1587854692152-cbe660dbde88?w=500", "AINE analgésico para dolores articulares."),
                    crearProducto("ME010", "Antiinflamatorios", "Carprofen 50mg", "Carprofeno", "Blíster 10 comp.", "Perro", 30, 15, 9800, 8500, "https://images.unsplash.com/photo-1518717758536-85ae29035b6d?w=500", "Manejo del dolor y osteoartritis canina."),
                    crearProducto("ME011", "Dermatología", "Clorhexidina Shampoo", "Clorhexidina 2%", "Frasco 250ml", "Perro / Gato", 25, 15, 8900, null, "https://images.unsplash.com/photo-1527799820374-dcf8d9d4a388?w=500", "Shampoo antiséptico para el control de piodermas."),
                    crearProducto("ME012", "Dermatología", "Malaseb Shampoo", "Miconazol + Clorhex.", "Frasco 250ml", "Perro / Gato", 20, 15, 12500, 10990, "https://images.unsplash.com/photo-1560743641-3914f2c45636?w=500", "Tratamiento antimicótico y antibacteriano."),
                    crearProducto("ME013", "Dermatología", "Apoquel 16mg", "Oclacitinib", "Blíster 10 comp.", "Perro", 18, 20, 22000, null, "https://images.unsplash.com/photo-1548767797-d8c844163c4c?w=500", "Control de picazón por dermatitis alérgica."),
                    crearProducto("ME014", "Digestivo", "Probifor Probiótico", "Bacillus clausii", "Sobre 5ml x10", "Perro / Gato", 40, 15, 5600, 4990, "https://images.unsplash.com/photo-1583337130417-3346a1be7dee?w=500", "Restaurador de la flora intestinal."),
                    crearProducto("ME015", "Digestivo", "Omeprazol 10mg Vet", "Omeprazol", "Blíster 10 comp.", "Perro / Gato", 35, 15, 3800, null, "https://images.unsplash.com/photo-1579684385127-1ef15d508118?w=500", "Protector gástrico para gastritis y úlceras."),
                    crearProducto("ME016", "Cardíaco", "Vetmedin 2.5mg", "Pimobendan", "Blíster 10 comp.", "Perro", 15, 20, 28000, null, "https://images.unsplash.com/photo-1587300003388-59208cc962cb?w=500", "Inodilatador para insuficiencia cardíaca."),
                    crearProducto("ME017", "Analgésicos", "Tramadol 50mg Vet", "Tramadol", "Blíster 10 comp.", "Perro", 22, 15, 5200, null, "https://images.unsplash.com/photo-1505751172876-fa1923c5c528?w=500", "Analgésico central para dolor moderado a severo."),
                    crearProducto("ME018", "Vacunas", "Nobivac DHPPi", "Vacuna polivalente", "Vial 1 dosis", "Perro", 48, 20, 8500, null, "https://images.unsplash.com/photo-1628771065518-0d82f1938462?w=500", "Inmunización contra Distemper y Parvovirus."),
                    crearProducto("ME019", "Vacunas", "Nobivac Rabies", "Vacuna antirrábica", "Vial 1 dosis", "Perro / Gato", 60, 25, 5800, null, "https://images.unsplash.com/photo-1584017911766-d451b3d0e843?w=500", "Vacuna antirrábica oficial."),
                    crearProducto("ME020", "Vacunas", "Felocell CVR", "Vacuna triple felina", "Vial 1 dosis", "Gato", 36, 15, 7200, 6500, "https://images.unsplash.com/photo-1574158622682-e40e69881006?w=500", "Protección rinotraqueítis y panleucopenia."),
                    crearProducto("ME021", "Suplementos", "Omega Vet 3-6-9", "Ácidos grasos omega", "Frasco 100ml", "Perro / Gato", 30, 15, 9900, 8900, "https://images.unsplash.com/photo-1512069772995-ec65ed45afd6?w=500", "Salud cardiovascular y pelaje sedoso."),
                    crearProducto("ME022", "Suplementos", "Condrovet Forte", "Condroitín + Glucos.", "Blíster 30 comp.", "Perro", 25, 15, 14500, null, "https://images.unsplash.com/photo-1544568100-847a948585b9?w=500", "Condroprotector para articulaciones.")
                ));
            }
        };
    }

    private Servicio crearServicio(String codigo, String categoria, String nombre, String especie, String duracion, int precio, String obs) {
        var s = new Servicio();
        s.setCodigo(codigo);
        s.setCategoria(categoria);
        s.setNombre(nombre);
        s.setEspecie(especie);
        s.setDuracion(duracion);
        s.setPrecio(precio);
        s.setObservaciones(obs);
        return s;
    }

    private Producto crearProducto(String codigo, String categoria, String nombre, String activo, String pres, String especie, int stock, int critical, int precio, Integer oferta, String img, String desc) {
        var p = new Producto();
        p.setCodigo(codigo);
        p.setCategoria(categoria);
        p.setNombre(nombre);
        p.setPrincipioActivo(activo);
        p.setPresentacion(pres);
        p.setEspecie(especie);
        p.setStock(stock);
        p.setCriticalStock(critical);
        p.setPrecio(precio);
        p.setOfferPrice(oferta);
        p.setImage(img);
        p.setDescription(desc);
        return p;
    }
}
