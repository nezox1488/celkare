package com.google.gson.internal;

// Декомпилировано с демаппингом из: com/google/gson/internal/Excluder$1.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class Excluder$1 extends com.google.gson.TypeAdapter {

    // ========== ПОЛЯ ==========
    private com.google.gson.TypeAdapter delegate;
    final boolean val$skipDeserialize;
    final boolean val$skipSerialize;
    final com.google.gson.Gson val$gson;
    final com.google.gson.reflect.TypeToken val$type;
    final com.google.gson.internal.Excluder this$0;

    // ========== МЕТОДЫ ==========

    Excluder$1(com.google.gson.internal.Excluder arg0, boolean arg1, boolean arg2, com.google.gson.Gson arg3, com.google.gson.reflect.TypeToken arg4) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.gson.TypeAdapter.<init>
        // Доступ к полям: com.google.gson.internal.Excluder$1.this$0, com.google.gson.internal.Excluder$1.val$skipDeserialize, com.google.gson.internal.Excluder$1.val$skipSerialize, com.google.gson.internal.Excluder$1.val$gson, com.google.gson.internal.Excluder$1.val$type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object read(com.google.gson.stream.JsonReader arg0) throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.gson.stream.JsonReader.skipValue, com.google.gson.internal.Excluder$1.delegate, com.google.gson.TypeAdapter.read
        // Доступ к полям: com.google.gson.internal.Excluder$1.val$skipDeserialize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(com.google.gson.stream.JsonWriter arg0, java.lang.Object arg1) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.gson.stream.JsonWriter.nullValue, com.google.gson.internal.Excluder$1.delegate, com.google.gson.TypeAdapter.write
        // Доступ к полям: com.google.gson.internal.Excluder$1.val$skipSerialize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.google.gson.TypeAdapter delegate() {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.gson.Gson.getDelegateAdapter
        // Доступ к полям: com.google.gson.internal.Excluder$1.delegate, com.google.gson.internal.Excluder$1.val$gson, com.google.gson.internal.Excluder$1.this$0, com.google.gson.internal.Excluder$1.val$type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
