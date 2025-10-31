package lotto.domain.util;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.domain.exception.ErrorMessage;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class LottoInputParserTest {

    @DisplayName("숫자 문자열을 정수로 변환한다")
    @Test
    void 숫자_파싱_성공() {
        // given
        String input = "1000";

        // when
        int result = LottoInputParser.parseNumber(input);

        // then
        Assertions.assertThat(result).isEqualTo(1000);
    }

    @DisplayName("숫자가 아닌 문자열이 포함되면 예외가 발생한다")
    @ParameterizedTest
    @ValueSource(strings = {"1000j", "abc", "12a34", "!@#"})
    void 숫자_형식_검증(String input) {
        // when & then
        assertThatThrownBy(() -> LottoInputParser.parseNumber(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.invalidNumberFormat(input).getMessage());
    }

    @DisplayName("쉼표로 구분된 숫자 문자열을 리스트로 변환한다")
    @Test
    void 숫자_리스트_파싱_성공() {
        // given
        String input = "1,2,3,4,5,6";

        // when
        List<Integer> result = LottoInputParser.parseNumbers(input);

        // then
        assertThat(result).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @DisplayName("공백이 포함된 숫자 문자열을 파싱한다")
    @Test
    void 공백_포함_파싱() {
        // given
        String input = " 1 , 2 , 3 , 4 , 5 , 6 ";

        // when
        List<Integer> result = LottoInputParser.parseNumbers(input);

        // then
        assertThat(result).containsExactly(1, 2, 3, 4, 5, 6);
    }

    @DisplayName("숫자 리스트 중 하나라도 형식이 잘못되면 예외가 발생한다")
    @Test
    void 숫자_리스트_형식_검증() {
        // given
        String input = "1,2,3,4,5,a";

        // when & then
        assertThatThrownBy(() -> LottoInputParser.parseNumbers(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.invalidNumberFormat("a").getMessage());
    }
}
