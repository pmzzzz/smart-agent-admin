package net.lab1024.sa.admin.module.business.agent.constant;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.lab1024.sa.base.common.enumeration.BaseEnum;

/**
 * 智能体状态
 *
 * @Author 1024创新实验室
 * @Date 2024-12-19
 * @Wechat zhuoda1024
 * @Email lab1024@163.com
 * @Copyright <a href="https://1024lab.net">1024创新实验室</a>
 */
@AllArgsConstructor
@Getter
public enum AgentStatusEnum implements BaseEnum {

    /**
     * 1 在售
     */
    ON_SALE(1, "在售"),

    /**
     * 2 下架
     */
    OFF_SHELF(2, "下架"),

    /**
     * 3 审核中
     */
    UNDER_REVIEW(3, "审核中"),

    /**
     * 4 审核失败
     */
    REVIEW_FAILED(4, "审核失败"),

    ;

    private final Integer value;

    private final String desc;
}

