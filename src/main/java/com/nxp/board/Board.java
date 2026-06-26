package com.nxp.board;

import com.nxp.protocol.MemoryProtocol;

public abstract class Board {

    protected MemoryProtocol protocol;

    public Board(MemoryProtocol protocol) {
        this.protocol = protocol;
    }

    public abstract void powerOn();
    public abstract void powerOff();

    public void writeMemory(long address, byte[] data) {
        protocol.write(address, data);
    }

    public byte[] readMemory(long address, int length) {
        return protocol.read(address, length);
    }
}
