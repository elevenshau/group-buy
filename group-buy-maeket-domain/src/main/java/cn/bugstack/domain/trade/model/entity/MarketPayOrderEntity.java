package cn.bugstack.domain.trade.model.entity;


import cn.bugstack.domain.trade.model.valobj.TradeOrderStatusEnumVO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MarketPayOrderEntity {

    private String teamId;

    private String orderId;

    private BigDecimal originalPrice;

    private BigDecimal deductionPrice;

    private BigDecimal payPrice;

    private TradeOrderStatusEnumVO tradeOrderStatusEnumVO;
}
