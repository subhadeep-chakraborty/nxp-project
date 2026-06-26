package com.nxp.protocol;

public interface MemoryProtocol{
    void write(long address, byte[] data);
    byte[] read(long address, int length);
}
