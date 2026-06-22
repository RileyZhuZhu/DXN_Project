package com.hsfw.dbmodule.customer;

import com.hsfw.dbmodule.entity.UserDetail;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Created by RAZR on 18:55 2018/11/29.
 */
@Mapper
@Repository
public interface CustomerDao {
    public List<UserDetail> customerFindUserByAccountAllStatus(@Param("userAccount") String userAccount);
}
