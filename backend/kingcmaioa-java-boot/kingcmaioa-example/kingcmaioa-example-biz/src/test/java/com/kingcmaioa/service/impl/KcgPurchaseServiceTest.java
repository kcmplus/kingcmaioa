package com.kingcmaioa.service.impl;

import com.baomidou.mybatisplus.core.MybatisConfiguration;
import com.baomidou.mybatisplus.core.metadata.TableInfoHelper;
import com.kingcmaioa.entity.KcgInboundExceptionLineEntity;
import com.kingcmaioa.entity.KcgPurchaseEntity;
import com.kingcmaioa.entity.KcgPurchaseItemEntity;
import com.kingcmaioa.mapper.KcgPurchaseAttachMapper;
import com.kingcmaioa.mapper.KcgPurchaseItemMapper;
import com.kingcmaioa.mapper.KcgPurchaseLogMapper;
import com.kingcmaioa.mapper.KcgPurchaseMapper;
import com.kingcmaioa.mapper.KcgPurchasePayMapper;
import com.kingcmaioa.mapper.KcgPurchaseStoreMapper;
import com.kingcmaioa.mapper.KcgSupplierMapper;
import com.kingcmaioa.model.kcgpurchase.KcgPurchaseForm;
import com.kingcmaioa.model.kcgpurchase.KcgPurchaseItemModel;
import com.kingcmaioa.service.KcgDomesticStockService;
import com.kingcmaioa.service.KcgInboundExceptionService;
import com.kingcmaioa.service.KcgOverseasStockService;
import org.apache.ibatis.builder.MapperBuilderAssistant;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.ArgumentCaptor;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class KcgPurchaseServiceTest {
    private final KcgPurchaseMapper orders = mock(KcgPurchaseMapper.class);
    private final KcgPurchaseItemMapper items = mock(KcgPurchaseItemMapper.class);
    private final KcgDomesticStockService domesticStock = mock(KcgDomesticStockService.class);
    private final KcgOverseasStockService overseasStock = mock(KcgOverseasStockService.class);
    private final KcgInboundExceptionService exceptions = mock(KcgInboundExceptionService.class);
    private final KcgPurchaseServiceImpl service = spy(new KcgPurchaseServiceImpl(
            items, mock(KcgPurchaseLogMapper.class), mock(KcgPurchaseStoreMapper.class),
            mock(KcgPurchasePayMapper.class), mock(KcgPurchaseAttachMapper.class),
            null, null, null, mock(KcgSupplierMapper.class), null, overseasStock, domesticStock, exceptions));

    @BeforeEach
    void setUp() {
        doReturn("purchase-tester").when(service).currentUserId();
        doReturn(orders).when(service).getBaseMapper();
    }

    @Test
    void createRoundsEachLineBeforeAddingFeesAndSubtractingDiscount() {
        // 建单最后会按列更新门店摘要，这里初始化该实体的 MyBatis 列映射。
        TableInfoHelper.initTableInfo(new MapperBuilderAssistant(new MybatisConfiguration(), "purchase-test"),
                KcgPurchaseEntity.class);
        KcgPurchaseForm form = new KcgPurchaseForm();
        form.setSupplierId("supplier-1");
        form.setSupplierName("测试供应商");
        form.setTableItem(Arrays.asList(pricedItem("A", "3", "0.335"), pricedItem("B", "1", "1.005")));
        form.setTotalAmount(new BigDecimal("999.00"));
        form.setDomesticShipFee(new BigDecimal("2.50"));
        form.setSupplierDiscount(new BigDecimal("0.30"));

        service.create(form);

        ArgumentCaptor<KcgPurchaseEntity> header = ArgumentCaptor.forClass(KcgPurchaseEntity.class);
        verify(orders).insert(header.capture());
        ArgumentCaptor<KcgPurchaseItemEntity> line = ArgumentCaptor.forClass(KcgPurchaseItemEntity.class);
        verify(items, times(2)).insert(line.capture());
        for (KcgPurchaseItemEntity saved : line.getAllValues()) {
            assertEquals(header.getValue().getId(), saved.getForeignId());
            assertEquals(new BigDecimal("1.01"), saved.getLineAmount());
        }
        KcgPurchaseEntity order = header.getValue();
        assertEquals(2, order.getItemCount());
        assertEquals(new BigDecimal("4"), order.getTotalQty());
        assertEquals(order.getTotalQty(), order.getExpectQty());
        assertEquals(new BigDecimal("2.02"), order.getGoodsAmount());
        assertEquals(new BigDecimal("4.22"), order.getTotalAmount());
    }

    @Test
    void receiveDefaultsToAllIntactWhenNoQuantitiesAreSubmitted() {
        KcgPurchaseItemEntity line = orderedItem("A", 5);
        KcgPurchaseEntity order = awaitingReceipt(line);

        Map<String, Object> result = service.markReceive("po", Collections.emptyMap());

        verify(orders).updateById(order);
        verify(items).updateById(line);
        assertEquals(BigDecimal.valueOf(5), line.getReceivedQty());
        assertEquals(BigDecimal.valueOf(5), order.getReceivedQtyTotal());
        assertEquals(BigDecimal.ZERO, result.get("diffQty"));
        assertEquals("done", order.getPoStatus());
        assertEquals("received", order.getReceiveStatus());
        assertEquals("passed", order.getQcStatus());
        verifyNoInteractions(exceptions);
    }

    @Test
    void legacyReceiptWithoutBodyKeepsPreviouslyRecordedDamage() {
        KcgPurchaseItemEntity line = orderedItem("A", 5);
        line.setIntactQty(BigDecimal.valueOf(4));
        line.setDamageQty(BigDecimal.ONE);
        KcgPurchaseEntity order = awaitingReceipt(line);

        service.markReceive("po", null);

        assertEquals(BigDecimal.valueOf(4), line.getReceivedQty());
        assertEquals(BigDecimal.ONE, order.getDiffQty());
        assertEquals("exception", order.getQcStatus());
    }

    @Test
    void receiveCountsOnlyIntactUnitsAndReportsOnlyTheAffectedLine() {
        KcgPurchaseItemEntity intact = orderedItem("A", 3);
        KcgPurchaseItemEntity affected = orderedItem("B", 10);
        KcgPurchaseEntity order = awaitingReceipt(intact, affected);
        Map<String, Object> patch = quantities("B", "7", "2", "1");
        patch.put("reasonRemark", "外箱破损");

        Map<String, Object> result = service.markReceive("po",
                Collections.singletonMap("lines", Collections.singletonList(patch)));

        verify(items).updateById(intact);
        verify(items).updateById(affected);
        verify(orders).updateById(order);
        assertEquals(BigDecimal.valueOf(7), affected.getReceivedQty());
        assertEquals(BigDecimal.TEN, order.getReceivedQtyTotal());
        assertEquals(BigDecimal.valueOf(3), order.getDiffQty());
        assertEquals("exception", order.getQcStatus());
        assertEquals(BigDecimal.valueOf(2), result.get("damageQtyTotal"));
        assertEquals(BigDecimal.ONE, result.get("lostQtyTotal"));
        verify(domesticStock).receiveFromPurchase(order, order.getTableItem());
        @SuppressWarnings("unchecked")
        ArgumentCaptor<List<KcgInboundExceptionLineEntity>> lines = ArgumentCaptor.forClass(List.class);
        verify(exceptions).createFromInbound(eq("purchase"), eq("po"), eq("PO-1"), isNull(), isNull(),
                isNull(), isNull(), lines.capture(), anyString());
        assertEquals(1, lines.getValue().size());
        KcgInboundExceptionLineEntity exception = lines.getValue().get(0);
        assertEquals("B", exception.getProductId());
        assertEquals(BigDecimal.valueOf(2), exception.getDamageQty());
        assertEquals(BigDecimal.ONE, exception.getLostQty());
        assertEquals("外箱破损", exception.getReasonRemark());
    }

    @ParameterizedTest
    @CsvSource({
            "7, 1, 1, 必须等于应收数量",
            "8, 2, 1, 必须等于应收数量",
            "10, -1, 1, 不能为负",
            "8.5, 1, 0.5, 必须为整数件"
    })
    void receiveRejectsInvalidQuantities(String intact, String damaged, String lost, String message) {
        KcgPurchaseEntity order = awaitingReceipt(orderedItem("A", 10));
        Map<String, Object> body = Collections.singletonMap("lines",
                Collections.singletonList(quantities("A", intact, damaged, lost)));

        IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () -> service.markReceive("po", body));

        assertTrue(error.getMessage().contains(message), error::getMessage);
        assertEquals("toReceive", order.getPoStatus());
        verifyNoInteractions(orders, items, domesticStock, overseasStock, exceptions);
    }

    static Stream<Arguments> invalidReceiptLines() {
        Map<String, Object> line = quantities("A", "10", "0", "0");
        return Stream.of(
                Arguments.of("空列表", Collections.emptyList()),
                Arguments.of("明细为 null", null),
                Arguments.of("明细不是列表", line),
                Arguments.of("明细行不是对象", Collections.singletonList("A")),
                Arguments.of("缺少明细 ID", Collections.singletonList(Collections.singletonMap("intactQty", 10))),
                Arguments.of("其他订单的明细", Collections.singletonList(quantities("C", "5", "0", "0"))),
                Arguments.of("重复明细", Arrays.asList(line, line)),
                Arguments.of("破损数不是数字", Collections.singletonList(quantities("A", "10", "两件", "0"))),
                Arguments.of("第二行数量不平", Arrays.asList(line, quantities("B", "4", "0", "0"))));
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("invalidReceiptLines")
    void invalidLinesLeaveEntireReceiptPending(String scenario, Object lines) {
        KcgPurchaseEntity order = awaitingReceipt(orderedItem("A", 10), orderedItem("B", 5));
        assertThrows(IllegalArgumentException.class,
                () -> service.markReceive("po", Collections.singletonMap("lines", lines)));
        assertEquals("toReceive", order.getPoStatus());
        verifyNoInteractions(items, orders, domesticStock, overseasStock, exceptions);
    }

    private static Map<String, Object> quantities(String id, String intact, String damaged, String lost) {
        Map<String, Object> patch = new HashMap<>();
        patch.put("id", id);
        patch.put("intactQty", intact);
        patch.put("damageQty", damaged);
        patch.put("lostQty", lost);
        return patch;
    }

    private KcgPurchaseEntity awaitingReceipt(KcgPurchaseItemEntity... lines) {
        KcgPurchaseEntity order = new KcgPurchaseEntity();
        order.setId("po");
        order.setPoNo("PO-1");
        order.setPoStatus("toReceive");
        order.setPurchaseType("domestic");
        order.setTableItem(Arrays.asList(lines));
        doReturn(order).when(service).getInfo("po");
        return order;
    }

    private static KcgPurchaseItemEntity orderedItem(String id, int quantity) {
        KcgPurchaseItemEntity item = new KcgPurchaseItemEntity();
        item.setId(id);
        item.setProductId(id);
        item.setProductName("商品" + id);
        item.setQty(BigDecimal.valueOf(quantity));
        return item;
    }

    private static KcgPurchaseItemModel pricedItem(String id, String quantity, String price) {
        KcgPurchaseItemModel item = new KcgPurchaseItemModel();
        item.setProductId(id);
        item.setQty(new BigDecimal(quantity));
        item.setUnitPrice(new BigDecimal(price));
        item.setLineAmount(new BigDecimal("99.00"));
        return item;
    }
}
