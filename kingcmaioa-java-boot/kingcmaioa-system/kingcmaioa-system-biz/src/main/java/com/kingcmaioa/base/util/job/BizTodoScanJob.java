package com.kingcmaioa.base.util.job;

import com.kingcmaioa.base.service.BizTodoRuleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * 业务待办定时扫描：每分钟检查规则配置的发送时刻并推送。
 */
@Slf4j
@Component
@EnableScheduling
@RequiredArgsConstructor
public class BizTodoScanJob {

    private final BizTodoRuleService bizTodoRuleService;

    @Scheduled(cron = "0 * * * * ?")
    public void scan() {
        try {
            int sent = bizTodoRuleService.scanNotify();
            if (sent > 0) {
                log.info("业务待办扫描推送完成, sent={}", sent);
            }
        } catch (Exception e) {
            log.warn("业务待办扫描失败: {}", e.getMessage());
        }
    }
}
