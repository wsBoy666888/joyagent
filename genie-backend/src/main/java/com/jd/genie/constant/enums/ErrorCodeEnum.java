package com.jd.genie.constant.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 错误码枚举
 * <p>
 * 一、错误码设计原则与结构规范
 * 来源分类 + 数字编号
 * <p>
 * A（用户端错误）：参数校验、权限不足等（如 A0401）
 * <p>
 * B（系统内部错误）：业务逻辑异常、程序缺陷等（如 B0501）
 * <p>
 * C（第三方服务错误）：外部接口调用失败、依赖服务异常等（如 C0301）
 * 依据阿里巴巴强制规范，错误码首位字母标识错误来源，避免与HTTP状态码混淆159。
 * <p>
 * 5位定长编码
 * 格式：[来源字母] + [模块编号] + [错误序号]，例如：
 * <p>
 * B0101：用户服务（模块01）的数据库操作失败（错误01）
 * <p>
 * C0203：支付服务（模块02）的微信API调用超时（错误03）
 * 模块编号预留步长（如01-99为用户服务、100-199为订单服务），避免后续扩展冲突59。*
 * <p>
 * 错误等级不编码
 * 错误严重性通过日志级别（INFO/WARN/ERROR）体现，而非硬编码在错误码中，符合阿里规范
 * <p>
 * 错误类型	错误码范围	示例场景	编码示例
 * 用户端错误 (A)	A0001-A9999	参数缺失、权限不足	A0401（身份未认证）
 * 系统内部错误 (B)	B0001-B9999	数据库异常、空指针、逻辑漏洞	B1001（订单状态冲突）
 * 第三方错误 (C)	C0001-C9999	API调用超时、返回数据格式异常	C2001（短信服务不可用）
 */
@Getter
@AllArgsConstructor
public enum ErrorCodeEnum {
    // 系统内部错误 (B类)
    INTERNAL_ERROR("B5001", "系统内部错误"),

    // 外部服务错误 (C类)
    // 文档服务错误 (3000-3099)
    DOC_SERVICE_PARSING_ERROR("C3001", "文档解析服务异常"),
    DOC_SERVICE_TIMEOUT("C3002", "文档服务响应超时"),
    DOC_SERVICE_CONNECTION_FAILED("C3002", "文档服务连接失败"),

    // 用户端错误 (A类)
    PARAM_INVALID("A0400", "请求参数不合法");
    private final String code;
    private final String msg;

}
