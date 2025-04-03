package com.example.pojo.dto.updatedto;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * @author wk
 * @date 2025-04-02
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class StudentUpdateDTO implements Serializable   {
    private static final long serialVersionUID=1L;


      private Integer id;

    private String name;

    private Integer age;

    private String sex;

    private String classRoom;

    private String address;

}
