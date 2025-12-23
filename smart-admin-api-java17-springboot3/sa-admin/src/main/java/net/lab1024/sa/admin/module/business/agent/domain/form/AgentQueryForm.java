package net.lab1024.sa.admin.module.business.agent.domain.form;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import net.lab1024.sa.admin.module.business.agent.constant.AgentStatusEnum;
import net.lab1024.sa.base.common.domain.PageParam;
import net.lab1024.sa.base.common.swagger.SchemaEnum;
import net.lab1024.sa.base.common.validator.enumeration.CheckEnum;
import org.hibernate.validator.constraints.Length;

/**
 * 智能体 分页查询表单
 *
 * @Author 1024创新实验室
 * @Date 2024-12-19
 * @Wechat zhuoda1024
 * @Email lab1024@163.com
 * @Copyright <a href="https://1024lab.net">1024创新实验室</a>
 */
@Data
public class AgentQueryForm extends PageParam {

    @Schema(description = "搜索词（智能体名称）")
    @Length(max = 255, message = "搜索词最多255字符")
    private String searchWord;

    @Schema(description = "拥有者名称（模糊查询）")
    @Length(max = 100, message = "拥有者名称最多100字符")
    private String ownerName;

    @SchemaEnum(AgentStatusEnum.class)
    @CheckEnum(message = "状态错误", value = AgentStatusEnum.class, required = false)
    private Integer status;

    @Schema(hidden = true)
    private Boolean deletedFlag;
}

