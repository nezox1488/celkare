package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/NTSecApi$LSA_FOREST_TRUST_INFORMATION.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class NTSecApi$LSA_FOREST_TRUST_INFORMATION extends com.sun.jna.Structure {

    // ========== ПОЛЯ ==========
    public com.sun.jna.NativeLong RecordCount;
    public com.sun.jna.platform.win32.NTSecApi$PLSA_FOREST_TRUST_RECORD$ByReference Entries;

    // ========== МЕТОДЫ ==========

    public NTSecApi$LSA_FOREST_TRUST_INFORMATION() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.Structure.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.jna.platform.win32.NTSecApi$PLSA_FOREST_TRUST_RECORD[] getEntries() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.jna.NativeLong.intValue, com.sun.jna.platform.win32.NTSecApi$PLSA_FOREST_TRUST_RECORD$ByReference.toArray
        // Доступ к полям: com.sun.jna.platform.win32.NTSecApi$LSA_FOREST_TRUST_INFORMATION.Entries, com.sun.jna.platform.win32.NTSecApi$LSA_FOREST_TRUST_INFORMATION.RecordCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
