package com.mojang.datafixers;

// Декомпилировано с демаппингом из: com/mojang/datafixers/DataFix.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class DataFix {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private final com.mojang.datafixers.schemas.Schema outputSchema;
    private final boolean changesType;
    private com.mojang.datafixers.TypeRewriteRule rule;

    // ========== МЕТОДЫ ==========

    public DataFix(com.mojang.datafixers.schemas.Schema arg0, boolean arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.mojang.datafixers.DataFix.outputSchema, com.mojang.datafixers.DataFix.changesType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.mojang.datafixers.TypeRewriteRule fixTypeEverywhere(java.lang.String arg0, com.mojang.datafixers.types.Type arg1, java.util.function.Function arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.BitSet.<init>, com.mojang.datafixers.DataFix.fixTypeEverywhere
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.mojang.datafixers.TypeRewriteRule convertUnchecked(java.lang.String arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.types.Type arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.BitSet.<init>, com.mojang.datafixers.DataFix.fixTypeEverywhere
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.mojang.datafixers.TypeRewriteRule writeAndRead(java.lang.String arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.types.Type arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.function.Function.identity, com.mojang.datafixers.DataFix.writeFixAndRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.mojang.datafixers.TypeRewriteRule writeFixAndRead(java.lang.String arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.types.Type arg2, java.util.function.Function arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.datafixers.DataFix.fixTypeEverywhere
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.mojang.datafixers.TypeRewriteRule fixTypeEverywhere(java.lang.String arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.types.Type arg2, java.util.function.Function arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.BitSet.<init>, com.mojang.datafixers.DataFix.fixTypeEverywhere
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.mojang.datafixers.TypeRewriteRule fixTypeEverywhere(java.lang.String arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.types.Type arg2, java.util.function.Function arg3, java.util.BitSet arg4) {
        // Байткод инструкций: 15
        // Вызовы методов: com.mojang.datafixers.DataFix$NamedFunctionWrapper.<init>, com.mojang.datafixers.View.create, com.mojang.datafixers.RewriteResult.create, com.mojang.datafixers.DataFix.fixTypeEverywhere
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.mojang.datafixers.TypeRewriteRule fixTypeEverywhereTyped(java.lang.String arg0, com.mojang.datafixers.types.Type arg1, java.util.function.Function arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.BitSet.<init>, com.mojang.datafixers.DataFix.fixTypeEverywhereTyped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.mojang.datafixers.TypeRewriteRule fixTypeEverywhereTyped(java.lang.String arg0, com.mojang.datafixers.types.Type arg1, java.util.function.Function arg2, java.util.BitSet arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.mojang.datafixers.DataFix.fixTypeEverywhereTyped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.mojang.datafixers.TypeRewriteRule fixTypeEverywhereTyped(java.lang.String arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.types.Type arg2, java.util.function.Function arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.BitSet.<init>, com.mojang.datafixers.DataFix.fixTypeEverywhereTyped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.mojang.datafixers.TypeRewriteRule fixTypeEverywhereTyped(java.lang.String arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.types.Type arg2, java.util.function.Function arg3, java.util.BitSet arg4) {
        // Байткод инструкций: 10
        // Вызовы методов: com.mojang.datafixers.DataFix.checked, com.mojang.datafixers.DataFix.fixTypeEverywhere
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.datafixers.RewriteResult checked(java.lang.String arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.types.Type arg2, java.util.function.Function arg3, java.util.BitSet arg4) {
        // Байткод инструкций: 15
        // Вызовы методов: com.mojang.datafixers.DataFix$NamedFunctionWrapper.<init>, com.mojang.datafixers.View.create, com.mojang.datafixers.RewriteResult.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.mojang.datafixers.TypeRewriteRule fixTypeEverywhere(com.mojang.datafixers.types.Type arg0, com.mojang.datafixers.RewriteResult arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.datafixers.TypeRewriteRule.ifSame, com.mojang.datafixers.TypeRewriteRule.everywhere, com.mojang.datafixers.TypeRewriteRule.checkOnce
        // Доступ к полям: com.mojang.datafixers.DataFixerUpper.OPTIMIZATION_RULE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void onFail(com.mojang.datafixers.types.Type arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "Not matched: ", " "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.apache.logging.log4j.Logger.info
        // Доступ к полям: com.mojang.datafixers.DataFix.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int getVersionKey() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.datafixers.DataFix.getOutputSchema, com.mojang.datafixers.schemas.Schema.getVersionKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.mojang.datafixers.TypeRewriteRule getRule() {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.datafixers.DataFix.makeRule
        // Доступ к полям: com.mojang.datafixers.DataFix.rule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract com.mojang.datafixers.TypeRewriteRule makeRule();

    protected com.mojang.datafixers.schemas.Schema getInputSchema() {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.datafixers.schemas.Schema.getParent, com.mojang.datafixers.DataFix.getOutputSchema
        // Доступ к полям: com.mojang.datafixers.DataFix.changesType, com.mojang.datafixers.DataFix.outputSchema
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.mojang.datafixers.schemas.Schema getOutputSchema() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.datafixers.DataFix.outputSchema
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.function.Function lambda$checked$4(java.util.function.Function arg0, com.mojang.datafixers.types.Type arg1, com.mojang.datafixers.types.Type arg2, com.mojang.serialization.DynamicOps arg3) {
        // Байткод инструкций: 6
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object lambda$null$3(java.util.function.Function arg0, com.mojang.datafixers.types.Type arg1, com.mojang.serialization.DynamicOps arg2, com.mojang.datafixers.types.Type arg3, java.lang.Object arg4) {
        // Байткод инструкций: 38
        // Строковые константы: "Dynamic type check failed: %s ..."
        // Вызовы методов: com.mojang.datafixers.Typed.<init>, java.util.function.Function.apply, com.mojang.datafixers.types.Type.equals, java.lang.String.format, java.lang.IllegalStateException.<init>
        // Доступ к полям: com.mojang.datafixers.Typed.type, com.mojang.datafixers.Typed.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.function.Function lambda$writeFixAndRead$2(com.mojang.datafixers.types.Type arg0, java.lang.String arg1, com.mojang.datafixers.types.Type arg2, java.util.function.Function arg3, com.mojang.serialization.DynamicOps arg4) {
        // Байткод инструкций: 7
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object lambda$null$1(com.mojang.datafixers.types.Type arg0, com.mojang.serialization.DynamicOps arg1, java.lang.String arg2, com.mojang.datafixers.types.Type arg3, java.util.function.Function arg4, java.lang.Object arg5) {
        // Байткод инструкций: 64
        // Строковые константы: "Could not write the object in ", "Could not read the new object ..."
        // Вызовы методов: com.mojang.datafixers.types.Type.writeDynamic, java.lang.Object.getClass, com.mojang.serialization.DataResult.resultOrPartial, java.util.Optional.isPresent, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.mojang.datafixers.DataFix.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.function.Function lambda$convertUnchecked$0(com.mojang.serialization.DynamicOps arg0) {
        // Байткод инструкций: 2
        // Вызовы методов: java.util.function.Function.identity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
