package org.apache.logging.log4j.core.appender;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/AbstractAppender$Builder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class AbstractAppender$Builder extends org.apache.logging.log4j.core.filter.AbstractFilterable$Builder {

    // ========== ПОЛЯ ==========
    private boolean ignoreExceptions;
    private org.apache.logging.log4j.core.Layout layout;
    private java.lang.String name;
    private org.apache.logging.log4j.core.config.Configuration configuration;

    // ========== МЕТОДЫ ==========

    public AbstractAppender$Builder() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.filter.AbstractFilterable$Builder.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractAppender$Builder.ignoreExceptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractAppender$Builder.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isIgnoreExceptions() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractAppender$Builder.ignoreExceptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.logging.log4j.core.Layout getLayout() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractAppender$Builder.layout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.AbstractAppender$Builder withName(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractAppender$Builder.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.AbstractAppender$Builder withIgnoreExceptions(boolean arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractAppender$Builder.ignoreExceptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.AbstractAppender$Builder withLayout(org.apache.logging.log4j.core.Layout arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractAppender$Builder.layout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Layout getOrCreateLayout() {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.core.layout.PatternLayout.createDefaultLayout
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractAppender$Builder.layout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Layout getOrCreateLayout(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.core.layout.PatternLayout.newBuilder, org.apache.logging.log4j.core.layout.PatternLayout$Builder.withCharset, org.apache.logging.log4j.core.layout.PatternLayout$Builder.build
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractAppender$Builder.layout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.AbstractAppender$Builder withConfiguration(org.apache.logging.log4j.core.config.Configuration arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractAppender$Builder.configuration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.AbstractAppender$Builder setConfiguration(org.apache.logging.log4j.core.config.Configuration arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractAppender$Builder.configuration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.config.Configuration getConfiguration() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractAppender$Builder.configuration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
