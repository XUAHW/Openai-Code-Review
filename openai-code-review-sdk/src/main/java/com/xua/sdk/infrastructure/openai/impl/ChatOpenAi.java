package com.xua.sdk.infrastructure.openai.impl;

import com.alibaba.fastjson2.JSON;
import com.xua.sdk.infrastructure.openai.IOpenAI;
import com.xua.sdk.infrastructure.openai.dto.ChatCompletionRequestDTO;
import com.xua.sdk.infrastructure.openai.dto.ChatCompletionSyncResponseDTO;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

// AI接口实现
public class ChatOpenAi implements IOpenAI {
    // 接口地址
    private final String apiHost;
    // 密钥
    private final String apiKeySecret;

    public ChatOpenAi(String apiHost, String apiKeySecret) {
        this.apiHost = apiHost;
        this.apiKeySecret = apiKeySecret;
    }

    // 调用接口，将信息发给AI接口，接收响应的结果
    @Override
    public ChatCompletionSyncResponseDTO completions(ChatCompletionRequestDTO requestDTO) throws Exception {
        // 创建URL，建立连接，并设置连接头
        URL url = new URL(apiHost);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("POST");
        connection.setRequestProperty("Authorization", "Bearer " + apiKeySecret);
        connection.setRequestProperty("Content-Type", "application/json");
        connection.setDoOutput(true);

        // 将ChatCompletionRequestDTO写入到输出流，由OpenAI服务器接收，格式见ChatAnyWhere具体要求
        try (OutputStream os = connection.getOutputStream()) {
            byte[] input = JSON.toJSONString(requestDTO).getBytes(StandardCharsets.UTF_8);
            os.write(input, 0, input.length);
        }

        // 获取响应内容
        BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
        String inputLine;
        StringBuilder content = new StringBuilder();
        while ((inputLine = in.readLine()) != null) {
            content.append(inputLine);
        }

        in.close();
        connection.disconnect();

        // 将响应内容转化为ChatCompletionSyncResponseDTO对象返回
        return JSON.parseObject(content.toString(), ChatCompletionSyncResponseDTO.class);

    }
}
