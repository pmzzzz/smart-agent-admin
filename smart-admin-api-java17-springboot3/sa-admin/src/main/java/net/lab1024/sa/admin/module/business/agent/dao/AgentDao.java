package net.lab1024.sa.admin.module.business.agent.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import net.lab1024.sa.admin.module.business.agent.domain.entity.AgentEntity;
import net.lab1024.sa.admin.module.business.agent.domain.form.AgentQueryForm;
import net.lab1024.sa.admin.module.business.agent.domain.vo.AgentVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 智能体 Dao
 *
 * @Author 1024创新实验室
 * @Date 2024-12-19
 * @Wechat zhuoda1024
 * @Email lab1024@163.com
 * @Copyright <a href="https://1024lab.net">1024创新实验室</a>
 */
@Mapper
@Component
public interface AgentDao extends BaseMapper<AgentEntity> {

    /**
     * 分页查询智能体
     *
     * @param page      分页参数
     * @param queryForm 查询表单
     * @return 智能体列表
     */
    List<AgentVO> query(Page<?> page, @Param("query") AgentQueryForm queryForm);

    /**
     * 批量更新删除状态
     *
     * @param agentIdList 智能体ID列表
     * @param deletedFlag 删除标志
     */
    void batchUpdateDeleted(@Param("agentIdList") List<Long> agentIdList, @Param("deletedFlag") Boolean deletedFlag);
}

