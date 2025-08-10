import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

public class RestApiClient {

    private static final Gson gson = new Gson();

    public static void main(String[] args) {
        try {
            String urlStr = "https://jsonplaceholder.typicode.com/posts/1";

            URL url = new URL(urlStr);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            int status = conn.getResponseCode();

            BufferedReader in;
            if (status > 299) {
                in = new BufferedReader(new InputStreamReader(conn.getErrorStream()));
            } else {
                in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            }

            String inputLine;
            StringBuilder content = new StringBuilder();

            while ((inputLine = in.readLine()) != null) {
                content.append(inputLine);
            }
            in.close();
            conn.disconnect();

            System.out.println("Response JSON:");
            System.out.println(content.toString());

            JsonObject json = gson.fromJson(content.toString(), JsonObject.class);
            System.out.println("\nParsed title: " + json.get("title").getAsString());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
