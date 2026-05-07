package com.example.crud.mapper;

import com.example.crud.entity.Dept;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DeptMapper {

    @Insert("INSERT INTO dept (name, create_time) " +
            "VALUES (#{name}, #{createTime})")
    Integer insertDept(Dept dept);

    @Delete("DELETE FROM dept WHERE id = #{id}")
    Integer deleteDeptById(Integer id);

    @Update("UPDATE dept SET name=#{name}, create_time=#{createTime} " +
            "WHERE id = #{id}")
    Integer updateById(Dept dept);

    @Select("SELECT * FROM dept WHERE id = #{id}")
    Dept selectById(Integer id);

    @Select("SELECT * FROM dept")
    List<Dept> selectAll();

    Integer batchDeleteByIds( List<Integer> ids);
}