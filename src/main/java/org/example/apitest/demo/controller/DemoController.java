package org.example.apitest.demo.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.example.apitest.demo.vo.Result;
import org.example.apitest.demo.vo.User;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Api(tags = "demo")
@RestController
@RequestMapping("/api/demo")
public class DemoController {

    //生成一个 get请求
    @ApiOperation("Get请求 demo")
    @GetMapping("/get")
    public Result<String> get(@ApiParam(value = "id", required = true) Integer id) {
        return Result.success("get");
    }

    //生成一个 post请求
    @ApiOperation("Post请求 demo")
    @PostMapping("/post")
    public Result<List<User>> post(@RequestBody User user) {
        List<User> users = new ArrayList<>();
        users.add(new User(1, "张三", 18, "北京", new ArrayList<String>() {{
            add("足球");
            add("篮球");
        }}));
        users.add(new User(2, "李四", 19, "上海", new ArrayList<String>() {{
            add("足球");
            add("排球");
        }}));
        users.add(new User(3, "王五", 20, "广州", new ArrayList<String>() {{
            add("足球");
            add("排球");
        }}));
        return Result.success(users);
    }

}
