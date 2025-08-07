package com.xua.sdk.infrastructure.weixin;

import com.alibaba.fastjson2.JSON;
import com.xua.sdk.infrastructure.weixin.dto.TemplateMessageDTO;
import com.xua.sdk.types.utils.WXAccessTokenUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Scanner;

public class WeiXin {
    // 日志
    private final Logger logger = LoggerFactory.getLogger(WeiXin.class);

    // 微信公众号的appid
    private final String appid;

    // 微信公众号的密钥
    private final String secret;

    // 要推送的用户id
    private final String touser;

    // 推送信息的模版id
    private final String template_id;

    public WeiXin(String appid, String secret, String touser, String template_id) {
        this.appid = appid;
        this.secret = secret;
        this.touser = touser;
        this.template_id = template_id;
    }

    // logUrl: 日志地址 data: 要推送的模版数据
    // 将日志地址和模版数据发送给微信服务器，由微信服务器推送给用户
    public void sendTemplateMessage(String logUrl, Map<String, Map<String, String>> data) throws Exception {
        // 将APPID和SECRET组合后get发送给微信服务器，获得access_token
        String accessToken = WXAccessTokenUtils.getAccessToken(appid, secret);

        // 创建模版消息对象
        TemplateMessageDTO templateMessageDTO = new TemplateMessageDTO(touser, template_id);
        templateMessageDTO.setUrl(logUrl);
        templateMessageDTO.setData(data);

        // 用access_token构建URL
        URL url = new URL(String.format("https://api.weixin.qq.com/cgi-bin/message/template/send?access_token=%s", accessToken));
        // 建立连接
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        // 设置连接信息
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/json; utf-8");
        conn.setRequestProperty("Accept", "application/json");
        conn.setDoOutput(true);

        // 将模版信息写入输出流，随连接输出到微信服务器，由微信服务器完成推送
        try (OutputStream os = conn.getOutputStream()) {
            byte[] input = JSON.toJSONString(templateMessageDTO).getBytes(StandardCharsets.UTF_8);
            os.write(input, 0, input.length);
        }

        // 获取微信服务器返回的响应
        try (Scanner scanner = new Scanner(conn.getInputStream(), StandardCharsets.UTF_8.name())) {
            // ：获取微信服务器返回的完整响应字符串
            String response = scanner.useDelimiter("\\A").next();
            logger.info("WeiXin template message send successfully! {}", response);
        }
    }

}
