package com.viaversion.viaversion.util;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/util/CommentStore.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class CommentStore {

    // ========== ПОЛЯ ==========
    private final java.util.Map headers;
    private final java.lang.String pathSeparator;
    private final java.lang.String pathSeparatorQuoted;
    private final int indents;
    private java.util.List mainHeader;

    // ========== МЕТОДЫ ==========

    public CommentStore(char arg0, int arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>, java.util.ArrayList.<init>, java.lang.Character.toString, java.util.regex.Pattern.quote
        // Доступ к полям: com.viaversion.viaversion.util.CommentStore.headers, com.viaversion.viaversion.util.CommentStore.mainHeader, com.viaversion.viaversion.util.CommentStore.pathSeparator, com.viaversion.viaversion.util.CommentStore.pathSeparatorQuoted, com.viaversion.viaversion.util.CommentStore.indents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void mainHeader(java.lang.String[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Arrays.asList
        // Доступ к полям: com.viaversion.viaversion.util.CommentStore.mainHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List mainHeader() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.util.CommentStore.mainHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void header(java.lang.String arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Arrays.asList, java.util.Map.put
        // Доступ к полям: com.viaversion.viaversion.util.CommentStore.headers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List header(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: com.viaversion.viaversion.util.CommentStore.headers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void storeComments(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 258
        // Строковые константы: "", "\n", "#" и еще 4
        // Вызовы методов: java.util.List.clear, java.util.Map.clear, java.io.InputStreamReader.<init>, com.google.common.io.CharStreams.toString, java.io.InputStreamReader.close и другие...
        // Доступ к полям: com.viaversion.viaversion.util.CommentStore.mainHeader, com.viaversion.viaversion.util.CommentStore.headers, java.nio.charset.StandardCharsets.UTF_8, com.viaversion.viaversion.util.CommentStore.indents, com.viaversion.viaversion.util.CommentStore.pathSeparatorQuoted
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeComments(java.lang.String arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 233
        // Строковые константы: "", "\n", ":" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.viaversion.viaversion.util.CommentStore.mainHeader, com.viaversion.viaversion.util.CommentStore.indents, com.viaversion.viaversion.util.CommentStore.pathSeparatorQuoted, com.viaversion.viaversion.util.CommentStore.pathSeparator, com.viaversion.viaversion.util.CommentStore.headers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int getIndents(java.lang.String arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private java.lang.String join(java.lang.String[] arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.System.arraycopy, java.lang.String.join
        // Доступ к полям: com.viaversion.viaversion.util.CommentStore.pathSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
