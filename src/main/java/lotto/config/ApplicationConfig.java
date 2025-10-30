package lotto.config;

import lotto.controller.LottoController;
import lotto.servcie.LottoService;

public class ApplicationConfig {

    public LottoService lottoService() {
        return new LottoService();
    }

    public LottoController lottoController() {
        return new LottoController(lottoService());
    }
}
