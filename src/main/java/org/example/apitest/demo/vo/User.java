package org.example.apitest.demo.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@ApiModel("用户信息")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @ApiModelProperty(value = "用户id", position = 1)
    private int id;

    @ApiModelProperty(value = "用户名", position = 2)
    private String name;

    @ApiModelProperty(value = "用户年龄", position = 3)
    private int age;

    @ApiModelProperty(value = "用户地址", position = 4)
    private String address;

    @ApiModelProperty(value = "用户爱好", position = 5)
    private List<String> hobbies;
}
