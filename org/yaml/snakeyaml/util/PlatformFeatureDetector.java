package org.yaml.snakeyaml.util;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/util/PlatformFeatureDetector.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class PlatformFeatureDetector {

    // ========== ПОЛЯ ==========
    private java.lang.Boolean isRunningOnAndroid;

    // ========== МЕТОДЫ ==========

    public PlatformFeatureDetector() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.yaml.snakeyaml.util.PlatformFeatureDetector.isRunningOnAndroid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isRunningOnAndroid() {
        // Байткод инструкций: 25
        // Строковые константы: "java.runtime.name", "Android Runtime"
        // Вызовы методов: java.lang.System.getProperty, java.lang.String.startsWith, java.lang.Boolean.valueOf, java.lang.Boolean.booleanValue
        // Доступ к полям: org.yaml.snakeyaml.util.PlatformFeatureDetector.isRunningOnAndroid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
