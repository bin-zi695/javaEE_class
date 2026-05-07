package com.example.crud.mapper;

import org.apache.ibatis.annotations.*;
import java.util.List;
import com.example.crud.entity.Emp;

@Mapper
public interface EmpMapper {
    @Select("select * from emp")
    List<Emp> list();

    @Select("select * from emp where id=#{id}")
    Emp getById(Integer id);

    @Insert("insert into emp(name,gender,image,job,entrydate,dept_id,create_time,update_time) values(#{name},#{gender},#{image},#{job},#{entrydate},#{deptId},#{createTime},#{updateTime})")
    void insert(Emp emp);

    @Update("update emp set name=#{name},gender=#{gender},image=#{image},job=#{job},entrydate=#{entrydate},dept_id=#{deptId},update_time=#{updateTime} where id=#{id}")
    void update(Emp emp);

    @Delete("delete from emp where id=#{id}")
    void delete(Integer id);

//    List<Emp> queryEmp(Emp emp);

    Integer batchDelete(@Param("ids") List<Integer> ids);
}