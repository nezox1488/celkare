package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/Win32Exception.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class Win32Exception extends java.lang.RuntimeException {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    private com.sun.jna.platform.win32.WinNT$HRESULT _hr;

    // ========== МЕТОДЫ ==========

    public com.sun.jna.platform.win32.WinNT$HRESULT getHR() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.jna.platform.win32.Win32Exception._hr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public Win32Exception(com.sun.jna.platform.win32.WinNT$HRESULT arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.jna.platform.win32.Kernel32Util.formatMessageFromHR, java.lang.RuntimeException.<init>
        // Доступ к полям: com.sun.jna.platform.win32.Win32Exception._hr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Win32Exception(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.platform.win32.W32Errors.HRESULT_FROM_WIN32, com.sun.jna.platform.win32.Win32Exception.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
