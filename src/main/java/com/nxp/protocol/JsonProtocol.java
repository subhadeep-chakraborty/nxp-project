package com.nxp.protocol;

import com.nxp.serial.SerialInterface;
import java.util.Arrays;

public class JsonProtocol implements MemoryProtocol {

    private static final String NEWLINE = "\n";
    private SerialInterface serial;

    public JsonProtocol(SerialInterface serial) {
        this.serial = serial;
    }

    public void write(long address, byte[] data) {

        if (data == null) {
            throw new IllegalArgumentException("Data cannot be null");
        }

        String json = buildWrite(address, data);
        serial.writeLine(json + NEWLINE);

        String response = serial.readLine();

        if (!response.contains("\"success\": true")) {
            throw new RuntimeException("Write failed: " + response);
        }
    }

    public byte[] read(long address, int length) {

        String json = buildRead(address, length);
        serial.writeLine(json + NEWLINE);

        String response = serial.readLine();

        return parse(response);
    }

    private String buildWrite(long address, byte[] data) {
        return "{ \"command\": \"write-bytes\", \"address\": "
                + address + ", \"bytes\": "
                + Arrays.toString(data) + " }";
    }

    private String buildRead(long address, int length) {
        return "{ \"command\": \"read-bytes\", \"address\": "
                + address + ", \"numberOfBytes\": " + length + " }";
    }

    private byte[] parse(String response) {
        try {
            if (!response.contains("\"success\": true")) {
                throw new RuntimeException("Read failed: " + response);
            }

            int start = response.indexOf("[");
            int end = response.indexOf("]");

            if (start == -1 || end == -1) {
                return new byte[0];
            }

            String array = response.substring(start + 1, end);
            String[] parts = array.split(",");

            byte[] result = new byte[parts.length];

            for (int i = 0; i < parts.length; i++) {
                result[i] = (byte) Integer.parseInt(parts[i].trim());
            }

            return result;

        } catch (Exception e) {
            throw new RuntimeException("Invalid response: " + response);
        }
    }
}