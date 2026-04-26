package javafx.scene.image;

// Декомпилировано с демаппингом из: javafx/scene/image/PixelReader.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface PixelReader {

    // ========== МЕТОДЫ ==========

    public abstract javafx.scene.image.PixelFormat getPixelFormat();

    public abstract int getArgb(int arg0, int arg1);

    public abstract javafx.scene.paint.Color getColor(int arg0, int arg1);

    public abstract void getPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.WritablePixelFormat arg4, java.nio.Buffer arg5, int arg6);

    public abstract void getPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.WritablePixelFormat arg4, byte[] arg5, int arg6, int arg7);

    public abstract void getPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.WritablePixelFormat arg4, int[] arg5, int arg6, int arg7);

}
