package cn.bugstack.domain.trade.model.entity;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PayActivityEntity {

    private String teamId;

    private Long activityId;

    private String activityName;

    private Date startTime;

    private Date endTime;

    /** 拼团时长（分钟）*/
    private Integer validTime;

    private Integer targetCount;
}
