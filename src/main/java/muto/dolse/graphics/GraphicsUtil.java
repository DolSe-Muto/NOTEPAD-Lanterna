package muto.dolse.graphics;
import muto.dolse.core.ValueConfig;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.TerminalPosition;
import java.util.logging.Logger;
import java.util.logging.Level;
import java.io.IOException;

public class GraphicsUtil {
    private static final Logger logger = Logger.getLogger(GraphicsUtil.class.getName());
    private final Screen screen;
    private final TextGraphics graphics;
    private final ValueConfig config;
    public GraphicsUtil(Screen screen, TextGraphics graphics, ValueConfig config) {
        this.screen = screen;
        this.graphics = graphics;
        this.config = config;
    }

    public void drawScreen() throws IOException, InterruptedException {
        logger.log(Level.FINE, "Executed GraphicsUtil.drawScreen()");

        screen.refresh();
        Thread.sleep(30);
        screen.clear();
    }

    public void drawTitle() {
        logger.log(Level.FINE, "Executed GraphicsUtil.drawTitle()");
        String[] title = {
                "█   █   ███   █████  █████  ████    ███   ████ ",
                "██  █  █   █    █    █      █   █  █   █  █   █",
                "█ █ █  █   █    █    ████   ████   █████  █   █",
                "█  ██  █   █    █    █      █      █   █  █   █",
                "█   █   ███     █    █████  █      █   █  ████ "
        };

        // drawing process
        graphics.setBackgroundColor(TextColor.ANSI.BLACK);
        graphics.setForegroundColor(TextColor.ANSI.YELLOW_BRIGHT);
        for (int i = 0; i < title.length; i++) {
            putCenterString(
                    new TerminalPosition(0, i),
                    new TerminalPosition(config.getTerminalSize().getColumns(), i),
                    title[i]
            );
        }
    }

    public void putCenterString(TerminalPosition pos1, TerminalPosition pos2, String text) throws IllegalArgumentException {
        /*  pos1
            ┌───────────────────┐   <- topY
            │                   │
            │        text       │
            │                   │
            └───────────────────┘   <- bottomY
            ^                   ^ pos2
            leftX               rightX
         */
        logger.log(Level.FINE, "Executed GraphicsUtil.putCenterString()");

        // declare arguments & check if valuables are valid
        if (pos1 == null || pos2 == null) {
            throw new IllegalArgumentException("pos1 or pos2 is null");
        }
        if (pos1 == pos2) {
            throw new IllegalArgumentException("pos1 is equal to pos2");
        }
        int leftX = pos1.getColumn();
        int rightX = pos2.getColumn();
        int topY = pos1.getRow();
        int bottomY = pos2.getRow();
        int width = rightX - leftX;
        int height = bottomY - topY;
        int textLength = text.length();
        if (width < textLength || height < 0) {
            throw new IllegalArgumentException(
                    "box is too small\nTerminalPosition pos1: " + pos1 + ", pos2: " + pos2 + ", String text: " + text + ", int textLength: " + textLength
            );
        }
        int midX = leftX + width / 2;
        int midY = topY + height / 2;
        int startX = midX - textLength / 2;

        // drawing process
        graphics.putString(new TerminalPosition(startX, midY), text);
    }
}
