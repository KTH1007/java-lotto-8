package lotto.domain;

import lotto.domain.constants.LottoConstants;
import lotto.domain.exception.ErrorMessage;

public class BonusNumber {
    private final int bonusNumber;

    public BonusNumber(int bonusNumber) {
        this.bonusNumber = bonusNumber;
    }

    public static BonusNumber from(String input, UserLottoNumbers userLottoNumbers) {
        int bonusNumber = parseAndValidate(input);
        validateDuplicate(bonusNumber, userLottoNumbers);
        return new BonusNumber(bonusNumber);
    }

    public boolean matches(Lotto lotto) {
        return lotto.contains(bonusNumber);
    }

    private static int parseAndValidate(String input) {
        try {
            int bonusNumber = Integer.parseInt(input.trim());
            validateRange(bonusNumber);
            return bonusNumber;
        } catch (NumberFormatException e) {
            throw ErrorMessage.invalidNumberFormat(input);
        }
    }

    private static void validateRange(int bonusNumber) {
        if (bonusNumber < LottoConstants.MIN_NUMBER || bonusNumber > LottoConstants.MAX_NUMBER) {
            throw ErrorMessage.invalidNumberRange();
        }
    }

    private static void validateDuplicate(int bonusNumber, UserLottoNumbers userLottoNumbers) {
        if (userLottoNumbers.contains(bonusNumber)) {
            throw ErrorMessage.duplicateBonusNumber();
        }
    }
}
