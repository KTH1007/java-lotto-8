package lotto.controller;

import java.util.Optional;
import lotto.domain.BonusNumber;
import lotto.domain.UserLottoNumbers;
import lotto.domain.util.LottoInputParser;
import lotto.servcie.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

public class InputHandler {

    private final LottoService lottoService;

    public InputHandler(LottoService lottoService) {
        this.lottoService = lottoService;
    }

    public BonusNumber getBonusNumber(UserLottoNumbers userLotto) {
        while (true) {
            Optional<BonusNumber> bonusNumber = tryGetBonusNumber(userLotto);
            if (bonusNumber.isPresent()) {
                return bonusNumber.get();
            }
        }
    }

    public UserLottoNumbers getUserLottoNumbers() {
        while (true) {
            Optional<UserLottoNumbers> userLottoNumbers = tryGetUserLottoNumbers();
            if (userLottoNumbers.isPresent()) {
                return userLottoNumbers.get();
            }
        }
    }

    public int getPurchaseAmount() {
        while (true) {
            Optional<Integer> amount = tryGetPurchaseAmount();
            if (amount.isPresent()) {
                return amount.get();
            }
        }
    }

    private Optional<BonusNumber> tryGetBonusNumber(UserLottoNumbers userLotto) {
        try {
            OutputView.printBonusNumberInputMessage();
            String input = InputView.readLine();
            OutputView.println();
            return Optional.of(lottoService.createBonusNumber(input, userLotto));
        } catch (IllegalArgumentException e) {
            OutputView.printErrorMessage(e.getMessage());
            return Optional.empty();
        }
    }

    private Optional<UserLottoNumbers> tryGetUserLottoNumbers() {
        try {
            OutputView.printWinningNumberInputMessage();
            String input = InputView.readLine();
            OutputView.println();
            return Optional.of(lottoService.createUserLotto(input));
        } catch (IllegalArgumentException e) {
            OutputView.printErrorMessage(e.getMessage());
            return Optional.empty();
        }
    }

    private Optional<Integer> tryGetPurchaseAmount() {
        try {
            OutputView.printPurchaseAmountInputMessage();
            String input = InputView.readLine();
            OutputView.println();
            int amount = LottoInputParser.parseNumber(input);
            lottoService.getQuantity(amount);
            return Optional.of(amount);
        } catch (IllegalArgumentException e) {
            OutputView.printErrorMessage(e.getMessage());
            return Optional.empty();
        }
    }
}
