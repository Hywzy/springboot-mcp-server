package com.example.pojo.dto.pagedto;

import com.example.pojo.dto.PageDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * @author wk
 * @date 2025-04-02
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class StudentPageDTO extends PageDTO implements Serializable {
    private static final long serialVersionUID = 1L;



    private String name;

//    private Integer age;

    private String sex;

    private String classRoom;

    private String address;

}
