package com.example.meto;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.Button;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private EditText editTextVille;
    private ListView listViewMeteo;

    // private List<String> data=new ArrayList<>();
    List<MeteoItem> data = new ArrayList<>();

    // private ArrayAdapter<String> model;
    private MeteoListModel model;
    private Button buttonOK;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextVille = findViewById(R.id.editTextVille);
        listViewMeteo = findViewById(R.id.listViewMeteo);
        buttonOK = findViewById(R.id.buttonOK);

        // Initialize RequestQueue once
        final RequestQueue queue = Volley.newRequestQueue(this);

        model = new MeteoListModel(this, R.layout.list_item_layout, data);
        listViewMeteo.setAdapter(model);

        buttonOK.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.i("MyLog", "......");
                model.clear(); // Use model's clear directly

                String ville = editTextVille.getText().toString().trim();
                if (ville.isEmpty()) {
                    android.widget.Toast
                            .makeText(MainActivity.this, "Veuillez entrer une ville", android.widget.Toast.LENGTH_SHORT)
                            .show();
                    return;
                }
                Log.i("MyLog", ville);

                String url = "https://api.openweathermap.org/data/2.5/forecast?q=Casablanca&appid=0d90c06543585158d364d2c3b47aad5f";

                StringRequest stringRequest = new StringRequest(Request.Method.GET, url,
                        new Response.Listener<String>() {
                            @Override
                            public void onResponse(String response) {
                                try {
                                    Log.i("MyLog", "-----------------------------");
                                    Log.i("MyLog", response);
                                    List<MeteoItem> meteoItems = new ArrayList<>();
                                    JSONObject jsonObject = new JSONObject(response);
                                    JSONArray jsonArray = jsonObject.getJSONArray("list");

                                    for (int i = 0; i < jsonArray.length(); i++) {
                                        MeteoItem meteoItem = new MeteoItem();
                                        JSONObject d = jsonArray.getJSONObject(i);
                                        Date date = new Date(d.getLong("dt") * 1000);
                                        SimpleDateFormat sdf = new SimpleDateFormat("dd-MMM-yyyy'T'HH:mm");
                                        String dateString = sdf.format(date);
                                        JSONObject main = d.getJSONObject("main");
                                        JSONArray weather = d.getJSONArray("weather");

                                        int tempMin = (int) (main.getDouble("temp_min") - 273.15);
                                        int tempMax = (int) (main.getDouble("temp_max") - 273.15);
                                        int pression = main.getInt("pressure");
                                        int humidity = main.getInt("humidity");

                                        // data.add(String.format(dateString+"\n"+"Min=%d °C, Max=%d
                                        // °C",tempMin,tempMax));

                                        meteoItem.tempMax = tempMax;
                                        meteoItem.tempMin = tempMin;
                                        meteoItem.pression = pression;
                                        meteoItem.humidite = humidity;
                                        meteoItem.date = dateString;
                                        meteoItem.image = weather.getJSONObject(0).getString("main");

                                        // meteoItems.add(meteoItem);
                                        model.add(meteoItem); // Add directly to model
                                    }

                                    model.notifyDataSetChanged();

                                } catch (JSONException e) {
                                    e.printStackTrace();
                                    android.widget.Toast.makeText(MainActivity.this, "Erreur de chargement des données",
                                            android.widget.Toast.LENGTH_SHORT).show();
                                }
                            }
                        },
                        new Response.ErrorListener() {
                            @Override
                            public void onErrorResponse(VolleyError error) {
                                Log.i("MyLog", "Connection problem!");
                                android.widget.Toast.makeText(MainActivity.this, "Problème de connexion!",
                                        android.widget.Toast.LENGTH_SHORT).show();
                            }
                        });

                // Add the request to the RequestQueue.
                queue.add(stringRequest);
            }
        });
    }
}