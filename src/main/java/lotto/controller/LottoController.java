package lotto.controller;

import java.util.List;
import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.LottoStatistics;
import lotto.domain.UserLottoNumbers;
import lotto.domain.util.LottoInputParser;
import lotto.servcie.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {

    private final LottoService lottoService;

    public LottoController(LottoService lottoService) {
        this.lottoService = lottoService;
    }

    public void run() {
        int purchaseAmount = getPurchaseAmount();
        List<Lotto> lottoList = purchaseLottos(purchaseAmount);
        UserLottoNumbers userLotto = getUserLottoNumbers();
        BonusNumber bonusNumber = getBonusNumber(userLotto);
        showResults(lottoList, userLotto, bonusNumber, purchaseAmount);
    }

    private void showResults(List<Lotto> lottoList, UserLottoNumbers userLotto, BonusNumber bonusNumber,
                           int purchaseAmount) {
        OutputView.printWinningStatsMessage();
        LottoStatistics statistics = lottoService.calculateWinningStatistics(lottoList, userLotto,
                bonusNumber);

        OutputView.printStatistics(statistics);

        Double profitRate = lottoService.calculateProfitRate(statistics, purchaseAmount);
        OutputView.printProfitRateMessage(profitRate);
    }

    private BonusNumber getBonusNumber(UserLottoNumbers userLotto) {
        OutputView.printBonusNumberInputMessage();
        String input = InputView.readLine();
        OutputView.println();
        return lottoService.createBonusNumber(input, userLotto);
    }

    private UserLottoNumbers getUserLottoNumbers() {
        OutputView.printWinningNumberInputMessage();
        String input = InputView.readLine();
        OutputView.println();
        return lottoService.createUserLotto(input);
    }

    private List<Lotto> purchaseLottos(int purchaseAmount) {
        int lottoQuantity = lottoService.getQuantity(purchaseAmount);
        OutputView.printPurchaseCountMessage(lottoQuantity);
        List<Lotto> lottoList = lottoService.generateLottoList(lottoQuantity);
        OutputView.printLottoNumbers(lottoList);
        OutputView.println();
        return lottoList;
    }

    private int getPurchaseAmount() {
        OutputView.printPurchaseAmountInputMessage();
        String input = InputView.readLine();
        OutputView.println();
        return LottoInputParser.parseNumber(input);
    }
}
