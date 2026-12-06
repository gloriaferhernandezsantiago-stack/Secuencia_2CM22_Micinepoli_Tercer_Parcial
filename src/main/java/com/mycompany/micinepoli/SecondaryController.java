package com.mycompany.micinepoli;

import java.io.File;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.Normalizer;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.PasswordField;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.FileChooser;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class SecondaryController {

    private static final String RUTA_IMAGES = "/com/mycompany/micinepoli/images/";
    private static final String IMAGEN_FONDO_CARTELERA = "fondo_cartelera.png";
    private static final String IMAGEN_DULCERIA = "dulceria.png";
    private static final String IMAGEN_PAGO_EXITOSO = "pago_exitoso.png";

    private static final double PRECIO_BOLETO_DEFAULT = 85.0;
    private static final List<String> TIPOS_BOLETO = Arrays.asList("General", "Adulto", "Niños", "VIP");

    @FXML private BorderPane rootPane;
    @FXML private StackPane stackPrincipal;
    @FXML private VBox vistaCartelera;
    @FXML private VBox vistaDulceria;
    @FXML private VBox vistaPago;
    @FXML private VBox vistaTicket;
    @FXML private VBox vistaAdmin;

    @FXML private VBox panelLoginAdmin;
    @FXML private VBox panelMenuAdmin;
    @FXML private StackPane contenedorSubVistasAdmin;
    @FXML private VBox subAdminAgregar;
    @FXML private VBox subAdminEditar;
    @FXML private VBox subAdminCombos;
    @FXML private VBox subAdminVentas;
    @FXML private VBox subAdminSeguridad;

    @FXML private TextField txtUsuarioAdmin;
    @FXML private PasswordField txtPasswordAdmin;

    @FXML private TextField txtNuevoTitulo;
    @FXML private ComboBox<String> cmbNuevaCategoria;
    @FXML private ComboBox<String> cmbNuevaClasificacion;
    @FXML private TextField txtNuevoPrecio;
    @FXML private TextField txtNuevoHorario;
    @FXML private TextField txtNuevaImagen;
    @FXML private TextArea txtNuevaSinopsis;
    @FXML private ImageView imgPreviewNuevaPelicula;

    private String rutaImagenNuevaPelicula = IMAGEN_FONDO_CARTELERA;

    @FXML private ComboBox<String> cmbPeliculaEditar;
    @FXML private ComboBox<String> cmbCategoriaEditar;
    @FXML private ComboBox<String> cmbClasificacionEditar;
    @FXML private TextField txtPrecioPeliculaEditar;
    @FXML private TextField txtImagenPeliculaEditar;
    @FXML private TextArea txtSinopsisPeliculaEditar;

    private String rutaImagenEditarPelicula = IMAGEN_FONDO_CARTELERA;
    private Label lblArchivoEditarPelicula;
    private ImageView imgPreviewEditarPelicula;

    @FXML private ComboBox<String> cmbComboEditar;
    @FXML private TextField txtPrecioComboEditar;

    private TextField txtNuevoNombreCombo;
    private TextField txtNuevaDescCombo;
    private TextField txtNuevoPrecioCombo;
    private String rutaImagenNuevoCombo = IMAGEN_DULCERIA;
    private Label lblArchivoNuevoCombo;
    private ImageView imgPreviewNuevoCombo;

    private String rutaImagenEditarCombo = IMAGEN_DULCERIA;
    private Label lblArchivoEditarCombo;
    private ImageView imgPreviewEditarCombo;

    private VBox seccionAgregarCombo;
    private VBox seccionEditarEliminarCombo;
    private VBox seccionRegistroAsientos;
    private VBox panelMetodosPagoAdmin;
    private VBox barraPreguntaCompra;

    @FXML private PasswordField txtNuevaPasswordAdmin;
    @FXML private ComboBox<String> cmbSeccionImagen;
    @FXML private TextField txtImagenSeccion;
    @FXML private ImageView imgPreviewSeccion;
    @FXML private ListView<String> lstBoletosAdmin;

    @FXML private FlowPane contenedorPeliculas;
    @FXML private FlowPane contenedorCombos;
    @FXML private FlowPane contenedorAsientos;

    @FXML private ImageView imgBannerDulceria;
    @FXML private ImageView imgPagoExitoso;

    @FXML private Label lblPeliculaSeleccionada;
    @FXML private ComboBox<String> cmbHorario;
    @FXML private Label lblResumenAsientos;
    @FXML private Label lblResumenCombos;
    @FXML private Label lblTotalPagar;

    @FXML private RadioButton rbCredito;
    @FXML private RadioButton rbDebito;
    @FXML private RadioButton rbPayPal;
    @FXML private TextField txtTitularTarjeta;
    @FXML private TextField txtNumeroTarjeta;
    @FXML private TextField txtVigencia;
    @FXML private PasswordField txtCvv;
    @FXML private TextField txtCorreoPayPal;

    @FXML private Label lblTicketFolio;
    @FXML private Label lblTicketPelicula;
    @FXML private Label lblTicketHorario;
    @FXML private Label lblTicketAsientos;
    @FXML private Label lblTicketCombos;
    @FXML private Label lblTicketTarjeta;
    @FXML private Label lblTicketTotal;

    private final List<PeliculaItem> todasPeliculas = new ArrayList<>();
    private final List<ComboItem> catalogoCombos = new ArrayList<>();
    private final ObservableList<String> asientosSeleccionados = FXCollections.observableArrayList();
    private final Map<String, String> tipoBoletoPorAsiento = new LinkedHashMap<>();
    private final Map<ComboItem, SimpleIntegerProperty> carritoCombos = new LinkedHashMap<>();
    private final Set<String> asientosOcupados = new HashSet<>(Arrays.asList("D3", "D4", "D5", "D6", "G9", "G10"));

    private static final Map<String, String> ALIAS_IMAGENES = new HashMap<>();
    static {
        ALIAS_IMAGENES.put("godzilla_minus_zero.png", "godzilla.png");
        ALIAS_IMAGENES.put("spiderman_nuevo_dia.png", "spiderman.png");
        ALIAS_IMAGENES.put("avengers_preventa.png", "avengers.png");
        ALIAS_IMAGENES.put("avengers_infinity.png", "avengers_infinity_vision.png");
        ALIAS_IMAGENES.put("duna_tres.png", "duna.png");
        ALIAS_IMAGENES.put("juegos_hambre.png", "los_juegos_del_hambre.png");
        ALIAS_IMAGENES.put("amigo_sol.png", "mi_amigo_el_sol.png");
        ALIAS_IMAGENES.put("nueva_focker.png", "la_nueva_focker.png");
    }

    private PeliculaItem peliculaActual;
    private String categoriaActual = "Todas";
    private boolean adminAutenticado = false;
    private String usuarioAdminActual = "admin";

    public static final class PeliculaItem {
        private final String titulo;
        private final String categoria;
        private final String horarios;
        private final String clasificacion;
        private final double precio;
        private final String imagen;
        private final String sinopsis;

        public PeliculaItem(String titulo, String categoria, String horarios, String clasificacion, double precio, String imagen, String sinopsis) {
            this.titulo = titulo;
            this.categoria = categoria;
            this.horarios = horarios;
            this.clasificacion = clasificacion;
            this.precio = precio;
            this.imagen = imagen;
            this.sinopsis = sinopsis;
        }

        public String titulo() { return titulo; }
        public String categoria() { return categoria; }
        public String horarios() { return horarios; }
        public String clasificacion() { return clasificacion; }
        public double precio() { return precio; }
        public String imagen() { return imagen; }
        public String sinopsis() { return sinopsis; }
    }

    public static final class ComboItem {
        private final String nombre;
        private final String descripcion;
        private final double precio;
        private final String imagen;

        public ComboItem(String nombre, String descripcion, double precio, String imagen) {
            this.nombre = nombre;
            this.descripcion = descripcion;
            this.precio = precio;
            this.imagen = imagen;
        }

        public String nombre() { return nombre; }
        public String descripcion() { return descripcion; }
        public double precio() { return precio; }
        public String imagen() { return imagen; }
    }

    @FXML
    public void initialize() {
        try {
            BaseDatos.inicializar();
        } catch (Exception ignored) {
        }

        adminAutenticado = PrimaryController.abrirAdminDirecto;
        usuarioAdminActual = PrimaryController.usuarioAdminActivo;

        quitarBarraSuperiorCartelera();
        configurarBarraNavegacionPorRol();
        cargarPeliculas();
        cargarCombos();
        configurarControlesAdmin();
        configurarAdjuntarEditarPeliculaAdmin();
        configurarGestionCombosAdmin();
        configurarSeccionRegistroAsientosAdmin();
        ordenarMenuAdmin();
        inicializarAsientos();
        configurarVisualesFijos();
        aplicarFondoAdmin();
        configurarCentradoCartelera();
        mostrarCategoria("Todas");
        actualizarResumen();

        if (adminAutenticado) {
            actualizarEstadoVistaAdmin();
            mostrarVista(vistaAdmin);
        } else {
            mostrarVista(vistaCartelera);
        }
    }

    private void ordenarMenuAdmin() {
        if (panelMenuAdmin == null) return;
        Pane barraBotones = localizarContenedorBotonesAdmin(panelMenuAdmin);
        if (barraBotones == null) return;

        Button b1 = crearBotonAdmin("Agregar Pelicula", "#16a34a", e -> abrirSubAdminAgregar());
        Button b2 = crearBotonAdmin("Editar/Eliminar Pelicula", "#e11d48", e -> abrirSubAdminEditar());
        Button b3 = crearBotonAdmin("Agregar Combos", "#15803d", e -> abrirSubAdminAgregarCombos());
        Button b4 = crearBotonAdmin("Editar/Eliminar Combos", "#be123c", e -> abrirSubAdminEditarEliminarCombos());
        Button b5 = crearBotonAdmin("Editar Metodos de Pago", "#7c3aed", e -> abrirSubAdminMetodosPago());
        Button b6 = crearBotonAdmin("Registro de Ventas", "#2563eb", e -> abrirSubAdminVentas());
        Button b7 = crearBotonAdmin("Registro de Asientos", "#0284c7", e -> abrirSubAdminRegistroAsientos());
        Button b8 = crearBotonAdmin("Contraseñas e imagnes", "#9333ea", e -> abrirSubAdminSeguridad());

        barraBotones.getChildren().clear();
        barraBotones.getChildren().addAll(b1, b2, b3, b4, b5, b6, b7, b8);
    }

    private Button crearBotonAdmin(String texto, String colorHex, javafx.event.EventHandler<javafx.event.ActionEvent> accion) {
        Button btn = new Button(texto);
        btn.setStyle(
                "-fx-background-color: " + colorHex + ";"
                + "-fx-text-fill: white;"
                + "-fx-font-weight: bold;"
                + "-fx-background-radius: 6;"
                + "-fx-cursor: hand;"
        );
        btn.setOnAction(accion);
        return btn;
    }

    private Pane localizarContenedorBotonesAdmin(Node raiz) {
        if (raiz instanceof Pane) {
            Pane p = (Pane) raiz;
            for (Node hijo : p.getChildren()) {
                if (hijo instanceof Button) {
                    String txt = ((Button) hijo).getText();
                    if (txt != null && (
                            txt.toLowerCase().contains("película")
                            || txt.toLowerCase().contains("pelicula")
                            || txt.toLowerCase().contains("peli")
                            || txt.toLowerCase().contains("combos")
                            || txt.toLowerCase().contains("ventas")
                            || txt.toLowerCase().contains("pago")
                    )) {
                        return p;
                    }
                }
            }
            for (Node hijo : p.getChildren()) {
                Pane encontrado = localizarContenedorBotonesAdmin(hijo);
                if (encontrado != null) return encontrado;
            }
        }
        return null;
    }

    private void abrirSubAdminMetodosPago() {
        if (contenedorSubVistasAdmin == null) return;
        ocultarSubVistasAdmin();
        if (panelMetodosPagoAdmin == null) {
            panelMetodosPagoAdmin = new VBox(10);
            panelMetodosPagoAdmin.setPadding(new Insets(14));
            panelMetodosPagoAdmin.setStyle("-fx-background-color: rgba(18, 18, 28, 0.92); -fx-background-radius: 10;");

            Label titulo = new Label("Editar Metodos de Pago");
            titulo.setStyle("-fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 16px;");
            panelMetodosPagoAdmin.getChildren().add(titulo);

            Map<String, Boolean> estados = BaseDatos.obtenerMetodosPago();
            for (Map.Entry<String, Boolean> entry : estados.entrySet()) {
                String metodo = entry.getKey();
                CheckBox chk = new CheckBox(metodo + " habilitado");
                chk.setSelected(entry.getValue());
                chk.setStyle("-fx-text-fill: white; -fx-font-size: 13px;");
                chk.setOnAction(e -> {
                    BaseDatos.guardarMetodoPago(metodo, chk.isSelected());
                    aplicarMetodosPagoEnVistaPago();
                });
                panelMetodosPagoAdmin.getChildren().add(chk);
            }
            contenedorSubVistasAdmin.getChildren().add(panelMetodosPagoAdmin);
        }
        panelMetodosPagoAdmin.setVisible(true);
        panelMetodosPagoAdmin.setManaged(true);
        panelMetodosPagoAdmin.toFront();
    }

    private void aplicarMetodosPagoEnVistaPago() {
        Map<String, Boolean> estados = BaseDatos.obtenerMetodosPago();
        if (rbCredito != null) {
            boolean ok = estados.getOrDefault("Crédito", true);
            rbCredito.setDisable(!ok);
            if (!ok && rbCredito.isSelected() && rbDebito != null) rbDebito.setSelected(true);
        }
        if (rbDebito != null) {
            boolean ok = estados.getOrDefault("Débito", true);
            rbDebito.setDisable(!ok);
        }
        if (rbPayPal != null) {
            boolean ok = estados.getOrDefault("PayPal", true);
            rbPayPal.setDisable(!ok);
        }
    }

    private void configurarAdjuntarEditarPeliculaAdmin() {
        if (subAdminEditar == null) return;
        for (Node n : subAdminEditar.getChildren()) {
            if ("panel-adjuntar-editar-pelicula".equals(n.getId())) {
                return;
            }
        }

        if (txtImagenPeliculaEditar != null) {
            txtImagenPeliculaEditar.setVisible(false);
            txtImagenPeliculaEditar.setManaged(false);
        }

        Button btnAdjuntarEditarPeli = new Button("Adjuntar imagen");
        btnAdjuntarEditarPeli.setStyle(
                "-fx-background-color: #2563eb;"
                + "-fx-text-fill: white;"
                + "-fx-font-weight: bold;"
                + "-fx-background-radius: 6;"
                + "-fx-cursor: hand;"
        );
        btnAdjuntarEditarPeli.setOnAction(e -> adjuntarImagenEditarPelicula());

        lblArchivoEditarPelicula = new Label("Imagen actual");
        lblArchivoEditarPelicula.setStyle("-fx-text-fill: #e4e4e7; -fx-font-size: 12px;");

        imgPreviewEditarPelicula = new ImageView();
        imgPreviewEditarPelicula.setFitWidth(110);
        imgPreviewEditarPelicula.setFitHeight(80);
        imgPreviewEditarPelicula.setPreserveRatio(false);

        HBox filaAdjuntar = new HBox(10, btnAdjuntarEditarPeli, lblArchivoEditarPelicula);
        filaAdjuntar.setAlignment(Pos.CENTER_LEFT);

        VBox cajaEditarImg = new VBox(6, filaAdjuntar, imgPreviewEditarPelicula);
        cajaEditarImg.setId("panel-adjuntar-editar-pelicula");
        cajaEditarImg.setPadding(new Insets(6, 0, 6, 0));

        subAdminEditar.getChildren().add(cajaEditarImg);
        cargarDatosPeliculaSeleccionadaEnEditor();
    }

    private void adjuntarImagenEditarPelicula() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Adjuntar nueva imagen de película");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Imágenes", "*.png", "*.jpg", "*.jpeg")
        );
        File archivo = fileChooser.showOpenDialog(
                rootPane != null && rootPane.getScene() != null ? rootPane.getScene().getWindow() : null
        );
        if (archivo != null) {
            rutaImagenEditarPelicula = archivo.toURI().toString();
            if (txtImagenPeliculaEditar != null) {
                txtImagenPeliculaEditar.setText(rutaImagenEditarPelicula);
            }
            if (lblArchivoEditarPelicula != null) {
                lblArchivoEditarPelicula.setText(archivo.getName());
            }
            if (imgPreviewEditarPelicula != null) {
                imgPreviewEditarPelicula.setImage(new Image(rutaImagenEditarPelicula, false));
            }
        }
    }

    private void configurarSeccionRegistroAsientosAdmin() {
        if (contenedorSubVistasAdmin == null || seccionRegistroAsientos != null) return;

        seccionRegistroAsientos = new VBox(10);
        seccionRegistroAsientos.setId("sub-admin-registro-asientos");
        seccionRegistroAsientos.setPadding(new Insets(14));
        seccionRegistroAsientos.setStyle(
                "-fx-background-color: rgba(18, 18, 28, 0.88);"
                + "-fx-background-radius: 10;"
        );

        Label lblTitulo = new Label("Registro de Asientos");
        lblTitulo.setStyle("-fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 16px;");

        Label lblDetalleAsientos = new Label();
        lblDetalleAsientos.setWrapText(true);
        lblDetalleAsientos.setStyle("-fx-text-fill: #e4e4e7; -fx-font-size: 13px;");

        Button btnRefrescar = new Button("Actualizar registro de asientos");
        btnRefrescar.setStyle(
                "-fx-background-color: #2563eb;"
                + "-fx-text-fill: white;"
                + "-fx-font-weight: bold;"
                + "-fx-background-radius: 6;"
                + "-fx-cursor: hand;"
        );
        btnRefrescar.setOnAction(e -> refrescarTextoRegistroAsientos(lblDetalleAsientos));

        Button btnLiberar = new Button("Limpiar asientos ocupados");
        btnLiberar.setStyle(
                "-fx-background-color: #e11d48;"
                + "-fx-text-fill: white;"
                + "-fx-font-weight: bold;"
                + "-fx-background-radius: 6;"
                + "-fx-cursor: hand;"
        );
        btnLiberar.setOnAction(e -> {
            limpiarAsientosAdmin();
            refrescarTextoRegistroAsientos(lblDetalleAsientos);
        });

        refrescarTextoRegistroAsientos(lblDetalleAsientos);

        HBox filaAcciones = new HBox(10, btnRefrescar, btnLiberar);
        seccionRegistroAsientos.getChildren().addAll(lblTitulo, lblDetalleAsientos, filaAcciones);
        seccionRegistroAsientos.setVisible(false);
        seccionRegistroAsientos.setManaged(false);

        contenedorSubVistasAdmin.getChildren().add(seccionRegistroAsientos);
    }

    private void refrescarTextoRegistroAsientos(Label lbl) {
        if (lbl == null) return;
        List<String> ordenados = new ArrayList<>(asientosOcupados);
        ordenados.sort(String::compareTo);
        String ocupadosTxt = ordenados.isEmpty() ? "Ninguno" : String.join(", ", ordenados);
        String selTxt = asientosSeleccionados.isEmpty() ? "Ninguno" : String.join(", ", asientosSeleccionados);
        lbl.setText("Asientos ocupados (" + ordenados.size() + "): " + ocupadosTxt
                + "\nAsientos seleccionados actualmente: " + selTxt);
    }

    @FXML
    public void abrirSubAdminAgregarCombos() {
        ordenarMenuAdmin();
        configurarGestionCombosAdmin();
        refrescarCombosAdmin();
        if (seccionAgregarCombo != null && seccionEditarEliminarCombo != null) {
            seccionAgregarCombo.setVisible(true);
            seccionAgregarCombo.setManaged(true);
            seccionEditarEliminarCombo.setVisible(false);
            seccionEditarEliminarCombo.setManaged(false);
        }
        mostrarSubVistaAdmin(subAdminCombos);
    }

    @FXML
    public void abrirSubAdminEditarEliminarCombos() {
        ordenarMenuAdmin();
        configurarGestionCombosAdmin();
        refrescarCombosAdmin();
        if (seccionAgregarCombo != null && seccionEditarEliminarCombo != null) {
            seccionAgregarCombo.setVisible(false);
            seccionAgregarCombo.setManaged(false);
            seccionEditarEliminarCombo.setVisible(true);
            seccionEditarEliminarCombo.setManaged(true);
        }
        mostrarSubVistaAdmin(subAdminCombos);
    }

    @FXML
    public void abrirSubAdminRegistroAsientos() {
        ordenarMenuAdmin();
        configurarSeccionRegistroAsientosAdmin();
        ocultarSubVistasAdmin();
        if (seccionRegistroAsientos != null) {
            for (Node n : seccionRegistroAsientos.getChildren()) {
                if (n instanceof Label && ((Label) n).getText().contains("Asientos ocupados")) {
                    refrescarTextoRegistroAsientos((Label) n);
                }
            }
            seccionRegistroAsientos.setVisible(true);
            seccionRegistroAsientos.setManaged(true);
            seccionRegistroAsientos.toFront();
        }
    }

    private void configurarGestionCombosAdmin() {
        if (subAdminCombos == null) return;

        if (seccionAgregarCombo == null || seccionEditarEliminarCombo == null) {
            seccionEditarEliminarCombo = new VBox(8);
            seccionEditarEliminarCombo.setId("seccion-editar-eliminar-combo");

            List<Node> originales = new ArrayList<>(subAdminCombos.getChildren());
            for (Node n : originales) {
                if (!"panel-gestion-combos-extra".equals(n.getId())) {
                    seccionEditarEliminarCombo.getChildren().add(n);
                }
            }

            Button btnAdjuntarEditarCombo = new Button("Adjuntar imagen");
            btnAdjuntarEditarCombo.setStyle(
                    "-fx-background-color: #2563eb;"
                    + "-fx-text-fill: white;"
                    + "-fx-font-weight: bold;"
                    + "-fx-background-radius: 6;"
                    + "-fx-cursor: hand;"
            );
            btnAdjuntarEditarCombo.setOnAction(e -> adjuntarImagenEditarCombo());

            lblArchivoEditarCombo = new Label("Imagen actual del combo");
            lblArchivoEditarCombo.setStyle("-fx-text-fill: #e4e4e7; -fx-font-size: 12px;");

            imgPreviewEditarCombo = new ImageView();
            imgPreviewEditarCombo.setFitWidth(110);
            imgPreviewEditarCombo.setFitHeight(80);
            imgPreviewEditarCombo.setPreserveRatio(false);

            HBox filaAdjuntarCombo = new HBox(10, btnAdjuntarEditarCombo, lblArchivoEditarCombo);
            filaAdjuntarCombo.setAlignment(Pos.CENTER_LEFT);

            Button btnEliminarEnEdicion = new Button("Eliminar combo");
            btnEliminarEnEdicion.setStyle(
                    "-fx-background-color: #e11d48;"
                    + "-fx-text-fill: white;"
                    + "-fx-font-weight: bold;"
                    + "-fx-padding: 8 16;"
                    + "-fx-background-radius: 6;"
                    + "-fx-cursor: hand;"
            );
            btnEliminarEnEdicion.setOnAction(e -> eliminarComboAdmin());

            for (Node n : seccionEditarEliminarCombo.getChildren()) {
                if (n instanceof HBox && txtPrecioComboEditar != null && ((HBox) n).getChildren().contains(txtPrecioComboEditar)) {
                    ((HBox) n).getChildren().add(btnEliminarEnEdicion);
                    break;
                }
            }

            seccionEditarEliminarCombo.getChildren().addAll(filaAdjuntarCombo, imgPreviewEditarCombo);

            if (cmbComboEditar != null) {
                cmbComboEditar.setOnAction(e -> cargarImagenComboSeleccionadoEnEditor());
                cargarImagenComboSeleccionadoEnEditor();
            }
        }

        subAdminCombos.getChildren().removeIf(n ->
                "panel-gestion-combos-extra".equals(n.getId())
                || "seccion-editar-eliminar-combo".equals(n.getId())
        );

        txtNuevoNombreCombo = new TextField();
        txtNuevoNombreCombo.setPromptText("Nombre del nuevo combo");

        txtNuevaDescCombo = new TextField();
        txtNuevaDescCombo.setPromptText("Descripción del combo");

        txtNuevoPrecioCombo = new TextField();
        txtNuevoPrecioCombo.setPromptText("Precio (ej. 160)");

        Button btnAdjuntarCombo = new Button("Adjuntar imagen");
        btnAdjuntarCombo.setStyle(
                "-fx-background-color: #2563eb;"
                + "-fx-text-fill: white;"
                + "-fx-font-weight: bold;"
                + "-fx-background-radius: 6;"
                + "-fx-cursor: hand;"
        );
        btnAdjuntarCombo.setOnAction(e -> adjuntarImagenNuevoCombo());

        lblArchivoNuevoCombo = new Label("Sin imagen adjunta");
        lblArchivoNuevoCombo.setStyle("-fx-text-fill: #e4e4e7; -fx-font-size: 12px;");

        imgPreviewNuevoCombo = new ImageView();
        imgPreviewNuevoCombo.setFitWidth(110);
        imgPreviewNuevoCombo.setFitHeight(80);
        imgPreviewNuevoCombo.setPreserveRatio(false);

        HBox filaImagenCombo = new HBox(10, btnAdjuntarCombo, lblArchivoNuevoCombo);
        filaImagenCombo.setAlignment(Pos.CENTER_LEFT);

        Button btnAgregarCombo = new Button("Guardar combo");
        btnAgregarCombo.setStyle(
                "-fx-background-color: #16a34a;"
                + "-fx-text-fill: white;"
                + "-fx-font-weight: bold;"
                + "-fx-padding: 8 18;"
                + "-fx-background-radius: 6;"
                + "-fx-cursor: hand;"
        );
        btnAgregarCombo.setOnAction(e -> agregarComboAdmin());

        seccionAgregarCombo = new VBox(8);
        seccionAgregarCombo.setId("panel-gestion-combos-extra");
        seccionAgregarCombo.setPadding(new Insets(10, 0, 0, 0));

        Label lblSub = new Label("Agregar Combos");
        lblSub.setStyle("-fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px;");

        seccionAgregarCombo.getChildren().addAll(
                lblSub,
                txtNuevoNombreCombo,
                txtNuevaDescCombo,
                txtNuevoPrecioCombo,
                filaImagenCombo,
                imgPreviewNuevoCombo,
                btnAgregarCombo
        );

        subAdminCombos.getChildren().addAll(seccionAgregarCombo, seccionEditarEliminarCombo);

        boolean mostrarAgregar = seccionEditarEliminarCombo == null || !seccionEditarEliminarCombo.isVisible();
        seccionAgregarCombo.setVisible(mostrarAgregar);
        seccionAgregarCombo.setManaged(mostrarAgregar);
        seccionEditarEliminarCombo.setVisible(!mostrarAgregar);
        seccionEditarEliminarCombo.setManaged(!mostrarAgregar);
    }

    private void cargarImagenComboSeleccionadoEnEditor() {
        String nombreSel = cmbComboEditar != null ? cmbComboEditar.getValue() : null;
        if (nombreSel == null) return;
        for (ComboItem c : catalogoCombos) {
            if (c.nombre().equals(nombreSel)) {
                rutaImagenEditarCombo = c.imagen();
                if (lblArchivoEditarCombo != null) {
                    lblArchivoEditarCombo.setText(c.imagen());
                }
                if (imgPreviewEditarCombo != null) {
                    imgPreviewEditarCombo.setImage(cargarImagenRecurso(c.imagen()));
                }
                break;
            }
        }
    }

    private void adjuntarImagenEditarCombo() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Adjuntar nueva imagen de combo");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Imágenes", "*.png", "*.jpg", "*.jpeg")
        );
        File archivo = fileChooser.showOpenDialog(
                rootPane != null && rootPane.getScene() != null ? rootPane.getScene().getWindow() : null
        );
        if (archivo != null) {
            rutaImagenEditarCombo = archivo.toURI().toString();
            if (lblArchivoEditarCombo != null) {
                lblArchivoEditarCombo.setText(archivo.getName());
            }
            if (imgPreviewEditarCombo != null) {
                imgPreviewEditarCombo.setImage(new Image(rutaImagenEditarCombo, false));
            }
        }
    }

    private void adjuntarImagenNuevoCombo() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Adjuntar imagen de combo");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Imágenes", "*.png", "*.jpg", "*.jpeg")
        );
        File archivo = fileChooser.showOpenDialog(
                rootPane != null && rootPane.getScene() != null ? rootPane.getScene().getWindow() : null
        );
        if (archivo != null) {
            rutaImagenNuevoCombo = archivo.toURI().toString();
            if (lblArchivoNuevoCombo != null) {
                lblArchivoNuevoCombo.setText(archivo.getName());
            }
            if (imgPreviewNuevoCombo != null) {
                imgPreviewNuevoCombo.setImage(new Image(rutaImagenNuevoCombo, false));
            }
        }
    }

    @FXML
    public void agregarComboAdmin() {
        String nombre = txtNuevoNombreCombo != null ? txtNuevoNombreCombo.getText().trim() : "";
        String desc = (txtNuevaDescCombo != null && !txtNuevaDescCombo.getText().trim().isBlank())
                ? txtNuevaDescCombo.getText().trim() : "Combo especial Mi Cinepoli.";
        String img = (rutaImagenNuevoCombo != null && !rutaImagenNuevoCombo.isBlank())
                ? rutaImagenNuevoCombo : IMAGEN_DULCERIA;

        if (nombre.isEmpty()) {
            mostrarAlerta("Campo requerido", "Escribe el nombre del combo.");
            return;
        }

        double precio;
        try {
            precio = Double.parseDouble(txtNuevoPrecioCombo != null ? txtNuevoPrecioCombo.getText().trim() : "");
            if (precio <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            mostrarAlerta("Precio inválido", "Ingresa un precio válido mayor a 0.");
            return;
        }

        if (BaseDatos.agregarCombo(nombre.toUpperCase(), desc, precio, img)) {
            if (txtNuevoNombreCombo != null) txtNuevoNombreCombo.clear();
            if (txtNuevaDescCombo != null) txtNuevaDescCombo.clear();
            if (txtNuevoPrecioCombo != null) txtNuevoPrecioCombo.clear();
            rutaImagenNuevoCombo = IMAGEN_DULCERIA;
            if (lblArchivoNuevoCombo != null) lblArchivoNuevoCombo.setText("Sin imagen adjunta");
            if (imgPreviewNuevoCombo != null) imgPreviewNuevoCombo.setImage(null);

            cargarCombos();
            refrescarCombosAdmin();
            actualizarResumen();
            mostrarAlerta("Combo agregado", "Se agregó \"" + nombre.toUpperCase() + "\" a Dulcería.");
        }
    }

    @FXML
    public void eliminarComboAdmin() {
        String nombreCombo = cmbComboEditar != null ? cmbComboEditar.getValue() : null;
        if (nombreCombo == null || nombreCombo.isBlank()) {
            mostrarAlerta("Sin selección", "Selecciona un combo para eliminar.");
            return;
        }

        if (BaseDatos.eliminarCombo(nombreCombo)) {
            cargarCombos();
            refrescarCombosAdmin();
            actualizarResumen();
            mostrarAlerta("Combo eliminado", "Se eliminó \"" + nombreCombo + "\".");
        }
    }

    private void configurarBarraNavegacionPorRol() {
        if (rootPane == null || !(rootPane.getTop() instanceof Pane)) {
            return;
        }
        Pane topPane = (Pane) rootPane.getTop();
        boolean esAdmin = adminAutenticado || "ADMIN".equalsIgnoreCase(PrimaryController.modoAccesoSolicitado);

        for (Node n : topPane.getChildren()) {
            if (n instanceof Button) {
                Button b = (Button) n;
                String texto = b.getText() != null ? b.getText().trim() : "";
                if ("Admin".equalsIgnoreCase(texto)) {
                    b.setVisible(esAdmin);
                    b.setManaged(esAdmin);
                }
            }
        }

        boolean yaTieneInicio = topPane.getChildren().stream()
                .anyMatch(n -> "btn-volver-inicio".equals(n.getId()));

        if (!yaTieneInicio) {
            Button btnInicio = new Button("Inicio");
            btnInicio.setId("btn-volver-inicio");
            btnInicio.setStyle(
                    "-fx-background-color: #2563eb;"
                    + "-fx-text-fill: white;"
                    + "-fx-font-weight: bold;"
                    + "-fx-background-radius: 6;"
                    + "-fx-cursor: hand;"
            );
            btnInicio.setOnAction(e -> volverAInicioRoles());
            topPane.getChildren().add(btnInicio);
        }
    }

    @FXML
    public void volverAInicioRoles() {
        adminAutenticado = false;
        PrimaryController.abrirAdminDirecto = false;
        PrimaryController.modoAccesoSolicitado = "USUARIO";
        try {
            App.setRoot("primary");
        } catch (Exception ignored) {
        }
    }

    @FXML
    public void adjuntarImagenNuevaPelicula() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Adjuntar imagen de película");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Imágenes", "*.png", "*.jpg", "*.jpeg")
        );
        File archivo = fileChooser.showOpenDialog(
                rootPane != null && rootPane.getScene() != null ? rootPane.getScene().getWindow() : null
        );
        if (archivo != null) {
            rutaImagenNuevaPelicula = archivo.toURI().toString();
            if (txtNuevaImagen != null) {
                txtNuevaImagen.setText(rutaImagenNuevaPelicula);
            }
            if (imgPreviewNuevaPelicula != null) {
                imgPreviewNuevaPelicula.setImage(new Image(rutaImagenNuevaPelicula, false));
            }
        }
    }

    private void configurarControlesAdmin() {
        ObservableList<String> cats = FXCollections.observableArrayList("Estrenos", "Todas", "Preventa");
        ObservableList<String> clasifs = FXCollections.observableArrayList("AA", "A", "B", "B15", "C");

        if (cmbNuevaCategoria != null) {
            cmbNuevaCategoria.setItems(cats);
            cmbNuevaCategoria.getSelectionModel().select("Estrenos");
        }
        if (cmbNuevaClasificacion != null) {
            cmbNuevaClasificacion.setItems(clasifs);
            cmbNuevaClasificacion.getSelectionModel().select("B");
        }
        if (txtNuevaImagen != null) {
            txtNuevaImagen.setVisible(false);
            txtNuevaImagen.setManaged(false);
            if (imgPreviewNuevaPelicula != null) {
                txtNuevaImagen.textProperty().addListener((obs, oldVal, newVal) ->
                        imgPreviewNuevaPelicula.setImage(cargarImagenRecurso(newVal)));
            }
        }
        if (cmbCategoriaEditar != null) {
            cmbCategoriaEditar.setItems(FXCollections.observableArrayList("Estrenos", "Todas", "Preventa"));
            cmbCategoriaEditar.getSelectionModel().select("Todas");
        }
        if (cmbClasificacionEditar != null) {
            cmbClasificacionEditar.setItems(FXCollections.observableArrayList("AA", "A", "B", "B15", "C"));
            cmbClasificacionEditar.getSelectionModel().select("B");
        }
        if (cmbPeliculaEditar != null) {
            cmbPeliculaEditar.setOnAction(e -> cargarDatosPeliculaSeleccionadaEnEditor());
        }
        if (cmbSeccionImagen != null) {
            cmbSeccionImagen.setItems(FXCollections.observableArrayList(
                    "Cartelera", "Dulcería", "Pago", "Boleto", "Admin"
            ));
            cmbSeccionImagen.setOnAction(e -> cargarImagenSeccionSeleccionada());
            cmbSeccionImagen.getSelectionModel().selectFirst();
            cargarImagenSeccionSeleccionada();
        }
        refrescarCombosAdmin();
    }

    private void cargarImagenSeccionSeleccionada() {
        String sec = cmbSeccionImagen != null ? cmbSeccionImagen.getValue() : null;
        if (sec == null) return;
        String imgNombre = BaseDatos.obtenerImagenSeccion(sec, IMAGEN_FONDO_CARTELERA);
        if (txtImagenSeccion != null) {
            txtImagenSeccion.setText(imgNombre);
        }
        if (imgPreviewSeccion != null) {
            imgPreviewSeccion.setImage(cargarImagenRecurso(imgNombre));
        }
    }

    @FXML
    public void guardarImagenSeccionAdmin() {
        String sec = cmbSeccionImagen != null ? cmbSeccionImagen.getValue() : null;
        String imgNombre = txtImagenSeccion != null ? txtImagenSeccion.getText().trim() : "";
        if (sec == null || imgNombre.isEmpty()) {
            mostrarAlerta("Dato faltante", "Selecciona una sección y escribe el nombre de la imagen.");
            return;
        }
        if (BaseDatos.guardarImagenSeccion(sec, imgNombre)) {
            configurarVisualesFijos();
            aplicarFondoAdmin();
            cargarImagenSeccionSeleccionada();
            mostrarAlerta("Imagen guardada", "Se actualizó la imagen de \"" + sec + "\".");
        }
    }

    private void aplicarFondoAdmin() {
        if (vistaAdmin == null) return;
        String imgAdmin = BaseDatos.obtenerImagenSeccion("Admin", IMAGEN_FONDO_CARTELERA);
        URL url = getClass().getResource(RUTA_IMAGES + imgAdmin);
        if (url != null) {
            vistaAdmin.setStyle(
                    "-fx-background-image: url('" + url.toExternalForm() + "');"
                    + "-fx-background-size: cover;"
                    + "-fx-background-position: center center;"
                    + "-fx-background-repeat: no-repeat;"
            );
        }
        if (panelLoginAdmin != null) {
            panelLoginAdmin.setStyle("-fx-background-color: rgba(11, 13, 19, 0.55);");
        }
    }

    private void cargarDatosPeliculaSeleccionadaEnEditor() {
        String tituloSel = cmbPeliculaEditar != null ? cmbPeliculaEditar.getValue() : null;
        if (tituloSel == null) return;
        for (PeliculaItem p : todasPeliculas) {
            if (p.titulo().equals(tituloSel)) {
                rutaImagenEditarPelicula = p.imagen();
                if (cmbCategoriaEditar != null) cmbCategoriaEditar.setValue(p.categoria());
                if (cmbClasificacionEditar != null) cmbClasificacionEditar.setValue(p.clasificacion());
                if (txtPrecioPeliculaEditar != null) txtPrecioPeliculaEditar.setText(String.format("%.0f", p.precio()));
                if (txtImagenPeliculaEditar != null) txtImagenPeliculaEditar.setText(p.imagen());
                if (lblArchivoEditarPelicula != null) lblArchivoEditarPelicula.setText(p.imagen());
                if (imgPreviewEditarPelicula != null) imgPreviewEditarPelicula.setImage(cargarImagenRecurso(p.imagen()));
                if (txtSinopsisPeliculaEditar != null) txtSinopsisPeliculaEditar.setText(p.sinopsis());
                break;
            }
        }
    }

    private void refrescarCombosAdmin() {
        if (cmbPeliculaEditar != null) {
            String anterior = cmbPeliculaEditar.getValue();
            List<String> titulos = new ArrayList<>();
            for (PeliculaItem p : todasPeliculas) {
                titulos.add(p.titulo());
            }
            cmbPeliculaEditar.setItems(FXCollections.observableArrayList(titulos));
            if (anterior != null && titulos.contains(anterior)) {
                cmbPeliculaEditar.setValue(anterior);
            } else if (!titulos.isEmpty()) {
                cmbPeliculaEditar.getSelectionModel().selectFirst();
            }
            cargarDatosPeliculaSeleccionadaEnEditor();
        }
        if (cmbComboEditar != null) {
            String anteriorCombo = cmbComboEditar.getValue();
            List<String> nombresCombos = new ArrayList<>();
            for (ComboItem c : catalogoCombos) {
                nombresCombos.add(c.nombre());
            }
            cmbComboEditar.setItems(FXCollections.observableArrayList(nombresCombos));
            if (anteriorCombo != null && nombresCombos.contains(anteriorCombo)) {
                cmbComboEditar.setValue(anteriorCombo);
            } else if (!nombresCombos.isEmpty()) {
                cmbComboEditar.getSelectionModel().selectFirst();
            }
            cargarImagenComboSeleccionadoEnEditor();
        }
        if (lstBoletosAdmin != null) {
            lstBoletosAdmin.setItems(FXCollections.observableArrayList(BaseDatos.obtenerResumenBoletos()));
        }
    }

    @FXML
    public void irAAdmin() {
        if (!adminAutenticado && !"ADMIN".equalsIgnoreCase(PrimaryController.modoAccesoSolicitado)) {
            return;
        }
        ordenarMenuAdmin();
        aplicarFondoAdmin();
        actualizarEstadoVistaAdmin();
        mostrarVista(vistaAdmin);
    }

    private void actualizarEstadoVistaAdmin() {
        if (panelLoginAdmin != null) {
            panelLoginAdmin.setVisible(!adminAutenticado);
            panelLoginAdmin.setManaged(!adminAutenticado);
        }
        if (panelMenuAdmin != null) {
            panelMenuAdmin.setVisible(adminAutenticado);
            panelMenuAdmin.setManaged(adminAutenticado);
        }
        if (adminAutenticado) {
            ordenarMenuAdmin();
            configurarAdjuntarEditarPeliculaAdmin();
            configurarGestionCombosAdmin();
            configurarSeccionRegistroAsientosAdmin();
            refrescarCombosAdmin();
            mostrarSubVistaAdmin(subAdminAgregar);
        }
    }

    private void ocultarSubVistasAdmin() {
        List<VBox> subs = Arrays.asList(
                subAdminAgregar, subAdminEditar, subAdminCombos,
                subAdminVentas, subAdminSeguridad, panelMetodosPagoAdmin
        );
        for (VBox v : subs) {
            if (v != null) {
                v.setVisible(false);
                v.setManaged(false);
            }
        }
        if (seccionRegistroAsientos != null) {
            seccionRegistroAsientos.setVisible(false);
            seccionRegistroAsientos.setManaged(false);
        }
    }

    private void mostrarSubVistaAdmin(VBox subActiva) {
        ocultarSubVistasAdmin();
        if (subActiva != null) {
            subActiva.setVisible(true);
            subActiva.setManaged(true);
            subActiva.toFront();
        }
    }

    @FXML public void abrirSubAdminAgregar() { mostrarSubVistaAdmin(subAdminAgregar); }
    @FXML public void abrirSubAdminEditar() { configurarAdjuntarEditarPeliculaAdmin(); refrescarCombosAdmin(); mostrarSubVistaAdmin(subAdminEditar); }
    @FXML public void abrirSubAdminCombos() { abrirSubAdminAgregarCombos(); }
    @FXML public void abrirSubAdminVentas() { refrescarCombosAdmin(); mostrarSubVistaAdmin(subAdminVentas); }
    @FXML public void abrirSubAdminSeguridad() { cargarImagenSeccionSeleccionada(); mostrarSubVistaAdmin(subAdminSeguridad); }

    @FXML
    public void iniciarSesionAdmin() {
        String user = txtUsuarioAdmin != null ? txtUsuarioAdmin.getText().trim() : "";
        String pass = txtPasswordAdmin != null ? txtPasswordAdmin.getText() : "";
        if (user.isEmpty() || pass.isEmpty()) {
            mostrarAlerta("Campos incompletos", "Ingresa usuario y contraseña.");
            return;
        }
        usuarioAdminActual = user;
        adminAutenticado = true;
        PrimaryController.abrirAdminDirecto = true;
        PrimaryController.usuarioAdminActivo = usuarioAdminActual;
        PrimaryController.modoAccesoSolicitado = "ADMIN";

        if (txtPasswordAdmin != null) {
            txtPasswordAdmin.clear();
        }
        configurarBarraNavegacionPorRol();
        ordenarMenuAdmin();
        actualizarEstadoVistaAdmin();
        mostrarVista(vistaAdmin);
    }

    @FXML
    public void cerrarSesionAdmin() {
        volverAInicioRoles();
    }

    @FXML
    public void agregarPeliculaAdmin() {
        String titulo = txtNuevoTitulo != null ? txtNuevoTitulo.getText().trim() : "";
        String categoria = (cmbNuevaCategoria != null && cmbNuevaCategoria.getValue() != null)
                ? cmbNuevaCategoria.getValue() : "Estrenos";
        String clasif = (cmbNuevaClasificacion != null && cmbNuevaClasificacion.getValue() != null)
                ? cmbNuevaClasificacion.getValue() : "B";
        String horario = (txtNuevoHorario != null && !txtNuevoHorario.getText().trim().isBlank())
                ? txtNuevoHorario.getText().trim() : "16:00 / 19:00 / 21:30";
        String imagen = (rutaImagenNuevaPelicula != null && !rutaImagenNuevaPelicula.isBlank())
                ? rutaImagenNuevaPelicula : IMAGEN_FONDO_CARTELERA;
        String sinopsis = (txtNuevaSinopsis != null && !txtNuevaSinopsis.getText().trim().isBlank())
                ? txtNuevaSinopsis.getText().trim() : "Disfruta de esta película en sala con la mejor experiencia en Mi Cinepoli.";

        if (titulo.isEmpty()) {
            mostrarAlerta("Campo requerido", "Escribe el título de la película.");
            return;
        }

        double precio;
        try {
            precio = Double.parseDouble(txtNuevoPrecio != null ? txtNuevoPrecio.getText().trim() : "");
            if (precio <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            mostrarAlerta("Precio inválido", "Ingresa un precio válido mayor a 0.");
            return;
        }

        if (BaseDatos.agregarPelicula(titulo, categoria, horario, clasif, precio, imagen, sinopsis)) {
            if (txtNuevoTitulo != null) txtNuevoTitulo.clear();
            if (txtNuevoPrecio != null) txtNuevoPrecio.clear();
            if (txtNuevoHorario != null) txtNuevoHorario.clear();
            if (txtNuevaImagen != null) txtNuevaImagen.clear();
            if (txtNuevaSinopsis != null) txtNuevaSinopsis.clear();
            rutaImagenNuevaPelicula = IMAGEN_FONDO_CARTELERA;
            if (imgPreviewNuevaPelicula != null) imgPreviewNuevaPelicula.setImage(null);

            cargarPeliculas();
            mostrarCategoria(categoriaActual);
            refrescarCombosAdmin();
            mostrarAlerta("Película agregada", "Se agregó \"" + titulo + "\" a la cartelera.");
        }
    }

    @FXML
    public void guardarCambiosPeliculaAdmin() {
        String titulo = cmbPeliculaEditar != null ? cmbPeliculaEditar.getValue() : null;
        String categoria = (cmbCategoriaEditar != null && cmbCategoriaEditar.getValue() != null)
                ? cmbCategoriaEditar.getValue() : "Todas";
        String clasif = (cmbClasificacionEditar != null && cmbClasificacionEditar.getValue() != null)
                ? cmbClasificacionEditar.getValue() : "B";
        String imagen = (rutaImagenEditarPelicula != null && !rutaImagenEditarPelicula.isBlank())
                ? rutaImagenEditarPelicula
                : ((txtImagenPeliculaEditar != null && !txtImagenPeliculaEditar.getText().trim().isBlank())
                        ? txtImagenPeliculaEditar.getText().trim() : IMAGEN_FONDO_CARTELERA);
        String sinopsis = (txtSinopsisPeliculaEditar != null && !txtSinopsisPeliculaEditar.getText().trim().isBlank())
                ? txtSinopsisPeliculaEditar.getText().trim() : "Disfruta de esta película en sala en Mi Cinepoli.";

        if (titulo == null || titulo.isBlank()) return;

        double precio;
        try {
            precio = Double.parseDouble(txtPrecioPeliculaEditar != null ? txtPrecioPeliculaEditar.getText().trim() : "");
            if (precio <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            mostrarAlerta("Precio inválido", "Ingresa un precio válido mayor a 0.");
            return;
        }

        if (BaseDatos.actualizarPelicula(titulo, categoria, clasif, precio, sinopsis, imagen)) {
            cargarPeliculas();
            mostrarCategoria(categoriaActual);
            refrescarCombosAdmin();
            mostrarAlerta("Actualizado", "Se actualizó \"" + titulo + "\".");
        }
    }

    @FXML
    public void eliminarPeliculaAdmin() {
        String titulo = cmbPeliculaEditar != null ? cmbPeliculaEditar.getValue() : null;
        if (titulo == null || titulo.isBlank()) return;

        if (BaseDatos.eliminarPelicula(titulo)) {
            if (peliculaActual != null && peliculaActual.titulo().equals(titulo)) {
                peliculaActual = null;
            }
            cargarPeliculas();
            mostrarCategoria(categoriaActual);
            refrescarCombosAdmin();
            mostrarAlerta("Eliminada", "Se eliminó \"" + titulo + "\".");
        }
    }

    @FXML
    public void actualizarPrecioComboAdmin() {
        String nombreCombo = cmbComboEditar != null ? cmbComboEditar.getValue() : null;
        if (nombreCombo == null || nombreCombo.isBlank()) return;

        double precio;
        try {
            precio = Double.parseDouble(txtPrecioComboEditar != null ? txtPrecioComboEditar.getText().trim() : "");
            if (precio <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            mostrarAlerta("Precio inválido", "Ingresa un precio válido mayor a 0.");
            return;
        }

        if (BaseDatos.actualizarPrecioCombo(nombreCombo, precio)) {
            if (txtPrecioComboEditar != null) txtPrecioComboEditar.clear();
            cargarCombos();
            actualizarResumen();
            refrescarCombosAdmin();
            mostrarAlerta("Combo actualizado", "Nuevo precio de " + nombreCombo + ": $" + String.format("%.2f", precio));
        }
    }

    @FXML
    public void cambiarPasswordAdminAction() {
        String nuevaPass = txtNuevaPasswordAdmin != null ? txtNuevaPasswordAdmin.getText() : "";
        if (BaseDatos.cambiarPasswordAdmin(usuarioAdminActual, nuevaPass)) {
            if (txtNuevaPasswordAdmin != null) txtNuevaPasswordAdmin.clear();
            mostrarAlerta("Contraseña actualizada", "La contraseña se actualizó.");
        }
    }

    @FXML
    public void limpiarAsientosAdmin() {
        asientosOcupados.clear();
        asientosSeleccionados.clear();
        tipoBoletoPorAsiento.clear();
        inicializarAsientos();
        actualizarResumen();
        mostrarAlerta("Asientos liberados", "Se limpiaron los asientos ocupados.");
    }

    private void configurarCentradoCartelera() {
        if (vistaCartelera != null) {
            vistaCartelera.setAlignment(Pos.TOP_CENTER);
        }
        if (contenedorPeliculas != null) {
            contenedorPeliculas.setAlignment(Pos.TOP_CENTER);
            contenedorPeliculas.setHgap(18);
            contenedorPeliculas.setVgap(18);
            contenedorPeliculas.setPadding(new Insets(12, 24, 24, 24));
            contenedorPeliculas.setMaxWidth(Double.MAX_VALUE);

            if (rootPane != null) {
                contenedorPeliculas.prefWrapLengthProperty().bind(rootPane.widthProperty().subtract(60));
            }
        }
    }

    private void quitarBarraSuperiorCartelera() {
        if (vistaCartelera != null) {
            vistaCartelera.getChildren().removeIf(n -> "barra-seleccion-activa".equals(n.getId()));
        }
        if (barraPreguntaCompra != null) {
            barraPreguntaCompra.setVisible(false);
            barraPreguntaCompra.setManaged(false);
        }
    }

    private void configurarVisualesFijos() {
        String imgCartelera = BaseDatos.obtenerImagenSeccion("Cartelera", IMAGEN_FONDO_CARTELERA);
        Region fondoTarget = rootPane != null ? rootPane : (stackPrincipal != null ? stackPrincipal : vistaCartelera);
        aplicarFondoSeccion(fondoTarget, imgCartelera);

        String imgDulceNombre = BaseDatos.obtenerImagenSeccion("Dulcería", IMAGEN_DULCERIA);
        if (vistaDulceria != null) {
            aplicarFondoSeccion(vistaDulceria, imgDulceNombre);
        }
        if (imgBannerDulceria != null) {
            imgBannerDulceria.setVisible(false);
            imgBannerDulceria.setManaged(false);
        }

        if (imgPagoExitoso != null) {
            String imgExitoNombre = BaseDatos.obtenerImagenSeccion("Boleto", IMAGEN_PAGO_EXITOSO);
            Image imgExito = cargarImagenRecurso(imgExitoNombre);
            if (imgExito != null) {
                imgPagoExitoso.setImage(imgExito);
            }
        }

        asegurarOpcionesPagoPayPal();
        aplicarMetodosPagoEnVistaPago();
        configurarEstiloVistaPago();
        asegurarBotonContinuarEnDulceria();
    }

    private void asegurarOpcionesPagoPayPal() {
        if (rbCredito == null || rbDebito == null) return;

        ToggleGroup grupoTarjeta = rbCredito.getToggleGroup();
        if (grupoTarjeta == null) {
            grupoTarjeta = new ToggleGroup();
            rbCredito.setToggleGroup(grupoTarjeta);
            rbDebito.setToggleGroup(grupoTarjeta);
            rbCredito.setSelected(true);
        }

        if (rbPayPal == null && rbCredito.getParent() instanceof Pane) {
            Pane contenedorRadios = (Pane) rbCredito.getParent();
            rbPayPal = new RadioButton("PayPal");
            rbPayPal.setToggleGroup(grupoTarjeta);
            contenedorRadios.getChildren().add(rbPayPal);
        } else if (rbPayPal != null && rbPayPal.getToggleGroup() == null) {
            rbPayPal.setToggleGroup(grupoTarjeta);
        }

        if (txtCorreoPayPal == null && vistaPago != null) {
            txtCorreoPayPal = new TextField();
            txtCorreoPayPal.setPromptText("Correo de cuenta PayPal (ej. usuario@correo.com)");
            int idxInsert = txtTitularTarjeta != null ? vistaPago.getChildren().indexOf(txtTitularTarjeta) : -1;
            if (idxInsert >= 0) {
                vistaPago.getChildren().add(idxInsert, txtCorreoPayPal);
            } else {
                vistaPago.getChildren().add(txtCorreoPayPal);
            }
        }

        grupoTarjeta.selectedToggleProperty().addListener((obs, oldT, newT) -> actualizarCamposMetodoPago());
        actualizarCamposMetodoPago();
    }

    private void actualizarCamposMetodoPago() {
        boolean esPayPal = rbPayPal != null && rbPayPal.isSelected();
        if (txtCorreoPayPal != null) {
            txtCorreoPayPal.setVisible(esPayPal);
            txtCorreoPayPal.setManaged(esPayPal);
        }
        TextField[] camposTarjeta = {txtTitularTarjeta, txtNumeroTarjeta, txtVigencia};
        for (TextField tf : camposTarjeta) {
            if (tf != null) {
                tf.setVisible(!esPayPal);
                tf.setManaged(!esPayPal);
            }
        }
        if (txtCvv != null) {
            txtCvv.setVisible(!esPayPal);
            txtCvv.setManaged(!esPayPal);
        }
    }

    private void configurarEstiloVistaPago() {
        if (vistaPago == null) return;

        if (contenedorAsientos != null) {
            contenedorAsientos.setVisible(false);
            contenedorAsientos.setManaged(false);
        }

        vistaPago.setMaxWidth(640);
        vistaPago.setStyle(
                "-fx-background-color: rgba(15, 15, 25, 0.92);"
                + "-fx-background-radius: 14;"
                + "-fx-border-color: rgba(255, 255, 255, 0.22);"
                + "-fx-border-radius: 14;"
        );

        Label[] etiquetasBlancas = {lblPeliculaSeleccionada, lblResumenAsientos, lblResumenCombos};
        for (Label lbl : etiquetasBlancas) {
            if (lbl != null) {
                lbl.setStyle("-fx-text-fill: #ffffff; -fx-font-size: 14px; -fx-font-weight: bold;");
            }
        }

        if (lblTotalPagar != null) {
            lblTotalPagar.setStyle("-fx-text-fill: #4ade80; -fx-font-size: 18px; -fx-font-weight: bold;");
        }
        if (rbCredito != null) {
            rbCredito.setStyle("-fx-text-fill: #ffffff; -fx-font-size: 13px; -fx-font-weight: bold;");
        }
        if (rbDebito != null) {
            rbDebito.setStyle("-fx-text-fill: #ffffff; -fx-font-size: 13px; -fx-font-weight: bold;");
        }
        if (rbPayPal != null) {
            rbPayPal.setStyle("-fx-text-fill: #38bdf8; -fx-font-size: 13px; -fx-font-weight: bold;");
        }
    }

    private void asegurarBotonContinuarEnDulceria() {
        if (vistaDulceria == null) return;
        for (Node n : vistaDulceria.getChildren()) {
            if ("btn-dulceria-a-pago".equals(n.getId())) return;
        }
        Button btnContinuarPago = new Button("Continuar a Pagar");
        btnContinuarPago.setId("btn-dulceria-a-pago");
        btnContinuarPago.setStyle(
                "-fx-background-color: #16a34a;"
                + "-fx-text-fill: white;"
                + "-fx-font-weight: bold;"
                + "-fx-font-size: 14px;"
                + "-fx-padding: 10 20;"
                + "-fx-background-radius: 8;"
                + "-fx-cursor: hand;"
        );
        btnContinuarPago.setOnAction(e -> {
            actualizarResumen();
            configurarEstiloVistaPago();
            mostrarVista(vistaPago);
        });
        vistaDulceria.getChildren().add(btnContinuarPago);
    }

    private void aplicarFondoSeccion(Region contenedor, String nombreImagen) {
        if (contenedor == null) return;
        URL url = getClass().getResource(RUTA_IMAGES + nombreImagen);
        if (url != null) {
            String estiloActual = contenedor.getStyle();
            String limpio = estiloActual == null ? "" : estiloActual.replaceAll("-fx-background-image:[^;]+;", "");
            contenedor.setStyle(
                    limpio
                    + "-fx-background-image: url('" + url.toExternalForm() + "');"
                    + "-fx-background-size: cover;"
                    + "-fx-background-position: center center;"
                    + "-fx-background-repeat: no-repeat;"
            );
        }
    }

    private String normalizarNombreArchivo(String texto) {
        if (texto == null) return "";
        String sinAcentos = Normalizer.normalize(texto, Normalizer.Form.NFD)
                .replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
        return sinAcentos.trim().toLowerCase().replace(" ", "_");
    }

    private Image cargarImagenRecurso(String nombreArchivo) {
        if (nombreArchivo == null || nombreArchivo.isBlank()) {
            return null;
        }

        String limpio = nombreArchivo.trim();
        if (limpio.startsWith("file:") || limpio.startsWith("http:") || limpio.startsWith("https:")) {
            return new Image(limpio, false);
        }

        if (limpio.startsWith("/")) {
            limpio = limpio.substring(1);
        }

        String soloArchivo = limpio.contains("/") ? limpio.substring(limpio.lastIndexOf('/') + 1) : limpio;
        String baseSinExt = soloArchivo.contains(".")
                ? soloArchivo.substring(0, soloArchivo.lastIndexOf('.'))
                : soloArchivo;
        String baseNormalizada = normalizarNombreArchivo(baseSinExt);

        List<String> bases = new ArrayList<>();
        bases.add(soloArchivo);
        bases.add(soloArchivo.toLowerCase());
        bases.add(baseSinExt);
        bases.add(baseNormalizada);

        String alias = ALIAS_IMAGENES.get(normalizarNombreArchivo(soloArchivo));
        if (alias != null) {
            String aliasBase = alias.contains(".") ? alias.substring(0, alias.lastIndexOf('.')) : alias;
            bases.add(alias);
            bases.add(aliasBase);
        }

        String[] extensiones = {"", ".png", ".jpg", ".jpeg", ".PNG", ".JPG", ".JPEG"};
        String[] carpetas = {
            "/com/mycompany/micinepoli/images/",
            "/com/mycompany/micinepoli/",
            "/images/"
        };

        for (String carpeta : carpetas) {
            for (String base : bases) {
                for (String ext : extensiones) {
                    String candidato = base.endsWith(".png") || base.endsWith(".jpg") || base.endsWith(".jpeg")
                            ? carpeta + base
                            : carpeta + base + ext;
                    URL url = getClass().getResource(candidato);
                    if (url != null) {
                        return new Image(url.toExternalForm(), false);
                    }
                }
            }
        }

        return null;
    }

    private void cargarPeliculas() {
        todasPeliculas.clear();
        Set<String> titulosVistos = new HashSet<>();

        try (Connection conn = BaseDatos.conectar();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM peliculas ORDER BY id ASC")) {
            while (rs.next()) {
                String titulo = leerTexto(rs, "titulo", "Película");
                String claveTitulo = normalizarNombreArchivo(titulo);
                if (!titulosVistos.add(claveTitulo)) {
                    continue;
                }

                todasPeliculas.add(new PeliculaItem(
                        titulo,
                        leerTexto(rs, "categoria", "Todas"),
                        leerTexto(rs, "horario", "17:00 / 20:00"),
                        leerTexto(rs, "clasificacion", "B"),
                        leerPrecio(rs, "precio", PRECIO_BOLETO_DEFAULT),
                        leerTexto(rs, "imagen", "amigo_sol.png"),
                        leerTexto(rs, "sinopsis", "Disfruta de esta película en sala con la mejor experiencia en Mi Cinepoli.")
                ));
            }
        } catch (SQLException ignored) {
        }
    }

    private void cargarCombos() {
        catalogoCombos.clear();
        carritoCombos.clear();

        try (Connection conn = BaseDatos.conectar();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM productos ORDER BY id ASC")) {
            while (rs.next()) {
                String nombre = leerTexto(rs, "nombre", "Combo Mi Cinepoli");
                double precio = leerPrecio(rs, "precio", 120.0);
                String desc = leerTexto(rs, "descripcion", "");
                if (desc.isBlank()) {
                    desc = leerTexto(rs, "tamano", "Dulcería Mi Cinepoli");
                }
                String imgBD = leerTexto(rs, "imagen", "");
                String imgFinal;
                if (!imgBD.isBlank() && cargarImagenRecurso(imgBD) != null) {
                    imgFinal = imgBD;
                } else {
                    imgFinal = resolverImagenComboPorNombre(nombre);
                }

                catalogoCombos.add(new ComboItem(nombre, desc, precio, imgFinal));
            }
        } catch (SQLException ignored) {
        }

        if (catalogoCombos.isEmpty()) {
            catalogoCombos.addAll(Arrays.asList(
                    new ComboItem("COMBO POLITÉCNICO", "Palomitas + refresco especial estilo Politécnico.", 175.0, resolverImagenComboPorNombre("COMBO POLITÉCNICO")),
                    new ComboItem("COMBO ICE", "Bebida helada Ice + palomitas + nachos.", 165.0, resolverImagenComboPorNombre("COMBO ICE")),
                    new ComboItem("COMBO PAREJA MICINEPOLI", "1 palomitas grandes + 2 refrescos grandes.", 195.0, resolverImagenComboPorNombre("COMBO PAREJA MICINEPOLI")),
                    new ComboItem("COMBOMANIA INDV WEB", "1 palomitas medianas + 1 refresco mediano.", 12.0, resolverImagenComboPorNombre("COMBOMANIA INDV WEB")),
                    new ComboItem("COMBO NACHOS + REFRESCO", "1 nachos grandes con queso + 1 refresco grande.", 135.0, resolverImagenComboPorNombre("COMBO NACHOS + REFRESCO")),
                    new ComboItem("COMBO FAMILIAR MICINEPOLI", "2 palomitas grandes + 4 refrescos grandes + 1 nachos grandes.", 320.0, resolverImagenComboPorNombre("COMBO FAMILIAR MICINEPOLI")),
                    new ComboItem("COMBO HOT DOG GUINDA", "2 hot dogs jumbo + 1 palomitas grandes + 2 refrescos grandes.", 215.0, resolverImagenComboPorNombre("COMBO HOT DOG GUINDA")),
                    new ComboItem("COMBO DÚO PALOMITAS & ICE", "1 palomitas grandes + 2 bebidas Ice medianas.", 190.0, resolverImagenComboPorNombre("COMBO DÚO PALOMITAS & ICE"))
            ));
        }

        for (ComboItem combo : catalogoCombos) {
            carritoCombos.put(combo, new SimpleIntegerProperty(0));
        }

        renderizarCombos();
    }

    private String resolverImagenComboPorNombre(String nombre) {
        String n = normalizarNombreArchivo(nombre).toLowerCase().replace("_", " ");

        if (n.contains("politecnico")) return buscarPrimerRecursoExistente("combo_politecnico.png", "combo_politecnico.jpg");
        if (n.contains("boice")) return buscarPrimerRecursoExistente("combo_boice.png", "combo_boice.jpg");
        if (n.contains("duo") && n.contains("ice")) return buscarPrimerRecursoExistente("combo_ice.png", "combo_duo_palomitas_ice.png", "combo_ice.jpg");
        if (n.contains("ice")) return buscarPrimerRecursoExistente("combo_ice.png", "combo_ice.jpg");
        if (n.contains("pareja")) return buscarPrimerRecursoExistente("combo_pareja.png", "combo_pareja_micinepoli.png", "combo_pareja.jpg");
        if (n.contains("nachos")) return buscarPrimerRecursoExistente("combo_nachos.png", "combo_nachos_refresco.png", "combo_nachos.jpg");
        if (n.contains("familiar")) return buscarPrimerRecursoExistente("combo_familiar.png", "combo_familiar_micinepoli.png", "combo_familiar.jpg");
        if (n.contains("hot dog") || n.contains("hotdog") || n.contains("guinda")) return buscarPrimerRecursoExistente("combo_hotdog.png", "combo_hot_dog_guinda.png", "combo_hotdog.jpg");
        if (n.contains("ind") || n.contains("mania")) return buscarPrimerRecursoExistente("combo_individual.png", "combo_individual.jpg");

        String baseSlug = normalizarNombreArchivo(nombre);
        return buscarPrimerRecursoExistente(baseSlug + ".png", baseSlug + ".jpg", IMAGEN_DULCERIA);
    }

    private String buscarPrimerRecursoExistente(String... candidatos) {
        for (String cand : candidatos) {
            if (cand != null && !cand.isBlank() && cargarImagenRecurso(cand) != null) {
                return cand;
            }
        }
        return IMAGEN_DULCERIA;
    }

    @FXML public void mostrarEstrenos() { mostrarCategoria("Estrenos"); mostrarVista(vistaCartelera); }
    @FXML public void mostrarTodasPeliculas() { mostrarCategoria("Todas"); mostrarVista(vistaCartelera); }
    @FXML public void mostrarPreventa() { mostrarCategoria("Preventa"); mostrarVista(vistaCartelera); }

    private void mostrarCategoria(String categoria) {
        this.categoriaActual = categoria;
        if (contenedorPeliculas == null) return;
        contenedorPeliculas.getChildren().clear();

        List<PeliculaItem> filtradas = new ArrayList<>();
        for (PeliculaItem p : todasPeliculas) {
            boolean coincide = "Todas".equalsIgnoreCase(categoria) || p.categoria().equalsIgnoreCase(categoria);
            if (coincide) {
                filtradas.add(p);
            }
        }

        if ("Todas".equalsIgnoreCase(categoria)) {
            List<PeliculaItem> estrenos = new ArrayList<>();
            List<PeliculaItem> generales = new ArrayList<>();
            List<PeliculaItem> preventas = new ArrayList<>();
            for (PeliculaItem p : filtradas) {
                if ("Estrenos".equalsIgnoreCase(p.categoria())) estrenos.add(p);
                else if ("Preventa".equalsIgnoreCase(p.categoria())) preventas.add(p);
                else generales.add(p);
            }
            List<PeliculaItem> intercaladas = new ArrayList<>();
            int max = Math.max(estrenos.size(), Math.max(generales.size(), preventas.size()));
            for (int i = 0; i < max; i++) {
                if (i < estrenos.size()) intercaladas.add(estrenos.get(i));
                if (i < generales.size()) intercaladas.add(generales.get(i));
                if (i < preventas.size()) intercaladas.add(preventas.get(i));
            }
            filtradas = intercaladas;
        } else {
            filtradas.sort(Comparator.comparing(PeliculaItem::titulo));
        }

        for (PeliculaItem p : filtradas) {
            contenedorPeliculas.getChildren().add(crearTarjetaPelicula(p));
        }
    }

    private VBox crearTarjetaPelicula(PeliculaItem pelicula) {
        boolean esActual = peliculaActual != null && peliculaActual.titulo().equals(pelicula.titulo());

        VBox card = new VBox(6);
        card.setAlignment(Pos.TOP_CENTER);
        card.setPrefWidth(185);
        card.setMinWidth(185);
        card.setMaxWidth(185);
        card.setPadding(new Insets(8));
        card.setStyle(
                "-fx-background-color: rgba(18, 18, 28, 0.88);"
                + "-fx-background-radius: 10;"
                + "-fx-border-color: " + (esActual ? "#facc15" : "rgba(255, 255, 255, 0.16)") + ";"
                + "-fx-border-width: " + (esActual ? "2" : "1") + ";"
                + "-fx-border-radius: 10;"
                + "-fx-cursor: hand;"
        );

        ImageView posterView = new ImageView();
        posterView.setFitWidth(158);
        posterView.setFitHeight(205);
        posterView.setPreserveRatio(false);
        Image img = cargarImagenRecurso(pelicula.imagen());
        if (img == null) img = cargarImagenRecurso(IMAGEN_FONDO_CARTELERA);
        if (img != null) posterView.setImage(img);

        Label lblEtiquetaCat = new Label(pelicula.categoria().toUpperCase());
        lblEtiquetaCat.setPadding(new Insets(2, 8, 2, 8));
        String colorBadge = "Estrenos".equalsIgnoreCase(pelicula.categoria())
                ? "#f59e0b"
                : ("Preventa".equalsIgnoreCase(pelicula.categoria()) ? "#8b5cf6" : "#0ea5e9");
        lblEtiquetaCat.setStyle(
                "-fx-background-color: " + colorBadge + ";"
                + "-fx-text-fill: white;"
                + "-fx-font-weight: bold;"
                + "-fx-font-size: 10px;"
                + "-fx-background-radius: 999;"
        );

        Label lblTitulo = new Label(pelicula.titulo());
        lblTitulo.setWrapText(true);
        lblTitulo.setAlignment(Pos.CENTER);
        lblTitulo.setStyle("-fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 13px;");

        Label lblMeta = new Label("Clasif. " + pelicula.clasificacion() + "  •  $" + String.format("%.0f", pelicula.precio()));
        lblMeta.setStyle("-fx-text-fill: #facc15; -fx-font-size: 11px; -fx-font-weight: bold;");

        Label lblSinopsis = new Label(pelicula.sinopsis());
        lblSinopsis.setWrapText(true);
        lblSinopsis.setMaxHeight(68);
        lblSinopsis.setAlignment(Pos.CENTER);
        lblSinopsis.setStyle("-fx-text-fill: #d4d4d8; -fx-font-size: 10px;");

        Button btnElegir = new Button("Seleccionar");
        btnElegir.setMaxWidth(Double.MAX_VALUE);
        btnElegir.setStyle(
                "-fx-background-color: #e11d48;"
                + "-fx-text-fill: white;"
                + "-fx-font-weight: bold;"
                + "-fx-background-radius: 6;"
                + "-fx-cursor: hand;"
        );
        btnElegir.setOnAction(e -> {
            e.consume();
            seleccionarPeliculaYAbrirAsientos(pelicula);
        });

        card.setOnMouseClicked(e -> seleccionarPeliculaYAbrirAsientos(pelicula));
        card.getChildren().addAll(posterView, lblEtiquetaCat, lblTitulo, lblMeta, lblSinopsis, btnElegir);
        return card;
    }

    private HBox crearLeyendaAsientos() {
        Region cuadroDisp = new Region();
        cuadroDisp.setPrefSize(16, 16);
        cuadroDisp.setStyle("-fx-background-color: #ffffff; -fx-border-color: #374151; -fx-border-radius: 3; -fx-background-radius: 3;");
        Label lblDisp = new Label("Disponible");
        lblDisp.setStyle("-fx-text-fill: #374151; -fx-font-size: 12px; -fx-font-weight: bold;");

        Region cuadroOcup = new Region();
        cuadroOcup.setPrefSize(16, 16);
        cuadroOcup.setStyle("-fx-background-color: #e11d48; -fx-background-radius: 3;");
        Label lblOcup = new Label("Ocupado");
        lblOcup.setStyle("-fx-text-fill: #374151; -fx-font-size: 12px; -fx-font-weight: bold;");

        Region cuadroSel = new Region();
        cuadroSel.setPrefSize(16, 16);
        cuadroSel.setStyle("-fx-background-color: #111827; -fx-background-radius: 3;");
        Label lblSel = new Label("Seleccionado");
        lblSel.setStyle("-fx-text-fill: #374151; -fx-font-size: 12px; -fx-font-weight: bold;");

        HBox itemDisp = new HBox(6, cuadroDisp, lblDisp);
        itemDisp.setAlignment(Pos.CENTER);

        HBox itemOcup = new HBox(6, cuadroOcup, lblOcup);
        itemOcup.setAlignment(Pos.CENTER);

        HBox itemSel = new HBox(6, cuadroSel, lblSel);
        itemSel.setAlignment(Pos.CENTER);

        HBox leyenda = new HBox(24, itemDisp, itemOcup, itemSel);
        leyenda.setAlignment(Pos.CENTER);
        leyenda.setPadding(new Insets(6, 0, 2, 0));
        return leyenda;
    }

    private void seleccionarPeliculaYAbrirAsientos(PeliculaItem pelicula) {
        if (pelicula == null) return;
        this.peliculaActual = pelicula;

        if (barraPreguntaCompra != null) {
            barraPreguntaCompra.setVisible(false);
            barraPreguntaCompra.setManaged(false);
        }

        if (lblPeliculaSeleccionada != null) {
            lblPeliculaSeleccionada.setText("Película: " + pelicula.titulo() + " (Clasif. " + pelicula.clasificacion() + ")");
        }

        String[] partes = pelicula.horarios().split("/");
        List<String> opciones = new ArrayList<>();
        for (String parte : partes) {
            String limpia = parte.trim();
            if (!limpia.isEmpty()) opciones.add(limpia);
        }
        if (opciones.isEmpty()) opciones.add("18:00");

        if (cmbHorario != null) {
            cmbHorario.setItems(FXCollections.observableArrayList(opciones));
            cmbHorario.getSelectionModel().selectFirst();
        }

        mostrarCategoria(categoriaActual);

        final Set<String> elegidos = new LinkedHashSet<>(asientosSeleccionados);
        final String[] horarioElegido = {opciones.get(0)};

        Stage ventana = new Stage();
        ventana.initModality(Modality.APPLICATION_MODAL);
        ventana.setTitle("Horario y asientos - " + pelicula.titulo());

        VBox root = new VBox(10);
        root.setPadding(new Insets(16));
        root.setStyle("-fx-background-color: #ffffff;");

        Label lblTitulo = new Label("ELIGE HORARIO Y ASIENTOS");
        lblTitulo.setStyle("-fx-text-fill: #111111; -fx-font-size: 19px; -fx-font-weight: bold;");

        Label lblPeli = new Label(pelicula.titulo() + "  •  Clasif. " + pelicula.clasificacion());
        lblPeli.setStyle("-fx-text-fill: #374151; -fx-font-size: 13px; -fx-font-weight: bold;");

        ComboBox<String> cmbHorarioModal = new ComboBox<>(FXCollections.observableArrayList(opciones));
        cmbHorarioModal.getSelectionModel().select(horarioElegido[0]);
        cmbHorarioModal.setOnAction(e -> {
            if (cmbHorarioModal.getValue() != null) {
                horarioElegido[0] = cmbHorarioModal.getValue();
            }
        });

        HBox filaHorario = new HBox(10, new Label("Horario:"), cmbHorarioModal);
        filaHorario.setAlignment(Pos.CENTER_LEFT);
        ((Label) filaHorario.getChildren().get(0)).setStyle("-fx-text-fill: #111827; -fx-font-weight: bold;");

        Label lblPantalla = new Label("P A N T A L L A");
        lblPantalla.setAlignment(Pos.CENTER);
        lblPantalla.setMaxWidth(Double.MAX_VALUE);
        lblPantalla.setStyle("-fx-text-fill: #9e2a45; -fx-font-weight: bold; -fx-padding: 6; -fx-background-color: #fce7f3;");

        Label lblElegidos = new Label("Asientos seleccionados: " + (elegidos.isEmpty() ? "Ninguno" : String.join(", ", elegidos)));
        lblElegidos.setStyle("-fx-text-fill: #111827; -fx-font-weight: bold;");

        VBox sala = new VBox(6);
        sala.setAlignment(Pos.CENTER);
        String[] filas = {"A", "B", "C", "D", "E", "F", "G", "H", "I"};

        String estiloBase = "-fx-background-color: #ffffff; -fx-text-fill: #111827; -fx-border-color: #374151; -fx-font-size: 11px; -fx-font-weight: bold; -fx-cursor: hand;";
        String estiloSel = "-fx-background-color: #111827; -fx-text-fill: #ffffff; -fx-border-color: #111827; -fx-font-size: 11px; -fx-font-weight: bold; -fx-cursor: hand;";

        for (String fila : filas) {
            HBox hb = new HBox(6);
            hb.setAlignment(Pos.CENTER);

            Label lblFila = new Label(fila);
            lblFila.setMinWidth(18);
            lblFila.setStyle("-fx-text-fill: #111827; -fx-font-weight: bold;");
            hb.getChildren().add(lblFila);

            for (int n = 1; n <= 10; n++) {
                String codigo = fila + n;
                Button btn = new Button(codigo);
                btn.setPrefSize(44, 28);

                if (asientosOcupados.contains(codigo)) {
                    btn.setDisable(true);
                    btn.setStyle("-fx-background-color: #e11d48; -fx-text-fill: #ffffff; -fx-font-size: 11px; -fx-font-weight: bold;");
                } else {
                    btn.setStyle(elegidos.contains(codigo) ? estiloSel : estiloBase);
                    btn.setOnAction(e -> {
                        if (elegidos.contains(codigo)) {
                            elegidos.remove(codigo);
                            btn.setStyle(estiloBase);
                        } else {
                            elegidos.add(codigo);
                            btn.setStyle(estiloSel);
                        }
                        lblElegidos.setText("Asientos seleccionados: " + (elegidos.isEmpty() ? "Ninguno" : String.join(", ", elegidos)));
                    });
                }
                hb.getChildren().add(btn);
            }
            sala.getChildren().add(hb);
        }

        ScrollPane scrollSala = new ScrollPane(sala);
        scrollSala.setFitToWidth(true);
        scrollSala.setPrefHeight(245);
        scrollSala.setStyle("-fx-background-color: transparent; -fx-background: transparent;");

        HBox leyenda = crearLeyendaAsientos();

        Label lblAviso = new Label();
        lblAviso.setStyle("-fx-text-fill: #b91c1c; -fx-font-weight: bold;");

        VBox panelDestino = new VBox(8);
        panelDestino.setAlignment(Pos.CENTER);
        panelDestino.setPadding(new Insets(10));
        panelDestino.setStyle("-fx-background-color: #f3f4f6; -fx-background-radius: 8;");
        panelDestino.setVisible(false);
        panelDestino.setManaged(false);

        Label lblPreguntaDestino = new Label("¿Qué deseas hacer ahora?");
        lblPreguntaDestino.setStyle("-fx-text-fill: #111827; -fx-font-weight: bold; -fx-font-size: 13px;");

        Button btnDulceria = new Button("Ir a Dulcería");
        btnDulceria.setStyle("-fx-background-color: #f59e0b; -fx-text-fill: #111827; -fx-font-weight: bold; -fx-padding: 8 16; -fx-background-radius: 6; -fx-cursor: hand;");
        btnDulceria.setOnAction(e -> {
            ventana.close();
            irADulceria();
        });

        Button btnPagar = new Button("Ir a Pagar");
        btnPagar.setStyle("-fx-background-color: #16a34a; -fx-text-fill: #ffffff; -fx-font-weight: bold; -fx-padding: 8 16; -fx-background-radius: 6; -fx-cursor: hand;");
        btnPagar.setOnAction(e -> {
            ventana.close();
            irAPago();
        });

        HBox filaDestino = new HBox(12, btnDulceria, btnPagar);
        filaDestino.setAlignment(Pos.CENTER);
        panelDestino.getChildren().addAll(lblPreguntaDestino, filaDestino);

        Button btnConfirmar = new Button("Confirmar horario y asientos");
        btnConfirmar.setStyle("-fx-background-color: #e11d48; -fx-text-fill: #ffffff; -fx-font-weight: bold; -fx-padding: 8 16; -fx-background-radius: 6; -fx-cursor: hand;");
        btnConfirmar.setOnAction(e -> {
            if (elegidos.isEmpty()) {
                lblAviso.setText("Selecciona al menos un asiento.");
                return;
            }
            lblAviso.setText("");
            asientosSeleccionados.setAll(elegidos);
            tipoBoletoPorAsiento.clear();
            for (String cod : elegidos) {
                tipoBoletoPorAsiento.put(cod, "General");
            }
            if (cmbHorario != null) {
                cmbHorario.setValue(horarioElegido[0]);
            }
            inicializarAsientos();
            actualizarResumen();
            panelDestino.setVisible(true);
            panelDestino.setManaged(true);
        });

        root.getChildren().addAll(lblTitulo, lblPeli, filaHorario, lblPantalla, scrollSala, leyenda, lblElegidos, lblAviso, btnConfirmar, panelDestino);
        ventana.setScene(new Scene(root, 610, 595));
        ventana.showAndWait();
    }

    private double factorPrecioTipoBoleto(String tipo) {
        if ("Adulto".equalsIgnoreCase(tipo)) return 0.90;
        if ("Niños".equalsIgnoreCase(tipo)) return 0.80;
        if ("VIP".equalsIgnoreCase(tipo)) return 1.30;
        return 1.0;
    }

    private String obtenerTipoBoleto(String asiento) {
        return tipoBoletoPorAsiento.getOrDefault(asiento, "General");
    }

    private double calcularSubtotalBoletosConTipos() {
        double precioBase = peliculaActual != null ? peliculaActual.precio() : PRECIO_BOLETO_DEFAULT;
        double suma = 0.0;
        for (String asiento : asientosSeleccionados) {
            suma += precioBase * factorPrecioTipoBoleto(obtenerTipoBoleto(asiento));
        }
        return suma;
    }

    private String resumenTiposBoletosTexto() {
        if (asientosSeleccionados.isEmpty()) return "1 GENERAL";
        Map<String, Integer> conteo = new LinkedHashMap<>();
        for (String t : TIPOS_BOLETO) conteo.put(t, 0);
        for (String asiento : asientosSeleccionados) {
            String tipo = obtenerTipoBoleto(asiento);
            conteo.put(tipo, conteo.getOrDefault(tipo, 0) + 1);
        }
        List<String> partes = new ArrayList<>();
        for (Map.Entry<String, Integer> e : conteo.entrySet()) {
            if (e.getValue() > 0) {
                partes.add(e.getValue() + " " + e.getKey().toUpperCase());
            }
        }
        return String.join(" • ", partes);
    }

    private int calcularPuntosGanados(double totalPagado) {
        return Math.max(10, (int) Math.round(totalPagado * 1.05));
    }

    private void inicializarAsientos() {
        if (contenedorAsientos == null) return;
        contenedorAsientos.getChildren().clear();
        String[] filas = {"A", "B", "C", "D", "E", "F", "G", "H", "I"};
        for (String fila : filas) {
            for (int num = 1; num <= 10; num++) {
                String codigo = fila + num;
                ToggleButton btnAsiento = new ToggleButton(codigo);
                btnAsiento.setPrefSize(48, 34);
                boolean ocupado = asientosOcupados.contains(codigo);
                btnAsiento.setDisable(ocupado);
                if (ocupado) {
                    btnAsiento.setStyle("-fx-background-color: #e11d48; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 6;");
                } else {
                    btnAsiento.setSelected(asientosSeleccionados.contains(codigo));
                    btnAsiento.setStyle(estiloAsiento(btnAsiento.isSelected()));
                    btnAsiento.setOnAction(e -> {
                        if (btnAsiento.isSelected()) {
                            if (!asientosSeleccionados.contains(codigo)) {
                                asientosSeleccionados.add(codigo);
                                tipoBoletoPorAsiento.putIfAbsent(codigo, "General");
                            }
                        } else {
                            asientosSeleccionados.remove(codigo);
                            tipoBoletoPorAsiento.remove(codigo);
                        }
                        btnAsiento.setStyle(estiloAsiento(btnAsiento.isSelected()));
                        actualizarResumen();
                    });
                }
                contenedorAsientos.getChildren().add(btnAsiento);
            }
        }
    }

    private String estiloAsiento(boolean seleccionado) {
        if (seleccionado) {
            return "-fx-background-color: #111827; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 6; -fx-cursor: hand;";
        }
        return "-fx-background-color: #ffffff; -fx-text-fill: #111827; -fx-border-color: #374151; -fx-background-radius: 6; -fx-cursor: hand;";
    }

    private void renderizarCombos() {
        if (contenedorCombos == null) return;
        contenedorCombos.getChildren().clear();
        contenedorCombos.setAlignment(Pos.TOP_CENTER);

        for (ComboItem combo : catalogoCombos) {
            VBox card = new VBox(6);
            card.setPrefWidth(190);
            card.setPadding(new Insets(10));
            card.setAlignment(Pos.TOP_CENTER);
            card.setStyle(
                    "-fx-background-color: rgba(20, 20, 32, 0.90);"
                    + "-fx-background-radius: 10;"
                    + "-fx-border-color: rgba(255, 255, 255, 0.15);"
                    + "-fx-border-radius: 10;"
            );

            ImageView imgView = new ImageView();
            imgView.setFitWidth(165);
            imgView.setFitHeight(115);
            imgView.setPreserveRatio(false);
            Image img = cargarImagenRecurso(combo.imagen());
            if (img == null) img = cargarImagenRecurso(IMAGEN_DULCERIA);
            if (img != null) imgView.setImage(img);

            Label lblNombre = new Label(combo.nombre());
            lblNombre.setWrapText(true);
            lblNombre.setStyle("-fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 12px;");

            Label lblDesc = new Label(combo.descripcion());
            lblDesc.setWrapText(true);
            lblDesc.setStyle("-fx-text-fill: #a1a1aa; -fx-font-size: 11px;");

            Label lblPrecio = new Label("$" + String.format("%.2f", combo.precio()));
            lblPrecio.setStyle("-fx-text-fill: #facc15; -fx-font-weight: bold; -fx-font-size: 13px;");

            SimpleIntegerProperty cantidadProp = carritoCombos.get(combo);
            Label lblCant = new Label(String.valueOf(cantidadProp != null ? cantidadProp.get() : 0));
            lblCant.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");

            Button btnMenos = new Button("-");
            btnMenos.setOnAction(e -> {
                if (cantidadProp != null && cantidadProp.get() > 0) {
                    cantidadProp.set(cantidadProp.get() - 1);
                    lblCant.setText(String.valueOf(cantidadProp.get()));
                    actualizarResumen();
                }
            });

            Button btnMas = new Button("+");
            btnMas.setOnAction(e -> {
                if (cantidadProp != null) {
                    cantidadProp.set(cantidadProp.get() + 1);
                    lblCant.setText(String.valueOf(cantidadProp.get()));
                    actualizarResumen();
                }
            });

            HBox controles = new HBox(10, btnMenos, lblCant, btnMas);
            controles.setAlignment(Pos.CENTER);

            card.getChildren().addAll(imgView, lblNombre, lblDesc, lblPrecio, controles);
            contenedorCombos.getChildren().add(card);
        }
    }

    private void actualizarResumen() {
        double subtotalBoletos = calcularSubtotalBoletosConTipos();

        double subtotalCombos = 0.0;
        List<String> listaCombosTexto = new ArrayList<>();
        for (Map.Entry<ComboItem, SimpleIntegerProperty> entry : carritoCombos.entrySet()) {
            int cant = entry.getValue().get();
            if (cant > 0) {
                ComboItem c = entry.getKey();
                subtotalCombos += cant * c.precio();
                listaCombosTexto.add(cant + "x " + c.nombre());
            }
        }

        double total = subtotalBoletos + subtotalCombos;
        int puntos = calcularPuntosGanados(total);

        if (lblResumenAsientos != null) {
            String textoAsientos = asientosSeleccionados.isEmpty() ? "Ninguno" : String.join(", ", asientosSeleccionados);
            lblResumenAsientos.setText("Asientos (" + asientosSeleccionados.size() + "): " + textoAsientos + " • " + resumenTiposBoletosTexto());
        }
        if (lblResumenCombos != null) {
            String textoCombos = listaCombosTexto.isEmpty() ? "Sin combos" : String.join(", ", listaCombosTexto);
            lblResumenCombos.setText("Dulcería: " + textoCombos);
        }
        if (lblTotalPagar != null) {
            lblTotalPagar.setText("Total: $" + String.format("%.2f", total) + "  + " + puntos + " puntos");
        }
    }

    private double calcularTotalActual() {
        double total = calcularSubtotalBoletosConTipos();
        for (Map.Entry<ComboItem, SimpleIntegerProperty> entry : carritoCombos.entrySet()) {
            total += entry.getValue().get() * entry.getKey().precio();
        }
        return total;
    }

    private String resumenCombosTexto() {
        List<String> partes = new ArrayList<>();
        for (Map.Entry<ComboItem, SimpleIntegerProperty> entry : carritoCombos.entrySet()) {
            int cant = entry.getValue().get();
            if (cant > 0) partes.add(cant + "x " + entry.getKey().nombre());
        }
        return partes.isEmpty() ? "Sin combos" : String.join(", ", partes);
    }

    @FXML
    public void irACartelera() {
        configurarCentradoCartelera();
        mostrarCategoria(categoriaActual);
        mostrarVista(vistaCartelera);
    }

    @FXML
    public void irADulceria() {
        String imgDulceNombre = BaseDatos.obtenerImagenSeccion("Dulcería", IMAGEN_DULCERIA);
        if (vistaDulceria != null) {
            aplicarFondoSeccion(vistaDulceria, imgDulceNombre);
        }
        if (imgBannerDulceria != null) {
            imgBannerDulceria.setVisible(false);
            imgBannerDulceria.setManaged(false);
        }
        renderizarCombos();
        asegurarBotonContinuarEnDulceria();
        mostrarVista(vistaDulceria);
    }

    @FXML
    public void irAPago() {
        if (peliculaActual == null || asientosSeleccionados.isEmpty()) {
            mostrarAlerta("Selecciona al menos un asiento", "Elige una película y al menos un asiento antes de continuar al pago.");
            return;
        }
        aplicarMetodosPagoEnVistaPago();
        actualizarResumen();
        configurarEstiloVistaPago();
        mostrarVista(vistaPago);
    }

    @FXML
    public void procesarPago() {
        boolean esPayPal = rbPayPal != null && rbPayPal.isSelected();
        String titular = txtTitularTarjeta != null ? txtTitularTarjeta.getText().trim() : "";
        String numeroRaw = txtNumeroTarjeta != null ? txtNumeroTarjeta.getText().trim() : "";
        String vigencia = txtVigencia != null ? txtVigencia.getText().trim() : "";
        String cvv = txtCvv != null ? txtCvv.getText().trim() : "";
        String correoPayPal = txtCorreoPayPal != null ? txtCorreoPayPal.getText().trim() : "";

        String titularFinal = titular.isEmpty() ? PrimaryController.usuarioClienteActivo : titular;
        String digitosSolo = numeroRaw.replaceAll("\\D+", "");
        String ultimos4 = digitosSolo.length() >= 4
                ? digitosSolo.substring(digitosSolo.length() - 4)
                : (numeroRaw.isEmpty() ? "0000" : numeroRaw);

        String tipoTarjeta = (rbDebito != null && rbDebito.isSelected()) ? "Débito" : "Crédito";
        String extraPago = (vigencia.isEmpty() ? "" : " • Vig: " + vigencia) + (cvv.isEmpty() ? "" : " • CVV OK");
        String metodoPagoTxt;
        if (esPayPal) {
            String cuenta = correoPayPal.isEmpty() ? "cuenta@paypal.com" : correoPayPal;
            metodoPagoTxt = "PayPal (" + cuenta + ")";
            ultimos4 = "PPAL";
        } else {
            metodoPagoTxt = tipoTarjeta + " *" + ultimos4 + extraPago;
        }

        String folio = "MCP-" + (100000 + new Random().nextInt(900000));
        String tituloPelicula = peliculaActual != null ? peliculaActual.titulo() : "Función General";
        String clasifPelicula = peliculaActual != null ? peliculaActual.clasificacion() : "B";
        String horario = (cmbHorario != null && cmbHorario.getValue() != null) ? cmbHorario.getValue() : "18:00";
        String asientosTxt = asientosSeleccionados.isEmpty() ? "A1" : String.join(", ", asientosSeleccionados);
        String desgloseTipos = resumenTiposBoletosTexto();
        String combosTxt = resumenCombosTexto();

        double subtotalTickets = calcularSubtotalBoletosConTipos();
        double subtotalDulceria = 0.0;
        for (Map.Entry<ComboItem, SimpleIntegerProperty> entry : carritoCombos.entrySet()) {
            subtotalDulceria += entry.getValue().get() * entry.getKey().precio();
        }
        double costoServicio = asientosSeleccionados.isEmpty() ? 8.0 : asientosSeleccionados.size() * 4.0;
        double total = subtotalTickets + subtotalDulceria + costoServicio;
        if (total <= 0) total = PRECIO_BOLETO_DEFAULT + costoServicio;

        int puntos = calcularPuntosGanados(total);
        String fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));

        asientosOcupados.addAll(asientosSeleccionados);
        guardarBoletoEnBD(folio, tituloPelicula, horario, asientosTxt, combosTxt, total, ultimos4, fecha);

        construirTarjetaTicketVisual(
                folio, tituloPelicula, clasifPelicula, fecha, horario,
                asientosTxt, desgloseTipos, combosTxt,
                subtotalTickets, subtotalDulceria, costoServicio, total, puntos,
                titularFinal, metodoPagoTxt
        );

        mostrarVista(vistaTicket);
    }

    private void construirTarjetaTicketVisual(
            String folio, String tituloPelicula, String clasifPelicula, String fecha, String horario,
            String asientosTxt, String desgloseTipos, String combosTxt,
            double subtotalTickets, double subtotalDulceria, double costoServicio, double total, int puntos,
            String titularFinal, String metodoPagoTxt
    ) {
        if (vistaTicket == null) return;

        vistaTicket.getChildren().clear();
        vistaTicket.setAlignment(Pos.CENTER);
        vistaTicket.setPadding(new Insets(20));
        vistaTicket.setStyle("-fx-background-color: #09090b;");

        VBox boletoCard = new VBox(0);
        boletoCard.setMaxWidth(440);
        boletoCard.setPrefWidth(440);
        boletoCard.setStyle(
                "-fx-background-color: #111318;"
                + "-fx-background-radius: 12;"
                + "-fx-border-color: rgba(255,255,255,0.16);"
                + "-fx-border-radius: 12;"
        );

        HBox cabecera = new HBox(12);
        cabecera.setPadding(new Insets(14));
        cabecera.setAlignment(Pos.CENTER_LEFT);
        cabecera.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 12 12 0 0;");

        ImageView poster = new ImageView();
        poster.setFitWidth(115);
        poster.setFitHeight(160);
        poster.setPreserveRatio(false);
        Image imgPoster = peliculaActual != null ? cargarImagenRecurso(peliculaActual.imagen()) : null;
        if (imgPoster == null) imgPoster = cargarImagenRecurso(IMAGEN_FONDO_CARTELERA);
        if (imgPoster != null) poster.setImage(imgPoster);

        VBox infoDerecha = new VBox(8);
        infoDerecha.setAlignment(Pos.TOP_LEFT);
        HBox.setHgrow(infoDerecha, Priority.ALWAYS);

        Label lblCine = new Label("MI CINEPOLI • SALA 5");
        lblCine.setStyle("-fx-text-fill: #be123c; -fx-font-size: 11px; -fx-font-weight: bold;");

        Label lblTitulo = new Label(tituloPelicula.toUpperCase());
        lblTitulo.setWrapText(true);
        lblTitulo.setStyle("-fx-text-fill: #111827; -fx-font-size: 16px; -fx-font-weight: bold;");

        Canvas qrCanvas = crearQrCanvas(folio + "|" + tituloPelicula + "|" + asientosTxt, 84);

        infoDerecha.getChildren().addAll(lblCine, lblTitulo, qrCanvas);
        cabecera.getChildren().addAll(poster, infoDerecha);

        HBox filaFolio = new HBox();
        filaFolio.setPadding(new Insets(10, 16, 10, 16));
        filaFolio.setAlignment(Pos.CENTER_LEFT);
        filaFolio.setStyle("-fx-background-color: #161922; -fx-border-color: rgba(255,255,255,0.12); -fx-border-width: 1 0 1 0;");

        Label lblFolioTitulo = new Label("Ticket número");
        lblFolioTitulo.setStyle("-fx-text-fill: #e11d48; -fx-font-weight: bold; -fx-font-size: 13px;");
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        Label lblFolioValor = new Label(folio);
        lblFolioValor.setStyle("-fx-text-fill: #f43f5e; -fx-font-weight: bold; -fx-font-size: 15px;");
        filaFolio.getChildren().addAll(lblFolioTitulo, spacer, lblFolioValor);

        VBox cuerpoTicket = new VBox(8);
        cuerpoTicket.setPadding(new Insets(14, 16, 14, 16));
        cuerpoTicket.getChildren().addAll(
                crearFilaDatoTicket("FECHA", fecha),
                crearFilaDatoTicket("HORA", horario),
                crearFilaDatoTicket("SALA", "Sala 5"),
                crearFilaDatoTicket("ASIENTOS", asientosTxt),
                crearFilaDatoTicket("FORMATO", "Español Tradicional (" + clasifPelicula + ")"),
                crearFilaDatoTicket("TICKETS", desgloseTipos),
                crearFilaDatoTicket("TITULAR", titularFinal + " • " + metodoPagoTxt),
                crearSeparadorTicket(),
                crearFilaDatoTicket("TICKETS", "$" + String.format("%.2f", subtotalTickets)),
                crearFilaDatoTicket("DULCERÍA", combosTxt.equals("Sin combos") ? "$0.00" : combosTxt + " ($" + String.format("%.2f", subtotalDulceria) + ")"),
                crearFilaDatoTicket("COSTO POR SERVICIO", "$" + String.format("%.2f", costoServicio))
        );

        VBox pieTotal = new VBox(4);
        pieTotal.setPadding(new Insets(12, 16, 14, 16));
        pieTotal.setStyle("-fx-background-color: #0d0f14; -fx-background-radius: 0 0 12 12;");

        HBox filaTotal = new HBox();
        filaTotal.setAlignment(Pos.CENTER_LEFT);
        Label lblTotalEtiqueta = new Label("TOTAL");
        lblTotalEtiqueta.setStyle("-fx-text-fill: #ffffff; -fx-font-size: 15px; -fx-font-weight: bold;");
        Region spTotal = new Region();
        HBox.setHgrow(spTotal, Priority.ALWAYS);
        Label lblTotalMonto = new Label("$" + String.format("%.2f", total) + " + " + puntos + " puntos");
        lblTotalMonto.setStyle("-fx-text-fill: #4ade80; -fx-font-size: 16px; -fx-font-weight: bold;");
        filaTotal.getChildren().addAll(lblTotalEtiqueta, spTotal, lblTotalMonto);

        pieTotal.getChildren().add(filaTotal);
        boletoCard.getChildren().addAll(cabecera, filaFolio, cuerpoTicket, pieTotal);

        StackPane contenedorCentrado = new StackPane(boletoCard);
        contenedorCentrado.setAlignment(Pos.CENTER);
        contenedorCentrado.setPadding(new Insets(10, 0, 10, 0));
        contenedorCentrado.setMaxWidth(Double.MAX_VALUE);

        ScrollPane scrollTicket = new ScrollPane(contenedorCentrado);
        scrollTicket.setFitToWidth(true);
        scrollTicket.setFitToHeight(true);
        scrollTicket.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        VBox.setVgrow(scrollTicket, Priority.ALWAYS);

        Button btnVolver = new Button("Volver a Cartelera");
        btnVolver.setStyle(
                "-fx-background-color: #e11d48;"
                + "-fx-text-fill: white;"
                + "-fx-font-weight: bold;"
                + "-fx-font-size: 14px;"
                + "-fx-padding: 10 22;"
                + "-fx-background-radius: 8;"
                + "-fx-cursor: hand;"
        );
        btnVolver.setOnAction(e -> {
            asientosSeleccionados.clear();
            tipoBoletoPorAsiento.clear();
            for (SimpleIntegerProperty prop : carritoCombos.values()) {
                prop.set(0);
            }
            renderizarCombos();
            inicializarAsientos();
            actualizarResumen();
            irACartelera();
        });

        VBox wrapper = new VBox(14, scrollTicket, btnVolver);
        wrapper.setAlignment(Pos.CENTER);
        wrapper.setMaxWidth(Double.MAX_VALUE);
        VBox.setVgrow(wrapper, Priority.ALWAYS);

        vistaTicket.getChildren().add(wrapper);
    }

    private HBox crearFilaDatoTicket(String etiqueta, String valor) {
        HBox fila = new HBox(10);
        fila.setAlignment(Pos.TOP_LEFT);

        Label lblIzq = new Label(etiqueta);
        lblIzq.setPrefWidth(155);
        lblIzq.setStyle("-fx-text-fill: #d4d4d8; -fx-font-size: 12px; -fx-font-weight: bold;");

        Label lblDer = new Label(valor);
        lblDer.setWrapText(true);
        lblDer.setMaxWidth(240);
        lblDer.setStyle("-fx-text-fill: #ffffff; -fx-font-size: 12px; -fx-font-weight: bold;");

        fila.getChildren().addAll(lblIzq, lblDer);
        return fila;
    }

    private Region crearSeparadorTicket() {
        Region sep = new Region();
        sep.setPrefHeight(1);
        sep.setMaxWidth(Double.MAX_VALUE);
        sep.setStyle("-fx-background-color: rgba(255,255,255,0.14);");
        return sep;
    }

    private Canvas crearQrCanvas(String contenido, int size) {
        Canvas canvas = new Canvas(size, size);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        int celdas = 21;
        double paso = (double) size / celdas;

        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, size, size);
        gc.setFill(Color.BLACK);

        dibujarMarcadorQr(gc, 0, 0, paso);
        dibujarMarcadorQr(gc, celdas - 7, 0, paso);
        dibujarMarcadorQr(gc, 0, celdas - 7, paso);

        int hash = contenido.hashCode();
        for (int r = 0; r < celdas; r++) {
            for (int c = 0; c < celdas; c++) {
                boolean enEsquina = (r < 8 && c < 8) || (r < 8 && c >= celdas - 8) || (r >= celdas - 8 && c < 8);
                if (!enEsquina) {
                    int bit = Math.abs((r * 31 + c * 17) ^ hash) % 3;
                    if (bit == 0) {
                        gc.fillRect(c * paso, r * paso, paso + 0.5, paso + 0.5);
                    }
                }
            }
        }
        return canvas;
    }

    private void dibujarMarcadorQr(GraphicsContext gc, int colInicio, int filaInicio, double paso) {
        gc.setFill(Color.BLACK);
        gc.fillRect(colInicio * paso, filaInicio * paso, 7 * paso, 7 * paso);
        gc.setFill(Color.WHITE);
        gc.fillRect((colInicio + 1) * paso, (filaInicio + 1) * paso, 5 * paso, 5 * paso);
        gc.setFill(Color.BLACK);
        gc.fillRect((colInicio + 2) * paso, (filaInicio + 2) * paso, 3 * paso, 3 * paso);
    }

    private void guardarBoletoEnBD(
            String folio, String pelicula, String horario, String asientos,
            String combos, double total, String ultimos4, String fecha
    ) {
        String sql = "INSERT INTO boletos (folio, pelicula, horario, asientos, combos, total, ultimos4, fecha) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = BaseDatos.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, folio);
            ps.setString(2, pelicula);
            ps.setString(3, horario);
            ps.setString(4, asientos);
            ps.setString(5, combos);
            ps.setDouble(6, total);
            ps.setString(7, ultimos4);
            ps.setString(8, fecha);
            ps.executeUpdate();
        } catch (SQLException ignored) {
        }
    }

    private void mostrarVista(VBox vistaActiva) {
        List<VBox> vistas = Arrays.asList(vistaCartelera, vistaDulceria, vistaPago, vistaTicket, vistaAdmin);
        for (VBox v : vistas) {
            if (v != null) {
                boolean visible = (v == vistaActiva);
                v.setVisible(visible);
                v.setManaged(visible);
            }
        }
        if (vistaActiva != null) {
            vistaActiva.toFront();
        }
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    private String leerTexto(ResultSet rs, String columna, String valorDefecto) {
        try {
            String val = rs.getString(columna);
            return (val != null && !val.isBlank()) ? val.trim() : valorDefecto;
        } catch (SQLException e) {
            return valorDefecto;
        }
    }

    private double leerPrecio(ResultSet rs, String columna, double valorDefecto) {
        try {
            double val = rs.getDouble(columna);
            return rs.wasNull() ? valorDefecto : val;
        } catch (SQLException e) {
            return valorDefecto;
        }
    }
}