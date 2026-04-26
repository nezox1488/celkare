package lombok.javac.apt;

// Декомпилировано с демаппингом из: lombok/javac/apt/Processor.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Processor extends javax.annotation.processing.AbstractProcessor {

    // ========== МЕТОДЫ ==========

    public Processor() {
        // Байткод инструкций: 3
        // Вызовы методов: javax.annotation.processing.AbstractProcessor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void init(javax.annotation.processing.ProcessingEnvironment arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "lombok.disable", "Wrong usage of 'lombok.javac.a..."
        // Вызовы методов: javax.annotation.processing.AbstractProcessor.init, java.lang.System.getProperty, javax.annotation.processing.ProcessingEnvironment.getMessager, java.lang.StringBuilder.<init>, lombok.javac.apt.Processor.report
        // Доступ к полям: javax.tools.Diagnostic$Kind.WARNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String report(javax.annotation.processing.ProcessingEnvironment arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "Report:\n\n"
        // Вызовы методов: lombok.javac.apt.Processor.collectData, lombok.javac.apt.Processor.writeFile, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String writeFile(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Строковые константы: "lombok-processor-report-", ".txt", "Report written to '" и еще 1
        // Вызовы методов: java.io.File.createTempFile, java.io.FileOutputStream.<init>, java.io.OutputStreamWriter.<init>, java.io.OutputStreamWriter.write, java.io.OutputStreamWriter.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String collectData(javax.annotation.processing.ProcessingEnvironment arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "Problem report for usages of '..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, lombok.javac.apt.Processor.listOptions, javax.annotation.processing.ProcessingEnvironment.getFiler, lombok.javac.apt.Processor.findServices
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void listOptions(java.lang.StringBuilder arg0, javax.annotation.processing.ProcessingEnvironment arg1) {
        // Байткод инструкций: 81
        // Строковые константы: "values", "Options: empty\n\n", "Compiler Options:\n" и еще 5
        // Вызовы методов: com.sun.tools.javac.processing.JavacProcessingEnvironment.getContext, com.sun.tools.javac.util.Options.instance, lombok.permit.Permit.getField, java.lang.reflect.Field.get, java.util.Map.isEmpty и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void findServices(java.lang.StringBuilder arg0, javax.annotation.processing.Filer arg1) {
        // Байткод инструкций: 150
        // Строковые константы: "fileManager", "META-INF/services/javax.annota...", "No processors discovered\n\n" и еще 13
        // Вызовы методов: lombok.permit.Permit.getField, java.lang.reflect.Field.get, javax.tools.JavaFileManager.hasLocation, javax.tools.JavaFileManager.getClassLoader, java.lang.ClassLoader.getResources и другие...
        // Доступ к полям: javax.tools.StandardLocation.ANNOTATION_PROCESSOR_PATH, javax.tools.StandardLocation.CLASS_PATH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addStacktrace(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 49
        // Строковые константы: "Called from\n", "lombok.javac.apt.Processor", "- " и еще 3
        // Вызовы методов: java.lang.Thread.currentThread, java.lang.Thread.getStackTrace, java.lang.StringBuilder.append, java.lang.StackTraceElement.getClassName, java.lang.String.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void listProperties(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 54
        // Строковые константы: "Properties: \n", "user.", "- " и еще 3
        // Вызовы методов: java.lang.System.getProperties, java.util.Properties.stringPropertyNames, java.util.ArrayList.<init>, java.util.Collections.sort, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void string(java.lang.StringBuilder arg0, java.lang.String arg1) {
        // Байткод инструкций: 34
        // Строковые константы: "null", """, """
        // Вызовы методов: java.lang.StringBuilder.append, java.lang.String.charAt, lombok.javac.apt.Processor.escape, java.lang.String.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String escape(char arg0) {
        // Байткод инструкций: 44
        // Строковые константы: "\b", "\f", "\n" и еще 6
        // Вызовы методов: java.lang.Integer.valueOf, java.lang.String.format, java.lang.String.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.lang.model.SourceVersion getSupportedSourceVersion() {
        // Байткод инструкций: 2
        // Вызовы методов: javax.lang.model.SourceVersion.latest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean process(java.util.Set arg0, javax.annotation.processing.RoundEnvironment arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
