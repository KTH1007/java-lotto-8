package lotto.domain;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import lotto.domain.constants.LottoConstants;
import lotto.domain.exception.ErrorMessage;
import lotto.domain.parser.LottoInputParser;

public class UserLottoNumbers {
    private final List<Integer> numbers;

    public UserLottoNumbers(List<Integer> numbers) {
        validate(numbers);
        this.numbers = new ArrayList<>(numbers);
    }

    public static UserLottoNumbers from(String input) {
        List<Integer> parseNumbers = LottoInputParser.parseNumbers(input);
        return new UserLottoNumbers(parseNumbers);
    }

    public int countMatch(Lotto lotto) {
        return (int) numbers.stream()
                .filter(lotto::contains)
                .count();
    }

    private void validate(List<Integer> numbers) {
        validateDuplicate(numbers);
        validateSize(numbers);
        validateRange(numbers);
    }

    private void validateDuplicate(List<Integer> numbers) {
        if (numbers.size() != new HashSet<>(numbers).size()) {
            throw ErrorMessage.duplicateWinningNumber();
        }
    }

    private void validateSize(List<Integer> numbers) {
        if (numbers.size() != LottoConstants.LOTTO_NUMBER_COUNT) {
            throw ErrorMessage.invalidWinningNumber();
        }
    }

    private void validateRange(List<Integer> numbers) {
        boolean hasInvalidNumber = numbers.stream()
                        .anyMatch(number -> number < LottoConstants.MIN_NUMBER || number > LottoConstants.MAX_NUMBER);

        if (hasInvalidNumber) {
            throw ErrorMessage.invalidNumberRange();
        }
    }
}
