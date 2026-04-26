package com.sun.glass.ui;

// Декомпилировано с демаппингом из: com/sun/glass/ui/GlassRobot.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class GlassRobot {

    // ========== ПОЛЯ ==========
    public static final int MOUSE_LEFT_BTN = 1;
    public static final int MOUSE_RIGHT_BTN = 2;
    public static final int MOUSE_MIDDLE_BTN = 4;
    public static final int MOUSE_BACK_BTN = 8;
    public static final int MOUSE_FORWARD_BTN = 16;

    // ========== МЕТОДЫ ==========

    public GlassRobot() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void create();

    public abstract void destroy();

    public abstract void keyPress(javafx.scene.input.KeyCode arg0);

    public abstract void keyRelease(javafx.scene.input.KeyCode arg0);

    public abstract double getMouseX();

    public abstract double getMouseY();

    public abstract void mouseMove(double arg0, double arg1);

    public abstract void mousePress(javafx.scene.input.MouseButton[] arg0);

    public abstract void mouseRelease(javafx.scene.input.MouseButton[] arg0);

    public abstract void mouseWheel(int arg0);

    public abstract javafx.scene.paint.Color getPixelColor(double arg0, double arg1);

    public void getScreenCapture(int arg0, int arg1, int arg2, int arg3, int[] arg4, boolean arg5) {
        // Байткод инструкций: 5
        // Строковые константы: "not implemented"
        // Вызовы методов: java.lang.InternalError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.image.WritableImage getScreenCapture(javafx.scene.image.WritableImage arg0, double arg1, double arg2, double arg3, double arg4, boolean arg5) {
        // Байткод инструкций: 236
        // Строковые константы: "width must be > 0", "height must be > 0"
        // Числовые константы: 0.5, 0.5, 256.0, 0.5, 0.5 и еще 1
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, javafx.stage.Screen.getPrimary, java.util.Objects.requireNonNull, javafx.stage.Screen.getOutputScaleX, javafx.stage.Screen.getOutputScaleY и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int convertToRobotMouseButton(javafx.scene.input.MouseButton[] arg0) {
        // Байткод инструкций: 65
        // Вызовы методов: javafx.scene.input.MouseButton.ordinal, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.sun.glass.ui.GlassRobot$1.$SwitchMap$javafx$scene$input$MouseButton
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static javafx.scene.paint.Color convertFromIntArgb(int arg0) {
        // Байткод инструкций: 42
        // Числовые константы: 255.0, 255.0, 255.0, 255.0
        // Вызовы методов: javafx.scene.paint.Color.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static javafx.scene.image.WritableImage convertFromPixels(javafx.scene.image.WritableImage arg0, com.sun.glass.ui.Pixels arg1) {
        // Байткод инструкций: 67
        // Вызовы методов: java.util.Objects.requireNonNull, com.sun.glass.ui.Pixels.getWidth, com.sun.glass.ui.Pixels.getHeight, javafx.scene.image.WritableImage.getWidth, javafx.scene.image.WritableImage.getHeight и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void writeIntBufferToImage(java.nio.IntBuffer arg0, javafx.scene.image.WritableImage arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: java.util.Objects.requireNonNull, javafx.scene.image.WritableImage.getPixelWriter, javafx.scene.image.WritableImage.getWidth, javafx.scene.image.WritableImage.getHeight, java.nio.IntBuffer.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void writeByteBufferToImage(java.nio.ByteBuffer arg0, javafx.scene.image.WritableImage arg1) {
        // Байткод инструкций: 67
        // Строковые константы: "format must be either BYTE_BGR..."
        // Вызовы методов: java.util.Objects.requireNonNull, javafx.scene.image.WritableImage.getPixelWriter, javafx.scene.image.WritableImage.getWidth, javafx.scene.image.WritableImage.getHeight, com.sun.glass.ui.Pixels.getNativeFormat и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int bgraPreToRgbaPre(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Integer.reverseBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int interp(int[] arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 177
        // Вызовы методов: com.sun.glass.ui.GlassRobot.interp и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int interp(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 98
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
