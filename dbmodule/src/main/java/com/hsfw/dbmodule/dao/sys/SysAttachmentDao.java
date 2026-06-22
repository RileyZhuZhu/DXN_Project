package com.hsfw.dbmodule.dao.sys;

import com.hsfw.dbmodule.entity.sys.SysAttachmentDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Mapper
public interface SysAttachmentDao {

    /**
     * 新增附件
     * @author Ly
     * @DATE 2020-12-03
     * @param sysAttachmentDO
     * @return
     */
    Integer insertAttachment(SysAttachmentDO sysAttachmentDO);

    /**
     * 更新附件
     * @author Ly
     * @DATE 2020-12-03
     * @param sysAttachmentDO
     * @return
     */
    Integer updateAttachment(SysAttachmentDO sysAttachmentDO);

    /**
     * 根据附件ID查询附件
     * @author Ly
     * @DATE 2020-12-03
     * @param id
     * @return
     */
  SysAttachmentDO selectAttachmentById(String id);

    /**
     * 根据sourceId、sourceTable查询附件
     * @author Ly
     * @DATE 2020-12-03
     * @param sourceId
     * @param sourceTable
     * @return
     */
    List<SysAttachmentDO> selectAttachmentBySourceId(@Param("sourceId")String sourceId,@Param("sourceTable")String sourceTable);

   int deleteAttachmentBySourceId(@Param("sourceId")String sourceId,@Param("sourceTable")String sourceTable);
}
