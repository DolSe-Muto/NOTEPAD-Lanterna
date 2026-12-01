package muto.dolse.backend;
import muto.dolse.core.ValueConfig;
import java.util.logging.Logger;
import java.util.logging.Level;
import com.googlecode.lanterna.screen.Screen;

public class Controller {
    private static final Logger logger = Logger.getLogger(Controller.class.getName());

    private final Screen screen;
    private final ValueConfig config;
    public Controller(Screen screen, ValueConfig config) {
        this.screen = screen;
        this.config = config;
    }

    public void configTerminalSize() {
        logger.log(Level.FINE, "Executed Controller.terminalSize()");
        screen.doResizeIfNecessary();
        config.setTerminalSize(screen.getTerminalSize());
    }
}
