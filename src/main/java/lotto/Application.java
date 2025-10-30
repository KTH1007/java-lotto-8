package lotto;

import camp.nextstep.edu.missionutils.Console;
import lotto.config.ApplicationConfig;
import lotto.controller.LottoController;

public class Application {
    public static void main(String[] args) {
        try {
            ApplicationConfig config = new ApplicationConfig();
            LottoController lottoController = config.lottoController();
            lottoController.run();
        } finally {
            Console.close();
        }
    }
}
