public class NumberProcessor {

    // Phương thức có 1 vòng lặp (for) và 2 lệnh rẽ nhánh (if)
    public int sumPositiveEven(int[] numbers) {
        if (numbers == null) {
            return 0;
        }

        int sum = 0;
        for (int num : numbers) {
            if (num > 0 && num % 2 == 0) {
                sum += num;
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        NumberProcessor processor = new NumberProcessor();
        int[] sample = { -2, 0, 3, 4, 6 };
        System.out.println("Tổng các số dương chẵn: " + processor.sumPositiveEven(sample));
    }
}
