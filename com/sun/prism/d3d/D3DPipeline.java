package com.sun.prism.d3d;

// Декомпилировано с демаппингом из: com/sun/prism/d3d/D3DPipeline.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class D3DPipeline extends com.sun.prism.GraphicsPipeline {

    // ========== ПОЛЯ ==========
    private static final boolean d3dEnabled;
    private static final java.lang.Thread creator;
    private static com.sun.prism.d3d.D3DPipeline theInstance;
    private static com.sun.prism.d3d.D3DResourceFactory[] factories;
    private static boolean d3dInitialized;
    com.sun.prism.d3d.D3DResourceFactory _default;
    private int maxSamples;

    // ========== МЕТОДЫ ==========

    public static com.sun.prism.d3d.D3DPipeline getInstance() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.prism.d3d.D3DPipeline.theInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isDriverWarning(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Строковые константы: "driver version"
        // Вызовы методов: java.lang.String.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void printDriverWarning(com.sun.prism.d3d.D3DDriverInformation arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.prism.d3d.D3DPipeline.isDriverWarning, java.io.PrintStream.println
        // Доступ к полям: com.sun.prism.d3d.D3DDriverInformation.warningMessage, com.sun.prism.impl.PrismSettings.verbose, java.lang.System.out, com.sun.prism.d3d.D3DDriverInformation.deviceDescription, com.sun.prism.d3d.D3DDriverInformation.deviceName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void printDriverWarning(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.prism.d3d.D3DDriverInformation.<init>, com.sun.prism.d3d.D3DPipeline.nGetDriverInformation, com.sun.prism.d3d.D3DPipeline.printDriverWarning
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void printDriverInformation(int arg0) {
        // Байткод инструкций: 65
        // Строковые константы: "OS Information:", "D3D Driver Information:"
        // Вызовы методов: com.sun.prism.d3d.D3DDriverInformation.<init>, com.sun.prism.d3d.D3DPipeline.nGetDriverInformation, java.io.PrintStream.println, com.sun.prism.d3d.D3DDriverInformation.getOsVersion, com.sun.prism.d3d.D3DDriverInformation.getDriverVersion и другие...
        // Доступ к полям: java.lang.System.out, com.sun.prism.d3d.D3DDriverInformation.osBuildNumber, com.sun.prism.d3d.D3DDriverInformation.deviceDescription, com.sun.prism.d3d.D3DDriverInformation.deviceName, com.sun.prism.d3d.D3DDriverInformation.driverName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void printDriverWarnings() {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.prism.d3d.D3DDriverInformation.<init>, com.sun.prism.d3d.D3DPipeline.nGetDriverInformation, com.sun.prism.d3d.D3DPipeline.printDriverWarning
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private D3DPipeline() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.prism.GraphicsPipeline.<init>
        // Доступ к полям: com.sun.prism.d3d.D3DPipeline.maxSamples
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean init() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.prism.d3d.D3DPipeline.d3dEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static native boolean nInit(java.lang.Class arg0, boolean arg1);

    private static native java.lang.String nGetErrorMessage();

    private static native void nDispose(boolean arg0);

    private static native int nGetAdapterOrdinal(long arg0);

    private static native int nGetAdapterCount();

    private static native com.sun.prism.d3d.D3DDriverInformation nGetDriverInformation(int arg0, com.sun.prism.d3d.D3DDriverInformation arg1);

    private static native int nGetMaxSampleSupport(int arg0);

    private void reset(boolean arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: java.lang.Thread.currentThread, java.lang.Thread.getName, java.lang.IllegalStateException.<init>, com.sun.prism.d3d.D3DResourceFactory.dispose, com.sun.prism.d3d.D3DPipeline.nDispose
        // Доступ к полям: com.sun.prism.d3d.D3DPipeline.d3dInitialized, com.sun.prism.d3d.D3DPipeline.creator, com.sun.prism.d3d.D3DPipeline.factories, com.sun.prism.d3d.D3DPipeline._default
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void reinitialize() {
        // Байткод инструкций: 25
        // Строковые константы: "D3DPipeline: reinitialize afte..."
        // Вызовы методов: java.io.PrintStream.println, com.sun.prism.d3d.D3DPipeline.reset, com.sun.prism.d3d.D3DPipeline.nInit, com.sun.prism.d3d.D3DPipeline.nDispose, com.sun.prism.d3d.D3DPipeline.nGetAdapterCount
        // Доступ к полям: com.sun.prism.impl.PrismSettings.verbose, java.lang.System.err, com.sun.prism.d3d.D3DPipeline.d3dInitialized, com.sun.prism.d3d.D3DPipeline.factories
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void dispose() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.d3d.D3DPipeline.reset, com.sun.prism.GraphicsPipeline.dispose
        // Доступ к полям: com.sun.prism.d3d.D3DPipeline.theInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.sun.prism.d3d.D3DResourceFactory createResourceFactory(int arg0, com.sun.glass.ui.Screen arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.prism.d3d.D3DResourceFactory.nGetContext, com.sun.prism.d3d.D3DResourceFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.sun.prism.d3d.D3DResourceFactory getD3DResourceFactory(int arg0, com.sun.glass.ui.Screen arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.prism.d3d.D3DPipeline.createResourceFactory
        // Доступ к полям: com.sun.prism.d3d.D3DPipeline.factories
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.sun.glass.ui.Screen getScreenForAdapter(java.util.List arg0, int arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.glass.ui.Screen.getAdapterOrdinal, com.sun.glass.ui.Screen.getMainScreen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getAdapterOrdinal(com.sun.glass.ui.Screen arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Screen.getNativeScreen, com.sun.prism.d3d.D3DPipeline.nGetAdapterOrdinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static com.sun.prism.d3d.D3DResourceFactory findDefaultResourceFactory(java.util.List arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: com.sun.prism.d3d.D3DPipeline.getInstance, com.sun.prism.d3d.D3DPipeline.reinitialize, com.sun.prism.d3d.D3DPipeline.nGetAdapterCount, com.sun.prism.d3d.D3DPipeline.getScreenForAdapter, com.sun.prism.d3d.D3DPipeline.getD3DResourceFactory
        // Доступ к полям: com.sun.prism.d3d.D3DPipeline.d3dInitialized, com.sun.prism.impl.PrismSettings.verbose, com.sun.prism.impl.PrismSettings.disableBadDriverWarning
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.ResourceFactory getDefaultResourceFactory(java.util.List arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.prism.d3d.D3DPipeline.findDefaultResourceFactory
        // Доступ к полям: com.sun.prism.d3d.D3DPipeline._default
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.ResourceFactory getResourceFactory(com.sun.glass.ui.Screen arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.Screen.getAdapterOrdinal, com.sun.prism.d3d.D3DPipeline.getD3DResourceFactory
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

    int getMaxSamples() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.d3d.D3DPipeline.isMSAASupported
        // Доступ к полям: com.sun.prism.d3d.D3DPipeline.maxSamples
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isMSAASupported() {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.prism.d3d.D3DPipeline.nGetMaxSampleSupport
        // Доступ к полям: com.sun.prism.d3d.D3DPipeline.maxSamples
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
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.prism.GraphicsPipeline$ShaderType.ordinal
        // Доступ к полям: com.sun.prism.d3d.D3DPipeline$1.$SwitchMap$com$sun$prism$GraphicsPipeline$ShaderType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean supportsShaderModel(com.sun.prism.GraphicsPipeline$ShaderModel arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.prism.GraphicsPipeline$ShaderModel.ordinal
        // Доступ к полям: com.sun.prism.d3d.D3DPipeline$1.$SwitchMap$com$sun$prism$GraphicsPipeline$ShaderModel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.Boolean lambda$static$0() {
        // Байткод инструкций: 19
        // Строковые константы: "Loading D3D native library ...", "prism_d3d", "	succeeded."
        // Вызовы методов: java.io.PrintStream.println, com.sun.glass.utils.NativeLibLoader.loadLibrary, com.sun.prism.d3d.D3DPipeline.nInit, java.lang.Boolean.valueOf
        // Доступ к полям: com.sun.prism.impl.PrismSettings.verbose, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
