package com.mojang.datafixers;

// Декомпилировано с демаппингом из: com/mojang/datafixers/DataFixerBuilder.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class DataFixerBuilder {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private final int dataVersion;
    private final it.unimi.dsi.fastutil.ints.Int2ObjectSortedMap schemas;
    private final java.util.List globalList;
    private final it.unimi.dsi.fastutil.ints.IntSortedSet fixerVersions;

    // ========== МЕТОДЫ ==========

    public DataFixerBuilder(int arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.ints.Int2ObjectAVLTreeMap.<init>, com.google.common.collect.Lists.newArrayList, it.unimi.dsi.fastutil.ints.IntAVLTreeSet.<init>
        // Доступ к полям: com.mojang.datafixers.DataFixerBuilder.schemas, com.mojang.datafixers.DataFixerBuilder.globalList, com.mojang.datafixers.DataFixerBuilder.fixerVersions, com.mojang.datafixers.DataFixerBuilder.dataVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.datafixers.schemas.Schema addSchema(int arg0, java.util.function.BiFunction arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.datafixers.DataFixerBuilder.addSchema
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.schemas.Schema addSchema(int arg0, int arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 37
        // Вызовы методов: com.mojang.datafixers.DataFixUtils.makeKey, it.unimi.dsi.fastutil.ints.Int2ObjectSortedMap.isEmpty, com.mojang.datafixers.DataFixerUpper.getLowestSchemaSameVersion, it.unimi.dsi.fastutil.ints.Int2ObjectSortedMap.get, java.lang.Integer.valueOf
        // Доступ к полям: com.mojang.datafixers.DataFixerBuilder.schemas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addSchema(com.mojang.datafixers.schemas.Schema arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.schemas.Schema.getVersionKey, it.unimi.dsi.fastutil.ints.Int2ObjectSortedMap.put
        // Доступ к полям: com.mojang.datafixers.DataFixerBuilder.schemas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addFixer(com.mojang.datafixers.DataFix arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "Ignored fix registered for ver..."
        // Вызовы методов: com.mojang.datafixers.DataFix.getVersionKey, com.mojang.datafixers.DataFixUtils.getVersion, java.lang.Integer.valueOf, org.apache.logging.log4j.Logger.warn, java.util.List.add
        // Доступ к полям: com.mojang.datafixers.DataFixerBuilder.dataVersion, com.mojang.datafixers.DataFixerBuilder.LOGGER, com.mojang.datafixers.DataFixerBuilder.globalList, com.mojang.datafixers.DataFixerBuilder.fixerVersions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.datafixers.DataFixer build(java.util.concurrent.Executor arg0) {
        // Байткод инструкций: 65
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ObjectAVLTreeMap.<init>, java.util.ArrayList.<init>, it.unimi.dsi.fastutil.ints.IntAVLTreeSet.<init>, com.mojang.datafixers.DataFixerUpper.<init>, com.mojang.datafixers.DataFixerUpper.fixerVersions и другие...
        // Доступ к полям: com.mojang.datafixers.DataFixerBuilder.schemas, com.mojang.datafixers.DataFixerBuilder.globalList, com.mojang.datafixers.DataFixerBuilder.fixerVersions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Void lambda$build$2(java.lang.Throwable arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "Unable to build datafixers"
        // Вызовы методов: org.apache.logging.log4j.Logger.error, java.lang.Runtime.getRuntime, java.lang.Runtime.exit
        // Доступ к полям: com.mojang.datafixers.DataFixerBuilder.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$build$1(com.mojang.datafixers.schemas.Schema arg0, java.lang.String arg1, com.mojang.datafixers.DataFixerUpper arg2, int arg3) {
        // Байткод инструкций: 18
        // Вызовы методов: com.mojang.datafixers.schemas.Schema.getType, com.mojang.datafixers.DataFixUtils.getVersion, com.mojang.datafixers.DataFixerUpper.getRule, com.mojang.datafixers.types.Type.rewrite
        // Доступ к полям: com.mojang.datafixers.DataFixerBuilder.dataVersion, com.mojang.datafixers.DataFixerUpper.OPTIMIZATION_RULE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String lambda$null$0(java.lang.String arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
