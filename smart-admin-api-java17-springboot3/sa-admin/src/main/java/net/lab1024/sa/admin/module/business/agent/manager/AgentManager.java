package net.lab1024.sa.admin.module.business.agent.manager;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import net.lab1024.sa.admin.module.business.agent.dao.AgentDao;
import net.lab1024.sa.admin.module.business.agent.domain.entity.AgentEntity;
import org.springframework.stereotype.Service;

/**
 * 智能体 Manager
 *
 * @Author 1024创新实验室
 * @Date 2024-12-19
 * @Wechat zhuoda1024
 * @Email lab1024@163.com
 * @Copyright <a href="https://1024lab.net">1024创新实验室</a>
 */
@Service
public class AgentManager extends ServiceImpl<AgentDao, AgentEntity> {

    @Resource
    private AgentDao agentDao;
}

