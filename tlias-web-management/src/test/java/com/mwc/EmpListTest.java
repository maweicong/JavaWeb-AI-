package com.mwc;

import com.mwc.mapper.EmpMapper;
import com.mwc.pojo.Emp;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class EmpListTest {
    @Autowired
    private EmpMapper empMapper;
    @Test
    public void testList() {
        List<Emp> list = empMapper.findAll();
        list.forEach(System.out::println);

    }
}
