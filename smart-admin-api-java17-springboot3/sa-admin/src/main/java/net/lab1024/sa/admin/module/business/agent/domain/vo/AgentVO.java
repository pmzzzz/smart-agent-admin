package net.lab1024.sa.admin.module.business.agent.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import net.lab1024.sa.admin.module.business.agent.constant.AgentStatusEnum;
import net.lab1024.sa.base.common.swagger.SchemaEnum;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 智能体 VO
 *
 * @Author 1024创新实验室
 * @Date 2024-12-19
 * @Wechat zhuoda1024
 * @Email lab1024@163.com
 * @Copyright <a href="https://1024lab.net">1024创新实验室</a>
 */
@Data
public class AgentVO {

    @Schema(description = "智能体ID")
    private Long agentId;

    @Schema(description = "智能体名称")
    private String agentName;

    @Schema(description = "拥有者名称")
    private String ownerName;

    @Schema(description = "价格")
    private BigDecimal price;

    @Schema(description = "说明/描述")
    private String description;

    @Schema(description = "链接")
    private String linkUrl;

    @Schema(description = "图标文件ID")
    private Long iconFileId;

    @Schema(description = "图标文件Key")
    private String iconFileKey;

    @Schema(description = "图标文件URL")
    private String iconFileUrl;

    @SchemaEnum(AgentStatusEnum.class)
    @Schema(description = "状态")
    private Integer status;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    private LocalDateTime updateTime;
}

