package com.xiaoqin.bookkeeping.dao;

import com.xiaoqin.bookkeeping.entity.User;
import com.xiaoqin.bookkeeping.vo.UserAmountInfo;
import com.xiaoqin.bookkeeping.vo.UserInfoQuery;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.stereotype.Component;

import java.util.List;

@Mapper
@Component
public interface AmountDao {
    List<UserAmountInfo> selectUserInfoByUserId(@Param("userId")int userId);

    List<UserAmountInfo> queryUserInfo(@Param("userInfoQuery")UserInfoQuery userInfoQuery, @Param("userId") int userId);

    int insertAmountInfo(@Param("userAmountInfo") UserAmountInfo userAmountInfo);

    int updateAmountInfo(@Param("userAmountInfo") UserAmountInfo userAmountInfo);

    UserAmountInfo selectUserInfoById(@Param("Id")int Id);

    int deleteAmountInfoById(@Param("Id")int Id);

    int selectMaxAmountId();
}
