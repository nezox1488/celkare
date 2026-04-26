package com.sun.scenario.effect.impl.sw.sse;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/impl/sw/sse/SSERendererDelegate.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class SSERendererDelegate implements com.sun.scenario.effect.impl.sw.RendererDelegate {

    // ========== МЕТОДЫ ==========

    public static native boolean isSupported();

    public SSERendererDelegate() {
        // Байткод инструкций: 11
        // Строковые константы: "required instruction set (SSE2..."
        // Вызовы методов: java.lang.Object.<init>, com.sun.scenario.effect.impl.sw.sse.SSERendererDelegate.isSupported, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.scenario.effect.Effect$AccelType getAccelType() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.scenario.effect.Effect$AccelType.SIMD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getPlatformPeerName(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object lambda$static$0() {
        // Байткод инструкций: 4
        // Строковые константы: "decora_sse"
        // Вызовы методов: com.sun.glass.utils.NativeLibLoader.loadLibrary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
