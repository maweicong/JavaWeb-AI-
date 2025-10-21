package com.mwc.service;

import com.mwc.pojo.Option.ClazzOption;
import com.mwc.pojo.Option.JobOption;

import java.util.List;
import java.util.Map;

public interface ReportService {
    /**
     * 统计各个职位的员工人数
     * @return
     */
    JobOption getEmpJobData();
    /**
     * 统计员工性别信息
     */
    List<Map> getEmpGenderData();

    /*统计学历信息*/
    List<Map> getStudentDegreeData();
    /*统计学院人数*/
    ClazzOption getStudentCountData();

}
