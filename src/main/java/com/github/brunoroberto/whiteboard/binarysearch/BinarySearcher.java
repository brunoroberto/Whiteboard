package com.github.brunoroberto.whiteboard.binarysearch;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class BinarySearcher {

    private BinarySearcher() {
        // deliberately private
    }

    public static <T extends Comparable<? super T>> int search(List<T> sortedValues, T target, Comparator<? super T> comparator) {
        Objects.requireNonNull(sortedValues, "sortedValues are required");
        Objects.requireNonNull(target, "target value is required");
        if (sortedValues.isEmpty()) {
            return -1;
        }
        int left = 0;
        int right = sortedValues.size() - 1;
        while (left <= right) {
            int middle = left + (right - left) / 2;
            T value = sortedValues.get(middle);
            int comparison = comparator.compare(value, target);

            if (comparison == 0) {
                return middle;
            } else if (comparison < 0) {
                left = middle + 1;   // go right
            } else {
                right = middle - 1;  // go left
            }
        }
        return -1;
    }

}
