package client;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class ClientREST {

    private static final String BASE = "http://localhost:8080/TP6REST/rest/services";

    static void appeler(String titre, String methode, String url,
                        String contentType, String body) throws Exception {
        System.out.println("=== " + titre + " ===");
        HttpURLConnection con = (HttpURLConnection) new URL(url).openConnection();
        con.setRequestMethod(methode);
        con.setRequestProperty("Accept", "application/json, application/xml, */*");

        if (body != null) {
            con.setRequestProperty("Content-Type", contentType);
            con.setDoOutput(true);
            try (OutputStream os = con.getOutputStream()) {
                os.write(body.getBytes("UTF-8"));
            }
        }

        int status = con.getResponseCode();
        System.out.println("Status : " + status);

        InputStream is = (status >= 400) ? con.getErrorStream() : con.getInputStream();
        if (is != null) {
            try (BufferedReader br = new BufferedReader(new InputStreamReader(is, "UTF-8"))) {
                String ligne;
                while ((ligne = br.readLine()) != null) {
                    System.out.println(ligne);
                }
            }
        }
        System.out.println();
    }

    public static void main(String[] args) throws Exception {

        String articleXML = "<article><code>1</code><designation>Stylo</designation>"
                + "<prixHT>10.0</prixHT><prixTTC>11.9</prixTTC><marge>2.0</marge>"
                + "<remise>0.0</remise><TVA>19.0</TVA></article>";

        String articleJSON = "{\"code\":1,\"designation\":\"Stylo Bleu\",\"prixHT\":12.0,"
                + "\"prixTTC\":14.28,\"marge\":3.0,\"remise\":0.0,\"TVA\":19.0}";

        String deleteXML = "<article><code>1</code></article>";

        appeler("insertXML (POST)", "POST", BASE + "/article", "application/xml", articleXML);
        appeler("searchAll (GET)", "GET", BASE + "/articles", null, null);
        appeler("searchJSON (GET)", "GET", BASE + "/article/1", null, null);
        appeler("editJSON (PUT)", "PUT", BASE + "/article", "application/json", articleJSON);
        appeler("searchAll apres modification (GET)", "GET", BASE + "/articles", null, null);
        appeler("deleteXML (DELETE)", "DELETE", BASE + "/article", "application/xml", deleteXML);
        appeler("searchAll apres suppression (GET)", "GET", BASE + "/articles", null, null);
    }
}
