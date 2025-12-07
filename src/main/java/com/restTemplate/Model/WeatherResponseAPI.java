package com.restTemplate.Model;

import lombok.Data;

import java.util.List;
@Data
public class WeatherResponseAPI {
    private String name;
    private Main main;
    private Wind wind;
    private List<Weather> weather;

    @Data
    public static class Wind{
        private int speed;
        private int deg;

        public Wind(int speed, int deg) {
            this.speed = speed;
            this.deg = deg;
        }

        public Wind() {
        }

        public int getSpeed() {
            return speed;
        }

        public void setSpeed(int speed) {
            this.speed = speed;
        }

        public int getDeg() {
            return deg;
        }

        public void setDeg(int deg) {
            this.deg = deg;
        }
    }
    @Data
    public static class Main {
        private double temp;
        private double feels_like;
        private int humidity;

        public double getTemp() {
            return temp;
        }
        public void setTemp(double temp) {
            this.temp = temp;
        }
        public double getFeels_like() {
            return feels_like;
        }
        public void setFeels_like(double feels_like) {
            this.feels_like = feels_like;
        }
        public int getHumidity() {
            return humidity;
        }
        public void setHumidity(int humidity) {
            this.humidity = humidity;
        }
    }
    @Data
    public static class Weather {
        private String main;
        private String description;

        public String getMain() {
            return main;
        }
        public void setMain(String main) {
            this.main = main;
        }
        public String getDescription() {
            return description;
        }
        public void setDescription(String description) {
            this.description = description;
        }
    }

//    @Override
//    public String toString() {
//        return "WeatherResponseAPI{" +
//                "cityName='" + cityName + '\'' +
//                ", main=" + main +
//                ", wind=" + wind +
//                ", weather=" + weather +
//                '}';
//    }
}
