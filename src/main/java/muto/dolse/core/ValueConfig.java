package muto.dolse.core;
import java.util.logging.Logger;
import java.util.logging.Level;
import com.googlecode.lanterna.TerminalSize;

public class ValueConfig {
    private static final Logger logger = Logger.getLogger(ValueConfig.class.getName());

    private TerminalSize terminalSize;
    public void setTerminalSize(TerminalSize terminalSize) {
        logger.log(Level.FINE, "Executed ValueConfig.setTerminalSize()");
        this.terminalSize = terminalSize;
    }
    public TerminalSize getTerminalSize() {
        logger.log(Level.FINE, "Executed ValueConfig.getTerminalSize()");
        return terminalSize;
    }
}
