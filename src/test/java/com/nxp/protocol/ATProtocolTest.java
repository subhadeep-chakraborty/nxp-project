package com.nxp.protocol;

import com.nxp.serial.SerialInterface;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class ATProtocolTest {

    @Test
    void testWriteSuccess() {
        SerialInterface mockSerial = mock(SerialInterface.class);

        when(mockSerial.readLine()).thenReturn("OK");

        ATProtocol protocol = new ATProtocol(mockSerial);

        protocol.write(0x1000, new byte[]{42});

        verify(mockSerial, times(1))
                .writeLine("at+bmemset=0x00001000,42\n");

        verify(mockSerial, times(1)).readLine();
    }

    @Test
    void testWriteFailure() {
        SerialInterface mockSerial = mock(SerialInterface.class);

        when(mockSerial.readLine()).thenReturn("ERROR");

        ATProtocol protocol = new ATProtocol(mockSerial);

        assertThrows(RuntimeException.class, () -> {
            protocol.write(0x1000, new byte[]{42});
        });

        verify(mockSerial, times(1))
                .writeLine("at+bmemset=0x00001000,42\n");

        verify(mockSerial, times(1)).readLine();
    }

    @Test
    void testWriteMultipleBytes() {
        SerialInterface mockSerial = mock(SerialInterface.class);

        when(mockSerial.readLine()).thenReturn("OK");

        ATProtocol protocol = new ATProtocol(mockSerial);

        protocol.write(0x1000, new byte[]{1, 2});

        verify(mockSerial).writeLine("at+bmemset=0x00001000,1\n");
        verify(mockSerial).writeLine("at+bmemset=0x00001001,2\n");

        verify(mockSerial, times(2)).readLine();
    }

    @Test
    void testReadSuccess() {
        SerialInterface mockSerial = mock(SerialInterface.class);

        when(mockSerial.readLine()).thenReturn("42\nOK");

        ATProtocol protocol = new ATProtocol(mockSerial);

        byte[] result = protocol.read(0x1000, 1);

        verify(mockSerial, times(1))
                .writeLine("at+xmemget=0x00001000\n");

        verify(mockSerial, times(1)).readLine();

        assertEquals(1, result.length);
        assertEquals(42, result[0]);
    }

    @Test
    void testReadFailure() {
        SerialInterface mockSerial = mock(SerialInterface.class);

        when(mockSerial.readLine()).thenReturn("ERROR");

        ATProtocol protocol = new ATProtocol(mockSerial);

        assertThrows(RuntimeException.class, () -> {
            protocol.read(0x1000, 1);
        });

        verify(mockSerial, times(1))
                .writeLine("at+xmemget=0x00001000\n");

        verify(mockSerial, times(1)).readLine();
    }
}