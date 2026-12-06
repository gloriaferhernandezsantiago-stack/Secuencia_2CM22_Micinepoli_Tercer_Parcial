package com.mycompany.micinepoli;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.GradientPaint;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import javax.imageio.ImageIO;

public class GeneradorPosters {

    private static final String[][] POSTERS = {
        {"nueva_focker.png", "LA NUEVA FOCKER"},
        {"hechizo.png", "HECHIZO"},
        {"juegos_hambre.png", "JUEGOS DEL HAMBRE"},
        {"amigo_sol.png", "MI AMIGO EL SOL"},
        {"ebenezer.png", "EBENEZER"},
        {"charro_negro.png", "CHARRO NEGRO"},
        {"rocky.png", "YO SOY ROCKY"},
        {"gato_sombrero.png", "GATO CON SOMBRERO"},
        {"wildwood.png", "WILDWOOD"},
        {"godzilla_minus_zero.png", "GODZILLA MINUS ZERO"},
        {"spiderman_nuevo_dia.png", "SPIDER-MAN NUEVO DIA"},
        {"avengers_preventa.png", "AVENGERS"},
        {"avengers_infinity.png", "AVENGERS INFINITY"},
        {"duna_tres.png", "DUNA PARTE TRES"},
        {"swan_lake.png", "SWAN LAKE"},
        {"samson_et_dalila.png", "SAMSON ET DALILA"}
    };

    public static void asegurarPosters() {
        try {
            Path carpeta = Paths.get("src/main/resources/com/mycompany/micinepoli/images");
            Files.createDirectories(carpeta);

            Color guinda = new Color(108, 29, 69);
            Color verde = new Color(27, 122, 67);
            Color vinoOscuro = new Color(42, 10, 26);

            for (int i = 0; i < POSTERS.length; i++) {
                File archivo = carpeta.resolve(POSTERS[i][0]).toFile();
                if (!archivo.exists()) {
                    BufferedImage img = new BufferedImage(220, 320, BufferedImage.TYPE_INT_RGB);
                    Graphics2D g = img.createGraphics();
                    g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                    GradientPaint gp = (i % 2 == 0)
                            ? new GradientPaint(0, 0, guinda, 0, 320, vinoOscuro)
                            : new GradientPaint(0, 0, verde, 0, 320, guinda);
                    g.setPaint(gp);
                    g.fillRect(0, 0, 220, 320);

                    g.setColor(new Color(255, 255, 255, 80));
                    g.drawRect(10, 10, 200, 300);

                    g.setColor(Color.WHITE);
                    g.setFont(new Font("SansSerif", Font.BOLD, 12));
                    String marca = "MI CINEPOLI";
                    FontMetrics fmMarca = g.getFontMetrics();
                    g.drawString(marca, (220 - fmMarca.stringWidth(marca)) / 2, 40);

                    g.setFont(new Font("SansSerif", Font.BOLD, 15));
                    FontMetrics fmTitulo = g.getFontMetrics();
                    String titulo = POSTERS[i][1];
                    if (fmTitulo.stringWidth(titulo) > 195) {
                        g.setFont(new Font("SansSerif", Font.BOLD, 12));
                        fmTitulo = g.getFontMetrics();
                    }
                    g.drawString(titulo, (220 - fmTitulo.stringWidth(titulo)) / 2, 165);

                    g.setFont(new Font("SansSerif", Font.BOLD, 11));
                    String pie = "CINEAPP OFICIAL";
                    FontMetrics fmPie = g.getFontMetrics();
                    g.drawString(pie, (220 - fmPie.stringWidth(pie)) / 2, 286);

                    g.dispose();
                    ImageIO.write(img, "png", archivo);
                }
            }
        } catch (Exception ignored) {
        }
    }
}