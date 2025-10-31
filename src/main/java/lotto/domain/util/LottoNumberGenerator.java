package lotto.domain.util;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;
import lotto.domain.constants.LottoConstants;

public final class LottoNumberGenerator {

    public static List<Integer> createRandomNumbers() {
        List<Integer> lottoNumbers = Randoms.pickUniqueNumbersInRange(LottoConstants.MIN_NUMBER, LottoConstants.MAX_NUMBER,
                LottoConstants.LOTTO_NUMBER_COUNT);

        return sortLottoNumbers(lottoNumbers);
    }

    private static List<Integer> sortLottoNumbers(List<Integer> lottoNumbers) {
        List<Integer> sortedList = new ArrayList<>(lottoNumbers);
        sortedList.sort((o1, o2) -> o1 - o2);
        return sortedList;
    }
}
