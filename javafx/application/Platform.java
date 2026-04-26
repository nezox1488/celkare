package javafx.application;

// Декомпилировано с демаппингом из: javafx/application/Platform.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class Platform {

    // ========== ПОЛЯ ==========
    private static javafx.beans.property.ReadOnlyBooleanWrapper accessibilityActiveProperty;

    // ========== МЕТОДЫ ==========

    private Platform() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void startup(java.lang.Runnable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.application.PlatformImpl.startup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void runLater(java.lang.Runnable arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.application.PlatformImpl.runLater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void requestNextPulse() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.requestNextPulse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isFxApplicationThread() {
        // Байткод инструкций: 2
        // Вызовы методов: com.sun.javafx.application.PlatformImpl.isFxApplicationThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void exit() {
        // Байткод инструкций: 2
        // Вызовы методов: com.sun.javafx.application.PlatformImpl.exit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setImplicitExit(boolean arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.application.PlatformImpl.setImplicitExit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isImplicitExit() {
        // Байткод инструкций: 2
        // Вызовы методов: com.sun.javafx.application.PlatformImpl.isImplicitExit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isSupported(javafx.application.ConditionalFeature arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.application.PlatformImpl.isSupported
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.Object enterNestedEventLoop(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.enterNestedEventLoop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void exitNestedEventLoop(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.exitNestedEventLoop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.Optional isKeyLocked(javafx.scene.input.KeyCode arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "Invalid KeyCode"
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.checkFxUserThread, javafx.scene.input.KeyCode.ordinal, java.lang.IllegalArgumentException.<init>, com.sun.javafx.tk.Toolkit.isKeyLocked
        // Доступ к полям: javafx.application.Platform$1.$SwitchMap$javafx$scene$input$KeyCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isNestedLoopRunning() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.isNestedLoopRunning
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isAccessibilityActive() {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.beans.property.ReadOnlyBooleanWrapper.get
        // Доступ к полям: javafx.application.Platform.accessibilityActiveProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static javafx.beans.property.ReadOnlyBooleanProperty accessibilityActiveProperty() {
        // Байткод инструкций: 15
        // Строковые константы: "accessibilityActive"
        // Вызовы методов: javafx.beans.property.ReadOnlyBooleanWrapper.<init>, com.sun.javafx.application.PlatformImpl.accessibilityActiveProperty, javafx.beans.property.ReadOnlyBooleanWrapper.bind, javafx.beans.property.ReadOnlyBooleanWrapper.getReadOnlyProperty
        // Доступ к полям: javafx.application.Platform.accessibilityActiveProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
