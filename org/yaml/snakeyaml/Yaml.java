package org.yaml.snakeyaml;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/Yaml.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class Yaml {

    // ========== ПОЛЯ ==========
    protected final org.yaml.snakeyaml.resolver.Resolver resolver;
    private java.lang.String name;
    protected org.yaml.snakeyaml.constructor.BaseConstructor constructor;
    protected org.yaml.snakeyaml.representer.Representer representer;
    protected org.yaml.snakeyaml.DumperOptions dumperOptions;
    protected org.yaml.snakeyaml.LoaderOptions loadingConfig;

    // ========== МЕТОДЫ ==========

    public Yaml() {
        // Байткод инструкций: 18
        // Вызовы методов: org.yaml.snakeyaml.constructor.Constructor.<init>, org.yaml.snakeyaml.representer.Representer.<init>, org.yaml.snakeyaml.DumperOptions.<init>, org.yaml.snakeyaml.LoaderOptions.<init>, org.yaml.snakeyaml.resolver.Resolver.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Yaml(org.yaml.snakeyaml.DumperOptions arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.yaml.snakeyaml.constructor.Constructor.<init>, org.yaml.snakeyaml.representer.Representer.<init>, org.yaml.snakeyaml.Yaml.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Yaml(org.yaml.snakeyaml.LoaderOptions arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.yaml.snakeyaml.constructor.Constructor.<init>, org.yaml.snakeyaml.representer.Representer.<init>, org.yaml.snakeyaml.DumperOptions.<init>, org.yaml.snakeyaml.Yaml.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Yaml(org.yaml.snakeyaml.representer.Representer arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.yaml.snakeyaml.constructor.Constructor.<init>, org.yaml.snakeyaml.Yaml.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Yaml(org.yaml.snakeyaml.constructor.BaseConstructor arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.yaml.snakeyaml.representer.Representer.<init>, org.yaml.snakeyaml.Yaml.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Yaml(org.yaml.snakeyaml.constructor.BaseConstructor arg0, org.yaml.snakeyaml.representer.Representer arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.yaml.snakeyaml.Yaml.initDumperOptions, org.yaml.snakeyaml.Yaml.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static org.yaml.snakeyaml.DumperOptions initDumperOptions(org.yaml.snakeyaml.representer.Representer arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: org.yaml.snakeyaml.DumperOptions.<init>, org.yaml.snakeyaml.representer.Representer.getDefaultFlowStyle, org.yaml.snakeyaml.DumperOptions.setDefaultFlowStyle, org.yaml.snakeyaml.representer.Representer.getDefaultScalarStyle, org.yaml.snakeyaml.DumperOptions.setDefaultScalarStyle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public Yaml(org.yaml.snakeyaml.representer.Representer arg0, org.yaml.snakeyaml.DumperOptions arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.yaml.snakeyaml.constructor.Constructor.<init>, org.yaml.snakeyaml.LoaderOptions.<init>, org.yaml.snakeyaml.resolver.Resolver.<init>, org.yaml.snakeyaml.Yaml.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Yaml(org.yaml.snakeyaml.constructor.BaseConstructor arg0, org.yaml.snakeyaml.representer.Representer arg1, org.yaml.snakeyaml.DumperOptions arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.yaml.snakeyaml.LoaderOptions.<init>, org.yaml.snakeyaml.resolver.Resolver.<init>, org.yaml.snakeyaml.Yaml.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Yaml(org.yaml.snakeyaml.constructor.BaseConstructor arg0, org.yaml.snakeyaml.representer.Representer arg1, org.yaml.snakeyaml.DumperOptions arg2, org.yaml.snakeyaml.LoaderOptions arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: org.yaml.snakeyaml.resolver.Resolver.<init>, org.yaml.snakeyaml.Yaml.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Yaml(org.yaml.snakeyaml.constructor.BaseConstructor arg0, org.yaml.snakeyaml.representer.Representer arg1, org.yaml.snakeyaml.DumperOptions arg2, org.yaml.snakeyaml.resolver.Resolver arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: org.yaml.snakeyaml.LoaderOptions.<init>, org.yaml.snakeyaml.Yaml.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Yaml(org.yaml.snakeyaml.constructor.BaseConstructor arg0, org.yaml.snakeyaml.representer.Representer arg1, org.yaml.snakeyaml.DumperOptions arg2, org.yaml.snakeyaml.LoaderOptions arg3, org.yaml.snakeyaml.resolver.Resolver arg4) {
        // Байткод инструкций: 87
        // Строковые константы: "Indicator indent must be small...", "Yaml:"
        // Вызовы методов: java.lang.Object.<init>, org.yaml.snakeyaml.constructor.BaseConstructor.isExplicitPropertyUtils, org.yaml.snakeyaml.representer.Representer.getPropertyUtils, org.yaml.snakeyaml.constructor.BaseConstructor.setPropertyUtils, org.yaml.snakeyaml.representer.Representer.isExplicitPropertyUtils и другие...
        // Доступ к полям: org.yaml.snakeyaml.Yaml.constructor, org.yaml.snakeyaml.Yaml.representer, org.yaml.snakeyaml.Yaml.dumperOptions, org.yaml.snakeyaml.Yaml.loadingConfig, org.yaml.snakeyaml.Yaml.resolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String dump(java.lang.Object arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.ArrayList.<init>, java.util.List.add, java.util.List.iterator, org.yaml.snakeyaml.Yaml.dumpAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.yaml.snakeyaml.nodes.Node represent(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.yaml.snakeyaml.representer.Representer.represent
        // Доступ к полям: org.yaml.snakeyaml.Yaml.representer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String dumpAll(java.util.Iterator arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.io.StringWriter.<init>, org.yaml.snakeyaml.Yaml.dumpAll, java.io.StringWriter.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void dump(java.lang.Object arg0, java.io.Writer arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.ArrayList.<init>, java.util.List.add, java.util.List.iterator, org.yaml.snakeyaml.Yaml.dumpAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void dumpAll(java.util.Iterator arg0, java.io.Writer arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.yaml.snakeyaml.Yaml.dumpAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void dumpAll(java.util.Iterator arg0, java.io.Writer arg1, org.yaml.snakeyaml.nodes.Tag arg2) {
        // Байткод инструкций: 46
        // Вызовы методов: org.yaml.snakeyaml.emitter.Emitter.<init>, org.yaml.snakeyaml.serializer.Serializer.<init>, org.yaml.snakeyaml.serializer.Serializer.open, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: org.yaml.snakeyaml.Yaml.dumperOptions, org.yaml.snakeyaml.Yaml.resolver, org.yaml.snakeyaml.Yaml.representer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String dumpAs(java.lang.Object arg0, org.yaml.snakeyaml.nodes.Tag arg1, org.yaml.snakeyaml.DumperOptions$FlowStyle arg2) {
        // Байткод инструкций: 37
        // Вызовы методов: org.yaml.snakeyaml.representer.Representer.getDefaultFlowStyle, org.yaml.snakeyaml.representer.Representer.setDefaultFlowStyle, java.util.ArrayList.<init>, java.util.List.add, java.io.StringWriter.<init>
        // Доступ к полям: org.yaml.snakeyaml.Yaml.representer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String dumpAsMap(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.yaml.snakeyaml.Yaml.dumpAs
        // Доступ к полям: org.yaml.snakeyaml.nodes.Tag.MAP, org.yaml.snakeyaml.DumperOptions$FlowStyle.BLOCK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void serialize(org.yaml.snakeyaml.nodes.Node arg0, java.io.Writer arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: org.yaml.snakeyaml.emitter.Emitter.<init>, org.yaml.snakeyaml.serializer.Serializer.<init>, org.yaml.snakeyaml.serializer.Serializer.open, org.yaml.snakeyaml.serializer.Serializer.serialize, org.yaml.snakeyaml.serializer.Serializer.close
        // Доступ к полям: org.yaml.snakeyaml.Yaml.dumperOptions, org.yaml.snakeyaml.Yaml.resolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List serialize(org.yaml.snakeyaml.nodes.Node arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: org.yaml.snakeyaml.Yaml$SilentEmitter.<init>, org.yaml.snakeyaml.serializer.Serializer.<init>, org.yaml.snakeyaml.serializer.Serializer.open, org.yaml.snakeyaml.serializer.Serializer.serialize, org.yaml.snakeyaml.serializer.Serializer.close
        // Доступ к полям: org.yaml.snakeyaml.Yaml.resolver, org.yaml.snakeyaml.Yaml.dumperOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object load(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.<init>, org.yaml.snakeyaml.Yaml.loadFromReader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object load(java.io.InputStream arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.yaml.snakeyaml.reader.UnicodeReader.<init>, org.yaml.snakeyaml.reader.StreamReader.<init>, org.yaml.snakeyaml.Yaml.loadFromReader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object load(java.io.Reader arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.<init>, org.yaml.snakeyaml.Yaml.loadFromReader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object loadAs(java.io.Reader arg0, java.lang.Class arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.<init>, org.yaml.snakeyaml.Yaml.loadFromReader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object loadAs(java.lang.String arg0, java.lang.Class arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.<init>, org.yaml.snakeyaml.Yaml.loadFromReader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object loadAs(java.io.InputStream arg0, java.lang.Class arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.yaml.snakeyaml.reader.UnicodeReader.<init>, org.yaml.snakeyaml.reader.StreamReader.<init>, org.yaml.snakeyaml.Yaml.loadFromReader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object loadFromReader(org.yaml.snakeyaml.reader.StreamReader arg0, java.lang.Class arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: org.yaml.snakeyaml.LoaderOptions.isProcessComments, org.yaml.snakeyaml.parser.ParserImpl.<init>, org.yaml.snakeyaml.composer.Composer.<init>, org.yaml.snakeyaml.constructor.BaseConstructor.setComposer, org.yaml.snakeyaml.constructor.BaseConstructor.getSingleData
        // Доступ к полям: org.yaml.snakeyaml.Yaml.loadingConfig, org.yaml.snakeyaml.Yaml.resolver, org.yaml.snakeyaml.Yaml.constructor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Iterable loadAll(java.io.Reader arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.<init>, org.yaml.snakeyaml.LoaderOptions.isProcessComments, org.yaml.snakeyaml.parser.ParserImpl.<init>, org.yaml.snakeyaml.composer.Composer.<init>, org.yaml.snakeyaml.constructor.BaseConstructor.setComposer
        // Доступ к полям: org.yaml.snakeyaml.Yaml.loadingConfig, org.yaml.snakeyaml.Yaml.resolver, org.yaml.snakeyaml.Yaml.constructor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Iterable loadAll(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.StringReader.<init>, org.yaml.snakeyaml.Yaml.loadAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Iterable loadAll(java.io.InputStream arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.yaml.snakeyaml.reader.UnicodeReader.<init>, org.yaml.snakeyaml.Yaml.loadAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.yaml.snakeyaml.nodes.Node compose(java.io.Reader arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.<init>, org.yaml.snakeyaml.LoaderOptions.isProcessComments, org.yaml.snakeyaml.parser.ParserImpl.<init>, org.yaml.snakeyaml.composer.Composer.<init>, org.yaml.snakeyaml.composer.Composer.getSingleNode
        // Доступ к полям: org.yaml.snakeyaml.Yaml.loadingConfig, org.yaml.snakeyaml.Yaml.resolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Iterable composeAll(java.io.Reader arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.<init>, org.yaml.snakeyaml.LoaderOptions.isProcessComments, org.yaml.snakeyaml.parser.ParserImpl.<init>, org.yaml.snakeyaml.composer.Composer.<init>, org.yaml.snakeyaml.Yaml$2.<init>
        // Доступ к полям: org.yaml.snakeyaml.Yaml.loadingConfig, org.yaml.snakeyaml.Yaml.resolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addImplicitResolver(org.yaml.snakeyaml.nodes.Tag arg0, java.util.regex.Pattern arg1, java.lang.String arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.yaml.snakeyaml.resolver.Resolver.addImplicitResolver
        // Доступ к полям: org.yaml.snakeyaml.Yaml.resolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.Yaml.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.Yaml.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setName(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.yaml.snakeyaml.Yaml.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Iterable parse(java.io.Reader arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.<init>, org.yaml.snakeyaml.LoaderOptions.isProcessComments, org.yaml.snakeyaml.parser.ParserImpl.<init>, org.yaml.snakeyaml.Yaml$3.<init>, org.yaml.snakeyaml.Yaml$EventIterable.<init>
        // Доступ к полям: org.yaml.snakeyaml.Yaml.loadingConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setBeanAccess(org.yaml.snakeyaml.introspector.BeanAccess arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.yaml.snakeyaml.constructor.BaseConstructor.getPropertyUtils, org.yaml.snakeyaml.introspector.PropertyUtils.setBeanAccess, org.yaml.snakeyaml.representer.Representer.getPropertyUtils
        // Доступ к полям: org.yaml.snakeyaml.Yaml.constructor, org.yaml.snakeyaml.Yaml.representer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addTypeDescription(org.yaml.snakeyaml.TypeDescription arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.yaml.snakeyaml.constructor.BaseConstructor.addTypeDescription, org.yaml.snakeyaml.representer.Representer.addTypeDescription
        // Доступ к полям: org.yaml.snakeyaml.Yaml.constructor, org.yaml.snakeyaml.Yaml.representer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
