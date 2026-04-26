package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/Sspi$SecBuffer.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class Sspi$SecBuffer extends com.sun.jna.Structure {

    // ========== ПОЛЯ ==========
    public com.sun.jna.NativeLong cbBuffer;
    public com.sun.jna.NativeLong BufferType;
    public com.sun.jna.Pointer pvBuffer;

    // ========== МЕТОДЫ ==========

    public Sspi$SecBuffer() {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.jna.Structure.<init>, com.sun.jna.NativeLong.<init>
        // Доступ к полям: com.sun.jna.platform.win32.Sspi$SecBuffer.cbBuffer, com.sun.jna.platform.win32.Sspi$SecBuffer.pvBuffer, com.sun.jna.platform.win32.Sspi$SecBuffer.BufferType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Sspi$SecBuffer(int arg0, int arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: com.sun.jna.Structure.<init>, com.sun.jna.NativeLong.<init>, com.sun.jna.Memory.<init>, com.sun.jna.platform.win32.Sspi$SecBuffer.allocateMemory
        // Доступ к полям: com.sun.jna.platform.win32.Sspi$SecBuffer.cbBuffer, com.sun.jna.platform.win32.Sspi$SecBuffer.pvBuffer, com.sun.jna.platform.win32.Sspi$SecBuffer.BufferType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Sspi$SecBuffer(int arg0, byte[] arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: com.sun.jna.Structure.<init>, com.sun.jna.NativeLong.<init>, com.sun.jna.Memory.<init>, com.sun.jna.Pointer.write, com.sun.jna.platform.win32.Sspi$SecBuffer.allocateMemory
        // Доступ к полям: com.sun.jna.platform.win32.Sspi$SecBuffer.cbBuffer, com.sun.jna.platform.win32.Sspi$SecBuffer.pvBuffer, com.sun.jna.platform.win32.Sspi$SecBuffer.BufferType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte[] getBytes() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.jna.NativeLong.intValue, com.sun.jna.Pointer.getByteArray
        // Доступ к полям: com.sun.jna.platform.win32.Sspi$SecBuffer.pvBuffer, com.sun.jna.platform.win32.Sspi$SecBuffer.cbBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
