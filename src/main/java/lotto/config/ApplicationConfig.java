package lotto.config;

import lotto.controller.InputHandler;
import lotto.controller.LottoController;
import lotto.servcie.LottoService;

public class ApplicationConfig {

    private final LottoService lottoService = new LottoService();


    public InputHandler inputHandler() {
        return new InputHandler(lottoService);
    }

    public LottoController lottoController() {
        return new LottoController(lottoService, inputHandler());
    }
}
