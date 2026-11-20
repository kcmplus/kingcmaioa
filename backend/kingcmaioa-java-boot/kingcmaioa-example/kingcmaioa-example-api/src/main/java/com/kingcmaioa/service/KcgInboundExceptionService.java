package com.kingcmaioa.service;

import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.entity.KcgInboundExceptionEntity;
import com.kingcmaioa.entity.KcgInboundExceptionLineEntity;
import com.kingcmaioa.model.kcginboundexception.KcgInboundExceptionPagination;

import java.util.List;
import java.util.Map;

/**
 * 入库异常单（破损/丢件）
 */
public interface KcgInboundExceptionService extends SuperService<KcgInboundExceptionEntity> {

    List<KcgInboundExceptionEntity> getList(KcgInboundExceptionPagination pagination);

    Map<String, Object> kpi();

    Map<String, Object> getDetail(String id);

    /** 按业务单反查（幂等：已存在则返回已有） */
    KcgInboundExceptionEntity findByBiz(String bizType, String bizId);

    /**
     * 确认入库时创建异常单（bizType+bizId 幂等）。
     * lines 仅应包含有破损或丢件的行；若为空则不建单，返回 null。
     */
    KcgInboundExceptionEntity createFromInbound(String bizType, String bizId, String bizNo,
                                                String inboundId, String inboundNo,
                                                String warehouseCode, String warehouseName,
                                                List<KcgInboundExceptionLineEntity> lines,
                                                String remark);

    /** 更新明细责任方/原因 */
    void updateLines(String id, List<Map<String, Object>> lines);

    /** 推进状态 open→processing→closed；cancelled 单独 */
    void updateStatus(String id, String status, String handleResult);

    void delete(String id);

    void batchDelete(List<String> ids);

}
