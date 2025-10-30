package lotto.domain.util;

import java.util.Arrays;
import java.util.List;
import lotto.domain.exception.ErrorMessage;

public final class LottoInputParser {

    private static final String DELIMITER = ",";

    public static List<Integer> parseNumbers(String input) {
        return Arrays.stream(input.split(DELIMITER))
                .map(String::trim)
                .map(LottoInputParser::parseNumber)
                .toList();
    }

    public static Integer parseNumber(String numberString) {
        try {
            return Integer.parseInt(numberString);
        } catch (NumberFormatException e) {
            throw ErrorMessage.invalidNumberFormat(numberString);
        }
    }
}
