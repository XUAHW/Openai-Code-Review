package com.xua.sdk.infrastructure.openai.dto;

import com.xua.sdk.domain.model.ChatCompletionSyncResponse;

import java.util.List;

public class ChatCompletionSyncResponseDTO {
    private String id;
    private List<ChatCompletionSyncResponseDTO.Choice> choices;
    private long created;
    private String model;
    private String object;
    private ChatCompletionSyncResponseDTO.Usage usage;
    private String systemFingerprint;


    // getter方法
    public String getId() { return id; }
    public List<ChatCompletionSyncResponseDTO.Choice> getChoices() { return choices; }
    public long getCreated() { return created; }
    public String getModel() { return model; }
    public String getObject() { return object; }
    public ChatCompletionSyncResponseDTO.Usage getUsage() { return usage; }
    public String getSystemFingerprint() { return systemFingerprint; }


    // setter方法
    public void setId(String id) { this.id = id; }
    public void setChoices(List<ChatCompletionSyncResponseDTO.Choice> choices) { this.choices = choices; }
    public void setCreated(long created) { this.created = created; }
    public void setModel(String model) { this.model = model; }
    public void setObject(String object) { this.object = object; }
    public void setUsage(ChatCompletionSyncResponseDTO.Usage usage) { this.usage = usage; }
    public void setSystemFingerprint(String systemFingerprint) { this.systemFingerprint = systemFingerprint; }

    /**
     * 响应选项（含流式delta和非流式message）
     */
    public static class Choice {
        private int index;
        private ChatCompletionSyncResponseDTO.Message message; // 非流式响应使用
        private Object logprobs;
        private String finishReason;

        // Getters
        public int getIndex() { return index; }
        public ChatCompletionSyncResponseDTO.Message getMessage() { return message; }
        public Object getLogprobs() { return logprobs; }
        public String getFinishReason() { return finishReason; }

        // Setters
        public void setIndex(int index) { this.index = index; }
        public void setMessage(ChatCompletionSyncResponseDTO.Message message) { this.message = message; }
        public void setLogprobs(Object logprobs) { this.logprobs = logprobs; }
        public void setFinishReason(String finishReason) { this.finishReason = finishReason; }
    }

    public static class Message {
        private String role;
        private String content;
        private List<Object> annotations;

        public String getRole() { return role; }
        public String getContent() { return content; }
        public List<Object> getAnnotations() { return annotations; }

        // Setters
        public void setRole(String role) { this.role = role; }
        public void setContent(String content) { this.content = content; }
        public void setAnnotations(List<Object> annotations) { this.annotations = annotations; }
    }

    /**
     * Token 使用统计（含详细分类）
     */
    public static class Usage {
        private int promptTokens;
        private int completionTokens;
        private int totalTokens;
        private ChatCompletionSyncResponseDTO.CompletionTokensDetails completionTokensDetails;
        private ChatCompletionSyncResponseDTO.PromptTokensDetails promptTokensDetails;

        // Getters
        public int getPromptTokens() { return promptTokens; }
        public int getCompletionTokens() { return completionTokens; }
        public int getTotalTokens() { return totalTokens; }
        public ChatCompletionSyncResponseDTO.CompletionTokensDetails getCompletionTokensDetails() { return completionTokensDetails; }
        public ChatCompletionSyncResponseDTO.PromptTokensDetails getPromptTokensDetails() { return promptTokensDetails; }

        // Setters
        public void setPromptTokens(int promptTokens) { this.promptTokens = promptTokens; }
        public void setCompletionTokens(int completionTokens) { this.completionTokens = completionTokens; }
        public void setTotalTokens(int totalTokens) { this.totalTokens = totalTokens; }
        public void setCompletionTokensDetails(ChatCompletionSyncResponseDTO.CompletionTokensDetails completionTokensDetails) { this.completionTokensDetails = completionTokensDetails; }

    }

    public static class CompletionTokensDetails {
        private int audioTokens;
        private int reasoningTokens; // 推理类Token（如代码分析）


        public int getAudioTokens() { return audioTokens; }
        public int getReasoningTokens() { return reasoningTokens; }

        // Setters
        public void setAudioTokens(int audioTokens) { this.audioTokens = audioTokens; }
        public void setReasoningTokens(int reasoningTokens) { this.reasoningTokens = reasoningTokens; }
    }
    public static class PromptTokensDetails {
        private int audioTokens;
        private int cached_tokens; // 推理类Token（如代码分析）


        public int getAudioTokens() { return audioTokens; }
        public int getCached_tokens() { return cached_tokens; }

        // Setters
        public void setAudioTokens(int audioTokens) { this.audioTokens = audioTokens; }
        public void setCached_tokens(int cached_tokens) { this.cached_tokens = cached_tokens; }

    }
}
