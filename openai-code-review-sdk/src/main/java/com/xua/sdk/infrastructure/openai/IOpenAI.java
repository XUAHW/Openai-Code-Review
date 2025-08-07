package com.xua.sdk.infrastructure.openai;

import com.xua.sdk.infrastructure.openai.dto.ChatCompletionRequestDTO;
import com.xua.sdk.infrastructure.openai.dto.ChatCompletionSyncResponseDTO;

// AI接口
public interface IOpenAI {
    ChatCompletionSyncResponseDTO completions(ChatCompletionRequestDTO requestDTO) throws Exception;
}
