package org.example.common;

/**
 * 统一返回结果包装
 * @param <T> 范型， 盒子里装的实际数据类型
 */
public record Result<T>(Integer code, String msg, T data) {
    public static <T> Result<T> success(T data) {
        return new Result<>(200,"操作成功", data);
    }
    public static <T> Result<T> fail(String msg) {
        return new Result<>(500,msg,null);
    }
}
