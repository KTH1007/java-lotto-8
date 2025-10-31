package lotto.domain.exception;

import lotto.domain.constants.LottoConstants;

public final class ErrorMessage {
    private static final String ERROR_MESSAGE_PREFIX = "[ERROR] ";

    private static final String INVALID_PURCHASE_AMOUNT = "구입 금액은 %d 단위로 입력해야 합니다.";
    private static final String NEGATIVE_PURCHASE_AMOUNT = "구입 금액은 0원보다 커야 합니다. 입력된 금액: %d원";
    private static final String INVALID_WINNING_NUMBER = "당첨 번호는 %d개여야 합니다.";
    private static final String DUPLICATE_WINNING_NUMBER = "당첨 번호에 중복된 숫자가 있습니다.";
    private static final String INVALID_NUMBER_RANGE = "번호는 %d부터 %d 사이여야 합니다.";
    private static final String DUPLICATE_BONUS_NUMBER = "보너스 번호는 당첨 번호와 중복될 수 없습니다.";
    private static final String INVALID_NUMBER_FORMAT = "%s는 숫자 형식에 맞지 않습니다.";

    public static IllegalArgumentException invalidPurchaseAmount() {
        return createException(String.format(INVALID_PURCHASE_AMOUNT, LottoConstants.LOTTO_PRICE));
    }

    public static IllegalArgumentException negativePurchaseAmount(int purchaseAmount) {
        return createException(String.format(NEGATIVE_PURCHASE_AMOUNT, purchaseAmount));
    }

    public static IllegalArgumentException invalidWinningNumber() {
        return createException(String.format(INVALID_WINNING_NUMBER, LottoConstants.LOTTO_NUMBER_COUNT));
    }

    public static IllegalArgumentException duplicateWinningNumber() {
        return createException(DUPLICATE_WINNING_NUMBER);
    }

    public static IllegalArgumentException invalidNumberRange() {
        return createException(String.format(INVALID_NUMBER_RANGE, LottoConstants.MIN_NUMBER, LottoConstants.MAX_NUMBER));
    }

    public static IllegalArgumentException duplicateBonusNumber() {
        return createException(DUPLICATE_BONUS_NUMBER);
    }

    public static IllegalArgumentException invalidNumberFormat(String input) {
        return createException(String.format(INVALID_NUMBER_FORMAT, input));
    }

    private static IllegalArgumentException createException(String message) {
        return new IllegalArgumentException(ERROR_MESSAGE_PREFIX + message);
    }
}
