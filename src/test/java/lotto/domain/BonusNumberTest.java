package lotto.domain;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatCode;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

import java.util.List;
import lotto.domain.exception.ErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class BonusNumberTest {

    @DisplayName("문자열로 보너스 번호를 생성한다")
    @Test
    void 보너스_번호_생성_성공() {
        // given
        String input = "7";
        UserLottoNumbers userLottoNumbers = new UserLottoNumbers(List.of(1, 2, 3, 4, 5, 6));

        // when & then
        assertThatCode(() -> BonusNumber.from(input, userLottoNumbers))
                .doesNotThrowAnyException();
    }

    @DisplayName("보너스 번호가 1~45 범위를 벗어나면 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(strings = {"0", "46", "-1"})
    void 보너스_번호_범위_검증(String input) {
        // given
        UserLottoNumbers userLottoNumbers = new UserLottoNumbers(List.of(1, 2, 3, 4, 5, 6));

        // when & then
        assertThatThrownBy(() -> BonusNumber.from(input, userLottoNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.invalidNumberRange().getMessage());
    }

    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다")
    @Test
    void 보너스_번호_중복_검증() {
        // given
        String input = "6";
        UserLottoNumbers userLottoNumbers = new UserLottoNumbers(List.of(1, 2, 3, 4, 5, 6));

        // when & then
        assertThatThrownBy(() -> BonusNumber.from(input, userLottoNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.duplicateBonusNumber().getMessage());
    }

    @DisplayName("숫자가 아닌 값이면 예외가 발생한다")
    @Test
    void 보너스_번호_형식_검증() {
        // given
        String input = "a";
        UserLottoNumbers userLottoNumbers = new UserLottoNumbers(List.of(1, 2, 3, 4, 5, 6));

        // when & then
        assertThatThrownBy(() -> BonusNumber.from(input, userLottoNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.invalidNumberFormat("a").getMessage());
    }

    @DisplayName("로또 번호와 보너스 번호 일치 여부를 확인한다")
    @Test
    void 보너스_번호_일치_확인() {
        // given
        UserLottoNumbers userLottoNumbers = new UserLottoNumbers(List.of(1, 2, 3, 4, 5, 6));
        BonusNumber bonusNumber = BonusNumber.from("7", userLottoNumbers);
        Lotto lotto1 = new Lotto(List.of(1, 2, 3, 4, 5, 7));
        Lotto lotto2 = new Lotto(List.of(1, 2, 3, 4, 5, 8));

        // when & then
        assertThat(bonusNumber.matches(lotto1)).isTrue();
        assertThat(bonusNumber.matches(lotto2)).isFalse();
    }
}
