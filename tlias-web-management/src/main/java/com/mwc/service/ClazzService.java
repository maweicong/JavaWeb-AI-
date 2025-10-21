package com.mwc.service;

import com.mwc.pojo.Clazz;
import com.mwc.pojo.QueryParam.ClazzQueryParam;
import com.mwc.pojo.PageResult;

import java.util.List;

public interface ClazzService {

/*该接口用于班级列表数据的条件分页查询 */
    PageResult page(ClazzQueryParam clazzQueryParam);
    /*删除班级*/
    void delete(Integer id);
    /*添加班级*/
    void add(Clazz clazz);
    /*班级数据回显*/
    Clazz findById(Integer id);
    /*该接口用于修改班级的数据信息*/
    void update(Clazz clazz);
    /*查询所有班级*/
    List<Clazz> list();

}
