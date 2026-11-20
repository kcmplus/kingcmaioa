<template>
  <div style="background:#F5F3FF;min-height:100%;padding:16px">
    <a-card title="国外仓入库说明" style="border-radius:12px;border:1px solid #EDE9FE">
      <a-alert
        type="info"
        show-icon
        message="入库请在「头程运输单」中操作"
        description="头程单状态为「已到仓」后，点击「确认入库」。系统按头程明细整单等量写入同库国外库存表（mt_kcg_overseas_stock），数量不可改，禁止超收/少收录入，重复确认不会二次加库存。"
        style="margin-bottom:16px"
      />
      <p style="margin:0;color:#64748b;line-height:1.7">
        入库路径：头程运输单 → 标记到仓 → 确认入库 → 国外仓库存增加（流水 changeType =
        <code>first_mile_in</code>）。
      </p>
      <p style="margin:12px 0 0;color:#64748b">
        库存查询请打开菜单：采购管理 → 国外仓库。
      </p>
    </a-card>
  </div>
</template>
<script lang="ts" setup>
</script>
