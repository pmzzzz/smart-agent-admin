package net.lab1024.sa.admin.module.business.agent.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 智能体 实体类
 *
 * @Author 1024创新实验室
 * @Date 2024-12-19
 * @Wechat zhuoda1024
 * @Email lab1024@163.com
 * @Copyright <a href="https://1024lab.net">1024创新实验室</a>
 */
@Data
@TableName("t_agent")
public class AgentEntity {

    @TableId(type = IdType.AUTO)
    private Long agentId;

    /**
     * 智能体名称
     */
    private String agentName;

    /**
     * 拥有者名称
     */
    private String ownerName;

    /**
     * 价格
     */
    private BigDecimal price;

    /**
     * 说明/描述
     */
    private String description;

    /**
     * 链接
     */
    private String linkUrl;

    /**
     * 图标文件ID
     */
    private Long iconFileId;

    /**
     * 状态：1-在售, 2-下架, 3-审核中, 4-审核失败
     */
    private Integer status;

    /**
     * 删除标志
     */
    private Boolean deletedFlag;

    private LocalDateTime updateTime;

    private LocalDateTime createTime;
}

