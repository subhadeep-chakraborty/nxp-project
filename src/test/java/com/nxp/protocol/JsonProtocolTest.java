package com.nxp.protocol;

import com.nxp.serial.SerialInterface;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class JsonProtocolTest {

    @Test
    void testWriteSuccess() {
        SerialInterface mockSerial = mock(SerialInterface.class);

        when(mockSerial.readLine()).thenReturn("{\"success\": true}");

        JsonProtocol protocol = new JsonProtocol(mockSerial);

        protocol.write(1000, new byte[]{1,2,3});

        verify(mockSerial).writeLine(contains("\"command\": \"write-bytes\""));
        verify(mockSerial).writeLine(contains("\"address\": 1000"));
        verify(mockSerial).writeLine(contains("\"bytes\": [1, 2, 3]"));
        verify(mockSerial).writeLine(endsWith("\n"));

        verify(mockSerial).readLine();
    }

    @Test
    void testWriteFailure() {
        SerialInterface mockSerial = mock(SerialInterface.class);

        when(mockSerial.readLine()).thenReturn("{\"success\": false}");

        JsonProtocol protocol = new JsonProtocol(mockSerial);

        assertThrows(RuntimeException.class, () -> {
            protocol.write(1000, new byte[]{1,2,3});
        });
    }

    @Test
    void testReadSuccess() {
        SerialInterface mockSerial = mock(SerialInterface.class);

        when(mockSerial.readLine())
                .thenReturn("{\"success\": true, \"bytes\": [1, 2, 3]}");

        JsonProtocol protocol = new JsonProtocol(mockSerial);

        byte[] result = protocol.read(1000, 3);

        verify(mockSerial).writeLine(contains("\"read-bytes\""));
        verify(mockSerial).writeLine(endsWith("\n"));

        assertEquals(3, result.length);
        assertEquals(1, result[0]);
        assertEquals(2, result[1]);
        assertEquals(3, result[2]);
    }

    @Test
    void testReadFailure() {
        SerialInterface mockSerial = mock(SerialInterface.class);

        when(mockSerial.readLine())
                .thenReturn("{\"success\": false}");

        JsonProtocol protocol = new JsonProtocol(mockSerial);

        assertThrows(RuntimeException.class, () -> {
            protocol.read(1000, 3);
        });
    }
}