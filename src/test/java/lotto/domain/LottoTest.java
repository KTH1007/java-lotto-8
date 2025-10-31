package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.stream.Stream;
import lotto.domain.exception.ErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class LottoTest {

    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호 6개로 로또를 생성한다")
    @Test
    void 로또_생성() {
        // given
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

        // when
        Lotto lotto = new Lotto(numbers);

        // then
        assertThat(lotto.getNumbers()).containsExactlyInAnyOrder(1, 2, 3, 4, 5, 6);
    }

    @DisplayName("로또 번호가 6개가 아니면 예외가 발생한다")
    @ParameterizedTest
    @MethodSource("provideInvalidSizeNumbers")
    void 로또_번호_개수_검증(List<Integer> numbers) {
        // when & then
        assertThatThrownBy(() -> new Lotto(numbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.invalidWinningNumber().getMessage());
    }

    static Stream<Arguments> provideInvalidSizeNumbers() {
        return Stream.of(
                Arguments.of(List.of(1, 2, 3, 4, 5)),
                Arguments.of(List.of(1, 2, 3, 4, 5, 6, 7)),
                Arguments.of(List.of())
        );
    }

    @DisplayName("로또 번호에 중복이 있으면 예외가 발생한다")
    @Test
    void 로또_번호_중복_검증() {
        // given
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 5);

        // when & then
        assertThatThrownBy(() -> new Lotto(numbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.duplicateWinningNumber().getMessage());
    }

    @DisplayName("로또 번호가 1~45 범위를 벗어나면 예외가 발생한다")
    @ParameterizedTest
    @MethodSource("provideOutOfRangeNumbers")
    void 로또_번호_범위_검증(List<Integer> numbers) {
        // when && then
        assertThatThrownBy(() -> new Lotto(numbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.invalidNumberRange().getMessage());
    }

    static Stream<Arguments> provideOutOfRangeNumbers() {
        return Stream.of(
                Arguments.of(List.of(0, 1, 2, 3, 4, 5)),
                Arguments.of(List.of(1, 2, 3, 4, 5, 46)),
                Arguments.of(List.of(-1, 1, 2, 3, 4, 5))
        );
    }


    @DisplayName("로또 번호와 사용자 번호의 일치 개수를 반환한다")
    @ParameterizedTest
    @MethodSource("provideMatchCounts")
    void 일치_개수_계산(List<Integer> userNumbers, int expectedCount) {
        // given
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        UserLottoNumbers userLottoNumbers = new UserLottoNumbers(userNumbers);

        // when
        int count = lotto.countMatches(userLottoNumbers);

        // then
        assertThat(count).isEqualTo(expectedCount);
    }

    static Stream<Arguments> provideMatchCounts() {
        return Stream.of(
                Arguments.of(List.of(1, 2, 3, 4, 5, 6), 6),
                Arguments.of(List.of(1, 2, 3, 4, 5, 7), 5),
                Arguments.of(List.of(1, 2, 3, 7, 8, 9), 3),
                Arguments.of(List.of(7, 8, 9, 10, 11, 12), 0)
        );
    }

    @DisplayName("보너스 번호 포함 여부를 확인한다")
    @Test
    void 보너스_번호_포함_확인() {
        // given
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        // when & then
        assertThat(lotto.contains(3)).isTrue();
        assertThat(lotto.contains(7)).isFalse();
    }
}
