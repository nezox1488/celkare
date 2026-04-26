package org.lwjgl.openal;

// Декомпилировано с демаппингом из: org/lwjgl/openal/ALC.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class ALC {

    // ========== ПОЛЯ ==========
    private static org.lwjgl.system.FunctionProviderLocal functionProvider;
    private static org.lwjgl.openal.ALCCapabilities icd;

    // ========== МЕТОДЫ ==========

    private ALC() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void create() {
        // Байткод инструкций: 26
        // Строковые константы: "openal", "OpenAL"
        // Вызовы методов: org.lwjgl.system.Platform.get, org.lwjgl.system.Platform.ordinal, java.lang.IllegalStateException.<init>, org.lwjgl.system.Platform.mapLibraryNameBundled, org.lwjgl.system.Configuration.get
        // Доступ к полям: org.lwjgl.openal.ALC$1.$SwitchMap$org$lwjgl$system$Platform, org.lwjgl.system.Configuration.OPENAL_LIBRARY_NAME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void create(java.lang.String arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.system.Library.loadNative, org.lwjgl.openal.ALC$SharedLibraryAL.<init>, org.lwjgl.openal.ALC.create, org.lwjgl.system.SharedLibrary.free
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void create(org.lwjgl.system.FunctionProviderLocal arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "ALC has already been created."
        // Вызовы методов: java.lang.IllegalStateException.<init>, java.util.Collections.emptySet, org.lwjgl.openal.ALCCapabilities.<init>, org.lwjgl.openal.AL.init
        // Доступ к полям: org.lwjgl.openal.ALC.functionProvider, org.lwjgl.openal.ALC.icd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void destroy() {
        // Байткод инструкций: 17
        // Вызовы методов: org.lwjgl.openal.AL.destroy, org.lwjgl.system.NativeResource.free
        // Доступ к полям: org.lwjgl.openal.ALC.functionProvider, org.lwjgl.openal.ALC.icd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.Object check(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "OpenAL library has not been lo..."
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.system.FunctionProviderLocal getFunctionProvider() {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.openal.ALC.check
        // Доступ к полям: org.lwjgl.openal.ALC.functionProvider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.lwjgl.openal.ALCCapabilities getICD() {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.openal.ALC.check
        // Доступ к полям: org.lwjgl.openal.ALC.icd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.openal.ALCCapabilities createCapabilities(long arg0) {
        // Байткод инструкций: 240
        // Строковые константы: "alcGetIntegerv", "alcGetString", "alcIsExtensionPresent" и еще 2
        // Вызовы методов: org.lwjgl.openal.ALC.getFunctionProvider, org.lwjgl.system.FunctionProviderLocal.getFunctionAddress, java.lang.IllegalStateException.<init>, org.lwjgl.system.MemoryStack.stackPush, org.lwjgl.system.MemoryStack.mallocInt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void $closeResource(java.lang.Throwable arg0, java.lang.AutoCloseable arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.AutoCloseable.close, java.lang.Throwable.addSuppressed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
