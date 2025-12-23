package net.lab1024.sa.admin.module.business.agent.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import net.lab1024.sa.admin.constant.AdminSwaggerTagConst;
import net.lab1024.sa.admin.module.business.agent.domain.form.AgentAddForm;
import net.lab1024.sa.admin.module.business.agent.domain.form.AgentQueryForm;
import net.lab1024.sa.admin.module.business.agent.domain.form.AgentUpdateForm;
import net.lab1024.sa.admin.module.business.agent.domain.vo.AgentVO;
import net.lab1024.sa.admin.module.business.agent.service.AgentService;
import net.lab1024.sa.base.common.domain.PageResult;
import net.lab1024.sa.base.common.domain.ResponseDTO;
import net.lab1024.sa.base.common.domain.ValidateList;
import org.springframework.web.bind.annotation.*;

/**
 * 智能体管理 Controller
 *
 * @Author 1024创新实验室
 * @Date 2024-12-19
 * @Wechat zhuoda1024
 * @Email lab1024@163.com
 * @Copyright <a href="https://1024lab.net">1024创新实验室</a>
 */
@RestController
@Tag(name = AdminSwaggerTagConst.Business.AGENT)
public class AgentController {

    @Resource
    private AgentService agentService;

    @Operation(summary = "分页查询")
    @PostMapping("/agent/query")
    @SaCheckPermission("agent:query")
    public ResponseDTO<PageResult<AgentVO>> query(@RequestBody @Valid AgentQueryForm queryForm) {
        return agentService.query(queryForm);
    }

    @Operation(summary = "添加智能体")
    @PostMapping("/agent/add")
    @SaCheckPermission("agent:add")
    public ResponseDTO<String> add(@RequestBody @Valid AgentAddForm addForm) {
        return agentService.add(addForm);
    }

    @Operation(summary = "更新智能体")
    @PostMapping("/agent/update")
    @SaCheckPermission("agent:update")
    public ResponseDTO<String> update(@RequestBody @Valid AgentUpdateForm updateForm) {
        return agentService.update(updateForm);
    }

    @Operation(summary = "删除智能体")
    @GetMapping("/agent/delete/{agentId}")
    @SaCheckPermission("agent:delete")
    public ResponseDTO<String> delete(@PathVariable Long agentId) {
        return agentService.delete(agentId);
    }

    @Operation(summary = "批量删除智能体")
    @PostMapping("/agent/batchDelete")
    @SaCheckPermission("agent:batchDelete")
    public ResponseDTO<String> batchDelete(@RequestBody @Valid ValidateList<Long> agentIdList) {
        return agentService.batchDelete(agentIdList.getList());
    }
}

