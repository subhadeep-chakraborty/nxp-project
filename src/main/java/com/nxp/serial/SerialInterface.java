package com.nxp.serial;


public interface SerialInterface {
    void writeLine(String data);
    String readLine();
}
