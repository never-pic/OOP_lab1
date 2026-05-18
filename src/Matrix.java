public class Matrix {
    private final float[][] data;
    private final int rows;
    private final int cols;

    public Matrix(float[][] data) {
        if (data == null || data.length == 0 || data[0] == null) {
            throw new IllegalArgumentException("Масив не може бути порожнім або null.");
        }
        this.rows = data.length;
        this.cols = data[0].length;
        this.data = new float[rows][cols];

        for (int i = 0; i < rows; i++) {
            if (data[i].length != cols) {
                throw new IllegalArgumentException("Всі рядки матриці повинні мати однакову довжину.");
            }
            System.arraycopy(data[i], 0, this.data[i], 0, cols);
        }
    }

    public Matrix add(Matrix other) {
        if (this.rows != other.rows || this.cols != other.cols) {
            throw new IllegalArgumentException("Розміри матриць повинні збігатися для додавання.");
        }

        float[][] resultData = new float[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                resultData[i][j] = this.data[i][j] + other.data[i][j];
            }
        }
        return new Matrix(resultData);
    }

    public int getRows() {
        return rows;
    }

    public float getElement(int row, int col) {
        return data[row][col];
    }

    public float[] getRow(int row) {
        return data[row].clone();
    }

    public void print() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.printf("%8.2f", data[i][j]);
            }
            System.out.println();
        }
    }
}