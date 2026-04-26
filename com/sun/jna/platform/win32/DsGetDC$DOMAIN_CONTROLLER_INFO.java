package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/DsGetDC$DOMAIN_CONTROLLER_INFO.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class DsGetDC$DOMAIN_CONTROLLER_INFO extends com.sun.jna.Structure {

    // ========== ПОЛЯ ==========
    public com.sun.jna.WString DomainControllerName;
    public com.sun.jna.WString DomainControllerAddress;
    public int DomainControllerAddressType;
    public com.sun.jna.platform.win32.Guid$GUID DomainGuid;
    public com.sun.jna.WString DomainName;
    public com.sun.jna.WString DnsForestName;
    public int Flags;
    public com.sun.jna.WString DcSiteName;
    public com.sun.jna.WString ClientSiteName;

    // ========== МЕТОДЫ ==========

    public DsGetDC$DOMAIN_CONTROLLER_INFO() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.Structure.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DsGetDC$DOMAIN_CONTROLLER_INFO(com.sun.jna.Pointer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.jna.Structure.<init>, com.sun.jna.platform.win32.DsGetDC$DOMAIN_CONTROLLER_INFO.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
