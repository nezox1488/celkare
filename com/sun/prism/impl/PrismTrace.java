package com.sun.prism.impl;

// Декомпилировано с демаппингом из: com/sun/prism/impl/PrismTrace.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class PrismTrace {

    // ========== ПОЛЯ ==========
    private static final boolean enabled;
    private static java.util.Map texData;
    private static long texBytes;
    private static java.util.Map rttData;
    private static long rttBytes;

    // ========== МЕТОДЫ ==========

    private static java.lang.String summary(long arg0, long arg1, java.lang.String arg2) {
        // Байткод инструкций: 21
        // Строковые константы: "%s=%d@%,dKB"
        // Вызовы методов: java.lang.Long.valueOf, java.lang.String.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String summary(com.sun.prism.impl.PrismTrace$SummaryType arg0) {
        // Байткод инструкций: 37
        // Строковые константы: " tex", " rtt", " combined" и еще 1
        // Вызовы методов: com.sun.prism.impl.PrismTrace$SummaryType.ordinal, java.util.Map.size, com.sun.prism.impl.PrismTrace.summary
        // Доступ к полям: com.sun.prism.impl.PrismTrace$2.$SwitchMap$com$sun$prism$impl$PrismTrace$SummaryType, com.sun.prism.impl.PrismTrace.texData, com.sun.prism.impl.PrismTrace.texBytes, com.sun.prism.impl.PrismTrace.rttData, com.sun.prism.impl.PrismTrace.rttBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static long computeSize(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 15
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void textureCreated(long arg0, int arg1, int arg2, long arg3) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Long.valueOf, java.util.Map.put, com.sun.prism.impl.PrismTrace.summary, java.io.PrintStream.println
        // Доступ к полям: com.sun.prism.impl.PrismTrace.enabled, com.sun.prism.impl.PrismTrace.texData, com.sun.prism.impl.PrismTrace.texBytes, java.lang.System.out, com.sun.prism.impl.PrismTrace$SummaryType.TYPE_TEX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void textureCreated(long arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 32
        // Вызовы методов: com.sun.prism.impl.PrismTrace.computeSize, java.lang.Long.valueOf, java.util.Map.put, com.sun.prism.impl.PrismTrace.summary, java.io.PrintStream.println
        // Доступ к полям: com.sun.prism.impl.PrismTrace.enabled, com.sun.prism.impl.PrismTrace.texData, com.sun.prism.impl.PrismTrace.texBytes, java.lang.System.out, com.sun.prism.impl.PrismTrace$SummaryType.TYPE_TEX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void textureDisposed(long arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: java.lang.Long.valueOf, java.util.Map.remove, java.lang.InternalError.<init>, java.lang.Long.longValue, com.sun.prism.impl.PrismTrace.summary
        // Доступ к полям: com.sun.prism.impl.PrismTrace.enabled, com.sun.prism.impl.PrismTrace.texData, com.sun.prism.impl.PrismTrace.texBytes, java.lang.System.out, com.sun.prism.impl.PrismTrace$SummaryType.TYPE_TEX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void rttCreated(long arg0, int arg1, int arg2, long arg3) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Long.valueOf, java.util.Map.put, com.sun.prism.impl.PrismTrace.summary, java.io.PrintStream.println
        // Доступ к полям: com.sun.prism.impl.PrismTrace.enabled, com.sun.prism.impl.PrismTrace.rttData, com.sun.prism.impl.PrismTrace.rttBytes, java.lang.System.out, com.sun.prism.impl.PrismTrace$SummaryType.TYPE_RTT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void rttCreated(long arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 32
        // Вызовы методов: com.sun.prism.impl.PrismTrace.computeSize, java.lang.Long.valueOf, java.util.Map.put, com.sun.prism.impl.PrismTrace.summary, java.io.PrintStream.println
        // Доступ к полям: com.sun.prism.impl.PrismTrace.enabled, com.sun.prism.impl.PrismTrace.rttData, com.sun.prism.impl.PrismTrace.rttBytes, java.lang.System.out, com.sun.prism.impl.PrismTrace$SummaryType.TYPE_RTT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void rttDisposed(long arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: java.lang.Long.valueOf, java.util.Map.remove, java.lang.InternalError.<init>, java.lang.Long.longValue, com.sun.prism.impl.PrismTrace.summary
        // Доступ к полям: com.sun.prism.impl.PrismTrace.enabled, com.sun.prism.impl.PrismTrace.rttData, com.sun.prism.impl.PrismTrace.rttBytes, java.lang.System.out, com.sun.prism.impl.PrismTrace$SummaryType.TYPE_RTT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private PrismTrace() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
