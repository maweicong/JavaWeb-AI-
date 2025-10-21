package com.mwc.service;

import com.mwc.pojo.PageResult;
import com.mwc.pojo.QueryParam.StudentQueryParam;
import com.mwc.pojo.Student;

import java.util.List;

public interface StudentService {

    /*该接口用于学生列表数据的条件分页查询*/
    PageResult page(StudentQueryParam studentQueryParam);
    /*该接口用于批量删除学员信息*/
    void delete(List<Integer> ids);
    /*该接口用于添加学员信息*/
    void add(Student student);
    /*该接口用于根据主键ID查询学员的信息*/
    Student findById(Integer id);
    /*该接口用于修改学员的数据信息*/
    void update(Student student);
    /*/students/violation/{id}/{score}*/
    void updateViolation(Integer id, Integer score);
}
