package com.cc.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 
 * </p>
 *
 * @author resetchen
 * @since 2025-12-09
 */
@Getter
@Setter
public class Job implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    private LocalDateTime createdAt;

    private String areaId;

    private String jobName;

    private String pepoleNum;

    private String applyWay;

    private String startTime;

    private String endTime;

    private String createTime;

    private String stauts;


}
