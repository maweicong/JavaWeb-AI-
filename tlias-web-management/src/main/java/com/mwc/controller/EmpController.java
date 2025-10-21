package com.mwc.controller;

import com.mwc.pojo.Emp;
import com.mwc.pojo.QueryParam.EmpQueryParam;
import com.mwc.pojo.PageResult;
import com.mwc.pojo.Result;
import com.mwc.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
@RequestMapping("/emps")
public class EmpController {
    @Autowired
    private EmpService empService;

    //原始分页查询
  /*  @GetMapping
    public Result page(@RequestParam(value = "page",defaultValue = "1") Integer pageNum,@RequestParam(defaultValue = "10") Integer pageSize) {
        log.info("分页查询所有员工信息,page{},,pageSize{}", pageNum, pageSize);
        PageResult empResult =empService.page(pageNum, pageSize);
        return Result.success(empResult);

    }*/
    //利用PageHelper插件分页查询
    @GetMapping
    public Result page(EmpQueryParam empQueryParam) {
        log.info("查询请求参数： {}", empQueryParam);
        PageResult pageResult = empService.page1(empQueryParam);
        return Result.success(pageResult);
    }


    /*添加员工信息*/
    @PostMapping
    public Result add(@RequestBody Emp emp) {
        log.info("添加员工信息：{}", emp);
        empService.add(emp);
        return Result.success();
    }
    /*批量删除员工*/
    @DeleteMapping
    public Result delete(@RequestParam List<Integer> ids) {
        log.info("批量删除员工：{}", ids);
        empService.delete(ids);
        return Result.success();
    }
    /*查询回显*/
    @GetMapping("/{id}")
    public Result findById(@PathVariable Integer id) {
        log.info("查询回显员工信息：{}", id);
        Emp emp = empService.findById(id);
        return Result.success(emp);
    }
    //修改员工信息
    @PutMapping
    public Result update(@RequestBody Emp emp) {
        log.info("修改员工信息：{}", emp);
        empService.update(emp);
        return Result.success();
    }

    @GetMapping("/list")
    public Result list() {
        log.info("查询所有员工信息");
        List<Emp> empList = empService.list();
        return Result.success(empList);
    }

}
