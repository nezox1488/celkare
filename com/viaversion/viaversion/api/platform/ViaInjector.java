package com.viaversion.viaversion.api.platform;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/platform/ViaInjector.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ViaInjector {

    // ========== МЕТОДЫ ==========

    public abstract void inject() throws java.lang.Exception;

    public abstract void uninject() throws java.lang.Exception;

    public boolean lateProtocolVersionSetting() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract int getServerProtocolVersion() throws java.lang.Exception;

    public com.viaversion.viaversion.libs.fastutil.ints.IntSortedSet getServerProtocolVersions() throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.platform.ViaInjector.getServerProtocolVersion, com.viaversion.viaversion.libs.fastutil.ints.IntSortedSets.singleton
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getEncoderName() {
        // Байткод инструкций: 2
        // Строковые константы: "via-encoder"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDecoderName() {
        // Байткод инструкций: 2
        // Строковые константы: "via-decoder"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.viaversion.viaversion.libs.gson.JsonObject getDump();

}
