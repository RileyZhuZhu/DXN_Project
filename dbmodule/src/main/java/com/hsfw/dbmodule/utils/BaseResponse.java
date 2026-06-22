package com.hsfw.dbmodule.utils;

import org.springframework.stereotype.Component;

import java.io.Serializable;
import java.util.Map;

@Component
public class BaseResponse implements Serializable {
    private Object obj;
    private int code;
    private String message;
    private Map<String, Object> params;

    public Object getObj() {
        return obj;
    }

    public void setObj(Object obj) {
        this.obj = obj;
    }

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

    public Map<String, Object> getParams() {
        return params;
    }

    public void setParams(Map<String, Object> params) {
        this.params = params;
    }

    public static Builder buildResponse() {
        return new Builder();
    }

    public static class Builder {
        private BaseResponse response = new BaseResponse();

        public Builder setObj(Object obj) {
            response.setObj(obj);
            return this;
        }

        public Builder setCode(int code) {
            response.setCode(code);
            return this;
        }

        public Builder setMessage(String message) {
            response.setMessage(message);
            return this;
        }



        public Builder setNewObj(Object newObj) {
            this.response.setObj(newObj);
            return this;
        }

        public Builder setCode(ResponseCode responseCode, String message) {
            this.response.setCode(responseCode.getCode());
            this.response.setMessage(message);
            return this;
        }

        public Builder setCode(ResponseCode responseCode) {
            this.response.setCode(responseCode.getCode());
            return this;
        }

        public BaseResponse build() {
            return response;
        }
    }
}
