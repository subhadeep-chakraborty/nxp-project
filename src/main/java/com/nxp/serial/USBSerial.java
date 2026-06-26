package com.nxp.serial;

import com.nxp.physical.PhysicalInterface;

public class USBSerial implements SerialInterface {
    private PhysicalInterface usb;

    public USBSerial(PhysicalInterface usb) {
        this.usb = usb;
    }

    public void writeLine(String data) {
        // convert string to bytes
        // send using USB low-level API
    }

    public String readLine() {
        // read until newline
        return "USB_RESPONSE";
    }
}
