public class MatrixApplication {

    public static void main(String[] args) {
        MatrixApplication app = new MatrixApplication();
        app.execute();
    }

    public void execute() {
        try {
            float[][] dataA = {
                    {1.5f, 2.3f, 0.5f},
                    {4.2f, 1.1f, 3.8f},
                    {0.9f, 5.5f, 2.1f}
            };
            float[][] dataB = {
                    {2.5f, 1.7f, 3.5f},
                    {0.8f, 2.9f, 1.2f},
                    {4.1f, 0.5f, 2.9f}
            };

            Matrix matrixA = new Matrix(dataA);
            Matrix matrixB = new Matrix(dataB);

            System.out.println("Матриця A:");
            matrixA.print();
            System.out.println("\nМатриця B:");
            matrixB.print();

            Matrix matrixC = matrixA.add(matrixB);
            System.out.println("\nРезультуюча матриця C (A + B):");
            matrixC.print();

            double resultSum = calculateSpecialSum(matrixC);
            System.out.println("\nРезультат другої дії (сума екстремумів): " + resultSum);

        } catch (IllegalArgumentException e) {
            System.err.println("Помилка валідації: " + e.getMessage());
        } catch (NullPointerException e) {
            System.err.println("Критична помилка: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Виникла непередбачена помилка: " + e.getMessage());
        }
    }

    double calculateSpecialSum(Matrix matrix) {
        double totalSum = 0;
        for (int i = 0; i < matrix.getRows(); i++) {
            int rowNumber = i + 1;
            float[] row = matrix.getRow(i);

            if (rowNumber % 2 != 0) {
                float max = row[0];
                for (float value : row) {
                    if (value > max) max = value;
                }
                totalSum += max;
            } else {
                float min = row[0];
                for (float value : row) {
                    if (value < min) min = value;
                }
                totalSum += min;
            }
        }
        return totalSum;
    }
}