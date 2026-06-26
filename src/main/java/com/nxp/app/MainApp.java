package com.nxp.app;


import com.nxp.board.*;
import com.nxp.protocol.*;
import com.nxp.serial.*;
import com.nxp.physical.*;

public class MainApp  {

    public static void main(String[] args) {

        PhysicalInterface usb  = new USBInterface();

        SerialInterface serial = new USBSerial(usb);

        MemoryProtocol protocol = new JsonProtocol(serial);

        Board board = new RadioBoard(protocol);

        board.powerOn();

        board.writeMemory(0xF1004000L, new byte[]{1,2,3});
        byte[] data = board.readMemory(0xF1004000L, 3);

        board.powerOff();
    }
}
