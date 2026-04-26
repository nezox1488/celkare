package com.sun.jna;

// Декомпилировано с демаппингом из: com/sun/jna/LastErrorException.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class LastErrorException extends java.lang.RuntimeException {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    private int errorCode;

    // ========== МЕТОДЫ ==========

    private static java.lang.String formatMessage(int arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "GetLastError() returned ", "errno was "
        // Вызовы методов: com.sun.jna.Platform.isWindows, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String parseMessage(java.lang.String arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Integer.parseInt, com.sun.jna.LastErrorException.formatMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getErrorCode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.jna.LastErrorException.errorCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public LastErrorException(java.lang.String arg0) {
        // Байткод инструкций: 31
        // Строковые константы: "[", "]"
        // Вызовы методов: java.lang.String.trim, com.sun.jna.LastErrorException.parseMessage, java.lang.RuntimeException.<init>, java.lang.String.startsWith, java.lang.String.indexOf
        // Доступ к полям: com.sun.jna.LastErrorException.errorCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LastErrorException(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.jna.LastErrorException.formatMessage, com.sun.jna.LastErrorException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected LastErrorException(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.RuntimeException.<init>
        // Доступ к полям: com.sun.jna.LastErrorException.errorCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
