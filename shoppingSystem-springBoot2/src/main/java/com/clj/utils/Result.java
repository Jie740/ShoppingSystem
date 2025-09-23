package com.clj.utils;

import lombok.Data;

import java.util.List;

@Data
public class Result {
    private boolean success;
    private Object data;
    private List<Object> list;
    private String msg;

    public Result() {
    }

    public Result(boolean success, Object data, List<Object> list, String message) {
        this.success = success;
        this.data = data;
        this.list = list;
        this.msg = message;
    }

    public static Result ok(){
        return new Result(true,null,null,null);
    }

    public static Result ok(Object data){
        return new Result(true,data,null,null);
    }

    public static Result ok(List<Object> list){
        return new Result(true,null,list,null);
    }

    public static Result fail(String message){
        return new Result(false,null,null,message);
    }
}
