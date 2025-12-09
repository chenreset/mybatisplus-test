package com.cc.util;

import lombok.Data;

import java.util.HashMap;
import java.util.Map;

@Data
public class R {
    private Boolean Ok;
    private int code;
    private String message;
    private Map<String, Object> data = new HashMap<String, Object>();
    private R(){}
    public static R ok(){
        R r = new R();
        r.code = 200;
        r.setOk(true);
        r.setMessage("请求成功");
        return r;
    }
    public static R error(){
        R r = new R();
        r.setCode(201);
        r.setOk(false);
        return r;
    }
    public R success(Boolean success){
        this.setOk(success);
        return this;
    }
    public R message(String message){
        this.setMessage(message);
        return this;
    }
    public R data(String key, Object value){
        this.data.put(key, value);
        return this;
    }
    public R data(Map<String, Object> map){
        this.setData(map);
        return this;
    }
}
