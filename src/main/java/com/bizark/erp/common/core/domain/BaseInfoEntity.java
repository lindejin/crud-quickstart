package com.bizark.erp.common.core.domain;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 基础信息封装类
 * 可用新类提供基础方法
 * @see com.bizark.erp.api.entity.erp.BaseInfoNewEntity
 * @author jeff 2023/12/27
 */
@Data
public class BaseInfoEntity implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 创建者
     */
    @TableField(fill = FieldFill.INSERT)
    private Integer createdBy;

    /**
     * 创建者
     */
    @TableField(fill = FieldFill.INSERT)
    private String createdName;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(fill = FieldFill.INSERT)
    private Date createdAt;

    /**
     * 更新者
     */
    @TableField(fill = FieldFill.UPDATE)
    private Integer updatedBy;

    /**
     * 更新者
     */
    @TableField(fill = FieldFill.UPDATE)
    private String updatedName;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(fill = FieldFill.UPDATE)
    private Date updatedAt;

    /**
     * 禁用者id
     */
    private Integer disabledBy;

    /**
     * 禁用者名称
     */
    private String disabledName;

    /**
     * 禁用时间戳 0表示未禁用
     */
    @TableLogic(value = "0")
    private Integer disabledAt;

    /**
     * 备注
     */
    private String remark;
}
