import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Day7BridgeRepair {
    public static void main(String[] args) throws Exception {
        List<String> lines = Files.readAllLines(Path.of("input.txt"));
        long totalCalibrationResult = 0L;

        for (String line : lines) {
            String[] parts = line.split(":");
            long target = Long.parseLong(parts[0].trim());

            String[] numberString = parts[1].trim().split("\\s+");
            long[] numbers = new long[numberString.length];
            for (int i = 0; i < numberString.length; i++){
                numbers[i] = Long.parseLong(numberString[i]);
            }
            boolean possible = canAchieveTarget(target, numbers);
            if (possible){
                totalCalibrationResult += target;
            }
        }

        System.out.println("Total calibration result (Part 1) = " + totalCalibrationResult);
    }

    /**
     * Returns true if it's possible to reach the target by inserting '+' or '*'
     * between the numbers, evaluated strictly left-to-right.
     */
    static boolean canAchieveTarget(long target, long[] numbers) {
        if (numbers == null || numbers.length == 0) {
            return false;
        }
        return dfs(target, numbers, 1, numbers[0]);
    }

    /**
     * Depth-first search over all possible operator combinations between the numbers.
     *
     * @param target        The desired result (test value).
     * @param numbers       The sequence of numbers on the line.
     * @param index         The current index in numbers we are about to process.
     * @param currentValue  The accumulated value of the expression so far (left-to-right).
     */
    static boolean dfs(long target, long[] numbers, int index, long currentValue) {
        if (index == numbers.length) {
            return currentValue == target;
        }

        long nextNumber = numbers[index];

        long sumValue = currentValue + nextNumber;
        if (dfs(target, numbers, index + 1, sumValue)) {
            return true;
        }

        long mulValue = currentValue * nextNumber;
        if (dfs(target, numbers, index + 1, mulValue)) {
            return true;
        }

        return false;
    }
}