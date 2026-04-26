package javafx.application;

// Декомпилировано с демаппингом из: javafx/application/Application.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class Application {

    // ========== ПОЛЯ ==========
    public static final java.lang.String STYLESHEET_CASPIAN = "CASPIAN";
    public static final java.lang.String STYLESHEET_MODENA = "MODENA";
    private javafx.application.HostServices hostServices;
    private static java.lang.String userAgentStylesheet;

    // ========== МЕТОДЫ ==========

    public static void launch(java.lang.Class arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.application.LauncherImpl.launchApplication
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void launch(java.lang.String[] arg0) {
        // Байткод инструкций: 95
        // Строковые константы: "launch", "Error: unable to determine App..."
        // Вызовы методов: java.lang.Thread.currentThread, java.lang.Thread.getStackTrace, java.lang.StackTraceElement.getClassName, java.lang.StackTraceElement.getMethodName, java.lang.Class.getName и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Application() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: javafx.application.Application.hostServices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void init() throws java.lang.Exception {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void start(javafx.stage.Stage arg0) throws java.lang.Exception;

    public void stop() throws java.lang.Exception {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.application.HostServices getHostServices() {
        // Байткод инструкций: 28
        // Вызовы методов: javafx.application.HostServices.<init>
        // Доступ к полям: javafx.application.Application.hostServices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.application.Application$Parameters getParameters() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.application.ParametersImpl.getParameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void notifyPreloader(javafx.application.Preloader$PreloaderNotification arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.application.LauncherImpl.notifyPreloader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String getUserAgentStylesheet() {
        // Байткод инструкций: 2
        // Доступ к полям: javafx.application.Application.userAgentStylesheet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setUserAgentStylesheet(java.lang.String arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.application.PlatformImpl.setDefaultPlatformUserAgentStylesheet, com.sun.javafx.application.PlatformImpl.setPlatformUserAgentStylesheet
        // Доступ к полям: javafx.application.Application.userAgentStylesheet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
