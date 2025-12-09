package com.cc.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cc.entity.ApplyInfo;
import com.cc.entity.Area;
import com.cc.service.AreaService;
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
@RequestMapping("/cc/area")
public class AreaController {
    @Resource
    AreaService areaService;
    @PostMapping("get/{page}/{limit}")
    public R getUserInfo(@PathVariable long page, @PathVariable long limit){
        Page<Area> areaPage = new Page<>(page, limit);
        areaService.page(areaPage, null);
        return R.ok().data("items", areaPage.getRecords()).data("total", areaPage.getTotal());
    }
    @DeleteMapping("delete/{id}")
    public R reomve(@PathVariable String id){
        areaService.removeById(id);
        return R.ok();
    }
    @PostMapping("update")
    public R update(@RequestBody Area area){
        areaService.updateById(area);
        return R.ok();
    }
    @PostMapping("add")
    public R add(@RequestBody Area area){
        areaService.save(area);
        return R.ok();
    }

}
