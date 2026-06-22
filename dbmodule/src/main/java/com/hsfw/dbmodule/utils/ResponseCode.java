package com.hsfw.dbmodule.utils;

/**
 * Created by RAZR on 15:58 2019/3/22.
 */
public enum ResponseCode {
    /*
    请求返回状态码和说明信息
     */
    SUCCESS(200, "成功"),

    BAD_REQUEST(400, "参数或者语法不对"),
    UNAUTHORIZED(401, "认证失败"),
    LOGIN_ERROR(402, "登陆失败，用户无效或密码无效"),
    FORBIDDEN(403, "禁止访问"),
    NOT_FOUND(404, "请求的资源不存在"),
    OPERATE_ERROR(405, "操作失败，请求操作的资源不存在"),
    TIME_OUT(408, "请求超时"),
    NO_DATA(409, "未查询到数据"),

    INSERT_ERROR(409, "新增失败"),
    DELETE_ERROR(410, "删除失败"),
    UPDATE_ERROR(411, "更新失败"),
    COPY_ERROR(412, "复制失败"),
    VERSION_ERROR(413, "数据库版本不匹配，请更新数据库！否则可能会发生未知错误，请立即更新。"),
    CANCEL_ERROR(414, "撤销失败"),
    NAME_ERROR(415,"指标模板名称不能重复"),
    NO_ACCESS_RIGHTS(416,"权限不足"),
    SERVER_ERROR(500, "服务器内部错误"),

    DELETE_OUT(553, "此类型有关联信息,不能删除"),

    PASS_ERROR(550,"原始密码不正确"),

    EXPER_IDORRUNS_NULL(554,"实验ID或单次运行次数为空"),
    EXPER_ID_NOT_FOUND(555,"根据实验ID未找到相应的数据"),
    EXPER_DATA_SENDED(556,"存在已发送的数据不能重新分配"),
    EXPER_SUM_NEED_EQUALS(557," 手动分配分配的次数需为单方案允许次数*方案总数"),
    MANUAL_NEED_MACHINE(558," 手动分配需指定每个机器运行的方案次数"),
    PARAM_IS_NULL(559," 参数不能为空"),
    NO_DISTRIBUT(560,"不存在分配数据，请先分配"),
    EXIST_ROLE(561,"角色已存在"),
    NOT_EXIST_ROLE(562,"角色不存在"),
    NOT_EXIST_DESIGNCOUNT(600,"缺少方案总数"),
    EXPIRATION_OF_AUTH(700,"授权已过期");
    ;








    private int code;
    private String msg;

    ResponseCode(int code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public int getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setCode(int code) {
        this.code = code;
    }
}
