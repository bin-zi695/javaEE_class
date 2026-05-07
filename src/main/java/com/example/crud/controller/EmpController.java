package com.example.crud.controller;

import com.example.crud.common.AjaxResult;
import com.example.crud.entity.Emp;
import com.example.crud.mapper.EmpMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;


//ajax
@RestController
@RequestMapping("/emp")
public class EmpController {

    @Autowired
    private EmpMapper empMapper;

    // 查询全部
    @GetMapping("/list")
    public AjaxResult list() {
        List<Emp> list = empMapper.list();
        return AjaxResult.success("查询成功", list);
    }

    // 根据ID查询
    @GetMapping("/{id}")
    public AjaxResult getById(@PathVariable Integer id) {
        Emp emp = empMapper.getById(id);
        return AjaxResult.success("查询成功", emp);
    }

    // 新增
    @PostMapping
    public AjaxResult add(@RequestBody Emp emp) {
        emp.setCreateTime(LocalDateTime.now());
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.insert(emp);
        return AjaxResult.success("新增成功");
    }

    // 修改
    @PutMapping
    public AjaxResult update(@RequestBody Emp emp) {
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.update(emp);
        return AjaxResult.success("修改成功");
    }

    // 删除
    @DeleteMapping("/{id}")
    public AjaxResult delete(@PathVariable Integer id) {
        empMapper.delete(id);
        return AjaxResult.success("删除成功");
    }

    // 批量删除
    @PostMapping("/batch/delete")
    public AjaxResult batchDelete(@RequestBody List<Integer> ids) {
        if (ids == null || ids.isEmpty()) {
            return AjaxResult.error("没有数据被删除");
        }
        Integer count = empMapper.batchDelete(ids);
        if (count == null || count == 0) {
            return AjaxResult.error("您输入的ID不存在！");
        } else if (count.equals(ids.size())) {
            return AjaxResult.success("全部删除成功！");
        } else {
            return AjaxResult.success("部分数据已删除");
        }
    }
}

//@RestController
//@RequestMapping("/emp")
//public class EmpController {
//    @Autowired
//    private EmpMapper empMapper;
//
//    @GetMapping("/list")
//    public List<Emp> list() {
//        return empMapper.list();
//    }
//
//    @GetMapping("/{id}")
//    public Emp getById(@PathVariable Integer id) {
//        return empMapper.getById(id);
//    }
//
//    @PostMapping
//    public String add(@RequestBody Emp emp) {
//        emp.setCreateTime(LocalDateTime.now());
//        emp.setUpdateTime(LocalDateTime.now());
//        empMapper.insert(emp);
//        return "新增成功";
//    }
//
//    @PutMapping
//    public String update(@RequestBody Emp emp) {
//        emp.setUpdateTime(LocalDateTime.now());
//        empMapper.update(emp);
//        return "修改成功";
//    }
//
//    @DeleteMapping("/{id}")
//    public String delete(@PathVariable Integer id) {
//        empMapper.delete(id);
//        return "删除成功";
//    }
//
//    @PostMapping("/batch/delete")
//    public String batchDelete(@RequestBody List<Integer> ids) {
//        if (ids == null || ids.isEmpty()) {
//            return "没有数据被删除";
//        }
//        Integer integer = empMapper.batchDelete(ids);
//        if (integer == null || integer == 0) {
//            return "您输入的ID不存在！";
//        } else if (integer.equals(ids.size())) {
//            return "全部删除成功！";
//        } else {
//            return "部分数据已删除";
//        }
//    }
//}