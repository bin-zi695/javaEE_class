package com.example.crud.controller;

import com.example.crud.common.AjaxResult;
import com.example.crud.entity.Dept;
import com.example.crud.mapper.DeptMapper;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

//ajax
@RestController
@RequestMapping("/dept")
public class DeptController {
    private final DeptMapper deptMapper;

    public DeptController(DeptMapper deptMapper) {
        this.deptMapper = deptMapper;
    }

    // 批量删除
    @PostMapping("/batch/delete")
    public AjaxResult batchDelete(@RequestBody ArrayList<Integer> ids) {
        Integer integer = deptMapper.batchDeleteByIds(ids);
        if (integer == ids.size()) {
            return AjaxResult.success("全部删除成功！");
        } else if (integer > 0) {
            return AjaxResult.success("部分删除成功！");
        } else {
            return AjaxResult.error("没有数据被删除");
        }
    }

    // 新增
    @PostMapping
    public AjaxResult insertDept(@RequestBody Dept dept) {
        Integer integer = deptMapper.insertDept(dept);
        if (integer == 1) {
            return AjaxResult.success("数据插入成功");
        }
        return AjaxResult.error("数据插入失败");
    }

    // 根据ID删除
    @DeleteMapping("/{id}")
    public AjaxResult deleteById(@PathVariable Integer id) {
        Integer integer = deptMapper.deleteDeptById(id);
        if (integer == 1) {
            return AjaxResult.success("数据删除成功");
        }
        return AjaxResult.error("数据删除失败");
    }

    // 修改
    @PutMapping
    public AjaxResult updateDept(@RequestBody Dept dept) {
        Integer integer = deptMapper.updateById(dept);
        if (integer == 1) {
            return AjaxResult.success("数据修改成功");
        }
        return AjaxResult.error("数据修改失败");
    }

    // 根据ID查询
    @GetMapping("/{id}")
    public AjaxResult selectById(@PathVariable Integer id) {
        Dept dept = deptMapper.selectById(id);
        return AjaxResult.success("查询成功", dept);
    }

    // 查询全部
    @GetMapping("/list")
    public AjaxResult selectAll() {
        List<Dept> list = deptMapper.selectAll();
        return AjaxResult.success("查询成功", list);
    }
}


//@RestController
//@RequestMapping("/dept")
//public class DeptController {
//    private final DeptMapper deptMapper;
//
//    public DeptController(DeptMapper deptMapper) {
//        this.deptMapper = deptMapper;
//    }
//
//    @PostMapping("/batch/delete")
//    public String batchDelete(@RequestBody ArrayList<Integer> ids) {
//        Integer integer = deptMapper.batchDeleteByIds(ids);
//        if (integer == ids.size()) {
//            return "全部删除成功！";
//        } else if (integer > 0) {
//            return "部分删除成功！";
//        } else {
//            return "没有数据被删除";
//        }
//    }
//    @PostMapping
//    String insertDept(@RequestBody Dept dept) {
//        Integer integer = deptMapper.insertDept(dept);
//        if (integer == 1) return "数据插入成功";
//        return "数据插入失败";
//    }
//
//    @DeleteMapping("/{id}")
//    String deleteById(@PathVariable Integer id) {
//        Integer integer = deptMapper.deleteDeptById(id);
//        if (integer == 1) return "数据删除成功";
//        return "数据删除失败";
//    }
//
//    @PutMapping
//    String updateDept(@RequestBody Dept dept) {
//        Integer integer = deptMapper.updateById(dept);
//        if (integer == 1) return "数据修改成功";
//        return "数据修改失败";
//    }
//
//    @GetMapping("/{id}")
//    Dept selectById(@PathVariable Integer id) {
//        Dept dept = deptMapper.selectById(id);
//        return dept;
//    }
//
//    @GetMapping("/list")
//    List<Dept> selectAll(){
//        return deptMapper.selectAll();
//    }
//}