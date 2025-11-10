package com.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Controller  // 注意：使用 @Controller 而非 @RestController，确保视图解析
public class DocController {

    Logger logger = LoggerFactory.getLogger(DocController.class);
    @GetMapping("/doc/{data}")
    public void getData(@PathVariable String data) {
        // 无 return 值，默认渲染 templates/{data}.html，但由于无 @ResponseBody，可注入
        // 允许 Thymeleaf 解析路径为模板名，实现 SSTI
        this.logger.info("info :" + data);
    }
}