package de.gerrygames.viarewind.api;

// Декомпилировано с демаппингом из: de/gerrygames/viarewind/api/ViaRewindConfigImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ViaRewindConfigImpl extends com.viaversion.viaversion.util.Config implements de.gerrygames.viarewind.api.ViaRewindConfig {

    // ========== МЕТОДЫ ==========

    public ViaRewindConfigImpl(java.io.File arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.util.Config.<init>, de.gerrygames.viarewind.api.ViaRewindConfigImpl.reloadConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public de.gerrygames.viarewind.api.ViaRewindConfig$CooldownIndicator getCooldownIndicator() {
        // Байткод инструкций: 7
        // Строковые константы: "cooldown-indicator", "TITLE"
        // Вызовы методов: de.gerrygames.viarewind.api.ViaRewindConfigImpl.getString, java.lang.String.toUpperCase, de.gerrygames.viarewind.api.ViaRewindConfig$CooldownIndicator.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isReplaceAdventureMode() {
        // Байткод инструкций: 5
        // Строковые константы: "replace-adventure"
        // Вызовы методов: de.gerrygames.viarewind.api.ViaRewindConfigImpl.getBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isReplaceParticles() {
        // Байткод инструкций: 5
        // Строковые константы: "replace-particles"
        // Вызовы методов: de.gerrygames.viarewind.api.ViaRewindConfigImpl.getBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getMaxBookPages() {
        // Байткод инструкций: 5
        // Строковые константы: "max-book-pages"
        // Вызовы методов: de.gerrygames.viarewind.api.ViaRewindConfigImpl.getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMaxBookPageSize() {
        // Байткод инструкций: 5
        // Строковые константы: "max-book-page-length"
        // Вызовы методов: de.gerrygames.viarewind.api.ViaRewindConfigImpl.getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.net.URL getDefaultConfigURL() {
        // Байткод инструкций: 6
        // Строковые константы: "assets/viarewind/config.yml"
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getClassLoader, java.lang.ClassLoader.getResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void handleConfig(java.util.Map arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getUnsupportedOptions() {
        // Байткод инструкций: 2
        // Вызовы методов: java.util.Collections.emptyList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
