package com.example.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.pojo.dto.pagedto.StudentPageDTO;
import com.example.pojo.vo.StudentVO;

import java.util.List;

/**
 * <p>
 * 学生表 服务类
 * </p>
 *
 * @author wk
 * @since 2025-04-02
 */
public interface StudentService{


    List<StudentVO> queryListByName( String  name);

    IPage<StudentVO> pageInfo(StudentPageDTO pageDTO);


}
