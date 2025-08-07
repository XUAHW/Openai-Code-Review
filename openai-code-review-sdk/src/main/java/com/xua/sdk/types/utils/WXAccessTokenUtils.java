package com.xua.sdk.types.utils;

import com.alibaba.fastjson2.JSON;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class WXAccessTokenUtils {
    private static final String GRANT_TYPE = "client_credential";
    private static final String URL_TEMPLATE = "https://api.weixin.qq.com/cgi-bin/token?grant_type=%s&appid=%s&secret=%s";

    // 将APPID和SECRET组合后get发送给微信服务器，获得access_token
    public static String getAccessToken(String APPID, String SECRET) {
        try {
            // 将预定义的URL模板URL_TEMPLATE中的占位符%s依次替换为GRANT_TYPE、APPID和SECRET三个参数
            String urlString = String.format(URL_TEMPLATE, GRANT_TYPE, APPID, SECRET);
            // 转换为URL对象
            URL url = new URL(urlString);
            // 获得连接对象
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            // 设置请求方法为GET
            connection.setRequestMethod("GET");

            // 获取响应码
            int responseCode = connection.getResponseCode();
            System.out.println("Wechat Response Code: " + responseCode);

            // 如果响应码为200，则说明请求成功
            if (responseCode == HttpURLConnection.HTTP_OK) {
                // 获取响应内容
                BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                String inputLine;
                StringBuilder response = new StringBuilder();

                while ((inputLine = in.readLine()) != null) {
                    response.append(inputLine);
                }
                in.close();

                // 打印响应内容
                System.out.println("Wechat Response: " + response.toString());

                // 将响应内容转换为Token对象
                Token token = JSON.parseObject(response.toString(), Token.class);
                // 返回access_token
                return token.getAccess_token();
            } else {
                System.out.println("Wechat GET request failed");
                return null;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static class Token {
        // 访问令牌
        private String access_token;
        private Integer expires_in;

        public String getAccess_token() {
            return access_token;
        }

        public void setAccess_token(String access_token) {
            this.access_token = access_token;
        }

        public Integer getExpires_in() {
            return expires_in;
        }

        public void setExpires_in(Integer expires_in) {
            this.expires_in = expires_in;
        }
    }


}
