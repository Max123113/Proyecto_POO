/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conociendo_el_mundo;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import javazoom.jl.player.Player;

/**
 *
 * @author mecha
 */
public class Textohabla {

    public void hablar(String texto) {
        new Thread(() -> {
            try {
                String textoCodificado = URLEncoder.encode(texto, "UTF-8");
                String urlStr = "https://translate.google.com/translate_tts?ie=UTF-8&q="
                        + textoCodificado + "&tl=es&client=tw-ob";

                URL url = new URL(urlStr);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestProperty("User-Agent", "Mozilla/5.0");

                InputStream in = conn.getInputStream();
                Player player = new Player(in);
                player.play();

            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }
}
