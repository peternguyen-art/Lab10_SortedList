import java.util.Arrays;

/**
 * A list class that stores and maintains the characters of a single input string
 * in sorted ascending order (a 'Sorted Character List').
 */
public class SortedList {
    private char[] data;

    public SortedList() {
        this.data = new char[0];
    }

    public void createSortedListFrom(String inputString) {
        if (inputString == null || inputString.isEmpty()) {
            this.data = new char[0];
            return;
        }

        this.data = inputString.toCharArray();

        Arrays.sort(this.data);
    }

    private int binarySearch(char targetChar) {
        int low = 0;
        int high = data.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            char midVal = data[mid];

            if (targetChar == midVal) {
                return mid;
            } else if (targetChar < midVal) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return -(low + 1);
    }

    public String search(String targetString) {
        if (targetString == null || targetString.isEmpty()) {
            return "Search input is empty.";
        }

        char targetChar = targetString.charAt(0);

        int index = binarySearch(targetChar);

        if (index >= 0) {
            return String.format("Found character '%c' at index %d.", targetChar, index);
        } else {
            int insertionIndex = -(index + 1);
            return String.format("Character '%c' not found. It would be inserted at index %d.", targetChar, insertionIndex);
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (data.length == 0) {
            sb.append("List is empty.\n");
        } else {
            for (int i = 0; i < data.length; i++) {
                sb.append(String.format("[%d]: %c\n", i, data[i]));
            }
        }
        return sb.toString();
    }
}