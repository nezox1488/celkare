package com.viaversion.viaversion.api.platform.providers;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/platform/providers/ViaProviders.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ViaProviders {

    // ========== ПОЛЯ ==========
    private final java.util.Map providers;
    private final java.util.List lonelyProviders;

    // ========== МЕТОДЫ ==========

    public ViaProviders() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>, java.util.ArrayList.<init>
        // Доступ к полям: com.viaversion.viaversion.api.platform.providers.ViaProviders.providers, com.viaversion.viaversion.api.platform.providers.ViaProviders.lonelyProviders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void require(java.lang.Class arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.List.add
        // Доступ к полям: com.viaversion.viaversion.api.platform.providers.ViaProviders.lonelyProviders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void register(java.lang.Class arg0, com.viaversion.viaversion.api.platform.providers.Provider arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Map.put
        // Доступ к полям: com.viaversion.viaversion.api.platform.providers.ViaProviders.providers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void use(java.lang.Class arg0, com.viaversion.viaversion.api.platform.providers.Provider arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.List.remove, java.util.Map.put
        // Доступ к полям: com.viaversion.viaversion.api.platform.providers.ViaProviders.lonelyProviders, com.viaversion.viaversion.api.platform.providers.ViaProviders.providers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.platform.providers.Provider get(java.lang.Class arg0) {
        // Байткод инструкций: 33
        // Строковые константы: "There was no provider for ", ", one is required!"
        // Вызовы методов: java.util.Map.get, java.util.List.contains, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.viaversion.viaversion.api.platform.providers.ViaProviders.providers, com.viaversion.viaversion.api.platform.providers.ViaProviders.lonelyProviders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
