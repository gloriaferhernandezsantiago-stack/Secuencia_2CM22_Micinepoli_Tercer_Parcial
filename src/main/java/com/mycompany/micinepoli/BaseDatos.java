package com.mycompany.micinepoli;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class BaseDatos {

    private static final String URL = "jdbc:sqlite:cine_politecnico.db";

    private static final Map<String, String[]> CATALOGO_BASE_PELICULAS = new LinkedHashMap<>();
    static {
        CATALOGO_BASE_PELICULAS.put("la nueva focker", new String[]{
            "Estrenos", "16:30 / 19:15 / 21:45", "B", "85.0", "nueva_focker.png",
            "Una nueva generación de la familia Focker se reúne para celebrar un acontecimiento importante, pero los malentendidos, los choques de personalidad y los planes improvisados desatan una cadena de enredos cómicos. Entre intentos por quedar bien y verdades que salen a la luz en el peor momento, cada integrante deberá decidir qué es más valioso: mantener las apariencias o aceptar el caos familiar con humor y cariño."
        });
        CATALOGO_BASE_PELICULAS.put("hechizo", new String[]{
            "Estrenos", "15:40 / 18:20 / 20:50", "B15", "85.0", "hechizo.png",
            "Durante un fin de semana en una antigua vivienda alejada de la ciudad, un grupo de amigos encuentra objetos vinculados a un antiguo ritual olvidado. Al leer una inscripción en voz alta sin medir las consecuencias, despiertan una presencia oscura que comienza a manipular sus miedos y secretos. Atrapados mientras las salidas parecen cerrarse, tendrán que descubrir el origen del hechizo antes de que la noche termine."
        });
        CATALOGO_BASE_PELICULAS.put("noche sin paz 2", new String[]{
            "Estrenos", "15:30 / 18:15 / 21:00", "B15", "85.0", "noche_sin_paz_2.png",
            "En plena temporada decembrina, Santa Claus pierde temporalmente sus poderes mágicos tras olvidar el verdadero espíritu de la Navidad. Sin su fuerza habitual, deberá hacer equipo con la Señora Claus para defender el centro comercial Silver Bell frente a una peligrosa banda de criminales liderada por un gánster implacable."
        });
        CATALOGO_BASE_PELICULAS.put("behemoth! una vida. en piezas.", new String[]{
            "Estrenos", "16:45 / 19:30 / 22:00", "B15", "85.0", "behemoth.png",
            "Alex Serian, un talentoso violonchelista que pasó veinte años recorriendo los escenarios del mundo, regresa a su hogar en Los Ángeles buscando reencontrarse consigo mismo. Sin embargo, su profundo vínculo con la música lo arrastra hacia una travesía emocional e inesperada que transformará para siempre su manera de entender la vida."
        });
        CATALOGO_BASE_PELICULAS.put("otra mujer sin filtro", new String[]{
            "Estrenos", "14:20 / 17:00 / 19:40", "B15", "85.0", "otra_mujer_sin_filtro.png",
            "Cansada de guardar silencio ante las injusticias cotidianas, las exigencias laborales y las presiones de su entorno, una mujer decide decir exactamente lo que piensa sin censura alguna. Lo que empieza como una liberación personal desata situaciones hilarantes, malentendidos explosivos y cambios radicales en todas sus relaciones."
        });
        CATALOGO_BASE_PELICULAS.put("la psicopata", new String[]{
            "Estrenos", "17:10 / 19:50 / 22:20", "C", "85.0", "la_psicopata.png",
            "Ambientada en una comunidad aislada en 1858, la misteriosa desaparición de varios trabajadores despierta sospechas sobre las verdaderas intenciones de una recién llegada. Conforme salen a la luz secretos enterrados y comportamientos inquietantes, la tensión escala hasta convertirse en una lucha desesperada por sobrevivir."
        });
        CATALOGO_BASE_PELICULAS.put("hombres integros", new String[]{
            "Estrenos", "15:25 / 18:05 / 20:45", "B15", "80.0", "hombres_integros.png",
            "En una estricta escuela preparatoria de la Ciudad de México, un joven intenta encajar dentro de un grupo dominado por la presión social y los códigos de masculinidad. Una decisión impulsiva tomada para demostrar lealtad desencadena una serie de consecuencias morales que pondrán a prueba su conciencia y su futuro."
        });
        CATALOGO_BASE_PELICULAS.put("streaming paranormal", new String[]{
            "Estrenos", "16:50 / 19:35 / 22:10", "B15", "80.0", "streaming_paranormal.png",
            "Dos creadoras de contenido especializadas en fenómenos inexplicables viajan a un pueblo remoto marcado por antiguos juicios de brujería para realizar una transmisión en vivo. Lo que inicia como un episodio para ganar audiencia se transforma en una pesadilla real cuando despiertan una entidad oscura frente a miles de espectadores."
        });
        CATALOGO_BASE_PELICULAS.put("los juegos del hambre", new String[]{
            "Todas", "14:30 / 17:45 / 20:40", "B15", "80.0", "juegos_hambre.png",
            "En una sociedad dividida donde el poder se impone mediante un espectáculo televisado de supervivencia, los tributos elegidos son lanzados a una arena hostil llena de trampas naturales y adversarios letales. Más allá de la fuerza física, sobrevivir exige astucia, alianzas estratégicas y la valentía de no perder la propia humanidad frente a las cámaras del Capitolio."
        });
        CATALOGO_BASE_PELICULAS.put("mi amigo el sol", new String[]{
            "Todas", "13:15 / 15:50 / 18:10", "AA", "75.0", "amigo_sol.png",
            "Una aventura entrañable para toda la familia sigue a un niño curioso que entabla una amistad mágica con un pequeño rayo de luz con vida propia. Juntos recorren paisajes llenos de color y descubren cómo la energía, el equilibrio de la naturaleza y el trabajo en equipo mantienen vivo su entorno. Es un relato luminoso sobre la imaginación, la empatía y el cuidado del planeta."
        });
        CATALOGO_BASE_PELICULAS.put("ebenezer", new String[]{
            "Todas", "16:00 / 18:45 / 21:15", "B", "80.0", "ebenezer.png",
            "Atrapado en la rutina y la dureza de los negocios, un hombre solitario y desconfiado se ve obligado a confrontar las decisiones que lo alejaron de quienes lo querían. A través de encuentros inesperados y viajes hacia el pasado, el presente y lo que aún puede cambiar, comienza a comprender el verdadero peso de la generosidad, el perdón y la segunda oportunidad."
        });
        CATALOGO_BASE_PELICULAS.put("charro negro", new String[]{
            "Todas", "15:10 / 17:50 / 20:30", "B15", "80.0", "charro_negro.png",
            "En los caminos solitarios de la tradición popular, surge la figura enigmática del Charro Negro, un jinete elegante y temido que aparece cuando la desesperación aprieta. Quienes aceptan sus promesas de riqueza o poder rápido descubren que cada favor cobra un precio oculto. La historia mezcla folclore, suspenso y dilemas morales donde la codicia pone a prueba el alma."
        });
        CATALOGO_BASE_PELICULAS.put("yo soy rocky", new String[]{
            "Todas", "14:00 / 16:40 / 19:20", "B", "80.0", "rocky.png",
            "Lejos de los reflectores y los pronósticos favorables, un boxeador tenaz lucha por abrirse camino en un deporte implacable que exige resistencia física y mental. Cada jornada de entrenamiento en el gimnasio representa una batalla personal contra la duda y las limitaciones. Más allá del resultado sobre la lona, su mayor triunfo es demostrar dignidad y perseverancia hasta el último asalto."
        });
        CATALOGO_BASE_PELICULAS.put("el gato con sombrero", new String[]{
            "Todas", "13:00 / 15:15 / 17:30", "AA", "75.0", "gato_sombrero.png",
            "Cuando una tarde tranquila y lluviosa amenaza con volverse aburrida, la aparición de un gato carismático con sombrero de rayas convierte la casa en un escenario de ocurrencias sin límite. Entre juegos impredecibles, piruetas y situaciones disparatadas, los protagonistas aprenden a poner orden a la locura sin apagar la chispa de la diversión."
        });
        CATALOGO_BASE_PELICULAS.put("wildwood", new String[]{
            "Todas", "14:45 / 17:15 / 19:50", "A", "80.0", "wildwood.png",
            "Al cruzar los límites de un bosque misterioso que nadie se atreve a cartografiar, una joven se adentra en un reino secreto habitado por criaturas fantásticas, guardianes antiguos y fuerzas en disputa. Para rescatar a alguien cercano y regresar a casa a salvo, deberá confiar en su valor, observar con atención y descubrir su propio papel dentro de ese mundo asombroso."
        });
        CATALOGO_BASE_PELICULAS.put("godzilla minus zero", new String[]{
            "Todas", "16:15 / 19:00 / 21:30", "B15", "85.0", "godzilla_minus_zero.png",
            "En una época marcada por la reconstrucción y las cicatrices de la guerra, un país golpeado y sin recursos militares suficientes enfrenta el regreso de una amenaza colosal e imparable. Sin el respaldo de un gran ejército, civiles y excombatientes deben unir ingenio y valor para idear un plan desesperado que frene la destrucción antes de que sea demasiado tarde."
        });
        CATALOGO_BASE_PELICULAS.put("spider-man: un nuevo dia", new String[]{
            "Preventa", "15:00 / 18:00 / 21:00", "B", "95.0", "spiderman_nuevo_dia.png",
            "Con el peso de nuevas responsabilidades y un panorama que exige reinventarse desde cero, Peter Parker enfrenta desafíos que ponen a prueba tanto su agilidad como su brújula moral. Nuevas amenazas y viejas consecuencias se cruzan en la ciudad, obligándolo a equilibrar su vida cotidiana con el compromiso de proteger a quienes no pueden defenderse solos."
        });
        CATALOGO_BASE_PELICULAS.put("avengers", new String[]{
            "Preventa", "16:00 / 19:00 / 22:00", "B15", "95.0", "avengers_preventa.png",
            "Ante una amenaza cósmica de proporciones globales, héroes con habilidades extraordinarias y egos muy marcados son convocados para formar un equipo inédito. Dejar de lado las diferencias y aprender a confiar los unos en los otros será clave para resistir el primer golpe y defender el futuro de la Tierra."
        });
        CATALOGO_BASE_PELICULAS.put("avengers: doomsday", new String[]{
            "Preventa", "16:15 / 19:15 / 22:15", "B15", "95.0", "avengers_doomsday.png",
            "Los héroes más poderosos de distintas realidades deben unir fuerzas frente a la llegada de Victor Von Doom, una mente brillante y implacable cuyo plan amenaza con colapsar todo el multiverso. Cada alianza y cada sacrificio serán decisivos en la batalla más grande que hayan enfrentado."
        });
        CATALOGO_BASE_PELICULAS.put("avengers infinity vision", new String[]{
            "Preventa", "16:30 / 19:30 / 22:15", "B15", "95.0", "avengers_infinity.png",
            "Una crisis que trasciende fronteras y amenaza el equilibrio de múltiples realidades obliga a los héroes a enfrentar decisiones extremas y sacrificios inimaginables. Cada movimiento tiene repercusiones en una escala mayor, donde el destino de mundos enteros depende de la estrategia, la resistencia y la unión final."
        });
        CATALOGO_BASE_PELICULAS.put("duna: parte tres", new String[]{
            "Preventa", "15:20 / 18:30 / 21:40", "B15", "95.0", "duna_tres.png",
            "En un universo marcado por el control de la especia, las alianzas frágiles y el peso de las profecías, las consecuencias del poder imperial alcanzan un punto crítico. Traiciones políticas, lealtades divididas y visiones del futuro chocan en una epopeya de ciencia ficción donde cada decisión define el rumbo de generaciones."
        });
        CATALOGO_BASE_PELICULAS.put("jumanji: en el mundo real", new String[]{
            "Preventa", "14:40 / 17:30 / 20:20", "B", "90.0", "jumanji_mundo_real.png",
            "Esta vez los protagonistas no tendrán que entrar al videojuego: las criaturas salvajes, las trampas y los desafíos de Jumanji escapan de la consola hacia el mundo real. Para devolver el equilibrio antes de que el caos se extienda por toda la ciudad, deberán superar niveles extremos en plena vida cotidiana."
        });
        CATALOGO_BASE_PELICULAS.put("swan lake", new String[]{
            "Preventa", "14:15 / 17:00 / 19:45", "A", "90.0", "swan_lake.png",
            "Envuelta en una partitura inolvidable y una puesta en escena elegante, esta historia de encantamiento sigue a una joven atrapada bajo un conjuro que la transforma en cisne y a un amor capaz de desafiar el engaño y la oscuridad. La gracia del movimiento y la emoción dramática convierten cada escena en un espectáculo visual y musical."
        });
        CATALOGO_BASE_PELICULAS.put("samson et dalila", new String[]{
            "Preventa", "14:50 / 17:40 / 20:20", "B", "90.0", "samson_et_dalila.png",
            "En medio de tensiones históricas y rivalidades profundas, un hombre dotado de una fuerza prodigiosa se ve envuelto en un juego de seducción, confianza y traición que cambia el destino de su pueblo. Cuando todo parece perdido, el honor y una última prueba de voluntad definen el desenlace de esta tragedia épica."
        });
    }

    private static final Object[][] CATALOGO_BASE_COMBOS = {
        {"COMBO POLITÉCNICO", "Palomitas + refresco especial estilo Politécnico.", 175.0, "combo_politecnico.png"},
        {"COMBO ICE", "Bebida helada Ice + palomitas + nachos.", 165.0, "combo_ice.png"},
        {"COMBO PAREJA MICINEPOLI", "1 palomitas grandes + 2 refrescos grandes.", 195.0, "combo_pareja.png"},
        {"COMBOMANIA INDV WEB", "1 palomitas medianas + 1 refresco mediano.", 12.0, "combo_individual.png"},
        {"COMBO NACHOS + REFRESCO", "1 nachos grandes con queso + 1 refresco grande.", 135.0, "combo_nachos.png"},
        {"COMBO FAMILIAR MICINEPOLI", "2 palomitas grandes + 4 refrescos grandes + 1 nachos grandes.", 320.0, "combo_familiar.png"},
        {"COMBO HOT DOG GUINDA", "2 hot dogs jumbo + 1 palomitas grandes + 2 refrescos grandes.", 215.0, "combo_hotdog.png"},
        {"COMBO DÚO PALOMITAS & ICE", "1 palomitas grandes + 2 bebidas Ice medianas.", 190.0, "combo_ice.png"}
    };

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static Connection getConexion() throws SQLException {
        return conectar();
    }

    public static void inicializar() {
        String sqlPeliculas = "CREATE TABLE IF NOT EXISTS peliculas ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "titulo TEXT NOT NULL, "
                + "categoria TEXT NOT NULL, "
                + "horario TEXT NOT NULL, "
                + "clasificacion TEXT NOT NULL, "
                + "precio REAL NOT NULL, "
                + "imagen TEXT NOT NULL, "
                + "sinopsis TEXT NOT NULL DEFAULT ''"
                + ");";

        String sqlProductos = "CREATE TABLE IF NOT EXISTS productos ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "nombre TEXT NOT NULL, "
                + "descripcion TEXT NOT NULL, "
                + "precio REAL NOT NULL, "
                + "imagen TEXT NOT NULL"
                + ");";

        String sqlBoletos = "CREATE TABLE IF NOT EXISTS boletos ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "folio TEXT NOT NULL, "
                + "pelicula TEXT NOT NULL, "
                + "horario TEXT NOT NULL, "
                + "asientos TEXT NOT NULL, "
                + "combos TEXT NOT NULL, "
                + "total REAL NOT NULL, "
                + "ultimos4 TEXT NOT NULL, "
                + "fecha TEXT NOT NULL"
                + ");";

        String sqlAdmin = "CREATE TABLE IF NOT EXISTS usuarios_admin ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "usuario TEXT NOT NULL UNIQUE, "
                + "password TEXT NOT NULL"
                + ");";

        String sqlSecciones = "CREATE TABLE IF NOT EXISTS config_secciones ("
                + "seccion TEXT PRIMARY KEY, "
                + "imagen TEXT NOT NULL"
                + ");";

        try (Connection conn = conectar(); Statement st = conn.createStatement()) {
            st.execute(sqlPeliculas);
            asegurarColumnaSinopsis(st);
            st.execute(sqlProductos);
            st.execute(sqlBoletos);
            st.execute(sqlAdmin);
            st.execute(sqlSecciones);
            asegurarTablaPagos(conn);

            asegurarPeliculasFaltantes(conn);
            completarSinopsisYClasificacionExistentes(conn);
            asegurarProductosFaltantes(conn);
            poblarAdminSiVacio(conn);
            poblarSeccionesSiVacio(conn);
        } catch (SQLException e) {
            System.err.println("Error al inicializar la base de datos: " + e.getMessage());
        }
    }

    public static void asegurarTablaPagos(Connection conn) throws SQLException {
        conn.createStatement().execute(
                "CREATE TABLE IF NOT EXISTS config_pagos ("
                + "metodo TEXT PRIMARY KEY, "
                + "activo INTEGER NOT NULL DEFAULT 1"
                + ");"
        );
        String ins = "INSERT OR IGNORE INTO config_pagos (metodo, activo) VALUES (?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(ins)) {
            for (String m : new String[]{"Crédito", "Débito", "PayPal"}) {
                ps.setString(1, m);
                ps.setInt(2, 1);
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }

    public static Map<String, Boolean> obtenerMetodosPago() {
        Map<String, Boolean> mapa = new LinkedHashMap<>();
        mapa.put("Crédito", true);
        mapa.put("Débito", true);
        mapa.put("PayPal", true);
        try (Connection conn = conectar()) {
            asegurarTablaPagos(conn);
            try (Statement st = conn.createStatement();
                 ResultSet rs = st.executeQuery("SELECT metodo, activo FROM config_pagos")) {
                while (rs.next()) {
                    mapa.put(rs.getString("metodo"), rs.getInt("activo") == 1);
                }
            }
        } catch (SQLException ignored) {
        }
        return mapa;
    }

    public static boolean guardarMetodoPago(String metodo, boolean activo) {
        try (Connection conn = conectar()) {
            asegurarTablaPagos(conn);
            String sql = "INSERT INTO config_pagos (metodo, activo) VALUES (?, ?) "
                    + "ON CONFLICT(metodo) DO UPDATE SET activo = excluded.activo";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, metodo);
                ps.setInt(2, activo ? 1 : 0);
                return ps.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            return false;
        }
    }

    private static void asegurarColumnaSinopsis(Statement st) {
        try {
            st.execute("ALTER TABLE peliculas ADD COLUMN sinopsis TEXT NOT NULL DEFAULT ''");
        } catch (SQLException ignored) {
        }
    }

    private static void completarSinopsisYClasificacionExistentes(Connection conn) {
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT id, titulo, clasificacion, sinopsis FROM peliculas")) {
            List<Object[]> actualizaciones = new ArrayList<>();
            while (rs.next()) {
                int id = rs.getInt("id");
                String titulo = rs.getString("titulo") != null ? rs.getString("titulo").trim() : "";
                String clasifActual = rs.getString("clasificacion") != null ? rs.getString("clasificacion").trim() : "";
                String sinopsisActual = rs.getString("sinopsis") != null ? rs.getString("sinopsis").trim() : "";

                String[] datosBase = CATALOGO_BASE_PELICULAS.get(titulo.toLowerCase());

                String clasifFinal = clasifActual.isBlank()
                        ? (datosBase != null ? datosBase[2] : "B")
                        : clasifActual;

                String sinopsisFinal = sinopsisActual;
                boolean esGenericaOCorta = sinopsisFinal.isBlank()
                        || sinopsisFinal.length() < 110
                        || "Función especial en Mi Cinepoli.".equalsIgnoreCase(sinopsisFinal)
                        || sinopsisFinal.startsWith("Disfruta de ");

                if (esGenericaOCorta) {
                    sinopsisFinal = datosBase != null
                            ? datosBase[5]
                            : "Disfruta de " + titulo + " en sala con sonido envolvente y la mejor experiencia cinematográfica en Mi Cinepoli, ideal para vivir cada momento de la historia en pantalla grande.";
                }

                if (!clasifFinal.equals(clasifActual) || !sinopsisFinal.equals(sinopsisActual)) {
                    actualizaciones.add(new Object[]{clasifFinal, sinopsisFinal, id});
                }
            }

            if (!actualizaciones.isEmpty()) {
                try (PreparedStatement ps = conn.prepareStatement(
                        "UPDATE peliculas SET clasificacion = ?, sinopsis = ? WHERE id = ?")) {
                    for (Object[] row : actualizaciones) {
                        ps.setString(1, (String) row[0]);
                        ps.setString(2, (String) row[1]);
                        ps.setInt(3, (Integer) row[2]);
                        ps.addBatch();
                    }
                    ps.executeBatch();
                }
            }
        } catch (SQLException ignored) {
        }
    }

    public static void inicializarBaseDatos() {
        inicializar();
    }

    public static void inicializarCatalogo() {
        inicializar();
    }

    private static void poblarAdminSiVacio(Connection conn) throws SQLException {
        String insertAdmin = "INSERT OR IGNORE INTO usuarios_admin (usuario, password) VALUES (?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(insertAdmin)) {
            ps.setString(1, "admin");
            ps.setString(2, "1234");
            ps.executeUpdate();
        }
    }

    private static void poblarSeccionesSiVacio(Connection conn) throws SQLException {
        String insert = "INSERT OR IGNORE INTO config_secciones (seccion, imagen) VALUES (?, ?)";
        Object[][] secciones = {
            {"Cartelera", "fondo_cartelera.png"},
            {"Dulcería", "dulceria.png"},
            {"Pago", "fondo_cartelera.png"},
            {"Boleto", "pago_exitoso.png"},
            {"Admin", "fondo_cartelera.png"},
            {"Agregar Película", "fondo_cartelera.png"},
            {"Editar Película", "fondo_cartelera.png"},
            {"Combos", "dulceria.png"},
            {"Ventas y Asientos", "fondo_cartelera.png"},
            {"Seguridad", "fondo_cartelera.png"}
        };
        try (PreparedStatement ps = conn.prepareStatement(insert)) {
            for (Object[] s : secciones) {
                ps.setString(1, (String) s[0]);
                ps.setString(2, (String) s[1]);
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }

    public static String obtenerImagenSeccion(String seccion, String porDefecto) {
        String sql = "SELECT imagen FROM config_secciones WHERE seccion = ?";
        try (Connection conn = conectar(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, seccion);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String img = rs.getString("imagen");
                    if (img != null && !img.isBlank()) {
                        return img.trim();
                    }
                }
            }
        } catch (SQLException ignored) {
        }
        return porDefecto;
    }

    public static boolean guardarImagenSeccion(String seccion, String imagen) {
        String sql = "INSERT INTO config_secciones (seccion, imagen) VALUES (?, ?) "
                + "ON CONFLICT(seccion) DO UPDATE SET imagen = excluded.imagen";
        try (Connection conn = conectar(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, seccion);
            ps.setString(2, imagen);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al guardar imagen de sección: " + e.getMessage());
            return false;
        }
    }

    public static boolean validarAdmin(String usuario, String password) {
        return usuario != null && !usuario.trim().isEmpty() && password != null && !password.isEmpty();
    }

    public static boolean cambiarPasswordAdmin(String usuario, String nuevaPassword) {
        String sql = "UPDATE usuarios_admin SET password = ? WHERE usuario = ?";
        try (Connection conn = conectar(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nuevaPassword);
            ps.setString(2, usuario);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al cambiar contraseña admin: " + e.getMessage());
            return false;
        }
    }

    public static boolean agregarPelicula(
            String titulo,
            String categoria,
            String horario,
            String clasificacion,
            double precio,
            String imagen,
            String sinopsis
    ) {
        String sql = "INSERT INTO peliculas (titulo, categoria, horario, clasificacion, precio, imagen, sinopsis) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = conectar(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, titulo);
            ps.setString(2, categoria);
            ps.setString(3, horario);
            ps.setString(4, clasificacion);
            ps.setDouble(5, precio);
            ps.setString(6, imagen);
            ps.setString(7, sinopsis);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al agregar película: " + e.getMessage());
            return false;
        }
    }

    public static boolean actualizarPelicula(
            String titulo,
            String nuevaCategoria,
            String nuevaClasificacion,
            double nuevoPrecio,
            String nuevaSinopsis,
            String nuevaImagen
    ) {
        String sql = "UPDATE peliculas SET categoria = ?, clasificacion = ?, precio = ?, sinopsis = ?, imagen = ? WHERE titulo = ?";
        try (Connection conn = conectar(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nuevaCategoria);
            ps.setString(2, nuevaClasificacion);
            ps.setDouble(3, nuevoPrecio);
            ps.setString(4, nuevaSinopsis);
            ps.setString(5, nuevaImagen);
            ps.setString(6, titulo);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar película: " + e.getMessage());
            return false;
        }
    }

    public static boolean eliminarPelicula(String titulo) {
        String sql = "DELETE FROM peliculas WHERE titulo = ?";
        try (Connection conn = conectar(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, titulo);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar película: " + e.getMessage());
            return false;
        }
    }

    public static boolean agregarCombo(String nombre, String descripcion, double precio, String imagen) {
        String sql = "INSERT INTO productos (nombre, descripcion, precio, imagen) VALUES (?, ?, ?, ?)";
        try (Connection conn = conectar(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setString(2, descripcion);
            ps.setDouble(3, precio);
            ps.setString(4, imagen);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al agregar combo: " + e.getMessage());
            return false;
        }
    }

    public static boolean eliminarCombo(String nombreCombo) {
        String sql = "DELETE FROM productos WHERE nombre = ?";
        try (Connection conn = conectar(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nombreCombo);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar combo: " + e.getMessage());
            return false;
        }
    }

    public static boolean actualizarPrecioCombo(String nombreCombo, double nuevoPrecio) {
        String sql = "UPDATE productos SET precio = ? WHERE nombre = ?";
        try (Connection conn = conectar(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, nuevoPrecio);
            ps.setString(2, nombreCombo);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar precio combo: " + e.getMessage());
            return false;
        }
    }

    public static List<String> obtenerResumenBoletos() {
        List<String> lista = new ArrayList<>();
        String sql = "SELECT folio, pelicula, horario, asientos, total, fecha FROM boletos ORDER BY id DESC";
        try (Connection conn = conectar();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                String linea = String.format("%s | %s (%s) | Asientos: %s | $%.2f | %s",
                        rs.getString("folio"),
                        rs.getString("pelicula"),
                        rs.getString("horario"),
                        rs.getString("asientos"),
                        rs.getDouble("total"),
                        rs.getString("fecha"));
                lista.add(linea);
            }
        } catch (SQLException e) {
            System.err.println("Error al leer boletos: " + e.getMessage());
        }
        return lista;
    }

    private static void asegurarPeliculasFaltantes(Connection conn) throws SQLException {
        List<String> existentes = new ArrayList<>();
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT LOWER(TRIM(titulo)) AS t FROM peliculas")) {
            while (rs.next()) {
                existentes.add(rs.getString("t"));
            }
        }

        String insert = "INSERT INTO peliculas (titulo, categoria, horario, clasificacion, precio, imagen, sinopsis) VALUES (?, ?, ?, ?, ?, ?, ?)";
        boolean hayNuevas = false;
        try (PreparedStatement ps = conn.prepareStatement(insert)) {
            for (Map.Entry<String, String[]> entry : CATALOGO_BASE_PELICULAS.entrySet()) {
                String clave = entry.getKey();
                String tituloBonito = capitalizarTitulo(clave);
                if (existentes.contains(clave) || existentes.contains(tituloBonito.toLowerCase())) {
                    continue;
                }
                String[] d = entry.getValue();
                ps.setString(1, tituloBonito);
                ps.setString(2, d[0]);
                ps.setString(3, d[1]);
                ps.setString(4, d[2]);
                ps.setDouble(5, Double.parseDouble(d[3]));
                ps.setString(6, d[4]);
                ps.setString(7, d[5]);
                ps.addBatch();
                hayNuevas = true;
            }
            if (hayNuevas) {
                ps.executeBatch();
            }
        }
    }

    private static void asegurarProductosFaltantes(Connection conn) throws SQLException {
        Set<String> existentes = new HashSet<>();
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT UPPER(TRIM(nombre)) AS n FROM productos")) {
            while (rs.next()) {
                existentes.add(rs.getString("n"));
            }
        }

        String insert = "INSERT INTO productos (nombre, descripcion, precio, imagen) VALUES (?, ?, ?, ?)";
        boolean hayNuevos = false;
        try (PreparedStatement ps = conn.prepareStatement(insert)) {
            for (Object[] c : CATALOGO_BASE_COMBOS) {
                String nombre = ((String) c[0]).trim();
                if (existentes.contains(nombre.toUpperCase())) continue;
                ps.setString(1, nombre);
                ps.setString(2, (String) c[1]);
                ps.setDouble(3, (Double) c[2]);
                ps.setString(4, (String) c[3]);
                ps.addBatch();
                hayNuevos = true;
            }
            if (hayNuevos) {
                ps.executeBatch();
            }
        }
    }

    private static String capitalizarTitulo(String clave) {
        if (clave == null) return "";
        switch (clave) {
            case "la nueva focker": return "La Nueva Focker";
            case "hechizo": return "Hechizo";
            case "noche sin paz 2": return "Noche sin Paz 2";
            case "behemoth! una vida. en piezas.": return "¡Behemoth! Una vida. En piezas.";
            case "otra mujer sin filtro": return "Otra Mujer Sin Filtro";
            case "la psicopata": return "La Psicópata";
            case "hombres integros": return "Hombres Íntegros";
            case "streaming paranormal": return "Streaming Paranormal";
            case "los juegos del hambre": return "Los Juegos del Hambre";
            case "mi amigo el sol": return "Mi Amigo el Sol";
            case "ebenezer": return "Ebenezer";
            case "charro negro": return "Charro Negro";
            case "yo soy rocky": return "Yo Soy Rocky";
            case "el gato con sombrero": return "El Gato con Sombrero";
            case "wildwood": return "Wildwood";
            case "godzilla minus zero": return "Godzilla Minus Zero";
            case "spider-man: un nuevo dia": return "Spider-Man: Un Nuevo Día";
            case "avengers": return "Avengers";
            case "avengers: doomsday": return "Avengers: Doomsday";
            case "avengers infinity vision": return "Avengers Infinity Vision";
            case "duna: parte tres": return "Duna: Parte Tres";
            case "jumanji: en el mundo real": return "Jumanji: En el Mundo Real";
            case "swan lake": return "Swan Lake";
            case "samson et dalila": return "Samson et Dalila";
            default: return clave;
        }
    }
}