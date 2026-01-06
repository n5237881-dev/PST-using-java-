class Task3 {

    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40, 50, 60}; // sorted array, which binary search kinda expects
        int valueToFind = 40;

        int start = 0;
        int end = numbers.length - 1;

        boolean isFound = false; // could avoid this, but keeping it for clarity

        // Using <= here because I always get confused if it should be < or <=
        while (start <= end) {

            // Not using the "safe" mid formula, this is fine for small arrays anyway
            int middle = (start + end) / 2;

            if (numbers[middle] == valueToFind) {
                System.out.println("Element found at index: " + middle);
                isFound = true;
                break; // once found, no need to keep looping
            }
            else if (numbers[middle] < valueToFind) {
                start = middle + 1;  // move to the right side
            }
            else {
                end = middle - 1;    // move to the left side
            }

            // I thought about printing debug info here, but commented it out
            // System.out.println("Checking index: " + middle);
        }

        if (!isFound) {
            System.out.println("Element not found");
        }
    }
}
