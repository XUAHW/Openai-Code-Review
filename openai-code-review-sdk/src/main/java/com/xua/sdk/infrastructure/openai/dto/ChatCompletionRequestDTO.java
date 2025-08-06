package com.xua.sdk.infrastructure.openai.dto;

import com.xua.sdk.domain.model.ChatCompletionRequest;
import com.xua.sdk.domain.model.Model;

import java.util.List;

public class ChatCompletionRequestDTO {
    private String model = Model.GPT_4O_MINI.getCode();
    private List<ChatCompletionRequestDTO.Prompt> messages;
    private double temperature;

    public static class Prompt {
        private String role;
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
