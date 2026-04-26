package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/MessagePatternUtil.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class MessagePatternUtil {

    // ========== МЕТОДЫ ==========

    private MessagePatternUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.text.MessagePatternUtil$MessageNode buildMessageNode(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.MessagePattern.<init>, com.ibm.icu.text.MessagePatternUtil.buildMessageNode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.MessagePatternUtil$MessageNode buildMessageNode(com.ibm.icu.text.MessagePattern arg0) {
        // Байткод инструкций: 29
        // Строковые константы: "The MessagePattern is empty", "The MessagePattern does not re..."
        // Вызовы методов: com.ibm.icu.text.MessagePattern.countParts, java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.MessagePattern.getPartType, com.ibm.icu.text.MessagePatternUtil.buildMessageNode
        // Доступ к полям: com.ibm.icu.text.MessagePattern$Part$Type.MSG_START
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.text.MessagePatternUtil$MessageNode buildMessageNode(com.ibm.icu.text.MessagePattern arg0, int arg1, int arg2) {
        // Байткод инструкций: 82
        // Вызовы методов: com.ibm.icu.text.MessagePattern.getPart, com.ibm.icu.text.MessagePattern$Part.getLimit, com.ibm.icu.text.MessagePatternUtil$MessageNode.<init>, com.ibm.icu.text.MessagePattern$Part.getIndex, com.ibm.icu.text.MessagePattern.getPatternString и другие...
        // Доступ к полям: com.ibm.icu.text.MessagePattern$Part$Type.ARG_START, com.ibm.icu.text.MessagePattern$Part$Type.REPLACE_NUMBER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.text.MessagePatternUtil$ArgNode buildArgNode(com.ibm.icu.text.MessagePattern arg0, int arg1, int arg2) {
        // Байткод инструкций: 117
        // Строковые константы: "choice", "plural", "select" и еще 1
        // Вызовы методов: com.ibm.icu.text.MessagePatternUtil$ArgNode.access$800, com.ibm.icu.text.MessagePattern.getPart, com.ibm.icu.text.MessagePattern$Part.getArgType, com.ibm.icu.text.MessagePatternUtil$ArgNode.access$902, com.ibm.icu.text.MessagePattern.getSubstring и другие...
        // Доступ к полям: com.ibm.icu.text.MessagePattern$Part$Type.ARG_NUMBER, com.ibm.icu.text.MessagePatternUtil$1.$SwitchMap$com$ibm$icu$text$MessagePattern$ArgType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.text.MessagePatternUtil$ComplexArgStyleNode buildChoiceStyleNode(com.ibm.icu.text.MessagePattern arg0, int arg1, int arg2) {
        // Байткод инструкций: 63
        // Вызовы методов: com.ibm.icu.text.MessagePatternUtil$ComplexArgStyleNode.<init>, com.ibm.icu.text.MessagePattern.getPart, com.ibm.icu.text.MessagePattern.getNumericValue, com.ibm.icu.text.MessagePattern.getLimitPartIndex, com.ibm.icu.text.MessagePatternUtil$VariantNode.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.MessagePattern$ArgType.CHOICE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.text.MessagePatternUtil$ComplexArgStyleNode buildPluralStyleNode(com.ibm.icu.text.MessagePattern arg0, int arg1, int arg2, com.ibm.icu.text.MessagePattern$ArgType arg3) {
        // Байткод инструкций: 88
        // Числовые константы: -1.23456789E8
        // Вызовы методов: com.ibm.icu.text.MessagePatternUtil$ComplexArgStyleNode.<init>, com.ibm.icu.text.MessagePattern.getPart, com.ibm.icu.text.MessagePattern$Part.getType, com.ibm.icu.text.MessagePattern$Part$Type.hasNumericValue, com.ibm.icu.text.MessagePatternUtil$ComplexArgStyleNode.access$2202 и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.text.MessagePatternUtil$ComplexArgStyleNode buildSelectStyleNode(com.ibm.icu.text.MessagePattern arg0, int arg1, int arg2) {
        // Байткод инструкций: 49
        // Вызовы методов: com.ibm.icu.text.MessagePatternUtil$ComplexArgStyleNode.<init>, com.ibm.icu.text.MessagePattern.getPart, com.ibm.icu.text.MessagePattern.getLimitPartIndex, com.ibm.icu.text.MessagePatternUtil$VariantNode.<init>, com.ibm.icu.text.MessagePattern.getSubstring
        // Доступ к полям: com.ibm.icu.text.MessagePattern$ArgType.SELECT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
