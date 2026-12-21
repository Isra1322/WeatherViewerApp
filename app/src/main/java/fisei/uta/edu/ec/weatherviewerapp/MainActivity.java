package fisei.uta.edu.ec.weatherviewerapp;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    private final List<Weather> weatherList = new ArrayList<>();
    private WeatherArrayAdapter weatherArrayAdapter;
    private ListView weatherListView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        weatherListView = findViewById(R.id.weatherListView);
        weatherArrayAdapter = new WeatherArrayAdapter(this, weatherList);
        weatherListView.setAdapter(weatherArrayAdapter);

        final EditText locationEditText = findViewById(R.id.locationEditText);
        FloatingActionButton fab = findViewById(R.id.fab);

        View.OnClickListener searchListener = new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String city = locationEditText.getText().toString().trim();
                if (!city.isEmpty()) {
                    URL url = createURL(city);
                    if (url != null) {
                        dismissKeyboard(locationEditText);
                        new GetWeatherTask().execute(url);
                    } else {
                        Snackbar.make(findViewById(R.id.coordinatorLayout),
                                R.string.invalid_url, Snackbar.LENGTH_LONG).show();
                    }
                }
            }
        };

        fab.setOnClickListener(searchListener);

        // Cargar ciudad por defecto al abrir la aplicación
        String defaultCity = "Boston, MA, US";
        locationEditText.setText(defaultCity);
        URL initialUrl = createURL(defaultCity);
        if (initialUrl != null) {
            new GetWeatherTask().execute(initialUrl);
        }
    }

    private void dismissKeyboard(View view) {
        InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
        if (imm != null) {
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    private URL createURL(String city) {
        String apiKey = getString(R.string.api_key);
        String baseUrl = getString(R.string.web_service_url);
        try {
            String urlString = baseUrl + URLEncoder.encode(city, "UTF-8") +
                    "&units=imperial&APPID=" + apiKey;
            return new URL(urlString);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private class GetWeatherTask extends AsyncTask<URL, Void, JSONObject> {
        @Override
        protected JSONObject doInBackground(URL... params) {
            HttpURLConnection connection = null;
            try {
                connection = (HttpURLConnection) params[0].openConnection();
                connection.setInstanceFollowRedirects(true);
                int response = connection.getResponseCode();

                if (response == HttpURLConnection.HTTP_OK) {
                    StringBuilder builder = new StringBuilder();
                    try (BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
                        String line;
                        while ((line = reader.readLine()) != null) {
                            builder.append(line);
                        }
                    }
                    return new JSONObject(builder.toString());
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                if (connection != null) connection.disconnect();
            }
            return null;
        }

        @Override
        protected void onPostExecute(JSONObject weather) {
            if (weather != null) {
                convertJSONtoArrayList(weather);
                weatherArrayAdapter.notifyDataSetChanged();
                weatherListView.smoothScrollToPosition(0);
            } else {
                Snackbar.make(findViewById(R.id.coordinatorLayout),
                        R.string.connect_error, Snackbar.LENGTH_LONG).show();
            }
        }
    }

    private void convertJSONtoArrayList(JSONObject forecast) {
        weatherList.clear();
        try {
            JSONArray list = forecast.getJSONArray("list");
            String lastDay = "";
            for (int i = 0; i < list.length(); ++i) {
                JSONObject day = list.getJSONObject(i);
                long dt = day.getLong("dt");

                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(dt * 1000);
                SimpleDateFormat dayFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
                String currentDay = dayFormat.format(calendar.getTime());

                if (!currentDay.equals(lastDay)) {
                    lastDay = currentDay;
                    JSONObject main = day.getJSONObject("main");
                    JSONObject weather = day.getJSONArray("weather").getJSONObject(0);

                    weatherList.add(new Weather(
                            dt,
                            main.getDouble("temp_min"),
                            main.getDouble("temp_max"),
                            main.getDouble("humidity"),
                            weather.getString("description"),
                            weather.getString("icon")
                    ));
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}