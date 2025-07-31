package cn.bugstack.domain.trade.model.entity;


import cn.bugstack.domain.trade.model.valobj.NotifyConfigVO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PayDiscountEntity {

    private String source;

    private String channel;

    private String goodsId;

    private String goodsName;

    private BigDecimal originalPrice;

    private BigDecimal deductionPrice;

    private BigDecimal payPrice;

    private String outTradeNo;

    /** 回调通知（HTTP 方式回调，地址不可为空） */
    private NotifyConfigVO notifyConfigVO;

}
