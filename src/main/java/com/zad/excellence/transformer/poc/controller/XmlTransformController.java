package com.zad.excellence.transformer.poc.controller;

import com.zad.excellence.transformer.poc.service.XmlTransformationService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/xml")
public class XmlTransformController {

    private final XmlTransformationService service;

    public XmlTransformController(XmlTransformationService service) {
        this.service = service;
    }

    @GetMapping("/transform")
    public String transformByTemplate(@RequestParam String templateName) throws Exception {
        return service.transformTemplate(templateName);
    }

    /**
     * GET /api/xml/transform?templateName=CustomerConsent.xml
     */
    @GetMapping
    public String welcomeMessage() throws Exception {
        return "Welcome to XML Transformer";
    }
}
