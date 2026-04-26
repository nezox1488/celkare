package com.sun.prism.sw;

// Декомпилировано с демаппингом из: com/sun/prism/sw/SWPipeline.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class SWPipeline extends com.sun.prism.GraphicsPipeline {

    // ========== ПОЛЯ ==========
    private static com.sun.prism.sw.SWPipeline theInstance;
    private final java.util.HashMap factories;

    // ========== МЕТОДЫ ==========

    public boolean init() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private SWPipeline() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.prism.GraphicsPipeline.<init>, java.util.HashMap.<init>
        // Доступ к полям: com.sun.prism.sw.SWPipeline.factories
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.sun.prism.sw.SWPipeline getInstance() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.prism.sw.SWPipeline.<init>
        // Доступ к полям: com.sun.prism.sw.SWPipeline.theInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getAdapterOrdinal(com.sun.glass.ui.Screen arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Screen.getScreens, java.util.List.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.sun.prism.ResourceFactory getResourceFactory(com.sun.glass.ui.Screen arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: com.sun.glass.ui.Screen.getAdapterOrdinal, java.lang.Integer.valueOf, java.util.HashMap.get, com.sun.prism.sw.SWResourceFactory.<init>, java.util.HashMap.put
        // Доступ к полям: com.sun.prism.sw.SWPipeline.factories
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.ResourceFactory getDefaultResourceFactory(java.util.List arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Screen.getMainScreen, com.sun.prism.sw.SWPipeline.getResourceFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean is3DSupported() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isVsyncSupported() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean supportsShaderType(com.sun.prism.GraphicsPipeline$ShaderType arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean supportsShaderModel(com.sun.prism.GraphicsPipeline$ShaderModel arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void dispose() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.prism.GraphicsPipeline.dispose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isUploading() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.Object lambda$static$0() {
        // Байткод инструкций: 4
        // Строковые константы: "prism_sw"
        // Вызовы методов: com.sun.glass.utils.NativeLibLoader.loadLibrary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
