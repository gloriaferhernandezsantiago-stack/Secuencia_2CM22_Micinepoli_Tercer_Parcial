package com.mycompany.micinepoli;

import java.io.IOException;
import java.net.URL;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.stage.Window;

public class PrimaryController {

    public static boolean abrirAdminDirecto = false;
    public static String usuarioAdminActivo = "admin";
    public static String modoAccesoSolicitado = "USUARIO";
    public static String usuarioClienteActivo = "Invitado";

    private static final String[] RUTAS_FONDO = {
        "/com/mycompany/micinepoli/images/fondo_acceso.png",
        "images/fondo_acceso.png",
        "/images/fondo_acceso.png",
        "/fondo_acceso.png"
    };

    @FXML private Pane rootInicio;

    @FXML
    public void initialize() {
        Platform.runLater(this::colocarFondoPrincipal);
    }

    private Image cargarImagenFondo() {
        for (String ruta : RUTAS_FONDO) {
            URL url = getClass().getResource(ruta);
            if (url != null) {
                return new Image(url.toExternalForm());
            }
        }
        return null;
    }

    private Stage obtenerVentanaPrincipal() {
        if (rootInicio != null && rootInicio.getScene() != null && rootInicio.getScene().getWindow() instanceof Stage) {
            return (Stage) rootInicio.getScene().getWindow();
        }
        for (Window w : Stage.getWindows()) {
            if (w instanceof Stage && w.isShowing()) {
                Stage s = (Stage) w;
                if (s.getStyle() != StageStyle.TRANSPARENT) {
                    return s;
                }
            }
        }
        return null;
    }

    private void colocarFondoPrincipal() {
        Image img = cargarImagenFondo();
        if (img == null) {
            return;
        }

        Stage stagePrincipal = obtenerVentanaPrincipal();
        Parent raiz = null;
        if (stagePrincipal != null && stagePrincipal.getScene() != null) {
            raiz = stagePrincipal.getScene().getRoot();
        } else if (rootInicio != null && rootInicio.getScene() != null) {
            raiz = rootInicio.getScene().getRoot();
        } else {
            raiz = rootInicio;
        }

        if (raiz instanceof Pane) {
            Pane panel = (Pane) raiz;
            boolean yaExiste = panel.getChildren().stream()
                    .anyMatch(n -> "fondoPrincipalImg".equals(n.getId()));
            if (!yaExiste) {
                ImageView iv = new ImageView(img);
                iv.setId("fondoPrincipalImg");
                iv.setManaged(false);
                iv.setPreserveRatio(false);

                if (panel.getScene() != null) {
                    iv.fitWidthProperty().bind(panel.getScene().widthProperty());
                    iv.fitHeightProperty().bind(panel.getScene().heightProperty());
                } else {
                    iv.fitWidthProperty().bind(panel.widthProperty());
                    iv.fitHeightProperty().bind(panel.heightProperty());
                }

                if (panel instanceof AnchorPane) {
                    AnchorPane.setTopAnchor(iv, 0.0);
                    AnchorPane.setBottomAnchor(iv, 0.0);
                    AnchorPane.setLeftAnchor(iv, 0.0);
                    AnchorPane.setRightAnchor(iv, 0.0);
                }

                panel.getChildren().add(0, iv);
            }
        }
    }

    @FXML
    public void entrarCartelera() {
        colocarFondoPrincipal();
        abrirVentanaElegirRol();
    }

    @FXML
    public void ingresarComoUsuario() {
        colocarFondoPrincipal();
        abrirVentanaCredenciales(false);
    }

    @FXML
    public void ingresarComoAdministrador() {
        colocarFondoPrincipal();
        abrirVentanaCredenciales(true);
    }

    private StackPane crearContenedorTarjeta(VBox contenido) {
        contenido.setPadding(new Insets(24, 22, 22, 22));
        contenido.setAlignment(Pos.CENTER);
        contenido.setMaxWidth(340);
        contenido.setStyle(
                "-fx-background-color: rgba(110, 20, 39, 0.94);"
                + "-fx-background-radius: 22;"
                + "-fx-border-color: rgba(255, 195, 210, 0.45);"
                + "-fx-border-width: 1.5;"
                + "-fx-border-radius: 22;"
        );

        StackPane stack = new StackPane(contenido);
        stack.setAlignment(Pos.CENTER);
        stack.setPadding(new Insets(16));
        stack.setStyle("-fx-background-color: transparent;");
        return stack;
    }

    private void abrirVentanaElegirRol() {
        Stage ventana = new Stage();
        ventana.initModality(Modality.APPLICATION_MODAL);
        ventana.initStyle(StageStyle.TRANSPARENT);
        Stage owner = obtenerVentanaPrincipal();
        if (owner != null) {
            ventana.initOwner(owner);
        }

        VBox contenedor = new VBox(16);
        StackPane avatar = crearAvatarCircular();

        Label lblTitulo = new Label("INICIAR SESIÓN");
        lblTitulo.setStyle(
                "-fx-text-fill: #ffffff;"
                + "-fx-font-size: 16px;"
                + "-fx-font-weight: bold;"
                + "-fx-letter-spacing: 1px;"
        );

        String estiloBotonRol =
                "-fx-background-color: #2b060e;"
                + "-fx-text-fill: #ffffff;"
                + "-fx-font-size: 13px;"
                + "-fx-font-weight: bold;"
                + "-fx-background-radius: 999;"
                + "-fx-pref-height: 46;"
                + "-fx-pref-width: 290;"
                + "-fx-cursor: hand;";

        Button btnUsuario = new Button("INICIAR SESIÓN COMO USUARIO");
        btnUsuario.setStyle(estiloBotonRol);
        btnUsuario.setOnAction(e -> {
            ventana.close();
            abrirVentanaCredenciales(false);
        });

        Button btnAdmin = new Button("ADMINISTRADOR");
        btnAdmin.setStyle(estiloBotonRol);
        btnAdmin.setOnAction(e -> {
            ventana.close();
            abrirVentanaCredenciales(true);
        });

        Button btnCancelar = new Button("CANCELAR");
        btnCancelar.setStyle(
                "-fx-background-color: transparent;"
                + "-fx-text-fill: #ffffff;"
                + "-fx-font-size: 11px;"
                + "-fx-font-weight: bold;"
                + "-fx-cursor: hand;"
        );
        btnCancelar.setOnAction(e -> ventana.close());

        contenedor.getChildren().addAll(avatar, lblTitulo, btnUsuario, btnAdmin, btnCancelar);

        StackPane fondo = crearContenedorTarjeta(contenedor);

        final double[] delta = new double[2];
        fondo.setOnMousePressed(e -> {
            delta[0] = e.getSceneX();
            delta[1] = e.getSceneY();
        });
        fondo.setOnMouseDragged(e -> {
            ventana.setX(e.getScreenX() - delta[0]);
            ventana.setY(e.getScreenY() - delta[1]);
        });

        Scene scene = new Scene(fondo, 400, 440);
        scene.setFill(Color.TRANSPARENT);
        ventana.setScene(scene);
        ventana.show();
    }

    private void abrirVentanaCredenciales(boolean esAdmin) {
        Stage ventana = new Stage();
        ventana.initModality(Modality.APPLICATION_MODAL);
        ventana.initStyle(StageStyle.TRANSPARENT);
        Stage owner = obtenerVentanaPrincipal();
        if (owner != null) {
            ventana.initOwner(owner);
        }

        VBox contenedor = new VBox(16);
        StackPane avatar = crearAvatarCircular();

        Label lblModo = new Label(esAdmin ? "ADMINISTRADOR" : "USUARIO");
        lblModo.setStyle(
                "-fx-text-fill: #ffffff;"
                + "-fx-font-size: 15px;"
                + "-fx-font-weight: bold;"
                + "-fx-letter-spacing: 1px;"
        );

        String estiloCampo =
                "-fx-background-color: #ffffff;"
                + "-fx-text-fill: #2b070f;"
                + "-fx-prompt-text-fill: #7a5c63;"
                + "-fx-background-radius: 999;"
                + "-fx-pref-height: 44;"
                + "-fx-padding: 0 18;"
                + "-fx-font-size: 14px;";

        TextField txtUsuario = new TextField();
        txtUsuario.setPromptText("Usuario");
        txtUsuario.setStyle(estiloCampo);

        PasswordField txtPassword = new PasswordField();
        txtPassword.setPromptText("Contraseña");
        txtPassword.setStyle(estiloCampo);

        Label lblError = new Label();
        lblError.setWrapText(true);
        lblError.setVisible(false);
        lblError.setManaged(false);
        lblError.setStyle("-fx-text-fill: #fde047; -fx-font-size: 12px; -fx-font-weight: bold;");

        Button btnSignIn = new Button("Ingresar");
        btnSignIn.setStyle(
                "-fx-background-color: #2b060e;"
                + "-fx-text-fill: #ffffff;"
                + "-fx-font-size: 14px;"
                + "-fx-font-weight: bold;"
                + "-fx-background-radius: 999;"
                + "-fx-padding: 11 34;"
                + "-fx-cursor: hand;"
        );

        Button btnCancelar = new Button("CANCELAR");
        btnCancelar.setStyle(
                "-fx-background-color: transparent;"
                + "-fx-text-fill: #ffffff;"
                + "-fx-font-size: 11px;"
                + "-fx-font-weight: bold;"
                + "-fx-cursor: hand;"
        );
        btnCancelar.setOnAction(e -> ventana.close());

        Runnable ejecutarIngreso = () -> {
            String user = txtUsuario.getText() != null ? txtUsuario.getText().trim() : "";
            String pass = txtPassword.getText() != null ? txtPassword.getText() : "";

            if (user.isEmpty() || pass.isEmpty()) {
                lblError.setText("Completa Usuario y Contraseña.");
                lblError.setVisible(true);
                lblError.setManaged(true);
                return;
            }

            if (esAdmin) {
                boolean valido = false;
                try {
                    valido = BaseDatos.validarAdmin(user, pass);
                } catch (Exception ex) {
                    lblError.setText("Error al validar admin: " + ex.getMessage());
                    lblError.setVisible(true);
                    lblError.setManaged(true);
                    return;
                }
                if (!valido) {
                    lblError.setText("Credenciales de administrador inválidas.");
                    lblError.setVisible(true);
                    lblError.setManaged(true);
                    return;
                }
                usuarioAdminActivo = user;
                abrirAdminDirecto = true;
                modoAccesoSolicitado = "ADMIN";
            } else {
                usuarioClienteActivo = user;
                abrirAdminDirecto = false;
                modoAccesoSolicitado = "USUARIO";
            }

            ventana.close();
            try {
                App.setRoot("secondary");
            } catch (IOException | RuntimeException ex) {
                ex.printStackTrace();
            }
        };

        btnSignIn.setOnAction(e -> ejecutarIngreso.run());
        txtPassword.setOnAction(e -> ejecutarIngreso.run());

        contenedor.getChildren().addAll(
                avatar,
                lblModo,
                txtUsuario,
                txtPassword,
                lblError,
                btnSignIn,
                btnCancelar
        );

        StackPane fondo = crearContenedorTarjeta(contenedor);

        final double[] delta = new double[2];
        fondo.setOnMousePressed(e -> {
            delta[0] = e.getSceneX();
            delta[1] = e.getSceneY();
        });
        fondo.setOnMouseDragged(e -> {
            ventana.setX(e.getScreenX() - delta[0]);
            ventana.setY(e.getScreenY() - delta[1]);
        });

        Scene scene = new Scene(fondo, 400, 460);
        scene.setFill(Color.TRANSPARENT);
        ventana.setScene(scene);
        ventana.show();
    }

    private StackPane crearAvatarCircular() {
        Circle circuloFondo = new Circle(54, Color.web("#2b2b2b"));
        Circle cabeza = new Circle(54, 42, 16, Color.WHITE);
        Circle hombros = new Circle(54, 86, 28, Color.WHITE);
        Circle mascara = new Circle(54, 54, 54);

        Pane silueta = new Pane(cabeza, hombros);
        silueta.setClip(mascara);

        StackPane avatar = new StackPane(circuloFondo, silueta);
        avatar.setPrefSize(108, 108);
        avatar.setMaxSize(108, 108);
        return avatar;
    }
}