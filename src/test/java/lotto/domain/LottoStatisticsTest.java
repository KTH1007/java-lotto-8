package lotto.domain;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

import lotto.domain.dto.StatisticEntry;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoStatisticsTest {

    @DisplayName("당첨 결과를 추가한다")
    @Test
    void 당첨_결과_추가() {
        // given
        LottoStatistics statistics = new LottoStatistics();

        // when
        statistics.addResult(LottoRank.FIFTH);
        statistics.addResult(LottoRank.FIFTH);
        statistics.addResult(LottoRank.FOURTH);

        // then
        var entries = statistics.getDisplayEntries();
        assertThat(entries)
                .filteredOn(entry -> entry.description().equals("3개 일치"))
                .extracting(StatisticEntry::count)
                .containsExactly(2);
    }

    @DisplayName("NONE 등급은 통계에 추가하지 않는다")
    @Test
    void NONE_등급_제외() {
        // given
        LottoStatistics statistics = new LottoStatistics();

        // when
        statistics.addResult(LottoRank.NONE);
        statistics.addResult(LottoRank.FIFTH);

        // then
        var entries = statistics.getDisplayEntries();
        assertThat(entries)
                .filteredOn(entry -> entry.description().equals("미당첨"))
                .isEmpty();
    }

    @DisplayName("출력용 통계 엔트리를 반환한다")
    @Test
    void 통계_엔트리_반환() {
        // given
        LottoStatistics statistics = new LottoStatistics();
        statistics.addResult(LottoRank.FIFTH);

        // when
        var entries = statistics.getDisplayEntries();

        // then
        assertThat(entries).hasSize(5);
        assertThat(entries).extracting(StatisticEntry::description)
                .containsExactly("3개 일치", "4개 일치", "5개 일치",
                        "5개 일치, 보너스 볼 일치", "6개 일치");
    }

    @DisplayName("당첨 개수가 0인 등급도 포함한다")
    @Test
    void 당첨_0개_등급_포함() {
        // given
        LottoStatistics statistics = new LottoStatistics();
        statistics.addResult(LottoRank.FIFTH);

        // when
        var entries = statistics.getDisplayEntries();

        // then
        assertThat(entries)
                .filteredOn(entry -> entry.description().equals("4개 일치"))
                .extracting(StatisticEntry::count)
                .containsExactly(0);
    }

    @DisplayName("총 상금을 계산한다")
    @Test
    void 총_상금_계산() {
        // given
        LottoStatistics statistics = new LottoStatistics();
        statistics.addResult(LottoRank.FIFTH);  // 5,000
        statistics.addResult(LottoRank.FOURTH); // 50,000

        // when
        long totalPrize = statistics.getTotalPrize();

        // then
        assertThat(totalPrize).isEqualTo(55_000);
    }
}
