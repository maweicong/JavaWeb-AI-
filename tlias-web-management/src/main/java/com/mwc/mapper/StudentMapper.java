package com.mwc.mapper;

import com.mwc.pojo.QueryParam.StudentQueryParam;
import com.mwc.pojo.Student;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface StudentMapper {
    /*条件分页查询*/
    List<Student> list(StudentQueryParam studentQueryParam);
    /*该接口用于批量删除学员信息*/
    void delete(List<Integer> ids);
    /*该接口用于添加学员信息*/
    void add(Student student);
    /*该接口用于根据主键ID查询学员的信息*/
    Student findById(Integer id);
    /*该接口用于修改学员的数据信息*/
    void update(Student student);
    /*统计学员学历*/
    List<Map> countStudentDegreeData();
    /*统计班级人数*/
    List<Map<String, Object>> countStudentData();

}
