package com.zad.excellence.transformer.poc.service;


import com.zad.excellence.transformer.poc.core.XmlTransformerRegistry;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Service

public class XmlTransformationService {


    private final XmlTransformerRegistry registry;

    public XmlTransformationService(XmlTransformerRegistry registry) {
        this.registry = registry;
    }

    public String transformTemplate(String templateName) throws IOException {
        String xmlContent = loadTemplateFromClasspath(templateName);
        return registry.transform(xmlContent);
    }

    private String loadTemplateFromClasspath(String templateName) throws IOException {
        ClassPathResource resource = new ClassPathResource("templates/" + templateName);
        if (!resource.exists()) {
            throw new IOException("Template file not found: " + templateName);
        }
        return new String(resource.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
    }
}
