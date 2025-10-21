package com.mwc.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.mwc.mapper.StudentMapper;
import com.mwc.pojo.PageResult;
import com.mwc.pojo.QueryParam.StudentQueryParam;
import com.mwc.pojo.Student;
import com.mwc.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentMapper studentMapper;
    @Override
    public PageResult page(StudentQueryParam studentQueryParam) {
        PageHelper.startPage(studentQueryParam.getPage(), studentQueryParam.getPageSize());
        List<Student> studentList = studentMapper.list(studentQueryParam);
        Page<Student> p = (Page<Student>) studentList;
        return new PageResult(p.getTotal(), p.getResult());
    }

    @Override
    public void delete(List<Integer> ids) {
         studentMapper.delete(ids);
    }

    @Override
    public void add(Student student) {
        student.setCreateTime(LocalDateTime.now());
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.add(student);
    }

    @Override
    public Student findById(Integer id) {
       return studentMapper.findById(id);
    }

    @Override
    public void update(Student student) {
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.update(student);
    }

    @Override
    public void updateViolation(Integer id, Integer score) {
        //查询学员是否存在
        Student student = studentMapper.findById(id);
        if (student == null) {
            throw new RuntimeException("学员不存在");
        }
        //检验扣分是否合法
        if (score < 0) {
            throw new RuntimeException("扣分不能小于0");
        }
         //增加违纪次数
        student.setViolationCount((short) (student.getViolationCount() + 1));
       //扣分
        student.setViolationScore((short) (student.getViolationScore() + score));
        studentMapper.update(student);
    }

}
