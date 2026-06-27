package com.nxp.board;

import com.nxp.protocol.MemoryProtocol;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class BoardTest {

    @Test
    void testWriteDelegation() {
        MemoryProtocol mockProtocol = mock(MemoryProtocol.class);

        Board board = new RadioBoard(mockProtocol);

        board.writeMemory(1000, new byte[]{1});

        verify(mockProtocol).write(1000, new byte[]{1});
    }
}