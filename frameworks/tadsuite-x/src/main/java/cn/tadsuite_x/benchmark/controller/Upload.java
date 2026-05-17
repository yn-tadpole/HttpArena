package cn.tadsuite_x.benchmark.controller;

import cn.tadsuite_x.web.WebContext;
import cn.tadsuite_x.web.annotation.RestController;
import cn.tadsuite_x.web.annotation.RestFunction;

@RestController
public class Upload {

    @RestFunction(mapping = "/upload")
    public String upload(WebContext context) {
        return String.valueOf(context.request().body().length());
    }
}
