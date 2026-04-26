package org.apache.logging.log4j.core.config.plugins.processor;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/plugins/processor/PluginProcessor.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class PluginProcessor extends javax.annotation.processing.AbstractProcessor {

    // ========== ПОЛЯ ==========
    public static final java.lang.String PLUGIN_CACHE_FILE = "META-INF/org/apache/logging/log4j/core/config/plugins/Log4j2Plugins.dat";
    private final org.apache.logging.log4j.core.config.plugins.processor.PluginCache pluginCache;

    // ========== МЕТОДЫ ==========

    public PluginProcessor() {
        // Байткод инструкций: 8
        // Вызовы методов: javax.annotation.processing.AbstractProcessor.<init>, org.apache.logging.log4j.core.config.plugins.processor.PluginCache.<init>
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.processor.PluginProcessor.pluginCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javax.lang.model.SourceVersion getSupportedSourceVersion() {
        // Байткод инструкций: 2
        // Вызовы методов: javax.lang.model.SourceVersion.latest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean process(java.util.Set arg0, javax.annotation.processing.RoundEnvironment arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: javax.annotation.processing.RoundEnvironment.getElementsAnnotatedWith, java.util.Set.isEmpty, org.apache.logging.log4j.core.config.plugins.processor.PluginProcessor.collectPlugins, java.util.Set.size, java.util.Set.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void error(java.lang.CharSequence arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javax.annotation.processing.ProcessingEnvironment.getMessager, javax.annotation.processing.Messager.printMessage
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.processor.PluginProcessor.processingEnv, javax.tools.Diagnostic$Kind.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void collectPlugins(java.lang.Iterable arg0) {
        // Байткод инструкций: 82
        // Вызовы методов: javax.annotation.processing.ProcessingEnvironment.getElementUtils, org.apache.logging.log4j.core.config.plugins.processor.PluginProcessor$PluginElementVisitor.<init>, org.apache.logging.log4j.core.config.plugins.processor.PluginProcessor$PluginAliasesElementVisitor.<init>, java.lang.Iterable.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.processor.PluginProcessor.processingEnv, org.apache.logging.log4j.core.config.plugins.processor.PluginProcessor.pluginCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeCacheFile(javax.lang.model.element.Element[] arg0) throws java.io.IOException {
        // Байткод инструкций: 71
        // Строковые константы: "", "META-INF/org/apache/logging/lo..."
        // Вызовы методов: javax.annotation.processing.ProcessingEnvironment.getFiler, javax.annotation.processing.Filer.createResource, javax.tools.FileObject.openOutputStream, org.apache.logging.log4j.core.config.plugins.processor.PluginCache.writeCache, java.io.OutputStream.close и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.plugins.processor.PluginProcessor.processingEnv, javax.tools.StandardLocation.CLASS_OUTPUT, org.apache.logging.log4j.core.config.plugins.processor.PluginProcessor.pluginCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
