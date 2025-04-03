package com.example.pojo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * @author wk
 * @date 2025-04-02
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class StudentDTO implements Serializable   {
    private static final long serialVersionUID=1L;


    @Schema(description = "学生姓名")
    private String name;


}
