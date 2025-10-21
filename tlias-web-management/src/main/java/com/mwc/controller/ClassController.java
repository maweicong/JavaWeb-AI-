package com.mwc.controller;

import com.mwc.anno.LogOperation;
import com.mwc.pojo.Clazz;
import com.mwc.pojo.QueryParam.ClazzQueryParam;
import com.mwc.pojo.PageResult;
import com.mwc.pojo.Result;
import com.mwc.service.ClazzService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j

public class ClassController {
    @Autowired
    private ClazzService clazzService;
    /*该接口用于班级列表数据的条件分页查询*/
    @GetMapping("/clazzs")
    public Result page(ClazzQueryParam clazzQueryParam) {
        log.info("分页查询班级列表，参数：{}", clazzQueryParam);
        PageResult pageResult = clazzService.page(clazzQueryParam);
        return Result.success(pageResult);
    }

    /*删除班级*/
    @LogOperation
    @DeleteMapping("/clazzs/{id}")
    public Result delete(@PathVariable Integer id) {
        log.info("删除班级，id：{}", id);
        clazzService.delete(id);
        return Result.success();
    }
    /*增加班级*/
    @LogOperation
    @PostMapping("/clazzs")
    public Result add(@RequestBody Clazz clazz) {
        log.info("增加班级，参数：{}", clazz);
        clazzService.add(clazz);
        return Result.success();
    }
    /*根据id查询回显*/
    @GetMapping("/clazzs/{id}")
    public Result findById(@PathVariable Integer id) {
        Clazz clazz = clazzService.findById(id);
        return Result.success(clazz);
    }
    /*该接口用于修改班级的数据信息*/
    @PutMapping("/clazzs")
    public Result update(@RequestBody Clazz clazz) {
        log.info("修改班级信息：{}", clazz);
        clazzService.update(clazz);
        return Result.success();
    }

    /*查询所有班级接口*/
    @GetMapping("/clazzs/list")
    public Result list() {
        log.info("查询所有班级信息");
        List<Clazz> clazzList = clazzService.list();
        return Result.success(clazzList);
    }
}
