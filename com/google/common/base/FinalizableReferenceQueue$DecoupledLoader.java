package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/FinalizableReferenceQueue$DecoupledLoader.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class FinalizableReferenceQueue$DecoupledLoader implements com.google.common.base.FinalizableReferenceQueue$FinalizerLoader {

    // ========== ПОЛЯ ==========
    private static final java.lang.String LOADING_ERROR = "Could not load Finalizer in its own class loader. Loading Finalizer in the current class loader instead. As a result, you will not be able to garbage collect this class loader. To support reclaiming this class loader, either resolve the underlying issue, or move Guava to your system class path.";

    // ========== МЕТОДЫ ==========

    FinalizableReferenceQueue$DecoupledLoader() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Class loadFinalizer() {
        // Байткод инструкций: 20
        // Строковые константы: "com.google.common.base.interna...", "Could not load Finalizer in it..."
        // Вызовы методов: com.google.common.base.FinalizableReferenceQueue$DecoupledLoader.getBaseUrl, com.google.common.base.FinalizableReferenceQueue$DecoupledLoader.newLoader, java.lang.ClassLoader.loadClass, com.google.common.base.FinalizableReferenceQueue.access$000, java.util.logging.Logger.log
        // Доступ к полям: java.util.logging.Level.WARNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.net.URL getBaseUrl() throws java.io.IOException {
        // Байткод инструкций: 61
        // Строковые константы: "com.google.common.base.interna...", ".class", "Unsupported path style: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.String.replace, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.Object.getClass и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.net.URLClassLoader newLoader(java.net.URL arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.net.URLClassLoader.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
