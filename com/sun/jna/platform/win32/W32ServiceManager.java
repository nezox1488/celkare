package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/W32ServiceManager.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class W32ServiceManager {

    // ========== ПОЛЯ ==========
    com.sun.jna.platform.win32.Winsvc$SC_HANDLE _handle;
    java.lang.String _machineName;
    java.lang.String _databaseName;

    // ========== МЕТОДЫ ==========

    public W32ServiceManager() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.jna.platform.win32.W32ServiceManager._handle, com.sun.jna.platform.win32.W32ServiceManager._machineName, com.sun.jna.platform.win32.W32ServiceManager._databaseName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public W32ServiceManager(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.jna.platform.win32.W32ServiceManager._handle, com.sun.jna.platform.win32.W32ServiceManager._machineName, com.sun.jna.platform.win32.W32ServiceManager._databaseName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void open(int arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.jna.platform.win32.W32ServiceManager.close, com.sun.jna.platform.win32.Advapi32.OpenSCManager, com.sun.jna.platform.win32.Kernel32.GetLastError, com.sun.jna.platform.win32.Win32Exception.<init>
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE, com.sun.jna.platform.win32.W32ServiceManager._machineName, com.sun.jna.platform.win32.W32ServiceManager._databaseName, com.sun.jna.platform.win32.W32ServiceManager._handle, com.sun.jna.platform.win32.Kernel32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.jna.platform.win32.Advapi32.CloseServiceHandle, com.sun.jna.platform.win32.Kernel32.GetLastError, com.sun.jna.platform.win32.Win32Exception.<init>
        // Доступ к полям: com.sun.jna.platform.win32.W32ServiceManager._handle, com.sun.jna.platform.win32.Advapi32.INSTANCE, com.sun.jna.platform.win32.Kernel32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.jna.platform.win32.W32Service openService(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.jna.platform.win32.Advapi32.OpenService, com.sun.jna.platform.win32.Kernel32.GetLastError, com.sun.jna.platform.win32.Win32Exception.<init>, com.sun.jna.platform.win32.W32Service.<init>
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE, com.sun.jna.platform.win32.W32ServiceManager._handle, com.sun.jna.platform.win32.Kernel32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.jna.platform.win32.Winsvc$SC_HANDLE getHandle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.jna.platform.win32.W32ServiceManager._handle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
