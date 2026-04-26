package com.mojang.authlib.yggdrasil;

// Декомпилировано с демаппингом из: com/mojang/authlib/yggdrasil/YggdrassilTelemetryEvent.class
// Версия Java: 61
// Обфусцированные имена заменены на читаемые

public class YggdrassilTelemetryEvent implements com.mojang.authlib.minecraft.TelemetryEvent {

    // ========== ПОЛЯ ==========
    private final com.mojang.authlib.yggdrasil.YggdrassilTelemetrySession service;
    private final java.lang.String type;
    private com.google.gson.JsonObject data;

    // ========== МЕТОДЫ ==========

    YggdrassilTelemetryEvent(com.mojang.authlib.yggdrasil.YggdrassilTelemetrySession arg0, java.lang.String arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Object.<init>, com.google.gson.JsonObject.<init>
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrassilTelemetryEvent.data, com.mojang.authlib.yggdrasil.YggdrassilTelemetryEvent.service, com.mojang.authlib.yggdrasil.YggdrassilTelemetryEvent.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.google.gson.JsonObject data() {
        // Байткод инструкций: 12
        // Строковые константы: "Event already sent"
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrassilTelemetryEvent.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addProperty(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.authlib.yggdrasil.YggdrassilTelemetryEvent.data, com.google.gson.JsonObject.addProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addProperty(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.authlib.yggdrasil.YggdrassilTelemetryEvent.data, java.lang.Integer.valueOf, com.google.gson.JsonObject.addProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addProperty(java.lang.String arg0, long arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.authlib.yggdrasil.YggdrassilTelemetryEvent.data, java.lang.Long.valueOf, com.google.gson.JsonObject.addProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addProperty(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.authlib.yggdrasil.YggdrassilTelemetryEvent.data, java.lang.Boolean.valueOf, com.google.gson.JsonObject.addProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addNullProperty(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.mojang.authlib.yggdrasil.YggdrassilTelemetryEvent.data, com.google.gson.JsonObject.add
        // Доступ к полям: com.google.gson.JsonNull.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void send() {
        // Байткод инструкций: 11
        // Вызовы методов: com.mojang.authlib.yggdrasil.YggdrassilTelemetrySession.sendEvent
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrassilTelemetryEvent.service, com.mojang.authlib.yggdrasil.YggdrassilTelemetryEvent.type, com.mojang.authlib.yggdrasil.YggdrassilTelemetryEvent.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
