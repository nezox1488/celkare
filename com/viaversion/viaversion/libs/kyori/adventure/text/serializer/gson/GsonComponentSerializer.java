package com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/text/serializer/gson/GsonComponentSerializer.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface GsonComponentSerializer implements com.viaversion.viaversion.libs.kyori.adventure.text.serializer.ComponentSerializer, com.viaversion.viaversion.libs.kyori.adventure.util.Buildable {

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializer gson() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializerImpl$Instances.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializer colorDownsamplingGson() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializerImpl$Instances.LEGACY_INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializer$Builder builder() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializerImpl$BuilderImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.viaversion.viaversion.libs.gson.Gson serializer();

    public abstract java.util.function.UnaryOperator populator();

    public abstract com.viaversion.viaversion.libs.kyori.adventure.text.Component deserializeFromTree(com.viaversion.viaversion.libs.gson.JsonElement arg0);

    public abstract com.viaversion.viaversion.libs.gson.JsonElement serializeToTree(com.viaversion.viaversion.libs.kyori.adventure.text.Component arg0);

}
