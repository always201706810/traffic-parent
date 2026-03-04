package org.example.common;

/**
 * 统一返回结果包装
 * @param <T> 范型， 盒子里装的实际数据类型
 */

public record Result<T>(Meta meta, T data) {

    public static <T> Result<T> success(T data) {
        return new Result<>(Meta.of(ResultCode.SUCCESS), data);
    }
    public static <T> Result<T> fail(String msg) {
        return new Result<>(Meta.of(ResultCode.FAIL),null);
    }
}
