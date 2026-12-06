package com.mycompany.micinepoli;

public final class SesionAdmin {

    private static boolean autenticado = false;
    private static String usuario = "admin";

    private SesionAdmin() {
    }

    public static void iniciarSesion(String user) {
        autenticado = true;
        usuario = (user != null && !user.isBlank()) ? user.trim() : "admin";
    }

    public static void cerrarSesion() {
        autenticado = false;
    }

    public static boolean isAutenticado() {
        return autenticado;
    }

    public static String getUsuario() {
        return usuario;
    }
}