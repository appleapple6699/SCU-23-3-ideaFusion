package com.example.collab.common;

public class ApiResponse<T> {
  private int errorCode;
  private String msg;
  private T data;
  public static <T> ApiResponse<T> ok(T data) {
    ApiResponse<T> r = new ApiResponse<>();
    r.errorCode = 0;
    r.msg = "";
    r.data = data;
    return r;
  }
  public static <T> ApiResponse<T> fail(int code, String msg) {
    ApiResponse<T> r = new ApiResponse<>();
    r.errorCode = code;
    r.msg = msg;
    r.data = null;
    return r;
  }
  public int getErrorCode() { return errorCode; }
  public void setErrorCode(int errorCode) { this.errorCode = errorCode; }
  public String getMsg() { return msg; }
  public void setMsg(String msg) { this.msg = msg; }
  public T getData() { return data; }
  public void setData(T data) { this.data = data; }
}
