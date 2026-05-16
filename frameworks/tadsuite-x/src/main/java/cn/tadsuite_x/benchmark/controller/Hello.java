package cn.tadsuite_x.benchmark.controller;
    
import cn.tadsuite_x.demo.service.HelloService;
import cn.tadsuite_x.web.annotation.WebController;
import cn.tadsuite_x.web.annotation.WebFunction;
import cn.tadsuite_x.web.service.ServiceResult;
import org.springframework.beans.factory.annotation.Autowired;

@WebController
public class Hello {

    @Autowired
    private HelloService service;

    @WebFunction
    public ServiceResult<String> sayGreeting(String name) {
        return service.sayGreeting(name);
    }
}