package org.lwjgl.openal;

// Декомпилировано с демаппингом из: org/lwjgl/openal/SOFTDeferredUpdates.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class SOFTDeferredUpdates {

    // ========== ПОЛЯ ==========
    public static final int AL_DEFERRED_UPDATES_SOFT = 49154;

    // ========== МЕТОДЫ ==========

    protected SOFTDeferredUpdates() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.openal.ALCapabilities arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alDeferUpdatesSOFT, org.lwjgl.openal.ALCapabilities.alProcessUpdatesSOFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void alDeferUpdatesSOFT() {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokeV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alDeferUpdatesSOFT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void alProcessUpdatesSOFT() {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.openal.AL.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokeV
        // Доступ к полям: org.lwjgl.openal.ALCapabilities.alProcessUpdatesSOFT, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
