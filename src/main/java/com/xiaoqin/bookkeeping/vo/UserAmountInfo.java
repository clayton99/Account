package com.xiaoqin.bookkeeping.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;


@Data
public class UserAmountInfo {
    private String type;
    private BigDecimal amount;
    private String remark;
    private Date creTime;
    private Date updTime;
    private String detail;
    private Integer id;
    private int userId;
}
