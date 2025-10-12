package com.zad.excellence.transformer.poc.core;

import org.springframework.stereotype.Component;
import java.util.List;

/**
 * Registry that automatically discovers all XmlTransformer beans.
 */

@Component
public class XmlTransformerRegistry {

    private final List<XmlTransformer> transformers;

    public XmlTransformerRegistry(List<XmlTransformer> transformers) {
        this.transformers = transformers;
    }

    public XmlTransformer findTransformer(String inputXml) {
        return transformers.stream()
                .filter(t -> t.canHandle(inputXml))
                .findFirst()
                .orElse(null);
    }

    public String transform(String inputXml)  {
        XmlTransformer transformer = findTransformer(inputXml);
        if (transformer == null) {
            throw new IllegalArgumentException("No transformer found for this XML type.");
        }
        try {
            return transformer.transform(inputXml);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
