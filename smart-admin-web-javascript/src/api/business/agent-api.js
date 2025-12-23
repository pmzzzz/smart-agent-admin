/*
 * 智能体管理
 *
 * @Author:    1024创新实验室
 * @Date:      2024-12-19
 * @Wechat:    zhuda1024
 * @Email:     lab1024@163.com
 * @Copyright  1024创新实验室 （ https://1024lab.net ），Since 2012
 */
import { postRequest, getRequest } from '/@/lib/axios';

export const agentApi = {
  // 分页查询智能体
  queryAgentList: (param) => {
    return postRequest('/agent/query', param);
  },

  // 添加智能体
  addAgent: (param) => {
    return postRequest('/agent/add', param);
  },

  // 更新智能体
  updateAgent: (param) => {
    return postRequest('/agent/update', param);
  },

  // 删除智能体
  deleteAgent: (agentId) => {
    return getRequest(`/agent/delete/${agentId}`);
  },

  // 批量删除智能体
  batchDelete: (agentIdList) => {
    return postRequest('/agent/batchDelete', agentIdList);
  },
};

