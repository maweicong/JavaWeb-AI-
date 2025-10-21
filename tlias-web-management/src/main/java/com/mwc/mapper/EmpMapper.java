package com.mwc.mapper;

import com.mwc.pojo.Emp;
import com.mwc.pojo.QueryParam.EmpQueryParam;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

@Mapper
public interface EmpMapper {
   /*查询所有员工信息及其对应部门*/
    @Select("select e.*,d.name as deptName from emp as e left join dept as d on e.dept_id=d.id ")
    public List<Emp> findAll();
    /*查询总记录数*/
    @Select("select count(*) from emp e left join dept d on e.dept_id = d.id ")
    Long count();
    /*原始分页查询*/
    //@Select("select e.*,d.name as deptName from emp as e left join dept as d on e.dept_id=d.id limit #{start},#{pageSize}")
    //List<Emp> page(Integer start, Integer pageSize);

/*   *//*PageHelper分页查询SQL语句*//*
   @Select("select e.*,d.name as deptName from emp as e left join dept as d on e.dept_id=d.id")
    List<Emp> List();*/
    /*条件查询加分页查询*///由于SQL语句比较复杂，建议将SQL语句配置在XML映射文件中。

 List<Emp> list(EmpQueryParam empQueryParam);
//添加员工 信息
@Options(useGeneratedKeys = true, keyProperty = "id")
@Insert("insert into emp(username, name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time) " +
        "values (#{username},#{name},#{gender},#{phone},#{job},#{salary},#{image},#{entryDate},#{deptId},#{createTime},#{updateTime})")
 void add(Emp emp);
//删除员工基本信息
    void deleteByIds(List<Integer> ids);
    //根据id查询员工信息
    Emp getById(Integer id);
    //修改员工信息
    void updateById(Emp emp);
    /**
     * 统计各个职位的员工人数
     */
    @MapKey("pos")
    List<Map<String, Object>> countEmpJobData();
    @MapKey("name")
    List<Map> countEmpGenderData();

    @Select("select id,username,password,name,gender,image,job,salary,entry_date,dept_id,create_time,update_time from emp ")
    List<Emp> findAllWorlk();
    @Select("select id,username,password,name,gender,image,job,salary,entry_date,dept_id,create_time,update_time from emp where username=#{username} and password=#{password}")
    Emp findByNameAndPassword(Emp emp);
}
