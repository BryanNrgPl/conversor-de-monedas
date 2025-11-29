import com.google.gson.Gson;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Request {
    HttpClient cliente = HttpClient.newHttpClient();
    Gson gson = new Gson();

    public ExchangeRates solicitar(String base){
        try{
            URI url = URI.create("https://v6.exchangerate-api.com/v6/9dd153198bf8838194a58ec0/latest/" + base);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(url)
                    .GET()
                    .build();

            HttpResponse<String> response = cliente.send(request, HttpResponse.BodyHandlers.ofString());

            return gson.fromJson(response.body(), ExchangeRates.class);

        }catch (Exception e){
            System.out.println("Ocurrio un error: " + e.getMessage());
            return null;
        }



    }
}
