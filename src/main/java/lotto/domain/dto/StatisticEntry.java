package lotto.domain.dto;

public record StatisticEntry(
        String description,
        long prize,
        int count
) {
}
