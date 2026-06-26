package com.nxp.board;

import com.nxp.protocol.MemoryProtocol;


public class RadioBoard extends Board {

    public RadioBoard(MemoryProtocol protocol) {
        super(protocol);
    }

    public void powerOn() {
        System.out.println("Board ON");
    }

    public void powerOff() {
        System.out.println("Board OFF");
    }
}
