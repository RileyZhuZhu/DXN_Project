package com.hsfw.pmauthzuul.exception;


import com.hsfw.dbmodule.utils.BaseResponse;

/**
 * Created by RAZR on 16:36 2019/3/22.
 */
public class CustomException extends RuntimeException {
    private BaseResponse baseResponse;

    public BaseResponse getBaseResponse() {
        return baseResponse;
    }

    public CustomException(BaseResponse baseResponse) {
        this.baseResponse= baseResponse;
    }

    public void setBaseResponse(BaseResponse baseResponse) {
        this.baseResponse = baseResponse;
    }
}
