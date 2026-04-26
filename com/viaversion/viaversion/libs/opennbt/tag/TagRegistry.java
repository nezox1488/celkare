package com.viaversion.viaversion.libs.opennbt.tag;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/opennbt/tag/TagRegistry.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class TagRegistry {

    // ========== ПОЛЯ ==========
    private static final int HIGHEST_ID = 12;
    private static final java.lang.Class[] idToTag;
    private static final java.util.function.Supplier[] instanceSuppliers;
    private static final com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap tagToId;

    // ========== МЕТОДЫ ==========

    public TagRegistry() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void register(int arg0, java.lang.Class arg1, java.util.function.Supplier arg2) throws com.viaversion.viaversion.libs.opennbt.tag.TagRegisterException {
        // Байткод инструкций: 65
        // Строковые константы: "Tag ID must be between 0 and 1...", "Tag ID "", "" is already in use." и еще 2
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.TagRegisterException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap.containsKey и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.TagRegistry.idToTag, com.viaversion.viaversion.libs.opennbt.tag.TagRegistry.tagToId, com.viaversion.viaversion.libs.opennbt.tag.TagRegistry.instanceSuppliers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void unregister(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.TagRegistry.getClassFor, com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap.removeInt
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.TagRegistry.tagToId, com.viaversion.viaversion.libs.opennbt.tag.TagRegistry.idToTag, com.viaversion.viaversion.libs.opennbt.tag.TagRegistry.instanceSuppliers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.Class getClassFor(int arg0) {
        // Байткод инструкций: 14
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.TagRegistry.idToTag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int getIdFor(java.lang.Class arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap.getInt
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.TagRegistry.tagToId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static com.viaversion.viaversion.libs.opennbt.tag.builtin.Tag createInstance(int arg0) throws com.viaversion.viaversion.libs.opennbt.tag.TagCreateException {
        // Байткод инструкций: 35
        // Строковые константы: "Could not find tag with ID "", ""."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.viaversion.viaversion.libs.opennbt.tag.TagCreateException.<init>, java.util.function.Supplier.get
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.TagRegistry.instanceSuppliers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
