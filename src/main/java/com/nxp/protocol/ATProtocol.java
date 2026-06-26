package com.nxp.protocol;

import com.nxp.serial.SerialInterface;

public class ATProtocol implements MemoryProtocol {

    private SerialInterface serial;

    public ATProtocol(SerialInterface serial) {

        this.serial = serial;
    }

    public void write(long address, byte[] data) {
        for (byte b : data) {
            String cmd = "at+bmemset=" + address + "," + b + "\n";
            serial.writeLine(cmd);

            String response = serial.readLine();
            if (!response.contains("OK")) {
                throw new RuntimeException("Write failed");
            }
            address++;
        }
    }

    public byte[] read(long address, int length) {
        byte[] result = new byte[length];

        for (int i = 0; i < length; i++) {
            String cmd = "at+xmemget=" + address + "\n";
            serial.writeLine(cmd);

            String response = serial.readLine();

            if (response.contains("ERROR")) {
                throw new RuntimeException("Read failed");
            }

            result[i] = parse(response);
            address++;
        }
        return result;
    }

    private byte parse(String response) {

        return 0; // pseudo
    }
}

