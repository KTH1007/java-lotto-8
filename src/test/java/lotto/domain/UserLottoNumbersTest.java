package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

import java.util.List;
import lotto.domain.exception.ErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class UserLottoNumbersTest {

    @DisplayName("문자열로 당첨 번호를 생성한다")
    @Test
    void 당첨_번호_생성_성공() {
        // given
        String input = "1,2,3,4,5,6";

        // when & then
        assertThatCode(() -> UserLottoNumbers.from(input))
                .doesNotThrowAnyException();
    }

    @DisplayName("당첨 번호가 6개가 아니면 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(strings = {"1,2,3,4,5", "1,2,3,4,5,6,7"})
    void 당첨_번호_개수_검증(String input) {
        // when & then
        assertThatThrownBy(() -> UserLottoNumbers.from(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.invalidWinningNumber().getMessage());
    }

    @DisplayName("당첨 번호에 중복이 있으면 예외가 발생한다")
    @Test
    void 당첨_번호_중복_검증() {
        // given
        String input = "1,2,3,4,5,5";

        // when & then
        assertThatThrownBy(() -> UserLottoNumbers.from(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.duplicateWinningNumber().getMessage());
    }

    @DisplayName("당첨 번호가 1~45 범위를 벗어나면 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(strings = {"0,1,2,3,4,5", "1,2,3,4,5,46"})
    void 당첨_번호_범위_검증(String input) {
        // when & then
        assertThatThrownBy(() -> UserLottoNumbers.from(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.invalidNumberRange().getMessage());
    }

    @DisplayName("숫자가 아닌 값이 포함되면 예외가 발생한다")
    @Test
    void 숫자_형식_검증() {
        // given
        String input = "1,2,3,4,5,a";

        // when & then
        assertThatThrownBy(() -> UserLottoNumbers.from(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.invalidNumberFormat("a").getMessage());
    }

    @DisplayName("특정 번호 포함 여부를 확인한다")
    @Test
    void 번호_포함_확인() {
        // given
        UserLottoNumbers userLottoNumbers = new UserLottoNumbers(List.of(1, 2, 3, 4, 5, 6));

        // when & then
        assertThat(userLottoNumbers.contains(3)).isTrue();
        assertThat(userLottoNumbers.contains(7)).isFalse();
    }
}
