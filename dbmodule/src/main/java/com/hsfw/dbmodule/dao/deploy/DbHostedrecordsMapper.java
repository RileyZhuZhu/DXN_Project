package com.hsfw.dbmodule.dao.deploy;

import com.hsfw.dbmodule.dao.common.BattleEtreeNode;
import com.hsfw.dbmodule.entity.deploy.DbHostedrecords;
import com.hsfw.dbmodule.entity.deploy.DbHostedrecordsExample;
import org.apache.ibatis.annotations.Param;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public interface DbHostedrecordsMapper {
    int updateChildFileIsshowValue(@Param("dirIdList") List<String> dirIdList, @Param("value")int value,@Param("userId")String userId);
    int getFileIsShowValue(String guid);
    int updateFileIsshowValue(@Param("guid") String guid, @Param("value") int value,@Param("userId")String userId);
    List<DbHostedrecords> selectByExample(DbHostedrecordsExample example);
    int deleteByExample(DbHostedrecordsExample example);
    HashMap<String,Object> getFileInfoById(String guid);
    List<BattleEtreeNode> selectTreeNodes(String pid);
    int updateByPrimaryKeySelective(DbHostedrecords record);
    int insertSelective(DbHostedrecords record);
    List<Map<String,Object>> selectByPrimaryKey(String memberDBGUID);
    int selectMaxId();
}
