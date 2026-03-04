package org.example.common;

/***
 * 统一返回格式的meta
 * @param code
 * @param msg
 */


public record Meta(Integer code, String msg) {
    public static Meta of(ResultCode resultCode){
        return new Meta(resultCode.getCode(), resultCode.getMsg());
    }
}
