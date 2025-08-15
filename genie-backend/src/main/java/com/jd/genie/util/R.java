/*
 *
 *      Copyright (c) 2018-2025, ipa All rights reserved.
 *
 *  Redistribution and use in source and binary forms, with or without
 *  modification, are permitted provided that the following conditions are met:
 *
 * Redistributions of source code must retain the above copyright notice,
 *  this list of conditions and the following disclaimer.
 *  Redistributions in binary form must reproduce the above copyright
 *  notice, this list of conditions and the following disclaimer in the
 *  documentation and/or other materials provided with the distribution.
 *  Neither the name of the pig4cloud.com developer nor the names of its
 *  contributors may be used to endorse or promote products derived from
 *  this software without specific prior written permission.
 *  Author: ipa
 *
 */

package com.jd.genie.util;

import com.jd.genie.constant.CommonConstants;
import com.jd.genie.constant.enums.ErrorCodeEnum;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * 响应信息主体
 *
 * @param <T>
 * @author ipa
 */
@Builder
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class R<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    @Getter
    @Setter
    // @ApiModelProperty(value = "返回标记：成功标记=0，失败标记=1")
    private int code;

    @Getter
    @Setter
    // @ApiModelProperty(value = "返回信息")
    private String msg;

    @Getter
    @Setter
    // @ApiModelProperty(value = "数据")
    private T data;

    @Getter
    @Setter
    // @ApiModelProperty(value = "traceId")
    private String traceId;

    public static <T> R<T> ok() {
        return restResult(null, CommonConstants.SUCCESS, null);
    }

    public static <T> R<T> ok(T data) {
        return restResult(data, CommonConstants.SUCCESS, null);
    }

    public static <T> R<T> ok(T data, String msg) {
        return restResult(data, CommonConstants.SUCCESS, msg);
    }

    public static <T> R<T> failed() {
        return restResult(null, CommonConstants.FAIL, null);
    }

    public static <T> R<T> failed(String msg) {
        return restResult(null, CommonConstants.FAIL, msg);
    }

    public static <T> R<T> failed(T data) {
        return restResult(data, CommonConstants.FAIL, null);
    }

    public static <T> R<T> failed(T data, String msg) {
        return restResult(data, CommonConstants.FAIL, msg);
    }

    public static <T> R<T> error(ErrorCodeEnum errorCode) {
        String msg = "[" + errorCode.getCode() + "]" + errorCode.getMsg();

        return restResult(null, CommonConstants.FAIL, msg);
    }
    /**
     * 自定义错误码
     * 对于第三方接口，返回的数据千奇百怪，我们做错误码统一处理，返回给前端，方便排查是内部问题还是外部错误问题
     * @param code 错误码 架构定义的错误码
     * @param msg 错误描述 外部描述或者用架构描述
     * @param <T> 泛型
     * @return  R
     */
    public static <T> R<T> error(String code, String msg) {
        msg = "[" + code + "]" + msg;
        return restResult(null, CommonConstants.FAIL, msg);
    }

    private static <T> R<T> restResult(T data, int code, String msg) {
        R<T> apiResult = new R<>();
        apiResult.setCode(code);
        apiResult.setData(data);
        apiResult.setMsg(msg);
//        apiResult.setTraceId(TraceUtils.getTrace());
        return apiResult;
    }

}
