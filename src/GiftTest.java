import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GiftTest {
    @Test
    void testCalculateTotalWeight() {
        Sweet[] items = {
                new ChocolateCandy("Test1", 10.0, 5.0, 50.0),
                new Lollipop("Test2", 20.0, 10.0)
        };
        Gift gift = new Gift(items);
        assertEquals(30.0, gift.calculateTotalWeight());
    }

    @Test
    void testSortBySugar() {
        Sweet s1 = new ChocolateCandy("Sweet1", 10, 50, 0);
        Sweet s2 = new ChocolateCandy("Sweet2", 10, 10, 0);
        Gift gift = new Gift(new Sweet[]{s1, s2});

        gift.sortBySugar();

        assertEquals(s2, gift.getItems()[0]);
    }

    @Test
    void testFindByChocolateRange() {
        Sweet s1 = new ChocolateCandy("Target", 10, 10, 75.0);
        Gift gift = new Gift(new Sweet[]{s1});

        Sweet found = gift.findByChocolateRange(70.0, 80.0);

        assertNotNull(found);
        assertEquals("Target", found.getName());
    }
}
