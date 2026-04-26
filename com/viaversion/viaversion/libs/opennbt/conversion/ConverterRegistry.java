package com.viaversion.viaversion.libs.opennbt.conversion;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/opennbt/conversion/ConverterRegistry.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ConverterRegistry {

    // ========== ПОЛЯ ==========
    private static final java.util.Map tagToConverter;
    private static final java.util.Map typeToConverter;

    // ========== МЕТОДЫ ==========

    public ConverterRegistry() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void register(java.lang.Class arg0, java.lang.Class arg1, com.viaversion.viaversion.libs.opennbt.conversion.TagConverter arg2) throws com.viaversion.viaversion.libs.opennbt.conversion.ConverterRegisterException {
        // Байткод инструкций: 51
        // Строковые константы: "Type conversion to tag ", " is already registered.", "Tag conversion to type " и еще 1
        // Вызовы методов: java.util.Map.containsKey, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Class.getName, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.conversion.ConverterRegistry.tagToConverter, com.viaversion.viaversion.libs.opennbt.conversion.ConverterRegistry.typeToConverter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void unregister(java.lang.Class arg0, java.lang.Class arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Map.remove
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.conversion.ConverterRegistry.tagToConverter, com.viaversion.viaversion.libs.opennbt.conversion.ConverterRegistry.typeToConverter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.Object convertToValue(com.viaversion.viaversion.libs.opennbt.tag.builtin.Tag arg0) throws com.viaversion.viaversion.libs.opennbt.conversion.ConversionException {
        // Байткод инструкций: 41
        // Строковые константы: "Tag type ", " has no converter."
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.Tag.getValue, java.lang.Object.getClass, java.util.Map.containsKey, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.conversion.ConverterRegistry.tagToConverter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.opennbt.tag.builtin.Tag convertToTag(java.lang.Object arg0) throws com.viaversion.viaversion.libs.opennbt.conversion.ConversionException {
        // Байткод инструкций: 66
        // Строковые константы: "Value type ", " has no converter."
        // Вызовы методов: java.lang.Object.getClass, java.util.Map.get, com.viaversion.viaversion.libs.opennbt.conversion.ConverterRegistry.getAllClasses, java.util.Set.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.conversion.ConverterRegistry.typeToConverter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Set getAllClasses(java.lang.Class arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.util.LinkedHashSet.<init>, java.util.Set.add, com.viaversion.viaversion.libs.opennbt.conversion.ConverterRegistry.getAllSuperInterfaces, java.util.Set.addAll, java.lang.Class.getSuperclass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Set getAllSuperInterfaces(java.lang.Class arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: java.util.HashSet.<init>, java.lang.Class.getInterfaces, java.util.Set.add, com.viaversion.viaversion.libs.opennbt.conversion.ConverterRegistry.getAllSuperInterfaces, java.util.Set.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
