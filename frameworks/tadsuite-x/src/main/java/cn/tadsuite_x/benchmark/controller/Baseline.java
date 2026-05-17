package cn.tadsuite_x.benchmark.controller;

import cn.tadsuite_x.web.annotation.RestController;
import cn.tadsuite_x.web.annotation.RestFunction;

@RestController
public class Baseline {

    @RestFunction(mapping = "/baseline11")
    public String baseline(int a, int b) {
        return String.valueOf(a + b);
    }
}
