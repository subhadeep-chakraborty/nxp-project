package com.nxp.serial;

public class FakeSerial implements SerialInterface {

    public String lastCommand;

    @Override
    public void writeLine(String data) {
        lastCommand = data;
    }

    @Override
    public String readLine() {
        return "OK";
    }
}