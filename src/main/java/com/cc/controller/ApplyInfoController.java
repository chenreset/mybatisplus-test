package com.cc.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cc.entity.ApplyInfo;
import com.cc.service.ApplyInfoService;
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
@RequestMapping("/cc/applyInfo")
public class ApplyInfoController {
    @Resource
    ApplyInfoService applyInfoService;
    @PostMapping("get")
    public R getUserInfo(@PathVariable long page, @PathVariable long limit){
        Page<ApplyInfo> applyInfoPage = new Page<>(page, limit);
        applyInfoService.page(applyInfoPage, null);
        return R.ok().data("items", applyInfoPage.getRecords()).data("total", applyInfoPage.getTotal());
    }
    @DeleteMapping("delete/{id}")
    public R reomve(@PathVariable String id){
        applyInfoService.removeById(id);
        return R.ok();
    }
    @PostMapping("update")
    public R update(@RequestBody ApplyInfo applyInfo){
        applyInfoService.updateById(applyInfo);
        return R.ok();
    }
    @PostMapping("add")
    public R add(@RequestBody ApplyInfo applyInfo){
        applyInfoService.save(applyInfo);
        return R.ok();
    }

}
