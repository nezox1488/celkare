package com.sun.glass.ui.win;

// Декомпилировано с демаппингом из: com/sun/glass/ui/win/WinRobot.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class WinRobot extends com.sun.glass.ui.GlassRobot {

    // ========== МЕТОДЫ ==========

    WinRobot() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.glass.ui.GlassRobot.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void create() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void destroy() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected native void _keyPress(int arg0);

    public void keyPress(javafx.scene.input.KeyCode arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, javafx.scene.input.KeyCode.getCode, com.sun.glass.ui.win.WinRobot._keyPress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected native void _keyRelease(int arg0);

    public void keyRelease(javafx.scene.input.KeyCode arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, javafx.scene.input.KeyCode.getCode, com.sun.glass.ui.win.WinRobot._keyRelease
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected native void _mouseMove(int arg0, int arg1);

    public void mouseMove(double arg0, double arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.win.WinRobot._mouseMove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected native void _mousePress(int arg0);

    public void mousePress(javafx.scene.input.MouseButton[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.GlassRobot.convertToRobotMouseButton, com.sun.glass.ui.win.WinRobot._mousePress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected native void _mouseRelease(int arg0);

    public void mouseRelease(javafx.scene.input.MouseButton[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.GlassRobot.convertToRobotMouseButton, com.sun.glass.ui.win.WinRobot._mouseRelease
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected native void _mouseWheel(int arg0);

    public void mouseWheel(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.win.WinRobot._mouseWheel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected native float _getMouseX();

    public double getMouseX() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.win.WinRobot._getMouseX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected native float _getMouseY();

    public double getMouseY() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.win.WinRobot._getMouseY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected native int _getPixelColor(int arg0, int arg1);

    public javafx.scene.paint.Color getPixelColor(double arg0, double arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.win.WinRobot._getPixelColor, com.sun.glass.ui.GlassRobot.convertFromIntArgb
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected native void _getScreenCapture(int arg0, int arg1, int arg2, int arg3, int[] arg4);

    public void getScreenCapture(int arg0, int arg1, int arg2, int arg3, int[] arg4, boolean arg5) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.win.WinRobot._getScreenCapture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
