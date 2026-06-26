package com.nxp.protocol;

import com.nxp.serial.SerialInterface;

public class JsonProtocol implements MemoryProtocol {

    private SerialInterface serial;

    public JsonProtocol(SerialInterface serial) {
        this.serial = serial;
    }

    public void write(long address, byte[] data) {
        String json = buildWrite(address, data);
        serial.writeLine(json);

        String response = serial.readLine();

        if (!response.contains("\"success\": true")) {
            throw new RuntimeException("Write failed");
        }
    }

    public byte[] read(long address, int length) {
        String json = buildRead(address, length);
        serial.writeLine(json);

        String response = serial.readLine();

        return parse(response);
    }

    private String buildWrite(long address, byte[] data) {
        return "{...}";
    }

    private String buildRead(long address, int length) {
        return "{...}";
    }

    private byte[] parse(String response) {
        return new byte[0];
    }
}