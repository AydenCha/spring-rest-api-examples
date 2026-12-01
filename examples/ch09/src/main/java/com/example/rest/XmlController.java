package com.example.rest;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class XmlController {

    @GetMapping(value = "/xml-data", produces = MediaType.APPLICATION_XML_VALUE)
    public SampleXml getXmlData() {
        return new SampleXml("Admin", 100);
    }
}
