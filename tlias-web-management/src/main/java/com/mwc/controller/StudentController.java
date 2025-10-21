package com.mwc.controller;

import com.mwc.pojo.PageResult;
import com.mwc.pojo.QueryParam.StudentQueryParam;
import com.mwc.pojo.Result;
import com.mwc.pojo.Student;
import com.mwc.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
public class StudentController {
    @Autowired
    private StudentService studentService;
    /*条件分页查询*/
    @GetMapping("/students")
    public Result page(StudentQueryParam studentQueryParam) {
        log.info("分页查询，参数：{}", studentQueryParam);
        PageResult pageResult = studentService.page(studentQueryParam);
        return Result.success(pageResult);
    }
    /*该接口用于批量删除学员信息*/
    @DeleteMapping("/students/{ids}")
    public Result delete(@PathVariable List<Integer> ids) {
        log.info("批量删除，参数：{}", ids);
        studentService.delete(ids);
        return Result.success();
    }
    /*该接口用于添加学员信息*/
    @PostMapping("/students")
    public Result add(@RequestBody Student student) {
        log.info("添加学员信息：{}", student);
        studentService.add(student);
        return Result.success();
    }
    /*该接口用于根据主键ID查询学员的信息*/
    @GetMapping("/students/{id}")
    public Result findById(@PathVariable Integer id) {
        log.info("查询学员信息，id：{}", id);
        Student student = studentService.findById(id);
        return Result.success(student);
    }
    /*该接口用于修改学员信息*/
    @PutMapping("/students")
    public Result update(@RequestBody Student student) {
        log.info("修改学员信息：{}", student);
        studentService.update(student);
        return Result.success();
    }
    /*该接口用于修改学员的数据信息*/
    @PutMapping("/students/violation/{id}/{score}")
    public Result updateViolation(@PathVariable Integer id, @PathVariable Integer score) {
        log.info("修改学员数据信息，id：{}，score：{}", id, score);
        studentService.updateViolation(id, score);
        return Result.success();
    }

}
