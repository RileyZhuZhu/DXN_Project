package com.hsfw.dbmodule.dao.sys;

import com.hsfw.dbmodule.entity.sys.SystemPrivateConfigure;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

@Mapper
@Repository
public interface SystemPrivateConfigureDao {
    /**
     * 查询配置信息
     *@author 徐佩
     *@date 2023/2/6 14:53
     *@param
     *@return com.hsfw.dbmodule.entity.sys.SystemPrivateConfigure
    */
    SystemPrivateConfigure selectSystemPrivateConfigure();
    /**
     * 修改配置信息
     *@author 徐佩
     *@date 2023/2/6 14:54
     *@param
     *@return com.hsfw.dbmodule.entity.sys.SystemPrivateConfigure
    */
    SystemPrivateConfigure updateSystemPrivateConfigure(SystemPrivateConfigure systemPrivateConfigure);
}
