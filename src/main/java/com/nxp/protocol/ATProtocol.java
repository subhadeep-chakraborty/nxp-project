package com.nxp.protocol;

import com.nxp.serial.SerialInterface;

public class ATProtocol implements MemoryProtocol {

    private static final String NEWLINE = "\n";
    private SerialInterface serial;

    public ATProtocol(SerialInterface serial) {
        this.serial = serial;
    }

    public void write(long address, byte[] data) {

        if (data == null) {
            throw new IllegalArgumentException("Data cannot be null");
        }

        for (byte b : data) {
            String hexAddress = String.format("0x%08X", address);
            String cmd = "at+bmemset=" + hexAddress + "," + b + NEWLINE;

            serial.writeLine(cmd);

            String response = serial.readLine();
            if (!response.trim().endsWith("OK")) {
                throw new RuntimeException("Write failed: " + response);
            }

            address++;
        }
    }

    public byte[] read(long address, int length) {

        byte[] result = new byte[length];

        for (int i = 0; i < length; i++) {
            String hexAddress = String.format("0x%08X", address);
            String cmd = "at+xmemget=" + hexAddress + NEWLINE;

            serial.writeLine(cmd);

            String response = serial.readLine();

            if (response.contains("ERROR")) {
                throw new RuntimeException("Read failed: " + response);
            }

            result[i] = parse(response);
            address++;
        }

        return result;
    }

    private byte parse(String response) {
        try {
            String valueLine = response.split("\n")[0].trim();
            return (byte) Integer.parseInt(valueLine);
        } catch (Exception e) {
            throw new RuntimeException("Invalid response: " + response);
        }
    }
}

