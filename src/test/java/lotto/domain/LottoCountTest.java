package lotto.domain;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

import java.util.stream.Stream;
import lotto.domain.exception.ErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

class LottoCountTest {

    @DisplayName("구입 금액으로 로또 개수를 계산한다")
    @ParameterizedTest
    @MethodSource("provideValidAmounts")
    void 로또_개수_계산(int amount, int expectedCount) {
        // when
        LottoCount lottoCount = new LottoCount(amount);

        // then
        assertThat(lottoCount.getCount()).isEqualTo(expectedCount);
    }

    static Stream<Arguments> provideValidAmounts() {
        return Stream.of(
                Arguments.of(1000, 1),
                Arguments.of(2000, 2),
                Arguments.of(5000, 5),
                Arguments.of(10000, 10)
        );
    }

    @DisplayName("구입 금액이 1000원 단위가 아니면 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(ints = {1500, 2300, 999, 1001})
    void 구입_금액_단위_검증(int amount) {
        // when & then
        assertThatThrownBy(() -> new LottoCount(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.invalidPurchaseAmount().getMessage());
    }

    @DisplayName("구입 금액이 0원 이하면 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(ints = {0, -1000, -500})
    void 구입_금액_양수_검증(int amount) {
        // when & then
        assertThatThrownBy(() -> new LottoCount(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.negativePurchaseAmount(amount).getMessage());
    }
}
