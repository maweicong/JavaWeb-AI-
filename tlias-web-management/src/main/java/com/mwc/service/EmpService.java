package com.mwc.service;

import com.mwc.pojo.Emp;
import com.mwc.pojo.LoginInfo;
import com.mwc.pojo.QueryParam.EmpQueryParam;
import com.mwc.pojo.PageResult;

import java.util.List;

public interface EmpService {
    //原始分页查询
    //PageResult page(Integer pageNum, Integer pageSize);
    //PageHelper 分页查询加条件查询;
  /*  PageResult page1(Integer page, Integer pageSize, String name, Integer gender, LocalDate begin, LocalDate end);*/
    PageResult page1(EmpQueryParam empQueryParam);
    //添加员工
    void add(Emp emp);
    /*批量删除员工*/
    void delete(List<Integer> ids);
    //查询员工
    Emp findById(Integer id);
    //修改员工
    void update(Emp emp);
    //查询所有员工
    List<Emp> list();
    /*员工登录认证*/
    LoginInfo login(Emp emp);
}
