package com.example.rest;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DataController {

    // 스프링은 클라이언트가 원하는 형식(Accept 헤더)과 서버가 줄 수 있는 형식(produces)을 비교하여 컨버터를 고른다
    // Accept: application/json 또는 Accept 없음 -> 200, {"name":"sample","value":1}
    // Accept: application/xml -> XML 컨버터(jackson-dataformat-xml)가 없으면 500
    @GetMapping(value = "/data", produces = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE })
    public DataDto getData() {
        return new DataDto("sample", 1);
    }
}
