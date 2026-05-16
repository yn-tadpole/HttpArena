package cn.tadsuite_x.benchmark.service;
    
import cn.tadsuite_x.web.annotation.Service;
import cn.tadsuite_x.web.service.ServiceResult;

@Service
public class HelloService {

    public ServiceResult<String> sayGreeting(String name) {
        return ServiceResult.successResult("Hello, "+name);
    }
}