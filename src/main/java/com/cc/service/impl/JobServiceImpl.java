package com.cc.service.impl;

import com.cc.entity.Job;
import com.cc.mapper.JobMapper;
import com.cc.service.JobService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author resetchen
 * @since 2025-12-09
 */
@Service
public class JobServiceImpl extends ServiceImpl<JobMapper, Job> implements JobService {

}
