package org.example.common;

public enum ResultCode {
    SUCCESS(200,"操作成功"),
    FAIL(500,"操作失败"),
    CUSTOM_ONE(0, "成功"),
    CUSTOM_TWO(1, "失败"),
    ;

    private final Integer code;
    private final String msg;

    ResultCode(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public String getMsg() {
        return msg;
    }

    public Integer getCode() {
        return code;
    }
}
