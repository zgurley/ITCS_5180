package com.example.assignment13zgurley;

import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class Forecast {
    public double temp, tempMax, tempMin;
    public int humidity;
    public String description, dateString, icon;

    public long dateTime;

    public Date date;

    public Forecast() {

    }

    public Forecast(JSONObject jsonObject) {
        this.temp = jsonObject.optJSONObject("main").optDouble("temp");
        this.tempMax = jsonObject.optJSONObject("main").optDouble("temp_max");
        this.tempMin = jsonObject.optJSONObject("main").optDouble("temp_min");

        this.humidity = jsonObject.optJSONObject("main").optInt("humidity");

        this.description = jsonObject.optJSONArray("weather")
                .optJSONObject(0).optString("description");

        this.icon = jsonObject.optJSONArray("weather")
                .optJSONObject(0).optString("icon");

        this.dateTime = jsonObject.optLong("dt");

        date = new Date(this.dateTime * 1000L);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        dateString = sdf.format(date);
    }

//    {"coord":{"lon":-80.1918,"lat":25.7617},"weather":[{"id":803,"main":"Clouds","description":"broken clouds","icon":"04d"}],
//        "base":"stations","main":{"temp":82.27,"feels_like":87.19,"temp_min":80.02,"temp_max":84.22,"pressure":1019,"humidity":71,"sea_level":1019,"grnd_level":1018},
//        "visibility":10000,"wind":{"speed":5.75,"deg":80},"clouds":{"all":75},
//        "dt":1762445772,"sys":{"type":2,"id":2009435,"country":"US","sunrise":1762428754,"sunset":1762468576},"timezone":-18000,"id":4164138,"name":"Miami","cod":200}


}
