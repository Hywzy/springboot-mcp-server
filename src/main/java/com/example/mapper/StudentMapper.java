package com.example.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.pojo.Student;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 学生表 Mapper 接口
 * </p>
 *
 * @author wk
 * @since 2025-04-02
 */
@Mapper
public interface StudentMapper extends BaseMapper<Student> {

}
