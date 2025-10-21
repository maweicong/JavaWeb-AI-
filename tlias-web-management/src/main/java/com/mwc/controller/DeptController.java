package com.mwc.controller;

import com.mwc.anno.LogOperation;
import com.mwc.pojo.Dept;
import com.mwc.pojo.Result;
import com.mwc.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class DeptController {
@Autowired
private DeptService deptService;

    @GetMapping("/depts")
    public Result list(){
        List<Dept> deptList =deptService.findAll();

        return Result.success(deptList);
    }

    //删除部门
    @LogOperation
    @DeleteMapping("/depts")
    public Result delete(Integer id){
        deptService.delete(id);
        return Result.success();
    }
    //添加部门
    @LogOperation
    @PostMapping("/depts")
    public Result add(@RequestBody Dept dept){
        deptService.add(dept);
        return Result.success();
    }
    //修改部门
    //1.数据回显
    @GetMapping("/depts/{id}")
    public Result findById(@PathVariable Integer id){
        Dept dept =deptService.findById(id);
        return Result.success(dept);
    }
    //2.修改部门
    @LogOperation
    @PutMapping("/depts")
    public Result update(@RequestBody Dept dept){
        deptService.update(dept);
        return Result.success();
    }
}

