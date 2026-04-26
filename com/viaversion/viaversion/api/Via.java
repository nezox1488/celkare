package com.viaversion.viaversion.api;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/Via.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Via {

    // ========== ПОЛЯ ==========
    private static com.viaversion.viaversion.api.ViaManager manager;

    // ========== МЕТОДЫ ==========

    public Via() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.viaversion.viaversion.api.ViaAPI getAPI() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.Via.manager, com.viaversion.viaversion.api.ViaManager.getPlatform, com.viaversion.viaversion.api.platform.ViaPlatform.getApi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.api.ViaManager getManager() {
        // Байткод инструкций: 2
        // Вызовы методов: com.viaversion.viaversion.api.Via.manager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.api.configuration.ViaVersionConfig getConfig() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.Via.manager, com.viaversion.viaversion.api.ViaManager.getPlatform, com.viaversion.viaversion.api.platform.ViaPlatform.getConf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.api.platform.ViaPlatform getPlatform() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.api.Via.manager, com.viaversion.viaversion.api.ViaManager.getPlatform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.api.platform.ViaServerProxyPlatform proxyPlatform() {
        // Байткод инструкций: 9
        // Строковые константы: "Platform is not proxying Minec..."
        // Вызовы методов: com.viaversion.viaversion.api.Via.manager, com.viaversion.viaversion.api.ViaManager.getPlatform, com.google.common.base.Preconditions.checkArgument
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void init(com.viaversion.viaversion.api.ViaManager arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "ViaManager is already set"
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument
        // Доступ к полям: com.viaversion.viaversion.api.Via.manager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.viaversion.viaversion.api.ViaManager manager() {
        // Байткод инструкций: 11
        // Строковые константы: "ViaVersion has not loaded the ..."
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument
        // Доступ к полям: com.viaversion.viaversion.api.Via.manager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
