package com.xua.sdk.test;

import com.alibaba.fastjson2.JSON;
import com.xua.sdk.OpenAiCodeReview;
import com.xua.sdk.domain.model.ChatCompletionSyncResponse;
import org.junit.Test;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.*;
import java.nio.charset.StandardCharsets;

public class ApiTest {
    public static void main(String[] args) {

    }

    @Test
    public void test_http() throws IOException {
        String apiKeySecret = "sk-niFhra72GcRwpCl5bPkZ4bIvlKafWSUEVMOiwOgXoCoo8Trd";

        URL url = new URL("https://api.chatanywhere.tech/v1/chat/completions");
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();

        connection.setRequestMethod("POST");
        connection.setRequestProperty("Authorization", "Bearer " + apiKeySecret);
        connection.setRequestProperty("Content-Type", "application/json");
        connection.setDoOutput(true);

        String code = "1+1";


        String jsonInpuString = "{"
                + "\"model\":\"gpt-4o-mini\","
                + "\"messages\": ["
                + "    {"
                + "        \"role\": \"user\","
                + "        \"content\": \"你是一个高级编程架构师，精通各类场景方案、架构设计和编程语言请，请您根据git diff记录，对代码做出评审。代码为: " + code + "\""
                + "    }"
                + "],"
                + "\"temperature\":0.7"
                + "}";


        try(OutputStream os = connection.getOutputStream()){
            // 转换为字节码
            byte[] input = jsonInpuString.getBytes(StandardCharsets.UTF_8);
            // 写入输出流(发出去的数据)
            os.write(input);
        }

        int responseCode = connection.getResponseCode();
        System.out.println(responseCode);

        // 读取响应的输入流(接收的数据)
        BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
        String inputLine;

        StringBuilder content = new StringBuilder();
        while ((inputLine = in.readLine()) != null){
            content.append(inputLine);
        }

        in.close();
        connection.disconnect();


        ChatCompletionSyncResponse response = JSON.parseObject(content.toString(), ChatCompletionSyncResponse.class);
        System.out.println(response.getChoices().get(0).getMessage().getContent());

    }

    @Test
    public void test_http2() throws Exception {
        System.out.println(OpenAiCodeReview.codeReview("1+1"));
    }

}
