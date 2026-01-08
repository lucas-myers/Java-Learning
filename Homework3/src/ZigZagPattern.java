public class ZigZagPattern {
    public boolean isZigZag(int[] numbers) {

        for (int i = 1; i < numbers.length - 1; i++) {
            if (!((numbers[i] > numbers[i - 1] && numbers[i] > numbers[i + 1]) ||
                    (numbers[i] < numbers[i - 1] && numbers[i] < numbers[i + 1]))) {
                return false;
            }
        }
        return true;
    }
}
