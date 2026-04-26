package com.sun.prism.j2d;

// Декомпилировано с демаппингом из: com/sun/prism/j2d/J2DPipeline.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class J2DPipeline extends com.sun.prism.GraphicsPipeline {

    // ========== ПОЛЯ ==========
    private static com.sun.prism.j2d.J2DPipeline theInstance;
    private final java.util.HashMap factories;
    private com.sun.javafx.font.FontFactory j2DFontFactory;

    // ========== МЕТОДЫ ==========

    public boolean init() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private J2DPipeline() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.prism.GraphicsPipeline.<init>, java.util.HashMap.<init>
        // Доступ к полям: com.sun.prism.j2d.J2DPipeline.factories
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.sun.prism.j2d.J2DPipeline getInstance() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.prism.j2d.J2DPipeline.<init>
        // Доступ к полям: com.sun.prism.j2d.J2DPipeline.theInstance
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
        // Вызовы методов: com.sun.glass.ui.Screen.getAdapterOrdinal, java.lang.Integer.valueOf, java.util.HashMap.get, com.sun.prism.j2d.J2DResourceFactory.<init>, java.util.HashMap.put
        // Доступ к полям: com.sun.prism.j2d.J2DPipeline.factories
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.ResourceFactory getDefaultResourceFactory(java.util.List arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Screen.getMainScreen, com.sun.prism.j2d.J2DPipeline.getResourceFactory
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

    public com.sun.javafx.font.FontFactory getFontFactory() {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.prism.GraphicsPipeline.getFontFactory, com.sun.prism.j2d.J2DFontFactory.<init>
        // Доступ к полям: com.sun.prism.j2d.J2DPipeline.j2DFontFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isUploading() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
