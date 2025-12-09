package com.cc.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cc.entity.Job;
import com.cc.service.JobService;
import com.cc.util.R;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author resetchen
 * @since 2025-12-09
 */
@RestController
@RequestMapping("/cc/job")
public class JobController {
    @Resource
    JobService jobService;
    @PostMapping("get/{page}/{limit}")
    public R getUserInfo(@PathVariable long page, @PathVariable long limit){
        Page<Job> jobPage = new Page<>(page, limit);
        jobService.page(jobPage, null);
        return R.ok().data("items", jobPage.getRecords()).data("total", jobPage.getTotal());
    }
    @DeleteMapping("delete/{id}")
    public R reomve(@PathVariable String id){
        jobService.removeById(id);
        return R.ok();
    }
    @PostMapping("update")
    public R update(@RequestBody Job job){
        jobService.updateById(job);
        return R.ok();
    }
    @PostMapping("add")
    public R add(@RequestBody Job job){
        jobService.save(job);
        return R.ok();
    }

}
