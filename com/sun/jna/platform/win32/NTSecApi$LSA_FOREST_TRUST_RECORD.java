package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/NTSecApi$LSA_FOREST_TRUST_RECORD.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class NTSecApi$LSA_FOREST_TRUST_RECORD extends com.sun.jna.Structure {

    // ========== ПОЛЯ ==========
    public com.sun.jna.NativeLong Flags;
    public int ForestTrustType;
    public com.sun.jna.platform.win32.WinNT$LARGE_INTEGER Time;
    public com.sun.jna.platform.win32.NTSecApi$LSA_FOREST_TRUST_RECORD$UNION field63;

    // ========== МЕТОДЫ ==========

    public NTSecApi$LSA_FOREST_TRUST_RECORD() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.Structure.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void read() {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.jna.Structure.read, com.sun.jna.platform.win32.NTSecApi$LSA_FOREST_TRUST_RECORD$UNION.setType, com.sun.jna.platform.win32.NTSecApi$LSA_FOREST_TRUST_RECORD$UNION.read
        // Доступ к полям: com.sun.jna.platform.win32.NTSecApi$LSA_FOREST_TRUST_RECORD.ForestTrustType, com.sun.jna.platform.win32.NTSecApi$LSA_FOREST_TRUST_RECORD.u
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
