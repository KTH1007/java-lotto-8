package lotto.domain;

import static lotto.domain.constants.LottoConstants.LOTTO_PRICE;

import lotto.domain.exception.ErrorMessage;

public class LottoCount {
    private final int purchaseAmount;

    public LottoCount(int purchaseAmount) {
        validatePurchaseAmount(purchaseAmount);
        this.purchaseAmount = purchaseAmount;
    }

    public int getCount() {
        return purchaseAmount / LOTTO_PRICE;
    }

    private void validatePurchaseAmount(int purchaseAmount) {
        if (purchaseAmount <= 0) {
            throw ErrorMessage.negativePurchaseAmount(purchaseAmount);
        }

        if (purchaseAmount % LOTTO_PRICE != 0) {
            throw ErrorMessage.invalidPurchaseAmount();
        }
    }

}
