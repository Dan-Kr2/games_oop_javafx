package ru.job4j.chess.firuges.black;

import org.junit.jupiter.api.Test;
import ru.job4j.chess.firuges.Cell;

import static org.junit.jupiter.api.Assertions.*;

class BishopBlackTest {

    @Test
    public void positionTest() {
        BishopBlack testBishop = new BishopBlack(Cell.A1);
        assertEquals(Cell.A1, testBishop.position());
    }

    @Test
    public void copyTest() {
        BishopBlack testBishop = new BishopBlack(Cell.A1);
        BishopBlack copiedBishop = (BishopBlack) testBishop.copy(Cell.A2);
        assertEquals(Cell.A1, testBishop.position());
        assertEquals(Cell.A2, copiedBishop.position());
    }

    @Test
    public void testWay() {
        BishopBlack testBishop = new BishopBlack(Cell.C1);
        Cell[] expectedWay = {Cell.D2, Cell.E3, Cell.F4, Cell.G5};
        assertArrayEquals(expectedWay, testBishop.way(Cell.G5));
    }
}