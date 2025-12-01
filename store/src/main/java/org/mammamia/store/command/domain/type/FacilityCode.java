package org.mammamia.store.command.domain.type;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Getter
@RequiredArgsConstructor
public enum FacilityCode {
    PARKING("주차", "PARKING"),
    TAKEOUT("포장", "TAKEOUT"),
    DELIVERY("배달", "DELIVERY"),
    INDOOR_RESTROOM("내부 화장실", "INDOOR_RESTROOM"),
    OUTDOOR_RESTROOM("외부 화장실", "OUTDOOR_RESTROOM"),
    GROUP_SEATING("단체석", "GROUP_SEATING"),
    ;

    private static final Map<String, FacilityCode> BY_CODE =
        Arrays.stream(values()).collect(Collectors.toUnmodifiableMap(
            FacilityCode::getCode, Function.identity()
        ));
    private static final Map<String, FacilityCode> BY_NAME =
        Arrays.stream(values()).collect(Collectors.toUnmodifiableMap(
            FacilityCode::getName, Function.identity()
        ));
    private final String name;
    private final String code;

    public static FacilityCode fromCode(String code) {
        FacilityCode f = BY_CODE.get(code);
        if (f == null) throw new IllegalArgumentException("Unknown facility code: " + code);
        return f;
    }

    public static FacilityCode fromName(String name) {
        FacilityCode f = BY_NAME.get(name);
        if (f == null) throw new IllegalArgumentException("Unknown facility displayName: " + name);
        return f;
    }

    public static Set<FacilityCode> fromCodes(Collection<String> codes) {
        if (codes == null || codes.isEmpty()) return Set.of();
        return codes.stream().map(FacilityCode::fromCode).collect(Collectors.toUnmodifiableSet());
    }

    public static Set<FacilityCode> fromNames(Collection<String> names) {
        if (names == null || names.isEmpty()) return Set.of();
        return names.stream().map(FacilityCode::fromName).collect(Collectors.toUnmodifiableSet());
    }

    public static Set<String> toCodes(Collection<FacilityCode> facilities) {
        if (facilities == null || facilities.isEmpty()) return Set.of();
        return facilities.stream().map(FacilityCode::getCode).collect(Collectors.toUnmodifiableSet());
    }

    public static Set<String> toNames(Collection<FacilityCode> facilities) {
        if (facilities == null || facilities.isEmpty()) return Set.of();
        return facilities.stream().map(FacilityCode::getName).collect(Collectors.toUnmodifiableSet());
    }

    public static Set<FacilityCode> fromFlags(
        Boolean parking,
        Boolean takeout,
        Boolean delivery,
        Boolean indoorRestroom,
        Boolean outdoorRestroom,
        Boolean groupSeating
    ) {
        return Stream.of(
                Map.entry(parking, PARKING),
                Map.entry(takeout, TAKEOUT),
                Map.entry(delivery, DELIVERY),
                Map.entry(indoorRestroom, INDOOR_RESTROOM),
                Map.entry(outdoorRestroom, OUTDOOR_RESTROOM),
                Map.entry(groupSeating, GROUP_SEATING)
            )
            .filter(e -> Boolean.TRUE.equals(e.getKey()))
            .map(Map.Entry::getValue)
            .collect(Collectors.toUnmodifiableSet());
    }
}
