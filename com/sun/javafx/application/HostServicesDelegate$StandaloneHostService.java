package com.sun.javafx.application;

// Декомпилировано с демаппингом из: com/sun/javafx/application/HostServicesDelegate$StandaloneHostService.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class HostServicesDelegate$StandaloneHostService extends com.sun.javafx.application.HostServicesDelegate {

    // ========== ПОЛЯ ==========
    private static com.sun.javafx.application.HostServicesDelegate instance;
    private java.lang.Class appClass;
    static final java.lang.String[] browsers;

    // ========== МЕТОДЫ ==========

    public static com.sun.javafx.application.HostServicesDelegate getInstance(javafx.application.Application arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.javafx.application.HostServicesDelegate$StandaloneHostService.<init>
        // Доступ к полям: com.sun.javafx.application.HostServicesDelegate$StandaloneHostService.instance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private HostServicesDelegate$StandaloneHostService(javafx.application.Application arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.application.HostServicesDelegate.<init>, java.lang.Object.getClass
        // Доступ к полям: com.sun.javafx.application.HostServicesDelegate$StandaloneHostService.appClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getCodeBase() {
        // Байткод инструкций: 77
        // Строковые константы: ".", "jar:file:", "!" и еще 3
        // Вызовы методов: java.lang.Class.getName, java.lang.String.lastIndexOf, java.lang.String.substring, java.lang.Class.getResource, java.net.URL.toString и другие...
        // Доступ к полям: com.sun.javafx.application.HostServicesDelegate$StandaloneHostService.appClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String toURIString(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Строковые константы: ""
        // Вызовы методов: java.io.File.<init>, java.io.File.toURI, java.net.URI.toString, java.lang.Exception.printStackTrace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDocumentBase() {
        // Байткод инструкций: 5
        // Строковые константы: "user.dir"
        // Вызовы методов: java.lang.System.getProperty, com.sun.javafx.application.HostServicesDelegate$StandaloneHostService.toURIString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void showDocument(java.lang.String arg0) {
        // Байткод инструкций: 94
        // Строковые константы: "os.name", "Mac OS", "Windows" и еще 2
        // Вызовы методов: java.lang.System.getProperty, java.lang.String.startsWith, java.awt.Desktop.getDesktop, java.net.URI.create, java.awt.Desktop.browse и другие...
        // Доступ к полям: com.sun.javafx.application.HostServicesDelegate$StandaloneHostService.browsers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
