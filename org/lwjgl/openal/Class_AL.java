package org.lwjgl.openal;

// Декомпилировано с демаппингом из: org/lwjgl/openal/AL.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class AL {

    // ========== ПОЛЯ ==========
    private static org.lwjgl.system.FunctionProvider functionProvider;
    private static org.lwjgl.openal.ALCapabilities processCaps;
    private static final java.lang.ThreadLocal capabilitiesTLS;
    private static org.lwjgl.openal.AL$ICD icd;

    // ========== МЕТОДЫ ==========

    private AL() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void init() {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.openal.AL$1.<init>
        // Доступ к полям: org.lwjgl.openal.AL.functionProvider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void destroy() {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.openal.AL.setCurrentProcess
        // Доступ к полям: org.lwjgl.openal.AL.functionProvider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setCurrentProcess(org.lwjgl.openal.ALCapabilities arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.ThreadLocal.set, org.lwjgl.openal.AL$ICD.set
        // Доступ к полям: org.lwjgl.openal.AL.processCaps, org.lwjgl.openal.AL.capabilitiesTLS, org.lwjgl.openal.AL.icd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setCurrentThread(org.lwjgl.openal.ALCapabilities arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.ThreadLocal.set, org.lwjgl.openal.AL$ICD.set
        // Доступ к полям: org.lwjgl.openal.AL.capabilitiesTLS, org.lwjgl.openal.AL.icd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.lwjgl.openal.ALCapabilities getCapabilities() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.ThreadLocal.get, org.lwjgl.openal.AL.checkCapabilities
        // Доступ к полям: org.lwjgl.openal.AL.capabilitiesTLS, org.lwjgl.openal.AL.processCaps
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.lwjgl.openal.ALCapabilities checkCapabilities(org.lwjgl.openal.ALCapabilities arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "No ALCapabilities instance set..."
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.openal.ALCapabilities createCapabilities(org.lwjgl.openal.ALCCapabilities arg0) {
        // Байткод инструкций: 287
        // Строковые константы: "alGetString", "alGetError", "alIsExtensionPresent" и еще 4
        // Числовые константы: 45058, 45060
        // Вызовы методов: org.lwjgl.openal.ALC.check, org.lwjgl.system.FunctionProvider.getFunctionAddress, java.lang.IllegalStateException.<init>, org.lwjgl.system.JNI.invokeP, org.lwjgl.system.MemoryUtil.memASCIISafe и другие...
        // Доступ к полям: org.lwjgl.openal.AL.functionProvider, org.lwjgl.system.APIUtil$APIVersion.major, org.lwjgl.system.APIUtil$APIVersion.minor, org.lwjgl.openal.ALCCapabilities.ALC_EXT_EFX, org.lwjgl.openal.ALCCapabilities.ALC_EXT_thread_local_context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.lwjgl.openal.ALCapabilities getICD() {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.openal.AL$ICD.get, org.lwjgl.openal.ALC.check
        // Доступ к полям: org.lwjgl.openal.AL.icd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.lwjgl.openal.AL$ICD access$102(org.lwjgl.openal.AL$ICD arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.lwjgl.openal.AL.icd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
