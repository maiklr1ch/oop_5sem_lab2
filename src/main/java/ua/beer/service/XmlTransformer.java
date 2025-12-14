package ua.beer.service;

import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import java.io.InputStream;
import java.io.OutputStream;

public class XmlTransformer {

    public void toHtml(InputStream xml, InputStream xsl, OutputStream out) throws Exception {
        var tf = TransformerFactory.newInstance();
        var transformer = tf.newTransformer(new StreamSource(xsl));
        transformer.transform(new StreamSource(xml), new StreamResult(out));
    }
}
