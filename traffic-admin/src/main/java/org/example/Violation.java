package org.example;


/**
 * 先定义数据模型
 * @param carId
 * @param type
 * @param fine
 * @param isPaid
 */
public record Violation(String carId, String type, int fine, boolean isPaid) {
}
