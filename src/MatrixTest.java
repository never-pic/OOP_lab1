import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MatrixTest {

    @Test
    void testMatrixAddition() {
        float[][] dataA = {{1.0f, 2.0f}, {3.0f, 4.0f}};
        float[][] dataB = {{0.5f, 1.5f}, {2.5f, 3.5f}};

        Matrix a = new Matrix(dataA);
        Matrix b = new Matrix(dataB);
        Matrix c = a.add(b);

        assertEquals(1.5f, c.getElement(0, 0), 0.001);
        assertEquals(7.5f, c.getElement(1, 1), 0.001);
    }

    @Test
    void testAdditionIncompatibleSizes() {
        Matrix a = new Matrix(new float[][]{{1, 2}, {3, 4}});
        Matrix b = new Matrix(new float[][]{{1, 2, 3}});

        assertThrows(IllegalArgumentException.class, () -> a.add(b));
    }

    @Test
    void testEncapsulation() {
        float[][] rawData = {{1.0f, 2.0f}};
        Matrix matrix = new Matrix(rawData);
        rawData[0][0] = 99.0f;

        assertNotEquals(99.0f, matrix.getElement(0, 0));
        assertEquals(1.0f, matrix.getElement(0, 0));
    }

    @Test
    void testCalculateSpecialSum() {
        float[][] data = {
                {10.0f, 20.0f},
                {5.0f, 15.0f}
        };
        Matrix matrix = new Matrix(data);
        MatrixApplication app = new MatrixApplication();

        double result = app.calculateSpecialSum(matrix);

        assertEquals(25.0, result, 0.001);
    }
}