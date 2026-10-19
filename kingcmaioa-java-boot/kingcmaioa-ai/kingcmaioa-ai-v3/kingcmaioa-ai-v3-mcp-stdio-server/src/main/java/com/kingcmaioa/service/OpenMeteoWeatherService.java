/**
 *  Kingcmaioa License Agreement
 * Copyright (c) 2018-2099, http://www.kcm123.com. All rights reserved.
 * <p>
 * Use of this software is governed by the Kingcmaioa License Agreement
 * obtained after purchasing a license from Kingcmaioa.
 * <p>
 * 1. This software is for development use only under a valid license
 * from Kingcmaioa.
 * <p>
 * 2. Redistribution of this software's source code to any third party
 * without a commercial license is strictly prohibited.
 * <p>
 * 3. Licensees may copyright their own code but cannot use segments
 * from this software for such purposes. Copyright of this software
 * remains with Kingcmaioa.
 * <p>
 * Using this software signifies agreement to this License, and the software
 * must not be used for illegal purposes.
 * <p>
 * THIS KingcmaioaSofttware IS PROVIDED "AS IS", WITHOUT WARRANTY. The author is
 * not liable for any claims arising from Kingcmaioa or illegal development.
 * <p>
 * Author: 高玥贸易有限公司
 */
package com.kingcmaioa.service;

import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class OpenMeteoWeatherService {
    
    private static final String GEOCODING_URL = "https://geocoding-api.open-meteo.com/v1/search";
    
    private static final String WEATHER_URL = "https://api.open-meteo.com/v1/forecast";
    
    // ========================= MCP Tools =========================
    
    @McpTool(description = "根据城市名称查询地理坐标信息。支持中英文城市名，返回匹配的城市列表（含经纬度、国家、行政区等）。")
    public String geocode(@McpToolParam(description = "城市名称，支持中文如'北京'或英文如'Beijing'") String cityName,
            @McpToolParam(description = "返回结果数量，默认10") int count,
            @McpToolParam(description = "返回地名的语言代码，如zh、en，默认zh") String language) {
        try {
            Map<String, Object> params = new HashMap<>();
            params.put("name", cityName);
            params.put("count", count > 0 ? count : 10);
            params.put("language", language != null ? language : "zh");
            
            String response = httpGet(GEOCODING_URL, params);
            JSONObject root = JSON.parseObject(response);
            
            if (!root.containsKey("results") || !(root.get("results") instanceof JSONArray)) {
                return "未找到城市：" + cityName;
            }
            
            JSONArray results = root.getJSONArray("results");
            if (results.isEmpty()) {
                return "未找到城市：" + cityName;
            }
            
            StringBuilder sb = new StringBuilder("找到以下城市：\n");
            for (int i = 0; i < results.size(); i++) {
                JSONObject r = results.getJSONObject(i);
                sb.append(String.format("名称: %s | 纬度: %s | 经度: %s | 国家: %s | 行政区: %s | 国家代码: %s\n",
                        r.getString("name"), r.getString("latitude"), r.getString("longitude"), r.getString("country"),
                        r.getString("admin1"), r.getString("country_code")));
            }
            return sb.toString();
            
        } catch (Exception e) {
            return "地理编码查询失败：" + e.getMessage();
        }
    }
    
    @McpTool(description = "根据城市名称获取当前天气信息，包括温度、体感温度、湿度、风速、天气状况等。内部自动完成地理编码。")
    public String getCurrentWeather(
            @McpToolParam(description = "城市名称，支持中文如'北京'或英文如'Beijing'") String cityName) {
        try {
            double[] coords = resolveCoordinates(cityName);
            if (coords == null) {
                return "未找到城市：" + cityName;
            }
            
            Map<String, Object> params = new HashMap<>();
            params.put("latitude", coords[0]);
            params.put("longitude", coords[1]);
            params.put("current",
                    "temperature_2m,relative_humidity_2m,apparent_temperature,weather_code,wind_speed_10m,"
                            + "wind_direction_10m,surface_pressure");
            params.put("timezone", "auto");
            
            String response = httpGet(WEATHER_URL, params);
            JSONObject current = JSON.parseObject(response).getJSONObject("current");
            
            return String.format(
                    "城市: %s | 纬度: %.4f | 经度: %.4f\n" + "当前时间: %s\n" + "温度: %s°C\n" + "体感温度: %s°C\n"
                            + "相对湿度: %s%%\n" + "天气: %s (%s)\n" + "风速: %s km/h\n" + "风向: %s°\n"
                            + "地表气压: %s hPa", cityName, coords[0], coords[1], current.getString("time"),
                    current.getString("temperature_2m"), current.getString("apparent_temperature"),
                    current.getString("relative_humidity_2m"), current.getString("weather_code"),
                    describeWeatherCode(current.getIntValue("weather_code")), current.getString("wind_speed_10m"),
                    current.getString("wind_direction_10m"), current.getString("surface_pressure"));
            
        } catch (Exception e) {
            return "天气查询失败：" + e.getMessage();
        }
    }
    
    @McpTool(description = "根据城市名获取未来多天的天气预报，包括每日最高/最低温度、日出日落、降水概率、风速等。")
    public String getDailyForecast(
            @McpToolParam(description = "城市名称，支持中文如'北京'或英文如'Beijing'") String cityName,
            @McpToolParam(description = "预报天数，1~16，默认7") int days) {
        try {
            double[] coords = resolveCoordinates(cityName);
            if (coords == null) {
                return "未找到城市：" + cityName;
            }
            return getDailyForecastLoc(coords[0], coords[1], days);
        } catch (Exception e) {
            return "天气预报查询失败：" + e.getMessage();
        }
    }
    
    @McpTool(description = "根据经纬度获取未来多天的天气预报，包括每日最高/最低温度、日出日落、降水概率、风速等。")
    public String getDailyForecastLoc(@McpToolParam(description = "纬度，如39.9042") double latitude,
            @McpToolParam(description = "经度，如116.4074") double longitude,
            @McpToolParam(description = "预报天数，1~16，默认7") int days) {
        try {
            int forecastDays = Math.max(1, Math.min(days, 16));
            
            Map<String, Object> params = new HashMap<>();
            params.put("latitude", latitude);
            params.put("longitude", longitude);
            params.put("daily",
                    "weather_code,temperature_2m_max,temperature_2m_min,sunrise,sunset,precipitation_probability_max,"
                            + "wind_speed_10m_max");
            params.put("timezone", "auto");
            params.put("forecast_days", forecastDays);
            
            String response = httpGet(WEATHER_URL, params);
            JSONObject daily = JSON.parseObject(response).getJSONObject("daily");
            
            JSONArray timeArray = daily.getJSONArray("time");
            int size = timeArray.size();
            
            StringBuilder sb = new StringBuilder();
            sb.append(String.format("坐标: (%.4f, %.4f) 未来 %d 天天气预报：\n", latitude, longitude, forecastDays));
            
            for (int i = 0; i < size; i++) {
                int weatherCode = daily.getJSONArray("weather_code").getIntValue(i);
                sb.append(String.format(
                        "日期: %s | 天气: %s (%s) | 最高: %s°C | 最低: %s°C | 降水概率: %s%% | 最大风速: %s km/h | 日出: %s | 日落: %s\n",
                        timeArray.getString(i), weatherCode, describeWeatherCode(weatherCode),
                        daily.getJSONArray("temperature_2m_max").getString(i),
                        daily.getJSONArray("temperature_2m_min").getString(i),
                        daily.getJSONArray("precipitation_probability_max").getString(i),
                        daily.getJSONArray("wind_speed_10m_max").getString(i),
                        daily.getJSONArray("sunrise").getString(i), daily.getJSONArray("sunset").getString(i)));
            }
            
            return sb.toString();
            
        } catch (Exception e) {
            return "天气预报查询失败：" + e.getMessage();
        }
    }
    
    // ========================= 内部方法 =========================
    
    /**
     * 统一 HTTP GET 请求方法，解决 Hutool Gzip 解压异常问题
     */
    private String httpGet(String url, Map<String, Object> params) {
        return HttpRequest.get(url).form(params).header("Accept-Encoding", "identity").execute().body();
    }
    
    /**
     * 调用 Geocoding API，将城市名解析为 [latitude, longitude]，取第一个结果
     */
    private double[] resolveCoordinates(String cityName) {
        try {
            Map<String, Object> params = new HashMap<>();
            params.put("name", cityName);
            params.put("count", 1);
            params.put("language", "zh");
            
            String response = httpGet(GEOCODING_URL, params);
            JSONArray results = JSON.parseObject(response).getJSONArray("results");
            
            if (results != null && !results.isEmpty()) {
                JSONObject first = results.getJSONObject(0);
                return new double[] {first.getDoubleValue("latitude"), first.getDoubleValue("longitude")};
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    /**
     * WMO 天气代码 -> 中文描述
     */
    private String describeWeatherCode(int code) {
        switch (code) {
            case 0:
                return "晴朗";
            case 1:
                return "大部晴朗";
            case 2:
                return "多云";
            case 3:
                return "阴天";
            case 45:
            case 48:
                return "雾";
            case 51:
            case 53:
            case 55:
                return "毛毛雨";
            case 56:
            case 57:
                return "冻毛毛雨";
            case 61:
            case 63:
            case 65:
                return "雨";
            case 66:
            case 67:
                return "冻雨";
            case 71:
            case 73:
            case 75:
                return "雪";
            case 77:
                return "雪粒";
            case 80:
            case 81:
            case 82:
                return "阵雨";
            case 85:
            case 86:
                return "阵雪";
            case 95:
                return "雷暴";
            case 96:
            case 99:
                return "雷暴伴冰雹";
            default:
                return "未知天气";
        }
    }
}
