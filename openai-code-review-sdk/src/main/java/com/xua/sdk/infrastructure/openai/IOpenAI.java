package com.xua.sdk.infrastructure.openai;

import com.xua.sdk.infrastructure.openai.dto.ChatCompletionRequestDTO;
import com.xua.sdk.infrastructure.openai.dto.ChatCompletionSyncResponseDTO;

public interface IOpenAI {
    ChatCompletionSyncResponseDTO completions(ChatCompletionRequestDTO requestDTO) throws Exception;
}
