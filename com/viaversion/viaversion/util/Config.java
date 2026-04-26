package com.viaversion.viaversion.util;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/util/Config.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class Config implements com.viaversion.viaversion.api.configuration.ConfigurationProvider {

    // ========== ПОЛЯ ==========
    private static final java.lang.ThreadLocal YAML;
    private final com.viaversion.viaversion.util.CommentStore commentStore;
    private final java.io.File configFile;
    private java.util.Map config;

    // ========== МЕТОДЫ ==========

    public Config(java.io.File arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>, com.viaversion.viaversion.util.CommentStore.<init>
        // Доступ к полям: com.viaversion.viaversion.util.Config.commentStore, com.viaversion.viaversion.util.Config.configFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.URL getDefaultConfigURL() {
        // Байткод инструкций: 6
        // Строковые константы: "assets/viaversion/config.yml"
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getClassLoader, java.lang.ClassLoader.getResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map loadConfig(java.io.File arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.util.Config.getDefaultConfigURL, com.viaversion.viaversion.util.Config.loadConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized java.util.Map loadConfig(java.io.File arg0, java.net.URL arg1) {
        // Байткод инструкций: 258
        // Вызовы методов: com.viaversion.viaversion.util.Config.getUnsupportedOptions, java.net.URL.openStream, com.viaversion.viaversion.util.CommentStore.storeComments, java.util.List.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.viaversion.viaversion.util.Config.commentStore, com.viaversion.viaversion.util.Config.YAML
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract void handleConfig(java.util.Map arg0);

    public synchronized void saveConfig(java.io.File arg0, java.util.Map arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.ThreadLocal.get, org.yaml.snakeyaml.Yaml.dump, com.viaversion.viaversion.util.CommentStore.writeComments, java.io.IOException.printStackTrace
        // Доступ к полям: com.viaversion.viaversion.util.Config.commentStore, com.viaversion.viaversion.util.Config.YAML
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract java.util.List getUnsupportedOptions();

    public void set(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Map.put
        // Доступ к полям: com.viaversion.viaversion.util.Config.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void saveConfig() {
        // Байткод инструкций: 12
        // Вызовы методов: java.io.File.getParentFile, java.io.File.mkdirs, com.viaversion.viaversion.util.Config.saveConfig
        // Доступ к полям: com.viaversion.viaversion.util.Config.configFile, com.viaversion.viaversion.util.Config.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void saveConfig(java.io.File arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.util.Config.saveConfig
        // Доступ к полям: com.viaversion.viaversion.util.Config.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void reloadConfig() {
        // Байткод инструкций: 15
        // Вызовы методов: java.io.File.getParentFile, java.io.File.mkdirs, com.viaversion.viaversion.util.Config.loadConfig, java.util.concurrent.ConcurrentSkipListMap.<init>
        // Доступ к полям: com.viaversion.viaversion.util.Config.configFile, com.viaversion.viaversion.util.Config.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map getValues() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.util.Config.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(java.lang.String arg0, java.lang.Class arg1, java.lang.Object arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: com.viaversion.viaversion.util.Config.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean getBoolean(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Map.get, java.lang.Boolean.booleanValue
        // Доступ к полям: com.viaversion.viaversion.util.Config.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getString(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: com.viaversion.viaversion.util.Config.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getInt(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.Map.get, java.lang.Number.intValue
        // Доступ к полям: com.viaversion.viaversion.util.Config.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public double getDouble(java.lang.String arg0, double arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.Map.get, java.lang.Number.doubleValue
        // Доступ к полям: com.viaversion.viaversion.util.Config.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.util.List getIntegerList(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Map.get, java.util.ArrayList.<init>
        // Доступ к полям: com.viaversion.viaversion.util.Config.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getStringList(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Map.get, java.util.ArrayList.<init>
        // Доступ к полям: com.viaversion.viaversion.util.Config.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getListSafe(java.lang.String arg0, java.lang.Class arg1, java.lang.String arg2) {
        // Байткод инструкций: 60
        // Вызовы методов: java.util.Map.get, java.util.ArrayList.<init>, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.viaversion.viaversion.util.Config.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.JsonElement getSerializedComponent(java.lang.String arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.Map.get, java.lang.String.isEmpty, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializer.gson, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer.legacySection, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer.deserialize
        // Доступ к полям: com.viaversion.viaversion.util.Config.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.yaml.snakeyaml.Yaml lambda$static$0() {
        // Байткод инструкций: 24
        // Вызовы методов: org.yaml.snakeyaml.DumperOptions.<init>, org.yaml.snakeyaml.DumperOptions.setDefaultFlowStyle, org.yaml.snakeyaml.DumperOptions.setPrettyFlow, org.yaml.snakeyaml.DumperOptions.setIndent, com.viaversion.viaversion.util.YamlConstructor.<init>
        // Доступ к полям: org.yaml.snakeyaml.DumperOptions$FlowStyle.BLOCK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
