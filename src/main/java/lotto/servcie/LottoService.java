package lotto.servcie;

import java.util.ArrayList;
import java.util.List;
import lotto.domain.BonusNumber;
import lotto.domain.Lotto;
import lotto.domain.LottoCount;
import lotto.domain.LottoRank;
import lotto.domain.LottoStatistics;
import lotto.domain.UserLottoNumbers;
import lotto.domain.util.LottoNumberGenerator;

public class LottoService {

    public List<Lotto> generateLottoList(int lottoQuantity) {
        List<Lotto> lottoList = new ArrayList<>();
        for (int i = 0; i < lottoQuantity; i++) {
            lottoList.add(new Lotto(LottoNumberGenerator.createRandomNumbers()));
        }

        return lottoList;
    }

    public int getQuantity(int purchaseAmount) {
        LottoCount lottoCount = new LottoCount(purchaseAmount);
        return lottoCount.getCount();
    }

    public UserLottoNumbers createUserLotto(String input) {
        return UserLottoNumbers.from(input);
    }

    public BonusNumber createBonusNumber(String input, UserLottoNumbers userLottoNumbers) {
        return BonusNumber.from(input, userLottoNumbers);
    }

    public LottoStatistics calculateWinningStatistics(List<Lotto> lottoList, UserLottoNumbers userLottoNumbers,
                                                      BonusNumber bonusNumber) {
        LottoStatistics statistics = new LottoStatistics();

        for (Lotto lotto : lottoList) {
            int countMatches = lotto.countMatches(userLottoNumbers);
            boolean matchBonus = bonusNumber.matches(lotto);
            LottoRank rank = LottoRank.of(countMatches, matchBonus);
            statistics.addResult(rank);
        }

        return statistics;
    }

    public Double calculateProfitRate(LottoStatistics statistics, int purchaseAmount) {
        long totalPrize = statistics.getTotalPrize();
        return (totalPrize / (double) purchaseAmount) * 100;
    }
}
