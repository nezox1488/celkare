package lombok.launch;

// Декомпилировано с демаппингом из: lombok/launch/AnnotationProcessorHider$AnnotationProcessor.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class AnnotationProcessorHider$AnnotationProcessor extends javax.annotation.processing.AbstractProcessor {

    // ========== ПОЛЯ ==========
    private final javax.annotation.processing.AbstractProcessor instance;

    // ========== МЕТОДЫ ==========

    public AnnotationProcessorHider$AnnotationProcessor() {
        // Байткод инструкций: 6
        // Вызовы методов: javax.annotation.processing.AbstractProcessor.<init>, lombok.launch.AnnotationProcessorHider$AnnotationProcessor.createWrappedInstance
        // Доступ к полям: lombok.launch.AnnotationProcessorHider$AnnotationProcessor.instance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set getSupportedOptions() {
        // Байткод инструкций: 4
        // Вызовы методов: javax.annotation.processing.AbstractProcessor.getSupportedOptions
        // Доступ к полям: lombok.launch.AnnotationProcessorHider$AnnotationProcessor.instance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set getSupportedAnnotationTypes() {
        // Байткод инструкций: 4
        // Вызовы методов: javax.annotation.processing.AbstractProcessor.getSupportedAnnotationTypes
        // Доступ к полям: lombok.launch.AnnotationProcessorHider$AnnotationProcessor.instance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.lang.model.SourceVersion getSupportedSourceVersion() {
        // Байткод инструкций: 4
        // Вызовы методов: javax.annotation.processing.AbstractProcessor.getSupportedSourceVersion
        // Доступ к полям: lombok.launch.AnnotationProcessorHider$AnnotationProcessor.instance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void init(javax.annotation.processing.ProcessingEnvironment arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: lombok.launch.AnnotationProcessorHider$AnnotationProcessor.disableJava9SillyWarning, javax.annotation.processing.AbstractProcessor.init
        // Доступ к полям: lombok.launch.AnnotationProcessorHider$AstModificationNotifierData.lombokInvoked, lombok.launch.AnnotationProcessorHider$AnnotationProcessor.instance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void disableJava9SillyWarning() {
        // Байткод инструкций: 33
        // Строковые константы: "theUnsafe", "jdk.internal.module.IllegalAcc...", "logger"
        // Вызовы методов: java.lang.Class.getDeclaredField, java.lang.reflect.Field.setAccessible, java.lang.reflect.Field.get, java.lang.Class.forName, sun.misc.Unsafe.staticFieldOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean process(java.util.Set arg0, javax.annotation.processing.RoundEnvironment arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: javax.annotation.processing.AbstractProcessor.process
        // Доступ к полям: lombok.launch.AnnotationProcessorHider$AnnotationProcessor.instance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Iterable getCompletions(javax.lang.model.element.Element arg0, javax.lang.model.element.AnnotationMirror arg1, javax.lang.model.element.ExecutableElement arg2, java.lang.String arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: javax.annotation.processing.AbstractProcessor.getCompletions
        // Доступ к полям: lombok.launch.AnnotationProcessorHider$AnnotationProcessor.instance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static javax.annotation.processing.AbstractProcessor createWrappedInstance() {
        // Байткод инструкций: 38
        // Строковые константы: "lombok.core.AnnotationProcesso..."
        // Вызовы методов: lombok.launch.Main.getShadowClassLoader, java.lang.ClassLoader.loadClass, java.lang.Class.getDeclaredConstructor, java.lang.reflect.Constructor.newInstance, java.lang.RuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
