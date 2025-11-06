package com.example.assignment13zgurley;

import org.json.JSONObject;

public class Weather {
    public double temp, tempMax, tempMin, windSpeed, windDegree;
    public int humidity, cloundiness;
    public String description;

    public String icon;
    public Weather() {
    }

    public Weather(JSONObject jsonObject) {
        this.temp = jsonObject.optJSONObject("main").optDouble("temp");
        this.tempMax = jsonObject.optJSONObject("main").optDouble("temp_max");
        this.tempMin = jsonObject.optJSONObject("main").optDouble("temp_min");
        this.humidity = jsonObject.optJSONObject("main").optInt("humidity");
        this.description = jsonObject.optJSONArray("weather")
                .optJSONObject(0).optString("description");
        this.icon = jsonObject.optJSONArray("weather")
                .optJSONObject(0).optString("icon");
        this.windSpeed = jsonObject.optJSONObject("wind").optDouble("speed");
        this.windDegree = jsonObject.optJSONObject("wind").optInt("deg");
        this.cloundiness = jsonObject.optJSONObject("clouds").optInt("all");
    }
    /*
    {"coord":{"lon":-80.8447,"lat":35.2257},
    "weather":[{"id":800,"main":"Clear","description":"clear sky","icon":"01n"}],
    "base":"stations",
    "main":{"temp":284.37,"feels_like":283.32,
    "temp_min":282.34,"temp_max":285.94,"pressure":1023,
    "humidity":68,"sea_level":1023,"grnd_level":997},
    "visibility":10000,"wind":{"speed":2.57,"deg":340},
    "clouds":{"all":0},"dt":1762221823,"sys":{"type":2,"id":2007844,
    "country":"US","sunrise":1762170409,"sunset":1762208820},
    "timezone":-18000,"id":4460243,"name":"Charlotte","cod":200}
     */
}
