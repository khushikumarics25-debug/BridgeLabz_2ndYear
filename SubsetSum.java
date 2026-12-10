public class SubsetSum {
    public static boolean subsetSum(int[] numbers, int target, int index, int currentSum, int[] solution, int solSize) {
        if (currentSum == target) {
            for (int i = 0; i < solSize; i++) {
                System.out.print(solution[i] + " ");
            }
            System.out.println();
            return true;
        }

        if (currentSum > target || index >= numbers.length) {
            return false;
        }

        solution[solSize] = numbers[index];
        if (subsetSum(numbers, target, index + 1, currentSum + numbers[index], solution, solSize + 1)) {
            return true;
        }

        if (subsetSum(numbers, target, index + 1, currentSum, solution, solSize)) {
            return true;
        }

        return false;
    }

    public static void main(String[] args) {
        int[] numbers = {3, 34, 4, 12, 5, 2};
        int target = 9;
        int[] solution = new int[numbers.length];
        if (!subsetSum(numbers, target, 0, 0, solution, 0)) {
            System.out.println("No subset found");
        }
    }
}
