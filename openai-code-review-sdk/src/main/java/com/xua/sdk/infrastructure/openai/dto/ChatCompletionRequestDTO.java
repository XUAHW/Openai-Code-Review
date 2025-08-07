package com.xua.sdk.infrastructure.openai.dto;

import com.xua.sdk.domain.model.Model;

import java.util.List;

public class ChatCompletionRequestDTO {
    // 使用的模型
    private String model = Model.GPT_4O_MINI.getCode();
    // 发送的信息
    private List<ChatCompletionRequestDTO.Prompt> messages;
    // 温度系数，控制回答的温度
    private double temperature;

    public static class Prompt {
        // 角色
        private String role;
        // 发送的内容
        private String content;

        public Prompt() {
        }

        public Prompt(String role, String content) {
            this.role = role;
            this.content = content;
        }

        public String getRole() {
            return role;
        }

        public void setRole(String role) {
            this.role = role;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }

    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public List<ChatCompletionRequestDTO.Prompt> getMessages() {
        return messages;
    }

    public void setMessages(List<ChatCompletionRequestDTO.Prompt> messages) {
        this.messages = messages;
    }

    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }
}
