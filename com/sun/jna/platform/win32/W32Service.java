package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/W32Service.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class W32Service {

    // ========== ПОЛЯ ==========
    com.sun.jna.platform.win32.Winsvc$SC_HANDLE _handle;

    // ========== МЕТОДЫ ==========

    public W32Service(com.sun.jna.platform.win32.Winsvc$SC_HANDLE arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.jna.platform.win32.W32Service._handle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.jna.platform.win32.Advapi32.CloseServiceHandle, com.sun.jna.platform.win32.Kernel32.GetLastError, com.sun.jna.platform.win32.Win32Exception.<init>
        // Доступ к полям: com.sun.jna.platform.win32.W32Service._handle, com.sun.jna.platform.win32.Advapi32.INSTANCE, com.sun.jna.platform.win32.Kernel32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.jna.platform.win32.Winsvc$SERVICE_STATUS_PROCESS queryStatus() {
        // Байткод инструкций: 38
        // Вызовы методов: com.sun.jna.ptr.IntByReference.<init>, com.sun.jna.platform.win32.Advapi32.QueryServiceStatusEx, com.sun.jna.ptr.IntByReference.getValue, com.sun.jna.platform.win32.Winsvc$SERVICE_STATUS_PROCESS.<init>, com.sun.jna.platform.win32.Winsvc$SERVICE_STATUS_PROCESS.size
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32.INSTANCE, com.sun.jna.platform.win32.W32Service._handle, com.sun.jna.platform.win32.Kernel32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void startService() {
        // Байткод инструкций: 37
        // Строковые константы: "Unable to start the service"
        // Вызовы методов: com.sun.jna.platform.win32.W32Service.waitForNonPendingState, com.sun.jna.platform.win32.W32Service.queryStatus, com.sun.jna.platform.win32.Advapi32.StartService, com.sun.jna.platform.win32.Kernel32.GetLastError, com.sun.jna.platform.win32.Win32Exception.<init>
        // Доступ к полям: com.sun.jna.platform.win32.Winsvc$SERVICE_STATUS_PROCESS.dwCurrentState, com.sun.jna.platform.win32.Advapi32.INSTANCE, com.sun.jna.platform.win32.W32Service._handle, com.sun.jna.platform.win32.Kernel32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void stopService() {
        // Байткод инструкций: 39
        // Строковые константы: "Unable to stop the service"
        // Вызовы методов: com.sun.jna.platform.win32.W32Service.waitForNonPendingState, com.sun.jna.platform.win32.W32Service.queryStatus, com.sun.jna.platform.win32.Winsvc$SERVICE_STATUS.<init>, com.sun.jna.platform.win32.Advapi32.ControlService, com.sun.jna.platform.win32.Kernel32.GetLastError
        // Доступ к полям: com.sun.jna.platform.win32.Winsvc$SERVICE_STATUS_PROCESS.dwCurrentState, com.sun.jna.platform.win32.Advapi32.INSTANCE, com.sun.jna.platform.win32.W32Service._handle, com.sun.jna.platform.win32.Kernel32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void continueService() {
        // Байткод инструкций: 39
        // Строковые константы: "Unable to continue the service"
        // Вызовы методов: com.sun.jna.platform.win32.W32Service.waitForNonPendingState, com.sun.jna.platform.win32.W32Service.queryStatus, com.sun.jna.platform.win32.Winsvc$SERVICE_STATUS.<init>, com.sun.jna.platform.win32.Advapi32.ControlService, com.sun.jna.platform.win32.Kernel32.GetLastError
        // Доступ к полям: com.sun.jna.platform.win32.Winsvc$SERVICE_STATUS_PROCESS.dwCurrentState, com.sun.jna.platform.win32.Advapi32.INSTANCE, com.sun.jna.platform.win32.W32Service._handle, com.sun.jna.platform.win32.Kernel32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void pauseService() {
        // Байткод инструкций: 39
        // Строковые константы: "Unable to pause the service"
        // Вызовы методов: com.sun.jna.platform.win32.W32Service.waitForNonPendingState, com.sun.jna.platform.win32.W32Service.queryStatus, com.sun.jna.platform.win32.Winsvc$SERVICE_STATUS.<init>, com.sun.jna.platform.win32.Advapi32.ControlService, com.sun.jna.platform.win32.Kernel32.GetLastError
        // Доступ к полям: com.sun.jna.platform.win32.Winsvc$SERVICE_STATUS_PROCESS.dwCurrentState, com.sun.jna.platform.win32.Advapi32.INSTANCE, com.sun.jna.platform.win32.W32Service._handle, com.sun.jna.platform.win32.Kernel32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void waitForNonPendingState() {
        // Байткод инструкций: 76
        // Строковые константы: "Timeout waiting for service to..."
        // Вызовы методов: com.sun.jna.platform.win32.W32Service.queryStatus, com.sun.jna.platform.win32.Kernel32.GetTickCount, com.sun.jna.platform.win32.W32Service.isPendingState, java.lang.RuntimeException.<init>, java.lang.Thread.sleep и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Winsvc$SERVICE_STATUS_PROCESS.dwCheckPoint, com.sun.jna.platform.win32.Kernel32.INSTANCE, com.sun.jna.platform.win32.Winsvc$SERVICE_STATUS_PROCESS.dwCurrentState, com.sun.jna.platform.win32.Winsvc$SERVICE_STATUS_PROCESS.dwWaitHint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isPendingState(int arg0) {
        // Байткод инструкций: 8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.jna.platform.win32.Winsvc$SC_HANDLE getHandle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.jna.platform.win32.W32Service._handle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
