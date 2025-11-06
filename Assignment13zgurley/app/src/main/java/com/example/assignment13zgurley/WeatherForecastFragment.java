package com.example.assignment13zgurley;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.assignment13zgurley.databinding.FragmentCurrentWeatherBinding;
import com.example.assignment13zgurley.databinding.FragmentWeatherForecastBinding;
import com.example.assignment13zgurley.databinding.ListItemForecastBinding;
import com.example.assignment13zgurley.models.DataService;
import com.squareup.picasso.Picasso;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link WeatherForecastFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class WeatherForecastFragment extends Fragment {

    FragmentWeatherForecastBinding binding;

    private static final String ARG_PARAM_CITY = "mCity";

    private DataService.City mCity;

    private Forecast mForecast;

    ArrayList<Forecast> mForecasts = new ArrayList<>();

    ForecastAdapter forecastAdapter;
    RecyclerView recyclerView;

    public WeatherForecastFragment() {
        // Required empty public constructor
    }

    // TODO: Rename and change types and number of parameters
    public static WeatherForecastFragment newInstance(DataService.City mCity ) {
        WeatherForecastFragment fragment = new WeatherForecastFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_PARAM_CITY, mCity);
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

        HttpUrl url = HttpUrl.parse("https://api.openweathermap.org/data/2.5/forecast").newBuilder()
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
//                Log.d("test", "onResponse: " + response.body().string());
                if (response.isSuccessful()) {
                    try {
                        JSONObject jsonObject = new JSONObject(response.body().string());
                        JSONArray list = jsonObject.getJSONArray("list");

                        for (int i=0; i < list.length(); i++) {
                            JSONObject forecastObj = list.getJSONObject(i);
                            mForecasts.add(new Forecast(forecastObj));
                        }

                        requireActivity().runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                forecastAdapter.notifyDataSetChanged();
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
        binding = FragmentWeatherForecastBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recyclerView = binding.recyclerView;
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        forecastAdapter = new ForecastAdapter();
        recyclerView.setAdapter(forecastAdapter);

        binding.textViewPlace.setText(mCity.getCity() + ", " + mCity.getCountry());

    }

    class ForecastAdapter extends RecyclerView.Adapter<ForecastAdapter.ForecastViewHolder> {



        @NonNull
        @Override
        public ForecastViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            ListItemForecastBinding binding = ListItemForecastBinding.inflate(getLayoutInflater(), parent,false);
            return new ForecastViewHolder(binding);
        }

        @Override
        public void onBindViewHolder(@NonNull ForecastViewHolder holder, int position) {
            Forecast forecast = mForecasts.get(position);
            holder.setupUI(forecast);
        }

        @Override
        public int getItemCount() {

            return mForecasts.size();
        }

        class ForecastViewHolder extends RecyclerView.ViewHolder {
            ListItemForecastBinding mBinding;
            public ForecastViewHolder(ListItemForecastBinding binding) {
                super(binding.getRoot());
                mBinding = binding;
            }


            public void setupUI(Forecast forecast) {
                String url = "https://openweathermap.org/img/wn/" + forecast.icon + "@2x.png";
                Picasso.get().load(url).into(mBinding.imageView2);
                mBinding.textViewDateTime.setText(forecast.dateString);
                mBinding.textViewHumidityPercent.setText(String.valueOf(forecast.humidity) + " %");
                mBinding.textViewMaxForecastValue.setText(String.valueOf(forecast.tempMax) + " F");
                mBinding.textViewTemp.setText(String.valueOf(forecast.temp) + " F");
                mBinding.textViewMinForecastValue.setText(String.valueOf(forecast.tempMin) + " F");
                mBinding.textViewDescriptionForecast.setText(forecast.description);
            }
        }
    }


}