package com.zad.excellence.transformer.poc.core.impl;


import com.zad.excellence.transformer.poc.core.XmlTransformer;
import org.springframework.stereotype.Component;
import org.w3c.dom.Document;

/**
 * Transformer for Customer Consent category XML.
 */

@Component
public class CustomerConsentTransformer implements XmlTransformer {

    @Override
    public boolean canHandle(String inputXml) {
        return inputXml.contains("<mod:fetchCustomerConsentReqMsg")
                || inputXml.contains("ModCustomerConsent");
    }

    @Override
    public String transform(String inputXml) {
        // Replace #placeholder# with ${placeholder!""} using regex
        String outputXML = inputXml.replaceAll("#(.*?)#", "\\$\\{$1!\"\"\\}");
        System.out.println("XML OutPut Generated" +  outputXML);
        return outputXML;
    }
}
