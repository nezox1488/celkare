package javafx.scene.image;

// Декомпилировано с демаппингом из: javafx/scene/image/PixelWriter.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface PixelWriter {

    // ========== МЕТОДЫ ==========

    public abstract javafx.scene.image.PixelFormat getPixelFormat();

    public abstract void setArgb(int arg0, int arg1, int arg2);

    public abstract void setColor(int arg0, int arg1, javafx.scene.paint.Color arg2);

    public abstract void setPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.PixelFormat arg4, java.nio.Buffer arg5, int arg6);

    public abstract void setPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.PixelFormat arg4, byte[] arg5, int arg6, int arg7);

    public abstract void setPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.PixelFormat arg4, int[] arg5, int arg6, int arg7);

    public abstract void setPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.PixelReader arg4, int arg5, int arg6);

}
