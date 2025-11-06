package com.example.assignment13zgurley;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.assignment13zgurley.databinding.FragmentCurrentWeatherBinding;
import com.example.assignment13zgurley.models.DataService;
import com.squareup.picasso.Picasso;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class CurrentWeatherFragment extends Fragment {
    private static final String ARG_PARAM_CITY = "ARG_PARAM_CITY";
    private DataService.City mCity;
    FragmentCurrentWeatherBinding binding;
    Weather mWeather;

    public CurrentWeatherFragment() {
        // Required empty public constructor
    }

    public static CurrentWeatherFragment newInstance(DataService.City city) {
        CurrentWeatherFragment fragment = new CurrentWeatherFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_PARAM_CITY, city);
        fragment.setArguments(args);
        return fragment;
    }

    private final OkHttpClient client = new OkHttpClient();

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mCity = (DataService.City) getArguments().getSerializable(ARG_PARAM_CITY);
        }

        double latitude = mCity.getLatitude();
        double longitude = mCity.getLongitude();
        String city = mCity.getCity();
        String country = mCity.getCountry();

        HttpUrl url = HttpUrl.parse("https://api.openweathermap.org/data/2.5/weather").newBuilder()
                .addQueryParameter("lat", String.valueOf(latitude) )
                .addQueryParameter("lon", String.valueOf(longitude))
                .addQueryParameter("appid", "497d3673e7815ff6a17956c283b13b7c")
                .addQueryParameter("units", "imperial")
                .build();


        Request request = new Request.Builder()
                .url(url)
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {
                Log.d("TAG", "onResponse: fail");
                e.printStackTrace();
            }

            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
//                Log.d("TAG", "onResponse: " + response.body().string());
                if (response.isSuccessful()) {
//                    Log.d("TAG", "onResponse: " + response.body().string());
                    try {
                        JSONObject jsonObject = new JSONObject(response.body().string());
                        mWeather = new Weather(jsonObject);

                        requireActivity().runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                updateUI();
                            }
                        });
                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }
                } else {

                }
            }
        });
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentCurrentWeatherBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        getActivity().setTitle("Current Weather");

        binding.buttonCheckForecast.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.gotoForecast(mCity);
            }
        });

    }

    @Override
    public void onResume() {
        super.onResume();
        if(mWeather != null) {
            updateUI();
        }

    }

    private void updateUI() {
        String url = "https://openweathermap.org/img/wn/" + mWeather.icon + "@2x.png";
        Picasso.get().load(url).into(binding.imageView);
        binding.textViewTempValue.setText(String.valueOf(mWeather.temp + " F"));
        binding.textViewMaxTempValue.setText(String.valueOf(mWeather.tempMax + " F"));
        binding.textViewMinTempValue.setText(String.valueOf(mWeather.tempMin + " F"));
        binding.textViewHumidityValue.setText(String.valueOf(mWeather.humidity) + "%");
        binding.textViewCloudinessValue.setText(String.valueOf(mWeather.cloundiness) + "%");
        binding.textViewDescriptionText.setText(mWeather.description);
        binding.textViewWindDegreeValue.setText(String.valueOf(mWeather.windDegree + " degrees"));
        binding.textViewWindSpeedValue.setText(String.valueOf(mWeather.windSpeed + " miles/hr"));

        Log.d("test", "updateUI: " + mCity.getCity());

        binding.textViewCity.setText(mCity.getCity() + ", " +  mCity.getCountry());
    }

    CurrentWeatherFragmentListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mListener = (CurrentWeatherFragmentListener) context;
    }

    interface CurrentWeatherFragmentListener {
        void gotoForecast(DataService.City city);
    }


}