package muto.dolse;
import muto.dolse.backend.Controller;
import muto.dolse.graphics.GraphicsUtil;
import com.googlecode.lanterna.screen.Screen;
import java.util.logging.Logger;
import java.util.logging.Level;
import java.io.IOException;

public class Startup {
    private static final Logger logger = Logger.getLogger(Startup.class.getName());
    private final Screen screen;
    private final Controller controller;
    private final GraphicsUtil graphicsUtil;
    public Startup(Screen screen, Controller controller, GraphicsUtil graphicsUtil) {
        this.screen = screen;
        this.controller = controller;
        this.graphicsUtil = graphicsUtil;
    }

    public void execute() throws IOException, InterruptedException {
        logger.log(Level.FINE, "Executed Startup.execute()");

        while (true) {
            screen.clear();

            controller.configTerminalSize();
            graphicsUtil.drawTitle();

            screen.refresh();
            Thread.sleep(30);
        }
    }
}
