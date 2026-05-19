package data.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum SortOrderEnum {
    ASCENDING(1),
    DESCENDING(-1);

    private final Integer order;
}