package com.mojang.datafixers.schemas;

// Декомпилировано с демаппингом из: com/mojang/datafixers/schemas/Schema.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Schema {

    // ========== ПОЛЯ ==========
    protected final it.unimi.dsi.fastutil.objects.Object2IntMap RECURSIVE_TYPES;
    private final java.util.Map TYPE_TEMPLATES;
    private final java.util.Map TYPES;
    private final int versionKey;
    private final java.lang.String name;
    protected final com.mojang.datafixers.schemas.Schema parent;

    // ========== МЕТОДЫ ==========

    public Schema(int arg0, com.mojang.datafixers.schemas.Schema arg1) {
        // Байткод инструкций: 59
        // Строковые константы: "V", "", "."
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap.<init>, com.google.common.collect.Maps.newHashMap, com.mojang.datafixers.DataFixUtils.getSubVersion, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.mojang.datafixers.schemas.Schema.RECURSIVE_TYPES, com.mojang.datafixers.schemas.Schema.TYPE_TEMPLATES, com.mojang.datafixers.schemas.Schema.versionKey, com.mojang.datafixers.schemas.Schema.name, com.mojang.datafixers.schemas.Schema.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.Map buildTypes() {
        // Байткод инструкций: 96
        // Вызовы методов: com.google.common.collect.Maps.newHashMap, com.google.common.collect.Lists.newArrayList, it.unimi.dsi.fastutil.objects.Object2IntMap.object2IntEntrySet, it.unimi.dsi.fastutil.objects.ObjectSet.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.mojang.datafixers.schemas.Schema.RECURSIVE_TYPES, com.mojang.datafixers.schemas.Schema.name, com.mojang.datafixers.schemas.Schema.TYPE_TEMPLATES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set types() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.keySet
        // Доступ к полям: com.mojang.datafixers.schemas.Schema.TYPES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.types.Type getTypeRaw(com.mojang.datafixers.DSL$TypeReference arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.datafixers.DSL$TypeReference.typeName, java.util.Map.computeIfAbsent
        // Доступ к полям: com.mojang.datafixers.schemas.Schema.TYPES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.types.Type getType(com.mojang.datafixers.DSL$TypeReference arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.mojang.datafixers.DSL$TypeReference.typeName, java.util.Map.computeIfAbsent, com.mojang.datafixers.types.Type.findCheckedType, java.util.Optional.orElseThrow
        // Доступ к полям: com.mojang.datafixers.schemas.Schema.TYPES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.types.templates.TypeTemplate resolveTemplate(java.lang.String arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Map.getOrDefault, java.util.function.Supplier.get
        // Доступ к полям: com.mojang.datafixers.schemas.Schema.TYPE_TEMPLATES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.types.templates.TypeTemplate method10(java.lang.String arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Integer.valueOf, it.unimi.dsi.fastutil.objects.Object2IntMap.getOrDefault, java.lang.Integer.intValue, com.mojang.datafixers.DSL.id, com.mojang.datafixers.schemas.Schema.getTemplate
        // Доступ к полям: com.mojang.datafixers.schemas.Schema.RECURSIVE_TYPES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.mojang.datafixers.types.templates.TypeTemplate getTemplate(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.datafixers.schemas.Schema.resolveTemplate, com.mojang.datafixers.DSL.named
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.types.Type getChoiceType(com.mojang.datafixers.DSL$TypeReference arg0, java.lang.String arg1) {
        // Байткод инструкций: 33
        // Строковые константы: "Data fixer not registered for:...", " in "
        // Вызовы методов: com.mojang.datafixers.schemas.Schema.findChoiceType, com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType.types, java.util.Map.containsKey, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.types.templates.TaggedChoice$TaggedChoiceType findChoiceType(com.mojang.datafixers.DSL$TypeReference arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "id"
        // Вызовы методов: com.mojang.datafixers.schemas.Schema.getType, com.mojang.datafixers.types.Type.findChoiceType, java.util.Optional.orElseThrow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void registerTypes(com.mojang.datafixers.schemas.Schema arg0, java.util.Map arg1, java.util.Map arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.datafixers.schemas.Schema.registerTypes
        // Доступ к полям: com.mojang.datafixers.schemas.Schema.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map registerEntities(com.mojang.datafixers.schemas.Schema arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.datafixers.schemas.Schema.registerEntities
        // Доступ к полям: com.mojang.datafixers.schemas.Schema.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map registerBlockEntities(com.mojang.datafixers.schemas.Schema arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.mojang.datafixers.schemas.Schema.registerBlockEntities
        // Доступ к полям: com.mojang.datafixers.schemas.Schema.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void registerSimple(java.util.Map arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.datafixers.schemas.Schema.register
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void register(java.util.Map arg0, java.lang.String arg1, java.util.function.Function arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.schemas.Schema.register
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void register(java.util.Map arg0, java.lang.String arg1, java.util.function.Supplier arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerType(boolean arg0, com.mojang.datafixers.DSL$TypeReference arg1, java.util.function.Supplier arg2) {
        // Байткод инструкций: 26
        // Вызовы методов: com.mojang.datafixers.DSL$TypeReference.typeName, java.util.Map.put, it.unimi.dsi.fastutil.objects.Object2IntMap.containsKey, it.unimi.dsi.fastutil.objects.Object2IntMap.size, it.unimi.dsi.fastutil.objects.Object2IntMap.put
        // Доступ к полям: com.mojang.datafixers.schemas.Schema.TYPE_TEMPLATES, com.mojang.datafixers.schemas.Schema.RECURSIVE_TYPES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getVersionKey() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.datafixers.schemas.Schema.versionKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.mojang.datafixers.schemas.Schema getParent() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.datafixers.schemas.Schema.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.types.templates.TypeTemplate lambda$register$5(java.util.function.Function arg0, java.lang.String arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.function.Function.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.IllegalArgumentException lambda$findChoiceType$4() {
        // Байткод инструкций: 5
        // Строковые константы: "Not a choice type"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.types.templates.TypeTemplate lambda$resolveTemplate$3(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "Unknown type: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.IllegalStateException lambda$getType$2() {
        // Байткод инструкций: 5
        // Строковые константы: "Could not find choice type in ..."
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.types.Type lambda$getType$1(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 12
        // Строковые константы: "Unknown type: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.types.Type lambda$getTypeRaw$0(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 12
        // Строковые константы: "Unknown type: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
