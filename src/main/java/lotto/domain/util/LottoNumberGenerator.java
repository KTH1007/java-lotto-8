package lotto.domain.util;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;
import lotto.domain.constants.LottoConstants;

public final class LottoNumberGenerator {

    public static List<Integer> createRandomNumbers() {
        return Randoms.pickUniqueNumbersInRange(LottoConstants.MIN_NUMBER, LottoConstants.MAX_NUMBER, LottoConstants.LOTTO_NUMBER_COUNT);
    }
}
