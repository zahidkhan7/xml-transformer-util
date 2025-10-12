package com.zad.excellence.transformer.poc.core;


/**
 * Generic XML Transformer interface.
 * Each implementation handles a specific category/type of XML.
 */
public interface XmlTransformer {

    /**
     * Determines whether this transformer can handle the given XML.
     *
     * @param inputXml the XML string
     * @return true if suitable, otherwise false
     */
    boolean canHandle(String inputXml);

    /**
     * Transforms the given XML into the desired output format.
     *
     * @param inputXml XML content as a string
     * @return transformed XML
     * @throws Exception if transformation fails
     */
    String transform(String inputXml) throws Exception;
}
