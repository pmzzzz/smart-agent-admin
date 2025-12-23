package net.lab1024.sa.admin.module.business.agent.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import net.lab1024.sa.admin.module.business.agent.dao.AgentDao;
import net.lab1024.sa.admin.module.business.agent.domain.entity.AgentEntity;
import net.lab1024.sa.admin.module.business.agent.domain.form.AgentAddForm;
import net.lab1024.sa.admin.module.business.agent.domain.form.AgentQueryForm;
import net.lab1024.sa.admin.module.business.agent.domain.form.AgentUpdateForm;
import net.lab1024.sa.admin.module.business.agent.domain.vo.AgentVO;
import net.lab1024.sa.base.common.domain.PageResult;
import net.lab1024.sa.base.common.domain.ResponseDTO;
import net.lab1024.sa.base.common.util.SmartBeanUtil;
import net.lab1024.sa.base.common.util.SmartPageUtil;
import net.lab1024.sa.base.module.support.file.service.FileService;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;

/**
 * 智能体 Service
 *
 * @Author 1024创新实验室
 * @Date 2024-12-19
 * @Wechat zhuoda1024
 * @Email lab1024@163.com
 * @Copyright <a href="https://1024lab.net">1024创新实验室</a>
 */
@Service
@Slf4j
public class AgentService {

    @Resource
    private AgentDao agentDao;

    @Resource
    private FileService fileService;

    /**
     * 分页查询
     */
    public ResponseDTO<PageResult<AgentVO>> query(AgentQueryForm queryForm) {
        queryForm.setDeletedFlag(false);
        Page<?> page = SmartPageUtil.convert2PageQuery(queryForm);
        List<AgentVO> list = agentDao.query(page, queryForm);
        
        // 设置图标文件URL
        for (AgentVO agentVO : list) {
            if (StringUtils.isNotBlank(agentVO.getIconFileKey())) {
                ResponseDTO<String> fileUrlResponse = fileService.getFileUrl(agentVO.getIconFileKey());
                if (fileUrlResponse.getOk()) {
                    agentVO.setIconFileUrl(fileUrlResponse.getData());
                }
            }
        }
        
        PageResult<AgentVO> pageResult = SmartPageUtil.convert2PageResult(page, list);
        return ResponseDTO.ok(pageResult);
    }

    /**
     * 添加智能体
     */
    @Transactional(rollbackFor = Exception.class)
    public ResponseDTO<String> add(AgentAddForm addForm) {
        AgentEntity agentEntity = SmartBeanUtil.copy(addForm, AgentEntity.class);
        agentEntity.setDeletedFlag(Boolean.FALSE);
        agentDao.insert(agentEntity);
        return ResponseDTO.ok();
    }

    /**
     * 更新智能体
     */
    @Transactional(rollbackFor = Exception.class)
    public ResponseDTO<String> update(AgentUpdateForm updateForm) {
        AgentEntity existEntity = agentDao.selectById(updateForm.getAgentId());
        if (existEntity == null) {
            return ResponseDTO.userErrorParam("智能体不存在");
        }
        if (existEntity.getDeletedFlag()) {
            return ResponseDTO.userErrorParam("智能体已删除");
        }

        AgentEntity agentEntity = SmartBeanUtil.copy(updateForm, AgentEntity.class);
        agentDao.updateById(agentEntity);
        return ResponseDTO.ok();
    }

    /**
     * 删除智能体
     */
    @Transactional(rollbackFor = Exception.class)
    public ResponseDTO<String> delete(Long agentId) {
        AgentEntity agentEntity = agentDao.selectById(agentId);
        if (agentEntity == null) {
            return ResponseDTO.userErrorParam("智能体不存在");
        }
        if (agentEntity.getDeletedFlag()) {
            return ResponseDTO.userErrorParam("智能体已删除");
        }

        batchDelete(Collections.singletonList(agentId));
        return ResponseDTO.ok();
    }

    /**
     * 批量删除
     */
    @Transactional(rollbackFor = Exception.class)
    public ResponseDTO<String> batchDelete(List<Long> agentIdList) {
        if (CollectionUtils.isEmpty(agentIdList)) {
            return ResponseDTO.ok();
        }

        agentDao.batchUpdateDeleted(agentIdList, Boolean.TRUE);
        return ResponseDTO.ok();
    }
}

