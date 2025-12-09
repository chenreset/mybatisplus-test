package com.cc.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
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
@TableName("apply_info")
public class ApplyInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    private LocalDateTime createdAt;

    private String jobId;

    private String name;

    private String gender;

    private String age;

    private String idCard;

    private String telNum;

    private String background;

    private String school;

    private String specialty;

    private String introduce;

    private String photo;


}
