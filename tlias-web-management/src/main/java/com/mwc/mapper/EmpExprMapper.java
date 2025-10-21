package com.mwc.mapper;

import com.mwc.pojo.EmpExpr;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/*员工工作经历*/
@Mapper
public interface EmpExprMapper {
    //添加员工工作经历
    void addEmpExpr(List<EmpExpr> empExpr);
    //删除员工工作经历
    void deleteExprByIds(List<Integer> ids);
}
