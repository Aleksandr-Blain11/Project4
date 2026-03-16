import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.fail;

import java.util.Scanner;
import java.io.*;

/*
    IMPORTANT: DO NO MAKE ANY CHANGES TO THIS FILE

    Author: Jagadeesh Nandigam
 */

// Unit tests for GameOfLife class
public class GameOfLifeTest {

    @Test
    public void test_loadGrid_1() {
        try {
            GameOfLife game = new GameOfLife("beacon.gol");
            Assertions.assertEquals(6, game.getRows());
            Assertions.assertEquals(6, game.getCols());
            String expected = " .  .  .  .  .  .\n .  X  X  .  .  .\n .  X  X  .  .  .\n .  .  .  X  X  .\n .  .  .  X  X  .\n .  .  .  .  .  .";
            String actual = game.toString();
            Assertions.assertEquals(expected, actual);
        } catch (Exception ex) {
            fail(ex.getMessage());
        }
    }

    @Test
    public void test_loadGrid_2() {
        try {
            GameOfLife game = new GameOfLife("blinker.gol");
            Assertions.assertEquals(5, game.getRows());
            Assertions.assertEquals(5, game.getCols());
            String expected = " .  .  .  .  .\n .  .  X  .  .\n .  .  X  .  .\n .  .  X  .  .\n .  .  .  .  .";
            String actual = game.toString();
            Assertions.assertEquals(expected, actual);
        } catch (Exception ex) {
            fail(ex.getMessage());
        }
    }

    @Test
    public void test_loadGrid_3() {
        try {
            GameOfLife game = new GameOfLife("glider.gol");
            Assertions.assertEquals(9, game.getRows());
            Assertions.assertEquals(9, game.getCols());
            String expected = " .  .  .  .  .  .  .  .  .\n .  .  .  .  .  X  .  .  .\n .  .  .  X  .  X  .  .  .\n .  .  .  .  X  X  .  .  .\n .  .  .  .  .  .  .  .  .\n .  .  .  .  .  .  .  .  .\n .  .  .  .  .  .  .  .  .\n .  .  .  .  .  .  .  .  .\n .  .  .  .  .  .  .  .  .";
            String actual = game.toString();
            Assertions.assertEquals(expected, actual);
        } catch (Exception ex) {
            fail(ex.getMessage());
        }
    }

    @Test
    public void test_loadGrid_4() {
        try {
            GameOfLife game = new GameOfLife("toad.gol");
            Assertions.assertEquals(6, game.getRows());
            Assertions.assertEquals(6, game.getCols());
            String expected = " .  .  .  .  .  .\n .  X  X  X  .  .\n X  X  X  .  .  .\n .  .  .  .  .  .\n .  .  .  .  .  .\n .  .  .  .  .  .";
            String actual = game.toString();
            Assertions.assertEquals(expected, actual);
        } catch (Exception ex) {
            fail(ex.getMessage());
        }
    }

    @Test
    public void test_loadGrid_5() {
        try {
            GameOfLife game = new GameOfLife("tub.gol");
            Assertions.assertEquals(5, game.getRows());
            Assertions.assertEquals(5, game.getCols());
            String expected = " .  .  .  .  .\n .  X  .  .  .\n X  .  X  .  .\n .  X  .  .  .\n .  .  .  .  .";
            String actual = game.toString();
            Assertions.assertEquals(expected, actual);
        } catch (Exception ex) {
            fail(ex.getMessage());
        }
    }

    @Test
    public void test_saveGrid_1() {
        try {
            GameOfLife game = new GameOfLife("beacon.gol");
            game.saveGrid("saved.gol");
            File file = new File("saved.gol");
            Scanner scanner = new Scanner(file);
            String actual = scanner.nextLine().stripTrailing();
            String expected = "6 6 0 0 0 0 0 0 0 1 1 0 0 0 0 1 1 0 0 0 0 0 0 1 1 0 0 0 0 1 1 0 0 0 0 0 0 0";
            Assertions.assertEquals(expected, actual);
            scanner.close();
        } catch (Exception ex) {
            fail(ex.getMessage());
        }
    }

    @Test
    public void test_saveGrid_2() {
        try {
            GameOfLife game = new GameOfLife("blinker.gol");
            game.saveGrid("saved.gol");
            File file = new File("saved.gol");
            Scanner scanner = new Scanner(file);
            String actual = scanner.nextLine().stripTrailing();
            String expected = "5 5 0 0 0 0 0 0 0 1 0 0 0 0 1 0 0 0 0 1 0 0 0 0 0 0 0";
            Assertions.assertEquals(expected, actual);
            scanner.close();
        } catch (Exception ex) {
            fail(ex.getMessage());
        }
    }

    @Test
    public void test_saveGrid_3() {
        try {
            GameOfLife game = new GameOfLife("glider.gol");
            game.saveGrid("saved.gol");
            File file = new File("saved.gol");
            Scanner scanner = new Scanner(file);
            String actual = scanner.nextLine().stripTrailing();
            String expected = "9 9 0 0 0 0 0 0 0 0 0 0 0 0 0 0 1 0 0 0 0 0 0 1 0 1 0 0 0 0 0 0 0 1 1 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0";
            Assertions.assertEquals(expected, actual);
            scanner.close();
        } catch (Exception ex) {
            fail(ex.getMessage());
        }
    }

    @Test
    public void test_saveGrid_4() {
        try {
            GameOfLife game = new GameOfLife("toad.gol");
            game.saveGrid("saved.gol");
            File file = new File("saved.gol");
            Scanner scanner = new Scanner(file);
            String actual = scanner.nextLine().stripTrailing();
            String expected = "6 6 0 0 0 0 0 0 0 1 1 1 0 0 1 1 1 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0";
            Assertions.assertEquals(expected, actual);
            scanner.close();
        } catch (Exception ex) {
            fail(ex.getMessage());
        }
    }

    @Test
    public void test_saveGrid_5() {
        try {
            GameOfLife game = new GameOfLife("tub.gol");
            game.saveGrid("saved.gol");
            File file = new File("saved.gol");
            Scanner scanner = new Scanner(file);
            String actual = scanner.nextLine().stripTrailing();
            String expected = "5 5 0 0 0 0 0 0 1 0 0 0 1 0 1 0 0 0 1 0 0 0 0 0 0 0 0";
            Assertions.assertEquals(expected, actual);
            scanner.close();
        } catch (Exception ex) {
            fail(ex.getMessage());
        }
    }

    @Test
    public void test_getNbrNeighbors() {
        try {
            GameOfLife game = new GameOfLife("blinker.gol");
            Assertions.assertEquals(0, game.getNbrNeighbors(0, 0));
            Assertions.assertEquals(1, game.getNbrNeighbors(1, 2));
            Assertions.assertEquals(2, game.getNbrNeighbors(2, 2));
            Assertions.assertEquals(1, game.getNbrNeighbors(3, 2));
            Assertions.assertEquals(0, game.getNbrNeighbors(0, 4));
            Assertions.assertEquals(0, game.getNbrNeighbors(4, 0));
            Assertions.assertEquals(0, game.getNbrNeighbors(4, 4));
            Assertions.assertEquals(1, game.getNbrNeighbors(0, 2));
            Assertions.assertEquals(0, game.getNbrNeighbors(2, 0));
            Assertions.assertEquals(0, game.getNbrNeighbors(2, 4));
            Assertions.assertEquals(1, game.getNbrNeighbors(4, 2));
        } catch (Exception ex) {
            fail(ex.getMessage());
        }
    }

    @Test
    public void test_mutate_1() {
        try {
            GameOfLife game = new GameOfLife("beacon.gol");
            game.mutate();
            String expected = " .  .  .  .  .  .\n .  X  X  .  .  .\n .  X  .  .  .  .\n .  .  .  .  X  .\n .  .  .  X  X  .\n .  .  .  .  .  .";
            String actual = game.toString();
            Assertions.assertEquals(expected, actual);
            game.mutate();
            expected = " .  .  .  .  .  .\n .  X  X  .  .  .\n .  X  X  .  .  .\n .  .  .  X  X  .\n .  .  .  X  X  .\n .  .  .  .  .  .";
            actual = game.toString();
            Assertions.assertEquals(expected, actual);
        } catch (Exception ex) {
            fail(ex.getMessage());
        }
    }

    @Test
    public void test_mutate_2() {
        try {
            GameOfLife game = new GameOfLife("blinker.gol");
            game.mutate();
            String expected = " .  .  .  .  .\n .  .  .  .  .\n .  X  X  X  .\n .  .  .  .  .\n .  .  .  .  .";
            String actual = game.toString();
            Assertions.assertEquals(expected, actual);
            game.mutate();
            expected = " .  .  .  .  .\n .  .  X  .  .\n .  .  X  .  .\n .  .  X  .  .\n .  .  .  .  .";
            actual = game.toString();
            Assertions.assertEquals(expected, actual);
        } catch (Exception ex) {
            fail(ex.getMessage());
        }
    }

    @Test
    public void test_mutate_3() {
        try {
            GameOfLife game = new GameOfLife("glider.gol");
            game.mutate();
            String expected = " .  .  .  .  .  .  .  .  .\n .  .  .  .  X  .  .  .  .\n .  .  .  .  .  X  X  .  .\n .  .  .  .  X  X  .  .  .\n .  .  .  .  .  .  .  .  .\n .  .  .  .  .  .  .  .  .\n .  .  .  .  .  .  .  .  .\n .  .  .  .  .  .  .  .  .\n .  .  .  .  .  .  .  .  .";
            String actual = game.toString();
            Assertions.assertEquals(expected, actual);
            game.mutate();
            expected = " .  .  .  .  .  .  .  .  .\n .  .  .  .  .  X  .  .  .\n .  .  .  .  .  .  X  .  .\n .  .  .  .  X  X  X  .  .\n .  .  .  .  .  .  .  .  .\n .  .  .  .  .  .  .  .  .\n .  .  .  .  .  .  .  .  .\n .  .  .  .  .  .  .  .  .\n .  .  .  .  .  .  .  .  .";
            actual = game.toString();
            Assertions.assertEquals(expected, actual);
        } catch (Exception ex) {
            fail(ex.getMessage());
        }
    }

    @Test
    public void test_mutate_4() {
        try {
            GameOfLife game = new GameOfLife("toad.gol");
            game.mutate();
            String expected = " .  .  X  .  .  .\n X  .  .  X  .  .\n X  .  .  X  .  .\n .  X  .  .  .  .\n .  .  .  .  .  .\n .  .  .  .  .  .";
            String actual = game.toString();
            Assertions.assertEquals(expected, actual);
            game.mutate();
            expected = " .  .  .  .  .  .\n .  X  X  X  .  .\n X  X  X  .  .  .\n .  .  .  .  .  .\n .  .  .  .  .  .\n .  .  .  .  .  .";
            actual = game.toString();
            Assertions.assertEquals(expected, actual);
            game.mutate();
            expected = " .  .  X  .  .  .\n X  .  .  X  .  .\n X  .  .  X  .  .\n .  X  .  .  .  .\n .  .  .  .  .  .\n .  .  .  .  .  .";
            actual = game.toString();
            Assertions.assertEquals(expected, actual);
        } catch (Exception ex) {
            fail(ex.getMessage());
        }
    }

    @Test
    public void test_mutate_5() {
        try {
            GameOfLife game = new GameOfLife("tub.gol");
            game.mutate();
            String expected = " .  .  .  .  .\n .  X  .  .  .\n X  .  X  .  .\n .  X  .  .  .\n .  .  .  .  .";
            String actual = game.toString();
            Assertions.assertEquals(expected, actual);
            game.mutate();
            expected = " .  .  .  .  .\n .  X  .  .  .\n X  .  X  .  .\n .  X  .  .  .\n .  .  .  .  .";
            actual = game.toString();
            Assertions.assertEquals(expected, actual);
        } catch (Exception ex) {
            fail(ex.getMessage());
        }
    }
}
