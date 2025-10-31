package lotto.controller;

import java.util.List;
import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.LottoStatistics;
import lotto.domain.UserLottoNumbers;
import lotto.servcie.LottoService;
import lotto.view.OutputView;

public class LottoController {

    private final LottoService lottoService;
    private final InputHandler inputHandler;

    public LottoController(LottoService lottoService, InputHandler inputHandler) {
        this.lottoService = lottoService;
        this.inputHandler = inputHandler;
    }

    public void run() {
        int purchaseAmount = inputHandler.getPurchaseAmount();
        List<Lotto> lottoList = purchaseLottos(purchaseAmount);
        UserLottoNumbers userLotto = inputHandler.getUserLottoNumbers();
        BonusNumber bonusNumber = inputHandler.getBonusNumber(userLotto);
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

    private List<Lotto> purchaseLottos(int purchaseAmount) {
        int lottoQuantity = lottoService.getQuantity(purchaseAmount);
        OutputView.printPurchaseCountMessage(lottoQuantity);
        List<Lotto> lottoList = lottoService.generateLottoList(lottoQuantity);
        OutputView.printLottoNumbers(lottoList);
        OutputView.println();
        return lottoList;
    }
}
