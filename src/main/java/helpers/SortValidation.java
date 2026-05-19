package helpers;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import org.assertj.core.api.SoftAssertions;


import static org.assertj.core.api.Assertions.assertThat;

public final class SortValidation {

    private SortValidation() {
        throw new IllegalStateException("Utility class");
    }

    public static void checkListIsAscSorted(List<String> list) {
        assertThat(list).isSorted();
    }

    public static void checkListIsDescSorted(List<String> list) {
        Collections.reverse(list);
        assertThat(list).isSorted();
    }

    public static void checkListIsCustomSorted(List<String> list, String customSorting) {
        List<String> customSort = Arrays.stream(customSorting.replace(", ", ",").split(",")).collect(Collectors.toList());
        customSort.forEach(String::trim);
        assertThat(list).isEqualTo(customSort);
    }

    public static void checkListIsCustomSorted(List<String> list, List<String> expectedListOrder) {
        assertThat(list).isEqualTo(expectedListOrder);
    }

    public static void checkListIsCustomSortedAndContainsElements(List<String> list, List<String> expectedList) {
        SoftAssertions softAssertions = new SoftAssertions();
        softAssertions.assertThat(list)
                .as("The number of elements in both lists is not the same. Content of list1: %s. Content of list2: %s", list, expectedList)
                .hasSameSizeAs(expectedList);
        for (int i = 0; i < list.size(); i++) {
            softAssertions.assertThat(list.get(i))
                    .as("Element at index %d of list does not contain the corresponding element in expected list. List1: %s, List2: %s", i, list, expectedList)
                    .contains(expectedList.get(i));
        }
        softAssertions.assertAll();
    }
}