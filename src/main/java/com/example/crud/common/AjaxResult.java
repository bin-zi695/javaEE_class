package com.example.crud.common;

import java.util.HashMap;

public class AjaxResult extends HashMap<String, Object> {

    // 状态码
    public static final String CODE_TAG = "code";
    // 返回消息
    public static final String MSG_TAG = "msg";
    // 数据对象
    public static final String DATA_TAG = "data";

    public AjaxResult() {
    }

    public AjaxResult(int code, String msg) {
        super.put(CODE_TAG, code);
        super.put(MSG_TAG, msg);
    }

    public AjaxResult(int code, String msg, Object data) {
        super.put(CODE_TAG, code);
        super.put(MSG_TAG, msg);
        if (data != null) {
            super.put(DATA_TAG, data);
        }
    }

    // 成功方法
    public static AjaxResult success() {
        return success("success");
    }

    public static AjaxResult success(String msg) {
        return success(msg, null);
    }

    // 全参成功方法
    public static AjaxResult success(String msg, Object data) {
        return new AjaxResult(200, msg, data);
    }

    // 失败方法
    public static AjaxResult error(String msg) {
        return error(msg, null);
    }

    public static AjaxResult error(String msg, Object data) {
        return new AjaxResult(400, msg, data);
    }
}
