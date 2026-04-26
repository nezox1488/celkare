package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/SetupApi$SP_DEVICE_INTERFACE_DATA.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class SetupApi$SP_DEVICE_INTERFACE_DATA extends com.sun.jna.Structure {

    // ========== ПОЛЯ ==========
    public int cbSize;
    public com.sun.jna.platform.win32.Guid$GUID InterfaceClassGuid;
    public int Flags;
    public com.sun.jna.Pointer Reserved;

    // ========== МЕТОДЫ ==========

    public SetupApi$SP_DEVICE_INTERFACE_DATA() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.jna.Structure.<init>, com.sun.jna.platform.win32.SetupApi$SP_DEVICE_INTERFACE_DATA.size
        // Доступ к полям: com.sun.jna.platform.win32.SetupApi$SP_DEVICE_INTERFACE_DATA.cbSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SetupApi$SP_DEVICE_INTERFACE_DATA(com.sun.jna.Pointer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.jna.Structure.<init>, com.sun.jna.platform.win32.SetupApi$SP_DEVICE_INTERFACE_DATA.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
