package com.deep.ground.common.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;


/**
 * @author Eliauk
 */
@Getter
@AllArgsConstructor
public enum ErrorCodeExceptionEnum {
    /**
     * 处理成功
     */
    SUCCESS("200", "OK"),
    /**
     * 系统异常
     */
    SYSTEM_ERROR("500001", "系统异常"),
    /**
     * 请登录
     */
    AUTHENTICATION_ERROR("500002", "请登录"),
    /**
     * 账号在异地登录，请重新登录。
     */
    USER_OTHER_LOGIN_ERROR("500003", "账号在异地登录，请重新登录。"),
    /**
     * 参数异常
     */
    PARAM_ERROR("500004", "参数异常"),
    /**
     * 短信验证码错误
     */
    SMS_CODE_ERROR("500005", "短信验证码错误"),
    /**
     * 操作失败
     */
    ABNORMAL_OPERATION("500006", "操作失败"),
    /**
     * 地图Api调用失败
     */
    MAP_CALL_FAILED("500007", "地图Api调用失败"),
    /**
     * 微信支付异常
     */
    WX_PAY_ERROR("500008", "微信支付异常"),
    /**
     * 微信小程序配置异常
     */
    WX_MINI_PROGRAM_CONFIG_ERROR("500009", "微信小程序配置异常"),
    /**
     * 微信公众号配置异常
     */
    WX_OFFICIAL_ACCOUNTS_CONFIG_ERROR("500010", "微信公众号配置异常"),
    /**
     * 用户异常
     */
    USER_ERROR("500011", "用户异常"),
    /**
     * 系统繁忙
     */
    SYSTEM_BUSY("500012", "系统繁忙"),
    /**
     * 用户密码错误
     */
    USER_PASSWORD_ERROR("500013", "用户密码错误"),
    /**
     * 请求方式错误
     */
    REQUEST_METHOD_ERROR("500014", "请求方式错误"),
    /**
     * 后台用户异常
     */
    BACKSTAGE_USER_ERROR("500015", "后台用户异常"),
    /**
     * 微信小程序配置异常
     */
    TAK_TOK_MINI_PROGRAM_CONFIG_ERROR("500016", "抖音小程序配置异常"),
    /**
     * 图形验证码错误
     */
    GRAPHIC_VERIFICATION_CODE_ERROR("500019", "图形验证码错误"),
    /**
     * 用户手机号已存在
     */
    USER_TEL_EXIST("500020", "用户手机号已存在"),
    /**
     * 短信发送重复
     */
    SMS_SEND_REPEAT("500021", "验证码获取失败,%s秒后可重新发送"),
    /**
     * 图形码发送重复
     */
    GRAPHIC_VERIFICATION_SEND_REPEAT("500022", " 图形码获取失败,%s秒后可重新发送"),
    /**
     * 系统维护中
     */
    SYSTEM_MAINTENANCE_IN_PROGRESS("500023", "系统维护中"),

    PRODUCT_EXPIRE("500032", "商品失效"),
    COUPON_USER_NOT_EXIST("500033", "优惠卷失效"),
    PRODUCT_STOCK_NOT_ENOUGH("500034", "库存不足"),
    ORDER_NOT_EXIST("500035", "订单不存在"),
    ADDRESS_NOT_EXIST("500036", "收货地址不存在"),
    USER_INFO_ERROR("500037", "用户信息异常"),
    ORDER_AFTER_NOT_EXIST("500038", "订单不符合退款条件"),
    //售后失败
    ORDER_AFTER_FAIL("500039", "售后失败"),

    CART_EMPTY("500040", "购物车商品失效"),

    //售后无权限
    ORDER_AFTER_NO_PERMISSION("500041", "无权限"),
    //不支持多类型商品同时下单
    ORDER_NOT_SUPPORT_MULTIPLE_PRODUCT_TYPES("500042", "不支持多类型商品同时下单"),


    //请选择退款类型
    ORDER_AFTER_SELECT_REFUND_TYPE("500043", "请选择退款类型"),

    //不符合催发货条件
    ORDER_NOT_SUPPORT_REMIND_SHIPPING("500044", "不符合催发货条件"),

    //请勿重复催发货
    ORDER_REMIND_SHIPPING_REPEAT("500045", "已收到了您的催促,为您加急发货"),

    /**
     * 请求超限
     */
    SYSTEM_OVER_LIMIT("500026", "系统正在处理中,请勿重复点击"),

    /**
     * IM异常
     */
    IM_SYSTEM_ERROR("500027", "IM异常"),

    //会员信息错误
    USER_MEMBER_INFO_ERROR("500028", "会员信息错误"),
    ;


    final String code;

    final String msg;

}
