package com.deep.ground.common.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {
    /**
     * 状态码
     */
    private Integer code;

    /**
     * 提示信息
     */
    private String message;

    /**
     * 实际数据
     */
    private T data;

    /**
     * 当前时间戳
     */
    private Long timestamp;

    /**
     * 成功返回
     */
    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(200, "登录成功", data, System.currentTimeMillis());
    }

    /**
     * 自定义成功信息
     */
    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>(200, message, data, System.currentTimeMillis());
    }

    /**
     * 失败返回
     */
    public static <T> ApiResponse<T> error(Integer code, String message) {
        return new ApiResponse<>(code, message, null, System.currentTimeMillis());
    }
}
