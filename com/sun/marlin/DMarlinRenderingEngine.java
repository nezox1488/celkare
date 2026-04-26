package com.sun.marlin;

// Декомпилировано с демаппингом из: com/sun/marlin/DMarlinRenderingEngine.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class DMarlinRenderingEngine implements com.sun.marlin.MarlinConst {

    // ========== ПОЛЯ ==========
    private static final boolean USE_THREAD_LOCAL;
    static final int REF_TYPE;
    private static final com.sun.util.reentrant.ReentrantContextProvider RDR_CTX_PROVIDER;
    private static boolean SETTINGS_LOGGED;

    // ========== МЕТОДЫ ==========

    private DMarlinRenderingEngine() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void logSettings(java.lang.String arg0) {
        // Байткод инструкций: 151
        // Строковые константы: "hard", "soft", "weak" и еще 7
        // Вызовы методов: com.sun.marlin.MarlinUtils.logInfo, com.sun.marlin.Version.getVersion, com.sun.marlin.MarlinProperties.isProfileQuality, com.sun.marlin.MarlinProperties.isForceRLE, com.sun.marlin.MarlinProperties.isForceNoRLE и другие...
        // Доступ к полям: com.sun.marlin.DMarlinRenderingEngine.SETTINGS_LOGGED, com.sun.marlin.DMarlinRenderingEngine.REF_TYPE, com.sun.marlin.DMarlinRenderingEngine.USE_THREAD_LOCAL, com.sun.marlin.MarlinConst.INITIAL_EDGES_COUNT, com.sun.marlin.MarlinConst.INITIAL_PIXEL_WIDTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.sun.marlin.RendererContext getRendererContext() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.util.reentrant.ReentrantContextProvider.acquire
        // Доступ к полям: com.sun.marlin.DMarlinRenderingEngine.RDR_CTX_PROVIDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void returnRendererContext(com.sun.marlin.RendererContext arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.marlin.RendererContext.dispose, com.sun.util.reentrant.ReentrantContextProvider.release
        // Доступ к полям: com.sun.marlin.DMarlinRenderingEngine.RDR_CTX_PROVIDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String lambda$static$0() {
        // Байткод инструкций: 11
        // Строковые константы: "prism.marlin.useRef", "soft"
        // Вызовы методов: java.lang.System.getProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
