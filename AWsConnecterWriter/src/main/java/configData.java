import java.awt.*;

public class ConfigData {
    private Dimension windowSize;
    public Dimension getWindowSize() {
        return windowSize;
    }
    public void setWindowSize(Dimension windowSize) {
        this.windowSize = windowSize;
    }
    private int x;
    public int getX() {
        return x;
    }
    public void setX(int x) {
        this.x = x;
    }
    private int y;
    public int getY() {
        return y;
    }
    public void setY(int y) {
        this.y = y;
    }
    private String font;
    public String getFont() {
        return font;
    }
    public void setFont(String font) {
        this.font = font;
    }
    private int fontSize;
    public int getFontSize() {
        return fontSize;
    }
    public void setFontSize(int fontSize) {
        this.fontSize = fontSize;
    }
}