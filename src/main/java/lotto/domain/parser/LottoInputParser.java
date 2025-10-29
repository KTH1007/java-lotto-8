package lotto.domain.parser;

import java.util.Arrays;
import java.util.List;
import lotto.domain.exception.ErrorMessage;

public final class LottoInputParser {

    private static final String DELIMITER = ",";

    public static List<Integer> parseNumbers(String input) {
        return Arrays.stream(input.split(DELIMITER))
                .map(String::trim)
                .map(LottoInputParser::parseToInteger)
                .toList();
    }

    private static Integer parseToInteger(String numberString) {
        try {
            return Integer.parseInt(numberString);
        } catch (NumberFormatException e) {
            throw ErrorMessage.invalidNumberRange();
        }
    }
}
