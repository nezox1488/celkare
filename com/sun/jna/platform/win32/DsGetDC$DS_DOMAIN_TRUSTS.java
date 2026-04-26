package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/DsGetDC$DS_DOMAIN_TRUSTS.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class DsGetDC$DS_DOMAIN_TRUSTS extends com.sun.jna.Structure {

    // ========== ПОЛЯ ==========
    public com.sun.jna.WString NetbiosDomainName;
    public com.sun.jna.WString DnsDomainName;
    public com.sun.jna.NativeLong Flags;
    public com.sun.jna.NativeLong ParentIndex;
    public com.sun.jna.NativeLong TrustType;
    public com.sun.jna.NativeLong TrustAttributes;
    public com.sun.jna.platform.win32.WinNT$PSID$ByReference DomainSid;
    public com.sun.jna.platform.win32.Guid$GUID DomainGuid;

    // ========== МЕТОДЫ ==========

    public DsGetDC$DS_DOMAIN_TRUSTS() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.Structure.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
