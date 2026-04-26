package org.lwjgl.openal;

// Декомпилировано с демаппингом из: org/lwjgl/openal/EXTThreadLocalContext.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class EXTThreadLocalContext {

    // ========== МЕТОДЫ ==========

    protected EXTThreadLocalContext() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isAvailable(org.lwjgl.openal.ALCCapabilities arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.checkFunctions
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcSetThreadContext, org.lwjgl.openal.ALCCapabilities.alcGetThreadContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean alcSetThreadContext(long arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.openal.ALC.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokePZ
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcSetThreadContext, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static long alcGetThreadContext() {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.openal.ALC.getICD, org.lwjgl.system.Checks.check, org.lwjgl.system.JNI.invokeP
        // Доступ к полям: org.lwjgl.openal.ALCCapabilities.alcGetThreadContext, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
