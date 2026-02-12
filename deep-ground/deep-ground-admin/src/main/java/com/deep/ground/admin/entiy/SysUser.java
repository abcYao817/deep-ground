package com.deep.ground.admin.entiy;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 后台用户表
 * </p>
 */
@Data
@TableName("t_sys_user")
@Schema(name = "SysUser对象", description = "用户表")
public class SysUser implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @Schema(description = "用户名")
    @TableField("username")
    private String username;

    @Schema(description = "昵称")
    @TableField("nick_name")
    private String nickName;

    @Schema(description = "密码")
    @TableField("password")
    private String password;

    @Schema(description = "账号状态（0正常 1停用）")
    @TableField("status")
    private String status;

    @Schema(description = "邮箱")
    @TableField("email")
    private String email;

    @Schema(description = "手机号")
    @TableField("phone_number")
    private String phoneNumber;

    @Schema(description = "用户性别（0男，1女，2未知）")
    @TableField("sex")
    private String sex;

    @Schema(description = "头像")
    @TableField("avatar")
    private String avatar;

    @Schema(description = "用户类型（0管理员，1普通用户）")
    @TableField("user_type")
    private String userType;

    @Schema(description = "创建人的用户id")
    @TableField("create_by")
    private Integer createBy;

    @Schema(description = "创建时间")
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private Date createTime;

    @Schema(description = "更新人")
    @TableField("update_by")
    private Integer updateBy;

    @Schema(description = "更新时间")
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;

    @Schema(description = "删除标志（0代表未删除，1代表已删除）")
    @TableField("is_delete")
    @TableLogic
    private Integer isDelete;
}
