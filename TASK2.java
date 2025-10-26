import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class TASK2 {

    public static void main(String[] args) {
        String city = "London";
        String apiKey = "1043f2b8a05617e346f1ffec73f888f2";
        String urlString = "https://api.openweathermap.org/data/2.5/weather?q=" + city + "&appid=" + apiKey + "&units=metric";

        try {

            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");


            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String line;
            StringBuilder response = new StringBuilder();
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();


            String jsonResponse = response.toString();


            String temp = jsonResponse.split("\"temp\":")[1].split(",")[0];
            String feelsLike = jsonResponse.split("\"feels_like\":")[1].split(",")[0];
            String humidity = jsonResponse.split("\"humidity\":")[1].split(",")[0];
            String description = jsonResponse.split("\"description\":\"")[1].split("\"")[0];


            System.out.println("Weather Data for " + city + ":");
            System.out.println("-------------------------------");
            System.out.println("Temperature: " + temp + " °C");
            System.out.println("Feels Like: " + feelsLike + " °C");
            System.out.println("Humidity: " + humidity + "%");
            System.out.println("Description: " + description);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
