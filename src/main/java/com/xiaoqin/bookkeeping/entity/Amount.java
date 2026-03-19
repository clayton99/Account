package com.xiaoqin.bookkeeping.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.sql.Date;

@Data
public class Amount {
    private String type;
    private BigDecimal amount;
    private int id;
    private String remark;
    private Date creTime;
    private Date updTime;
    private int userId;
}
