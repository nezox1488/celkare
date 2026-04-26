package javafx.scene.robot;

// Декомпилировано с демаппингом из: javafx/scene/robot/Robot.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class Robot {

    // ========== ПОЛЯ ==========
    private final com.sun.glass.ui.GlassRobot peer;

    // ========== МЕТОДЫ ==========

    public Robot() {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Object.<init>, com.sun.glass.ui.Application.checkEventThread, java.lang.System.getSecurityManager, java.lang.SecurityManager.checkPermission, com.sun.javafx.tk.Toolkit.getToolkit
        // Доступ к полям: com.sun.javafx.FXPermissions.CREATE_ROBOT_PERMISSION, javafx.scene.robot.Robot.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void keyPress(javafx.scene.input.KeyCode arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "keyCode must not be null"
        // Вызовы методов: java.util.Objects.requireNonNull, com.sun.glass.ui.GlassRobot.keyPress
        // Доступ к полям: javafx.scene.robot.Robot.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void keyRelease(javafx.scene.input.KeyCode arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "keyCode must not be null"
        // Вызовы методов: java.util.Objects.requireNonNull, com.sun.glass.ui.GlassRobot.keyRelease
        // Доступ к полям: javafx.scene.robot.Robot.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void keyType(javafx.scene.input.KeyCode arg0) {
        // Байткод инструкций: 11
        // Строковые константы: "keyCode must not be null"
        // Вызовы методов: java.util.Objects.requireNonNull, javafx.scene.robot.Robot.keyPress, javafx.scene.robot.Robot.keyRelease
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double getMouseX() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.GlassRobot.getMouseX
        // Доступ к полям: javafx.scene.robot.Robot.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getMouseY() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.GlassRobot.getMouseY
        // Доступ к полям: javafx.scene.robot.Robot.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public javafx.geometry.Point2D getMousePosition() {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.robot.Robot.getMouseX, javafx.scene.robot.Robot.getMouseY, javafx.geometry.Point2D.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void mouseMove(double arg0, double arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.glass.ui.GlassRobot.mouseMove
        // Доступ к полям: javafx.scene.robot.Robot.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void mouseMove(javafx.geometry.Point2D arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Objects.requireNonNull, javafx.geometry.Point2D.getX, javafx.geometry.Point2D.getY, javafx.scene.robot.Robot.mouseMove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void mousePress(javafx.scene.input.MouseButton[] arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "buttons must not be null"
        // Вызовы методов: java.util.Objects.requireNonNull, com.sun.glass.ui.GlassRobot.mousePress
        // Доступ к полям: javafx.scene.robot.Robot.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void mouseRelease(javafx.scene.input.MouseButton[] arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "buttons must not be null"
        // Вызовы методов: java.util.Objects.requireNonNull, com.sun.glass.ui.GlassRobot.mouseRelease
        // Доступ к полям: javafx.scene.robot.Robot.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void mouseClick(javafx.scene.input.MouseButton[] arg0) {
        // Байткод инструкций: 11
        // Строковые константы: "buttons must not be null"
        // Вызовы методов: java.util.Objects.requireNonNull, javafx.scene.robot.Robot.mousePress, javafx.scene.robot.Robot.mouseRelease
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void mouseWheel(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.GlassRobot.mouseWheel
        // Доступ к полям: javafx.scene.robot.Robot.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.paint.Color getPixelColor(double arg0, double arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.glass.ui.GlassRobot.getPixelColor
        // Доступ к полям: javafx.scene.robot.Robot.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.paint.Color getPixelColor(javafx.geometry.Point2D arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.geometry.Point2D.getX, javafx.geometry.Point2D.getY, javafx.scene.robot.Robot.getPixelColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.image.WritableImage getScreenCapture(javafx.scene.image.WritableImage arg0, double arg1, double arg2, double arg3, double arg4, boolean arg5) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.glass.ui.GlassRobot.getScreenCapture
        // Доступ к полям: javafx.scene.robot.Robot.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.image.WritableImage getScreenCapture(javafx.scene.image.WritableImage arg0, double arg1, double arg2, double arg3, double arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.robot.Robot.getScreenCapture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.image.WritableImage getScreenCapture(javafx.scene.image.WritableImage arg0, javafx.geometry.Rectangle2D arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Objects.requireNonNull, javafx.geometry.Rectangle2D.getMinX, javafx.geometry.Rectangle2D.getMinY, javafx.geometry.Rectangle2D.getWidth, javafx.geometry.Rectangle2D.getHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.image.WritableImage getScreenCapture(javafx.scene.image.WritableImage arg0, javafx.geometry.Rectangle2D arg1, boolean arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Objects.requireNonNull, javafx.geometry.Rectangle2D.getMinX, javafx.geometry.Rectangle2D.getMinY, javafx.geometry.Rectangle2D.getWidth, javafx.geometry.Rectangle2D.getHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
