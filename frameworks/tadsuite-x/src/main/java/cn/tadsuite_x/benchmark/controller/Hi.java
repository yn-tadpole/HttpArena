package cn.tadsuite_x.benchmark.controller;
    
import cn.tadsuite_x.core.utils.Utils;
import cn.tadsuite_x.web.annotation.RestController;
import cn.tadsuite_x.web.annotation.RestFunction;

@RestController
public class Hi {

    @RestFunction(mapping = "/hi")
    public String hi(String name) {
        return "Hi, "+(Utils.isNotEmpty( name) ? name : "World")+"!";
    }
}