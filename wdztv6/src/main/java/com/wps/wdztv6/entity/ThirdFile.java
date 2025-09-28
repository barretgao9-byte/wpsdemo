package com.wps.wdztv6.entity;

import com.alibaba.fastjson.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Builder;
import lombok.Data;

@TableName("third_file")
@Data
@Builder
public class ThirdFile {
    @TableId(value = "id",type = IdType.INPUT)
    private String id;

    @TableField("name")
    private String name;

    @TableField("size")
    private Long size;

    @TableField("version")
    private Integer version;

    @TableField("create_time")
    @JSONField(name = "create_time")
    private Long createTime;

    @TableField("update_time")
    @JSONField(name = "update_time")
    private Long updateTime;

    @TableField("group_file_id")
    @JSONField(name = "group_file_id")
    private String groupFileId;
}
