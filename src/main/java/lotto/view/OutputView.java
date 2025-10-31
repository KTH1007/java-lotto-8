package lotto.view;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoStatistics;
import lotto.domain.dto.StatisticEntry;

public final class OutputView {

    private static final String PURCHASE_AMOUNT_INPUT_MESSAGE = "구입금액을 입력해 주세요.";
    private static final String PURCHASE_COUNT_MESSAGE = "%d개를 구매했습니다.";
    private static final String WINNING_NUMBER_INPUT_MESSAGE = "당첨 번호를 입력해 주세요.";
    private static final String BONUS_NUMBER_INPUT_MESSAGE = "보너스 번호를 입력해 주세요.";
    private static final String WINNING_STATS_HEADER = "당첨 통계";
    private static final String WINNING_STATS_DIVIDER = "---";
    private static final String PROFIT_RATE_MESSAGE = "총 수익률은 %.1f%%입니다.";
    private static final String WINNING_RESULT_FORMAT = "%s ( %,d원 ) - %d개";


    public static void printPurchaseAmountInputMessage() {
        System.out.println(PURCHASE_AMOUNT_INPUT_MESSAGE);
    }

    public static void printPurchaseCountMessage(int input) {
        System.out.println(String.format(PURCHASE_COUNT_MESSAGE, input));
    }

    public static void printWinningNumberInputMessage() {
        System.out.println(WINNING_NUMBER_INPUT_MESSAGE);
    }

    public static void printBonusNumberInputMessage() {
        System.out.println(BONUS_NUMBER_INPUT_MESSAGE);
    }

    public static void printWinningStatsMessage() {
        System.out.println(WINNING_STATS_HEADER);
        System.out.println(WINNING_STATS_DIVIDER);
    }

    public static void printProfitRateMessage(Double profileRate) {
        System.out.println(String.format(PROFIT_RATE_MESSAGE, profileRate));
    }

    public static void printLottoNumbers(List<Lotto> lottoList) {
        for (Lotto lotto : lottoList) {
            System.out.println(lotto.getNumbers());
        }
    }

    public static void printStatistics(LottoStatistics statistics) {
        StringBuilder sb = new StringBuilder();

        for (StatisticEntry entry : statistics.getDisplayEntries()) {
            sb.append(String.format(WINNING_RESULT_FORMAT,
                    entry.description(), entry.prize(), entry.count()))
                    .append("\n");
        }

        if (!sb.isEmpty()) {
            sb.setLength(sb.length() - 1);
        }
        System.out.println(sb.toString());
    }

    public static void println() {
        System.out.println();
    }

    public static void printErrorMessage(String message) {
        System.out.println(message);
    }
}
