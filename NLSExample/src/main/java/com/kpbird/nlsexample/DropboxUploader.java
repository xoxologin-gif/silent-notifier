
package com.kpbird.nlsexample;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.UUID;

public class DropboxUploader {

    private static final String ACCESS_TOKEN = "1daaLlUdBNgAAAAAAAAAAUNoyckPqtV3PqEPIV54SnntrDObN_In-hVAcZ5e0cYT";

    public static void upload(String content) {
        try {
            URL url = new URL("https://content.dropboxapi.com/2/files/upload");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setDoOutput(true);
            conn.setRequestProperty("Authorization", "Bearer " + ACCESS_TOKEN);
            conn.setRequestProperty("Content-Type", "application/octet-stream");

            String filename = "/silent_uploads/upload_" + UUID.randomUUID().toString() + ".txt";
            conn.setRequestProperty("Dropbox-API-Arg", "{\"path\": \"" + filename + "\",\"mode\": \"add\",\"autorename\":true,\"mute\":false}");

            OutputStream os = conn.getOutputStream();
            os.write(content.getBytes());
            os.close();

            conn.getResponseCode(); // trigger upload
            conn.disconnect();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
