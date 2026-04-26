package org.yaml.snakeyaml.introspector;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/introspector/PropertyUtils.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class PropertyUtils {

    // ========== ПОЛЯ ==========
    private final java.util.Map propertiesCache;
    private final java.util.Map readableProperties;
    private org.yaml.snakeyaml.introspector.BeanAccess beanAccess;
    private boolean allowReadOnlyProperties;
    private boolean skipMissingProperties;
    private org.yaml.snakeyaml.util.PlatformFeatureDetector platformFeatureDetector;
    private static final java.lang.String TRANSIENT = "transient";

    // ========== МЕТОДЫ ==========

    public PropertyUtils() {
        // Байткод инструкций: 6
        // Вызовы методов: org.yaml.snakeyaml.util.PlatformFeatureDetector.<init>, org.yaml.snakeyaml.introspector.PropertyUtils.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    PropertyUtils(org.yaml.snakeyaml.util.PlatformFeatureDetector arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>, org.yaml.snakeyaml.util.PlatformFeatureDetector.isRunningOnAndroid
        // Доступ к полям: org.yaml.snakeyaml.introspector.PropertyUtils.propertiesCache, org.yaml.snakeyaml.introspector.PropertyUtils.readableProperties, org.yaml.snakeyaml.introspector.BeanAccess.DEFAULT, org.yaml.snakeyaml.introspector.PropertyUtils.beanAccess, org.yaml.snakeyaml.introspector.PropertyUtils.allowReadOnlyProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.Map getPropertiesMap(java.lang.Class arg0, org.yaml.snakeyaml.introspector.BeanAccess arg1) {
        // Байткод инструкций: 215
        // Строковые константы: "getClass", "No JavaBean properties found i..."
        // Вызовы методов: java.util.Map.containsKey, java.util.Map.get, java.util.LinkedHashMap.<init>, org.yaml.snakeyaml.introspector.BeanAccess.ordinal, java.lang.Class.getDeclaredFields и другие...
        // Доступ к полям: org.yaml.snakeyaml.introspector.PropertyUtils.propertiesCache, org.yaml.snakeyaml.introspector.PropertyUtils$1.$SwitchMap$org$yaml$snakeyaml$introspector$BeanAccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean isTransient(java.beans.FeatureDescriptor arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "transient"
        // Вызовы методов: java.beans.FeatureDescriptor.getValue, java.lang.Boolean.equals
        // Доступ к полям: java.lang.Boolean.TRUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Set getProperties(java.lang.Class arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.yaml.snakeyaml.introspector.PropertyUtils.getProperties
        // Доступ к полям: org.yaml.snakeyaml.introspector.PropertyUtils.beanAccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set getProperties(java.lang.Class arg0, org.yaml.snakeyaml.introspector.BeanAccess arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.Map.containsKey, java.util.Map.get, org.yaml.snakeyaml.introspector.PropertyUtils.createPropertySet, java.util.Map.put
        // Доступ к полям: org.yaml.snakeyaml.introspector.PropertyUtils.readableProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Set createPropertySet(java.lang.Class arg0, org.yaml.snakeyaml.introspector.BeanAccess arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: java.util.TreeSet.<init>, org.yaml.snakeyaml.introspector.PropertyUtils.getPropertiesMap, java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext
        // Доступ к полям: org.yaml.snakeyaml.introspector.PropertyUtils.allowReadOnlyProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.yaml.snakeyaml.introspector.Property getProperty(java.lang.Class arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.yaml.snakeyaml.introspector.PropertyUtils.getProperty
        // Доступ к полям: org.yaml.snakeyaml.introspector.PropertyUtils.beanAccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.yaml.snakeyaml.introspector.Property getProperty(java.lang.Class arg0, java.lang.String arg1, org.yaml.snakeyaml.introspector.BeanAccess arg2) {
        // Байткод инструкций: 43
        // Строковые константы: "Unable to find property '", "' on class: "
        // Вызовы методов: org.yaml.snakeyaml.introspector.PropertyUtils.getPropertiesMap, java.util.Map.get, org.yaml.snakeyaml.introspector.MissingProperty.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: org.yaml.snakeyaml.introspector.PropertyUtils.skipMissingProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setBeanAccess(org.yaml.snakeyaml.introspector.BeanAccess arg0) {
        // Байткод инструкций: 28
        // Строковые константы: "JVM is Android - only BeanAcce..."
        // Вызовы методов: org.yaml.snakeyaml.util.PlatformFeatureDetector.isRunningOnAndroid, java.lang.IllegalArgumentException.<init>, java.util.Map.clear
        // Доступ к полям: org.yaml.snakeyaml.introspector.PropertyUtils.platformFeatureDetector, org.yaml.snakeyaml.introspector.BeanAccess.FIELD, org.yaml.snakeyaml.introspector.PropertyUtils.beanAccess, org.yaml.snakeyaml.introspector.PropertyUtils.propertiesCache, org.yaml.snakeyaml.introspector.PropertyUtils.readableProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAllowReadOnlyProperties(boolean arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.Map.clear
        // Доступ к полям: org.yaml.snakeyaml.introspector.PropertyUtils.allowReadOnlyProperties, org.yaml.snakeyaml.introspector.PropertyUtils.readableProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isAllowReadOnlyProperties() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.introspector.PropertyUtils.allowReadOnlyProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setSkipMissingProperties(boolean arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.Map.clear
        // Доступ к полям: org.yaml.snakeyaml.introspector.PropertyUtils.skipMissingProperties, org.yaml.snakeyaml.introspector.PropertyUtils.readableProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isSkipMissingProperties() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.introspector.PropertyUtils.skipMissingProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
