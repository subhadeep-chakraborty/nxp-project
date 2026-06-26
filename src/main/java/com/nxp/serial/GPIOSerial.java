package com.nxp.serial;

import com.nxp.physical.PhysicalInterface;

public class GPIOSerial implements SerialInterface {
    private PhysicalInterface gpio;

    public GPIOSerial(PhysicalInterface gpio) {
        this.gpio = gpio;
    }

    public void writeLine(String data) {
        // bit level over GPIO
    }

    public String readLine() {
        return "GPIO_RESPONSE";
    }
}
