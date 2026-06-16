package com.example.project.soap;

.example.project.soap;

import com.example.project.soap.SoapClient;
import jakarta.xml.soap.SOAPConnectionFactory;
import jakarta.xml.soap.SOAPConnection;
import jakarta.xml.soap.SOAPMessage;
import jakarta.xml.soap.MessageFactory;
import jakarta.xml.soap.SOAPEnvelope;
import jakarta.xml.soap.SOAPBody;
import jakarta.xml.soap.SOAPElement;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class SoapClientTest {

    @Mock
    private SOAPConnectionFactory soapConnectionFactory;

    @Mock
    private SOAPConnection soapConnection;

    @Mock
    private MessageFactory messageFactory;

    @InjectMocks
    private SoapClient soapClient;

    @BeforeEach
    public void setup() {
        when(soapConnectionFactory.newInstance()).thenReturn(soapConnectionFactory);
        when(soapConnectionFactory.createConnection()).thenReturn(soapConnection);
        when(messageFactory.newInstance()).thenReturn(messageFactory);
    }

    @Test
    public void testCallSoapValidDates() throws Exception {
        String fromDate = "2022-01-01";
        String toDate = "2022-01-31";

        SOAPMessage request = soapClient.buildRequest(fromDate, toDate);
        when(soapConnection.call(request, anyString())).thenReturn(request);

        SOAPMessage response = soapClient.callSoap(fromDate, toDate);
        assertEquals(request, response);
    }

    @Test
    public void testCallSoapNullFromDate() {
        String fromDate = null;
        String toDate = "2022-01-31";

        assertThrows(Exception.class, () -> soapClient.callSoap(fromDate, toDate));
    }

    @Test
    public void testCallSoapNullToDate() {
        String fromDate = "2022-01-01";
        String toDate = null;

        assertThrows(Exception.class, () -> soapClient.callSoap(fromDate, toDate));
    }

    @Test
    public void testBuildRequestValidDates() throws Exception {
        String fromDate = "2022-01-01";
        String toDate = "2022-01-31";

        SOAPMessage message = soapClient.buildRequest(fromDate, toDate);
        SOAPBody body = message.getSOAPBody();
        SOAPElement method = body.getFirstChild().getFirstChild();

        assertEquals("GetTransactionsLog", method.getTagName());
        assertEquals("tem", method.getNamespaceURI());
        assertEquals("FromDateTime", method.getChildElements().next().getTagName());
        assertEquals("2022-01-01 00:00:00", method.getChildElements().next().getTextContent());
        assertEquals("ToDateTime", method.getChildElements().next().getTagName());
        assertEquals("2022-01-31 23:59:59", method.getChildElements().next().getTextContent());
        assertEquals("SerialNumber", method.getChildElements().next().getTagName());
        assertEquals(SoapClient.SERIAL_NUMBER, method.getChildElements().next().getTextContent());
        assertEquals("UserName", method.getChildElements().next().getTagName());
        assertEquals(SoapClient.USERNAME, method.getChildElements().next().getTextContent());
        assertEquals("UserPassword", method.getChildElements().next().getTagName());
        assertEquals(SoapClient.PASSWORD, method.getChildElements().next().getTextContent());
        assertEquals("strDataList", method.getChildElements().next().getTagName());
        assertEquals("", method.getChildElements().next().getTextContent());
    }

    @Test
    public void testBuildRequestNullFromDate() {
        String fromDate = null;
        String toDate = "2022-01-31";

        assertThrows(Exception.class, () -> soapClient.buildRequest(fromDate, toDate));
    }

    @Test
    public void testBuildRequestNullToDate() {
        String fromDate = "2022-01-01";
        String toDate = null;

        assertThrows(Exception.class, () -> soapClient.buildRequest(fromDate, toDate));
    }
}