package com.xiaoqin.bookkeeping.entity;

// 包路径示例：com.xiaoqin.bookkeeping.vo
public class Result<T> {
    // 状态码（如200成功、500失败）
    private int code;
    // 提示信息
    private String message;
    // 数据体（泛型，支持不同类型的data）
    private T data;

    // 无参构造器
    public Result() {}

    // 全参构造器
    public Result(int code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    // 静态快捷方法（简化调用，推荐）
    public static <T> Result<T> success(T data) {
        return new Result<>(200, "success", data);
    }

    public static <T> Result<T> fail(int code, String message) {
        return new Result<>(code, message, null);
    }

    // Getter + Setter
    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}