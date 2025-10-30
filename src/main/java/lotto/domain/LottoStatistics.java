package lotto.domain;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import lotto.domain.dto.StatisticEntry;

public class LottoStatistics {
    private final Map<LottoRank, Integer> statistics;

    public LottoStatistics() {
        this.statistics = new EnumMap<>(LottoRank.class);
    }

    public void addResult(LottoRank rank) {
        if (rank == LottoRank.NONE) {
            return;
        }
        statistics.put(rank, statistics.getOrDefault(rank, 0) + 1);
    }

    public List<StatisticEntry> getDisplayEntries() {
        return LottoRank.getDisplayOrder().stream()
                .map(rank -> new StatisticEntry(
                        rank.getDescription(),
                        rank.getPrize(),
                        statistics.getOrDefault(rank, 0)
                ))
                .toList();
    }

    public long getTotalPrize() {
        return statistics.entrySet().stream()
                .mapToLong(entry -> entry.getKey().getPrize() * entry.getValue())
                .sum();
    }
}
