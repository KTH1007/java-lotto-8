package lotto.domain;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class LottoRankTest {

    @DisplayName("일치 개수와 보너스 일치 여부로 등급을 판정한다")
    @ParameterizedTest
    @MethodSource("provideRankCriteria")
    void 등급_판정(int matchCount, boolean bonusMatch, LottoRank expectedRank) {
        // when
        LottoRank rank = LottoRank.of(matchCount, bonusMatch);

        // then
        assertThat(rank).isEqualTo(expectedRank);
    }

    static Stream<Arguments> provideRankCriteria() {
        return Stream.of(
                Arguments.of(6, false, LottoRank.FIRST),
                Arguments.of(5, true, LottoRank.SECOND),
                Arguments.of(5, false, LottoRank.THIRD),
                Arguments.of(4, false, LottoRank.FOURTH),
                Arguments.of(3, false, LottoRank.FIFTH),
                Arguments.of(2, false, LottoRank.NONE),
                Arguments.of(0, false, LottoRank.NONE)
        );
    }

    @DisplayName("각 등급의 상금을 반환한다")
    @Test
    void 등급별_상금_확인() {
        // when & then
        assertThat(LottoRank.FIRST.getPrize()).isEqualTo(2_000_000_000);
        assertThat(LottoRank.SECOND.getPrize()).isEqualTo(30_000_000);
        assertThat(LottoRank.THIRD.getPrize()).isEqualTo(1_500_000);
        assertThat(LottoRank.FOURTH.getPrize()).isEqualTo(50_000);
        assertThat(LottoRank.FIFTH.getPrize()).isEqualTo(5_000);
        assertThat(LottoRank.NONE.getPrize()).isEqualTo(0);
    }
}
