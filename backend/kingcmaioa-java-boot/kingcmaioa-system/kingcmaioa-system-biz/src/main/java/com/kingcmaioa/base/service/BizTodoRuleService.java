package com.kingcmaioa.base.service;

import com.kingcmaioa.base.entity.BizTodoRuleEntity;
import com.kingcmaioa.base.model.bizTodo.BizTodoConsoleVO;
import com.kingcmaioa.base.model.bizTodo.BizTodoPortalQuery;
import com.kingcmaioa.base.model.bizTodo.BizTodoPortalVO;
import com.kingcmaioa.base.model.bizTodo.BizTodoRuleForm;
import com.kingcmaioa.base.model.bizTodo.BizTodoRuleListVO;
import com.kingcmaioa.base.model.bizTodo.PaginationBizTodo;
import com.kingcmaioa.base.service.SuperService;

import java.util.List;
import java.util.Map;

public interface BizTodoRuleService extends SuperService<BizTodoRuleEntity> {

    List<BizTodoRuleListVO> getList(PaginationBizTodo pagination);

    BizTodoRuleForm getInfo(String id);

    void create(BizTodoRuleForm form);

    void update(String id, BizTodoRuleForm form);

    void delete(String id);

    void updateEnabled(String id, Integer enabledMark);

    void copy(String id);

    List<Map<String, Object>> preview(String id);

    BizTodoConsoleVO console();

    BizTodoPortalVO portal(BizTodoPortalQuery query);

    void popupAck();

    void popupReset();

    int scanNotify();

    /** 测试发送：忽略发送时刻，向当前命中数据推送消息 */
    int testSend(String id);
}
