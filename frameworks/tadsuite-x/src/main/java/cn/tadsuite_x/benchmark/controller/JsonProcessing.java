package cn.tadsuite_x.benchmark.controller;

import cn.tadsuite_x.core.data.DataMap;
import cn.tadsuite_x.core.data.Json;
import cn.tadsuite_x.core.data.annotation.Param;
import cn.tadsuite_x.web.annotation.RestController;
import cn.tadsuite_x.web.annotation.RestFunction;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
public class JsonProcessing {

    private final List<Map<String, Object>> dataList;

    public JsonProcessing() {
        Json json = Json.parseFile("./data/dataset.json");
        dataList = json.isJsonArray() ? json.toList() : new ArrayList<>();
    }

    @RestFunction(mapping = "/json/{count}")
    public Json baseline(@Param(min=1, max=50) int count, @Param(defaultValue = "1") int m) {
        Json json = Json.createNew();

        List<Map<String, Object>> list = dataList.subList(0, count);

        for (Map<String, Object> item : list) {
            int quantity = (int) item.get("quantity");
            int price = (int) item.get("price");
            item.put("total", quantity * price * m);
        }

        json.put("items", list);
        json.put("count", count);
        return json;
    }
}
