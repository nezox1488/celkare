package org.lwjgl.openal;

// Декомпилировано с демаппингом из: org/lwjgl/openal/ALC$SharedLibraryAL.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ALC$SharedLibraryAL extends org.lwjgl.system.SharedLibrary$Delegate implements org.lwjgl.system.FunctionProviderLocal {

    // ========== ПОЛЯ ==========
    private final long alcGetProcAddress;

    // ========== МЕТОДЫ ==========

    protected ALC$SharedLibraryAL(org.lwjgl.system.SharedLibrary arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "alcGetProcAddress", "A core ALC function is missing..."
        // Вызовы методов: org.lwjgl.system.SharedLibrary$Delegate.<init>, org.lwjgl.openal.ALC$SharedLibraryAL.getFunctionAddress, java.lang.RuntimeException.<init>
        // Доступ к полям: org.lwjgl.openal.ALC$SharedLibraryAL.alcGetProcAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getFunctionAddress(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 24
        // Строковые константы: "Failed to locate address for A..."
        // Вызовы методов: org.lwjgl.system.SharedLibrary.getFunctionAddress, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.lwjgl.system.MemoryUtil.memASCII, java.lang.StringBuilder.toString
        // Доступ к полям: org.lwjgl.openal.ALC$SharedLibraryAL.library, org.lwjgl.system.Checks.DEBUG_FUNCTIONS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getFunctionAddress(long arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 26
        // Строковые константы: "Failed to locate address for A..."
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.JNI.invokePPP, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.lwjgl.system.MemoryUtil.memASCII
        // Доступ к полям: org.lwjgl.openal.ALC$SharedLibraryAL.alcGetProcAddress, org.lwjgl.system.Checks.DEBUG_FUNCTIONS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
