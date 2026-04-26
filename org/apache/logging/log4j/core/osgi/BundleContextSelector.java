package org.apache.logging.log4j.core.osgi;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/osgi/BundleContextSelector.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class BundleContextSelector extends org.apache.logging.log4j.core.selector.ClassLoaderContextSelector {

    // ========== МЕТОДЫ ==========

    public BundleContextSelector() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.selector.ClassLoaderContextSelector.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.LoggerContext getContext(java.lang.String arg0, java.lang.ClassLoader arg1, boolean arg2, java.net.URI arg3) {
        // Байткод инструкций: 49
        // Вызовы методов: java.lang.ThreadLocal.get, org.apache.logging.log4j.core.osgi.BundleContextSelector.getDefault, org.osgi.framework.BundleReference.getBundle, org.apache.logging.log4j.core.osgi.BundleContextSelector.locateContext, org.apache.logging.log4j.util.ReflectionUtil.getCallerClass
        // Доступ к полям: org.apache.logging.log4j.core.impl.ContextAnchor.THREAD_CONTEXT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.logging.log4j.core.LoggerContext locateContext(org.osgi.framework.Bundle arg0, java.net.URI arg1) {
        // Байткод инструкций: 106
        // Строковые константы: "No Bundle provided", "Setting bundle ({}) configurat...", "locateContext called with URI ..."
        // Вызовы методов: java.util.Objects.requireNonNull, org.osgi.framework.Bundle.getSymbolicName, java.util.concurrent.ConcurrentMap.get, org.apache.logging.log4j.core.LoggerContext.<init>, java.lang.ref.WeakReference.<init> и другие...
        // Доступ к полям: org.apache.logging.log4j.core.osgi.BundleContextSelector.CONTEXT_MAP, org.apache.logging.log4j.core.osgi.BundleContextSelector.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
