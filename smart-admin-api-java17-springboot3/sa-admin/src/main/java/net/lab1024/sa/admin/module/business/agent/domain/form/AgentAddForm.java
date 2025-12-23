package net.lab1024.sa.admin.module.business.agent.domain.form;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import net.lab1024.sa.admin.module.business.agent.constant.AgentStatusEnum;
import net.lab1024.sa.base.common.swagger.SchemaEnum;
import net.lab1024.sa.base.common.validator.enumeration.CheckEnum;
import org.hibernate.validator.constraints.Length;

import java.math.BigDecimal;

/**
 * 智能体 添加表单
 *
 * @Author 1024创新实验室
 * @Date 2024-12-19
 * @Wechat zhuoda1024
 * @Email lab1024@163.com
 * @Copyright <a href="https://1024lab.net">1024创新实验室</a>
 */
@Data
public class AgentAddForm {

    @Schema(description = "智能体名称")
    @NotBlank(message = "智能体名称不能为空")
    @Length(max = 255, message = "智能体名称最多255字符")
    private String agentName;

    @Schema(description = "拥有者名称")
    @NotBlank(message = "拥有者不能为空")
    @Length(max = 100, message = "拥有者名称最多100字符")
    private String ownerName;

    @Schema(description = "价格")
    @NotNull(message = "价格不能为空")
    @DecimalMin(value = "0", message = "价格不能小于0")
    private BigDecimal price;

    @Schema(description = "说明/描述")
    @Length(max = 2000, message = "说明最多2000字符")
    private String description;

    @Schema(description = "链接")
    @Length(max = 500, message = "链接最多500字符")
    private String linkUrl;

    @Schema(description = "图标文件ID")
    private Long iconFileId;

    @SchemaEnum(AgentStatusEnum.class)
    @CheckEnum(message = "状态错误", value = AgentStatusEnum.class, required = true)
    private Integer status;
}

