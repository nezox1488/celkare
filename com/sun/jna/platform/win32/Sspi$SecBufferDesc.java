package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/Sspi$SecBufferDesc.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class Sspi$SecBufferDesc extends com.sun.jna.Structure {

    // ========== ПОЛЯ ==========
    public com.sun.jna.NativeLong ulVersion;
    public com.sun.jna.NativeLong cBuffers;
    public com.sun.jna.platform.win32.Sspi$SecBuffer$ByReference[] pBuffers;

    // ========== МЕТОДЫ ==========

    public Sspi$SecBufferDesc() {
        // Байткод инструкций: 28
        // Вызовы методов: com.sun.jna.Structure.<init>, com.sun.jna.NativeLong.<init>, com.sun.jna.platform.win32.Sspi$SecBuffer$ByReference.<init>, com.sun.jna.platform.win32.Sspi$SecBuffer$ByReference.toArray, com.sun.jna.platform.win32.Sspi$SecBufferDesc.allocateMemory
        // Доступ к полям: com.sun.jna.platform.win32.Sspi$SecBufferDesc.ulVersion, com.sun.jna.platform.win32.Sspi$SecBufferDesc.cBuffers, com.sun.jna.platform.win32.Sspi$SecBufferDesc.pBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Sspi$SecBufferDesc(int arg0, byte[] arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: com.sun.jna.Structure.<init>, com.sun.jna.NativeLong.<init>, com.sun.jna.platform.win32.Sspi$SecBuffer$ByReference.<init>, com.sun.jna.platform.win32.Sspi$SecBuffer$ByReference.toArray, com.sun.jna.platform.win32.Sspi$SecBufferDesc.allocateMemory
        // Доступ к полям: com.sun.jna.platform.win32.Sspi$SecBufferDesc.ulVersion, com.sun.jna.platform.win32.Sspi$SecBufferDesc.cBuffers, com.sun.jna.platform.win32.Sspi$SecBufferDesc.pBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Sspi$SecBufferDesc(int arg0, int arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: com.sun.jna.Structure.<init>, com.sun.jna.NativeLong.<init>, com.sun.jna.platform.win32.Sspi$SecBuffer$ByReference.<init>, com.sun.jna.platform.win32.Sspi$SecBuffer$ByReference.toArray, com.sun.jna.platform.win32.Sspi$SecBufferDesc.allocateMemory
        // Доступ к полям: com.sun.jna.platform.win32.Sspi$SecBufferDesc.ulVersion, com.sun.jna.platform.win32.Sspi$SecBufferDesc.cBuffers, com.sun.jna.platform.win32.Sspi$SecBufferDesc.pBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte[] getBytes() {
        // Байткод инструкций: 30
        // Строковые константы: "pBuffers | cBuffers", "cBuffers > 1"
        // Вызовы методов: java.lang.RuntimeException.<init>, com.sun.jna.NativeLong.intValue, com.sun.jna.platform.win32.Sspi$SecBuffer$ByReference.getBytes
        // Доступ к полям: com.sun.jna.platform.win32.Sspi$SecBufferDesc.pBuffers, com.sun.jna.platform.win32.Sspi$SecBufferDesc.cBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
