package com.google.common.net;

// Декомпилировано с демаппингом из: com/google/common/net/MediaType$Tokenizer.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class MediaType$Tokenizer {

    // ========== ПОЛЯ ==========
    final java.lang.String input;
    int position;

    // ========== МЕТОДЫ ==========

    MediaType$Tokenizer(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.net.MediaType$Tokenizer.position, com.google.common.net.MediaType$Tokenizer.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.lang.String consumeTokenIfPresent(com.google.common.base.CharMatcher arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: com.google.common.net.MediaType$Tokenizer.hasMore, com.google.common.base.Preconditions.checkState, com.google.common.base.CharMatcher.negate, com.google.common.base.CharMatcher.indexIn, java.lang.String.substring
        // Доступ к полям: com.google.common.net.MediaType$Tokenizer.position, com.google.common.net.MediaType$Tokenizer.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.String consumeToken(com.google.common.base.CharMatcher arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.common.net.MediaType$Tokenizer.consumeTokenIfPresent, com.google.common.base.Preconditions.checkState
        // Доступ к полям: com.google.common.net.MediaType$Tokenizer.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    char consumeCharacter(com.google.common.base.CharMatcher arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.net.MediaType$Tokenizer.hasMore, com.google.common.base.Preconditions.checkState, com.google.common.net.MediaType$Tokenizer.previewChar, com.google.common.base.CharMatcher.matches
        // Доступ к полям: com.google.common.net.MediaType$Tokenizer.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    char consumeCharacter(char arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.google.common.net.MediaType$Tokenizer.hasMore, com.google.common.base.Preconditions.checkState, com.google.common.net.MediaType$Tokenizer.previewChar
        // Доступ к полям: com.google.common.net.MediaType$Tokenizer.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    char previewChar() {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.net.MediaType$Tokenizer.hasMore, com.google.common.base.Preconditions.checkState, java.lang.String.charAt
        // Доступ к полям: com.google.common.net.MediaType$Tokenizer.input, com.google.common.net.MediaType$Tokenizer.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    boolean hasMore() {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.String.length
        // Доступ к полям: com.google.common.net.MediaType$Tokenizer.position, com.google.common.net.MediaType$Tokenizer.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
