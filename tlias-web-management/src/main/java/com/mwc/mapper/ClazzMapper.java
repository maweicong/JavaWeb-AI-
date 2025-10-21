package com.mwc.mapper;

import com.mwc.pojo.Clazz;
import com.mwc.pojo.QueryParam.ClazzQueryParam;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ClazzMapper {

    /*条件查询加分页查询*///由于SQL语句比较复杂，建议将SQL语句配置在XML映射文件中。
    List<Clazz> list(ClazzQueryParam clazzQueryParam);
    //删除班级
    void delete(Integer id);
    //添加班级
    void add(Clazz clazz);
    //根据id查询班级
    Clazz findById(Integer id);
    /*该接口用于修改班级的数据信息*/
    void update(Clazz clazz);
    /*查询全部班级*/
    List<Clazz> findAll();

}
