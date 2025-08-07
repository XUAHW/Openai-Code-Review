package com.xua.sdk.domain.service.impl;

import com.xua.sdk.domain.service.AbstractOpenAiCodeReviewService;
import com.xua.sdk.infrastructure.github.GitCommand;
import com.xua.sdk.infrastructure.openai.IOpenAI;
import com.xua.sdk.infrastructure.openai.dto.ChatCompletionRequestDTO;
import com.xua.sdk.infrastructure.openai.dto.ChatCompletionSyncResponseDTO;
import com.xua.sdk.infrastructure.weixin.WeiXin;
import com.xua.sdk.infrastructure.weixin.dto.TemplateMessageDTO;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import com.xua.sdk.domain.model.Model;

public class OpenAiCodeReviewService extends AbstractOpenAiCodeReviewService {
    public OpenAiCodeReviewService(GitCommand gitCommand, IOpenAI openAI, WeiXin weiXin) {
        super(gitCommand, openAI, weiXin);
    }

    // 获取最新两次commit的差异信息
    @Override
    protected String getDiffCode() throws IOException, InterruptedException {
        return gitCommand.diff();
    }

    // 输入差异信息，得到评审结果
    @Override
    protected String codeReview(String diffCode) throws Exception {
        // 构建请求体
        ChatCompletionRequestDTO chatCompletionRequest = new ChatCompletionRequestDTO();
        chatCompletionRequest.setModel(Model.GPT_4O_MINI.getCode());
        chatCompletionRequest.setMessages(new ArrayList<ChatCompletionRequestDTO.Prompt>() {
            private static final long serialVersionUID = -7988151926241837899L;

            {
                add(new ChatCompletionRequestDTO.Prompt("user", "你是一个高级编程架构师，精通各类场景方案、架构设计和编程语言请，请您根据git diff记录，对代码做出评审。代码如下:"));
                add(new ChatCompletionRequestDTO.Prompt("user", diffCode));
            }
        });

        // 得到响应
        ChatCompletionSyncResponseDTO completions = openAI.completions(chatCompletionRequest);
        // 从响应中获取具体内容
        ChatCompletionSyncResponseDTO.Message message = completions.getChoices().get(0).getMessage();
        return message.getContent();
    }

    // 先将代码clone到actions的环境，创建日志目录，将ai评审信息写入文件，提交并推送
    @Override
    protected String recordCodeReview(String recommend) throws Exception {
        return gitCommand.commitAndPush(recommend);
    }

    // logUrl: 日志地址 data: 要推送的模版数据
    // 将日志地址和模版数据发送给微信服务器，由微信服务器推送给用户
    @Override
    protected void pushMessage(String logUrl) throws Exception {
        Map<String, Map<String, String>> data = new HashMap<>();
        TemplateMessageDTO.put(data, TemplateMessageDTO.TemplateKey.REPO_NAME, gitCommand.getProject());
        TemplateMessageDTO.put(data, TemplateMessageDTO.TemplateKey.BRANCH_NAME, gitCommand.getBranch());
        TemplateMessageDTO.put(data, TemplateMessageDTO.TemplateKey.COMMIT_AUTHOR, gitCommand.getAuthor());
        TemplateMessageDTO.put(data, TemplateMessageDTO.TemplateKey.COMMIT_MESSAGE, gitCommand.getMessage());
        weiXin.sendTemplateMessage(logUrl, data);
    }

}
