package cn.bugstack.api.dto;

import lombok.Data;

@Data
public class LockMarketPayOrderRequestDTO {

    private String userId;

    private String teamId;

    private Long activityId;

    private String goodsId;

    private String source;

    private String channel;

    private String outTradeNo;

    /** 回调通知（HTTP 方式回调，地址不可为空） */
    private NotifyConfigVO notifyConfigVO;

    public void setNotifyUrl(String url) {
        NotifyConfigVO notifyConfigVO = new NotifyConfigVO();
        notifyConfigVO.setNotifyType("HTTP");
        notifyConfigVO.setNotifyUrl(url);
        this.notifyConfigVO = notifyConfigVO;
    }

    public void setNotifyMQ() {
        NotifyConfigVO notifyConfigVO = new NotifyConfigVO();
        notifyConfigVO.setNotifyType("MQ");
        this.notifyConfigVO = notifyConfigVO;
    }

    @Data
    public static class NotifyConfigVO {

        private String notifyType;

        private String notifyMQ;

        private String notifyUrl;
    }
}
