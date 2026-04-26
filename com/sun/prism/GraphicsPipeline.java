package com.sun.prism;

// Декомпилировано с демаппингом из: com/sun/prism/GraphicsPipeline.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class GraphicsPipeline {

    // ========== ПОЛЯ ==========
    private com.sun.javafx.font.FontFactory fontFactory;
    private final java.util.Set disposeHooks;
    protected java.util.Map deviceDetails;
    private static com.sun.prism.GraphicsPipeline installedPipeline;

    // ========== МЕТОДЫ ==========

    public GraphicsPipeline() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, java.util.HashSet.<init>
        // Доступ к полям: com.sun.prism.GraphicsPipeline.disposeHooks, com.sun.prism.GraphicsPipeline.deviceDetails
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract boolean init();

    public void dispose() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.prism.GraphicsPipeline.notifyDisposeHooks
        // Доступ к полям: com.sun.prism.GraphicsPipeline.installedPipeline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addDisposeHook(java.lang.Runnable arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.Set.add
        // Доступ к полям: com.sun.prism.GraphicsPipeline.disposeHooks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void notifyDisposeHooks() {
        // Байткод инструкций: 43
        // Вызовы методов: java.util.ArrayList.<init>, java.util.Set.clear, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.sun.prism.GraphicsPipeline.disposeHooks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract int getAdapterOrdinal(com.sun.glass.ui.Screen arg0);

    public abstract com.sun.prism.ResourceFactory getResourceFactory(com.sun.glass.ui.Screen arg0);

    public abstract com.sun.prism.ResourceFactory getDefaultResourceFactory(java.util.List arg0);

    public abstract boolean is3DSupported();

    public boolean isMSAASupported() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract boolean isVsyncSupported();

    public abstract boolean supportsShaderType(com.sun.prism.GraphicsPipeline$ShaderType arg0);

    public abstract boolean supportsShaderModel(com.sun.prism.GraphicsPipeline$ShaderModel arg0);

    public boolean supportsShader(com.sun.prism.GraphicsPipeline$ShaderType arg0, com.sun.prism.GraphicsPipeline$ShaderModel arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.prism.GraphicsPipeline.supportsShaderType, com.sun.prism.GraphicsPipeline.supportsShaderModel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static com.sun.prism.ResourceFactory getDefaultResourceFactory() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.glass.ui.Screen.getScreens, com.sun.prism.GraphicsPipeline.getPipeline, com.sun.prism.GraphicsPipeline.getDefaultResourceFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.font.FontFactory getFontFactory() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.font.PrismFontFactory.getFontFactory
        // Доступ к полям: com.sun.prism.GraphicsPipeline.fontFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getDeviceDetails() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.GraphicsPipeline.deviceDetails
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void setDeviceDetails(java.util.Map arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.GraphicsPipeline.deviceDetails
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.sun.prism.GraphicsPipeline createPipeline() {
        // Байткод инструкций: 185
        // Строковые константы: "No Prism pipelines specified", "j2d", "WARNING: The prism-j2d pipelin..." и еще 9
        // Вызовы методов: java.util.List.isEmpty, java.io.PrintStream.println, java.lang.IllegalStateException.<init>, java.util.List.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.sun.prism.impl.PrismSettings.tryOrder, com.sun.prism.impl.PrismSettings.verbose, java.lang.System.out, com.sun.prism.GraphicsPipeline.installedPipeline, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.prism.GraphicsPipeline getPipeline() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.prism.GraphicsPipeline.installedPipeline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEffectSupported() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isUploading() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.prism.impl.PrismSettings.forceUploadingPainter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
