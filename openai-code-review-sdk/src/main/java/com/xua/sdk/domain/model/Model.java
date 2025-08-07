package com.xua.sdk.domain.model;

// 模型枚举，包含模型名称和描述，方便以后扩展可接入的模型
public enum Model {

    GPT_4O_MINI("gpt-4o-mini","Openai 最新模型, 价格更低, 输出质量在3.5之上4o之下, 并且支持读图"),

    ;
    private final String code;
    private final String info;

    Model(String code, String info) {
        this.code = code;
        this.info = info;
    }

    public String getCode() {
        return code;
    }

    public String getInfo() {
        return info;
    }

}
