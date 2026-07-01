package com.bizark.erp.api.entity.erp.scp.replenishment.plan.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.bizark.erp.common.core.domain.BaseInfoEntity;
import java.io.Serializable;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

/**
 * 渠道国家物流配置表-基础信息
 *
 * @author lindz
 * @since 2025/12/15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("scp_shipping_plan_logistics_base_config")
@ApiModel(value = "ShippingPlanLogisticsBaseConfig对象", description = "渠道国家物流配置表-基础信息")
public class ShippingPlanLogisticsBaseConfig extends BaseInfoEntity {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键id")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("组织id")
    @TableField("org_id")
    private Integer orgId;

    @ApiModelProperty("销售渠道")
    @TableField("channel_name")
    private String channelName;

    @ApiModelProperty("站点名称")
    @TableField("station_name")
    private String stationName;

    @ApiModelProperty("物流方式")
    @TableField("logistics_type")
    private Integer logisticsType;

    @ApiModelProperty("发运周数")
    @TableField("shipping_weeks")
    private Byte shippingWeeks;

    @ApiModelProperty("状态 1.启用 0.禁用")
    @TableField("status")
    private Byte status;
}
