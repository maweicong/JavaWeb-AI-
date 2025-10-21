package com.mwc.service;

import com.mwc.pojo.Dept;

import java.util.List;

public interface DeptService {
    //查询所有部门信息
    List<Dept> findAll();
    //删除部门信息
    void delete(Integer id);
    //添加部门信息
    void add(Dept dept);
    //数据回显
    Dept findById(Integer id);
    //修改数据
    void update(Dept dept);
}
