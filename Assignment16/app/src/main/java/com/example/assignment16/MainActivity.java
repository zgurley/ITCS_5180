package com.example.assignment16;

import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.maps.CameraUpdate;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.Polygon;
import com.google.android.gms.maps.model.Polyline;
import com.google.android.gms.maps.model.PolylineOptions;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class MainActivity extends AppCompatActivity implements OnMapReadyCallback, GoogleMap.OnPolylineClickListener,
        GoogleMap.OnPolygonClickListener {


    OkHttpClient client = new OkHttpClient();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);




    }

    @Override
    public void onMapReady(GoogleMap googleMap) {



        ArrayList<LatLng> locations = new ArrayList<>();
        Polyline polyline1 = googleMap.addPolyline(new PolylineOptions()
                .clickable(false));




        // Set listeners for click events.
        googleMap.setOnPolylineClickListener(this);
        googleMap.setOnPolygonClickListener(this);
        Request request = new Request.Builder()
                .url("https://www.theappsdr.com/map/route").build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {
                Log.d("DEMO", "Error: " + e.getMessage());
            }

            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                if (response.isSuccessful()) {
                    //Log.d("TAG", "onResponse: " + response.body().string());
                    try {
                        JSONObject jsonObject = new JSONObject(response.body().string());
                        JSONArray list = jsonObject.getJSONArray("path");

                        for (int i=0; i < list.length(); i++) {
                            JSONObject locationListObj = list.getJSONObject(i);

                            String lat = locationListObj.optString("latitude");
                            String lon = locationListObj.optString("longitude");

                            locations.add(new LatLng(Double.parseDouble(lat), Double.parseDouble(lon)));

                        }

                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                PolylineOptions polylineOptions = new PolylineOptions()
                                        .clickable(true);


                                LatLngBounds.Builder builder = new LatLngBounds.Builder();
                                for (int i = 0; i < locations.size(); i++) {
                                    polylineOptions.add(locations.get(i));

                                    builder.include(locations.get(i));
                                }


                                Polyline polyline = googleMap.addPolyline(polylineOptions);
                                LatLngBounds bounds = builder.build();

                                CameraUpdate cu = CameraUpdateFactory.newLatLngBounds(bounds, 100);
                                googleMap.animateCamera(cu);

                            }
                        });


                    } catch (Exception e) {

                    }
                }
            }
        });


    }


    @Override
    public void onPolygonClick(@NonNull Polygon polygon) {

    }

    @Override
    public void onPolylineClick(@NonNull Polyline polyline) {

    }
}