package cn.tadsuite_x.benchmark.controller;
    
import cn.tadsuite_x.web.annotation.WebRoot;
import cn.tadsuite_x.web.annotation.WebController;
import cn.tadsuite_x.web.annotation.WebFunction;

@WebRoot(prefix = "/")
@WebController
public class Welcome {

    @WebFunction
    public String execute() {
        return "Welcome to Tadsuite.x Framework Benchmark";
    }
}