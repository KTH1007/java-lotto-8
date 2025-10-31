package lotto.domain;

import lotto.domain.constants.LottoConstants;
import lotto.domain.exception.ErrorMessage;
import lotto.domain.util.LottoInputParser;

public class BonusNumber {
    private final int bonusNumber;

    public BonusNumber(int bonusNumber) {
        this.bonusNumber = bonusNumber;
    }

    public static BonusNumber from(String input, UserLottoNumbers userLottoNumbers) {
        int bonusNumber = LottoInputParser.parseNumber(input);
        validateRange(bonusNumber);
        validateDuplicate(bonusNumber, userLottoNumbers);
        return new BonusNumber(bonusNumber);
    }

    public boolean matches(Lotto lotto) {
        return lotto.contains(bonusNumber);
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
