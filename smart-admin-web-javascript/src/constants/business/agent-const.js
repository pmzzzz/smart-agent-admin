/*
 * 智能体
 *
 * @Author:    1024创新实验室
 * @Date:      2024-12-19
 * @Wechat:    zhuda1024
 * @Email:     lab1024@163.com
 * @Copyright  1024创新实验室 （ https://1024lab.net ），Since 2012
 */
export const AGENT_STATUS_ENUM = {
  ON_SALE: {
    value: 1,
    desc: '在售',
  },
  OFF_SHELF: {
    value: 2,
    desc: '下架',
  },
  UNDER_REVIEW: {
    value: 3,
    desc: '审核中',
  },
  REVIEW_FAILED: {
    value: 4,
    desc: '审核失败',
  },
};

export default {
  AGENT_STATUS_ENUM,
};

