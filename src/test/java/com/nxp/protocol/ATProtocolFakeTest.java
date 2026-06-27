package com.nxp.protocol;

import com.nxp.serial.FakeSerial;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ATProtocolFakeTest {

    @Test
    void testCommandGeneration() {
        FakeSerial fake = new FakeSerial();

        ATProtocol protocol = new ATProtocol(fake);

        protocol.write(0x1000, new byte[]{42});

        // Verify command was built correctly (HEX + newline)
        assertEquals("at+bmemset=0x00001000,42\n", fake.lastCommand);
    }

    @Test
    void testMultipleByteCommandGeneration() {
        FakeSerial fake = new FakeSerial();

        ATProtocol protocol = new ATProtocol(fake);

        protocol.write(0x1000, new byte[]{1, 2});

        // FakeSerial only stores last command
        assertEquals("at+bmemset=0x00001001,2\n", fake.lastCommand);
    }
}