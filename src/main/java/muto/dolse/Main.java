package muto.dolse;
import muto.dolse.backend.*;
import muto.dolse.graphics.*;
import muto.dolse.core.*;
import java.util.logging.Logger;
import java.util.logging.Level;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.graphics.TextGraphics;

public class Main {
    private static final Logger logger = Logger.getLogger(Main.class.getName());

    void main() {
        try {
            LoggingHandler.setup();
            logger.log(Level.INFO, "Start NOTEPAD");
            Terminal terminal = new DefaultTerminalFactory().createTerminal();
            Screen screen = new TerminalScreen(terminal);
            TextGraphics graphics = screen.newTextGraphics();
            ValueConfig config = new ValueConfig();
            Controller controller = new Controller(screen, config);
            GraphicsUtil graphicsUtil = new GraphicsUtil(screen, graphics, config);
            screen.startScreen();
            logger.log(Level.INFO, "Initialized correctly!");

            // Startup
            Startup startup = new Startup(screen, controller, graphicsUtil);
            startup.execute();

            screen.close();
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Something went wrong :(\n", e);
        } finally {
            logger.log(Level.INFO, "NOTEPAD is finished");
        }
    }
}
