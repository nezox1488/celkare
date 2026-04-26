package com.google.common.net;

// Декомпилировано с демаппингом из: com/google/common/net/InternetDomainName.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class InternetDomainName {

    // ========== ПОЛЯ ==========
    private static final com.google.common.base.CharMatcher DOTS_MATCHER;
    private static final com.google.common.base.Splitter DOT_SPLITTER;
    private static final com.google.common.base.Joiner DOT_JOINER;
    private static final int NO_PUBLIC_SUFFIX_FOUND = -1;
    private static final java.lang.String DOT_REGEX = "\.";
    private static final int MAX_PARTS = 127;
    private static final int MAX_LENGTH = 253;
    private static final int MAX_DOMAIN_PART_LENGTH = 63;
    private final java.lang.String name;
    private final com.google.common.collect.ImmutableList parts;
    private final int publicSuffixIndex;
    private static final com.google.common.base.CharMatcher DASH_MATCHER;
    private static final com.google.common.base.CharMatcher PART_CHAR_MATCHER;

    // ========== МЕТОДЫ ==========

    InternetDomainName(java.lang.String arg0) {
        // Байткод инструкций: 66
        // Строковые константы: ".", "Domain name too long: '%s':", "Domain has too many parts: '%s..." и еще 1
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.CharMatcher.replaceFrom, com.google.common.base.Ascii.toLowerCase, java.lang.String.endsWith, java.lang.String.length и другие...
        // Доступ к полям: com.google.common.net.InternetDomainName.DOTS_MATCHER, com.google.common.net.InternetDomainName.name, com.google.common.net.InternetDomainName.DOT_SPLITTER, com.google.common.net.InternetDomainName.parts, com.google.common.net.InternetDomainName.publicSuffixIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int findPublicSuffix() {
        // Байткод инструкций: 45
        // Вызовы методов: com.google.common.collect.ImmutableList.size, com.google.common.collect.ImmutableList.subList, com.google.common.base.Joiner.join, com.google.common.collect.ImmutableMap.containsKey, com.google.common.net.InternetDomainName.matchesWildcardPublicSuffix
        // Доступ к полям: com.google.common.net.InternetDomainName.parts, com.google.common.net.InternetDomainName.DOT_JOINER, com.google.thirdparty.publicsuffix.PublicSuffixPatterns.EXACT, com.google.thirdparty.publicsuffix.PublicSuffixPatterns.EXCLUDED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static com.google.common.net.InternetDomainName from(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.net.InternetDomainName.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean validateSyntax(java.util.List arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.util.List.size, java.util.List.get, com.google.common.net.InternetDomainName.validatePart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean validatePart(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 55
        // Вызовы методов: java.lang.String.length, com.google.common.base.CharMatcher.ascii, com.google.common.base.CharMatcher.retainFrom, com.google.common.base.CharMatcher.matchesAllOf, java.lang.String.charAt и другие...
        // Доступ к полям: com.google.common.net.InternetDomainName.PART_CHAR_MATCHER, com.google.common.net.InternetDomainName.DASH_MATCHER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.google.common.collect.ImmutableList parts() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.net.InternetDomainName.parts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isPublicSuffix() {
        // Байткод инструкций: 9
        // Доступ к полям: com.google.common.net.InternetDomainName.publicSuffixIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPublicSuffix() {
        // Байткод инструкций: 10
        // Доступ к полям: com.google.common.net.InternetDomainName.publicSuffixIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.google.common.net.InternetDomainName publicSuffix() {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.net.InternetDomainName.hasPublicSuffix, com.google.common.net.InternetDomainName.ancestor
        // Доступ к полям: com.google.common.net.InternetDomainName.publicSuffixIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isUnderPublicSuffix() {
        // Байткод инструкций: 9
        // Доступ к полям: com.google.common.net.InternetDomainName.publicSuffixIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isTopPrivateDomain() {
        // Байткод инструкций: 10
        // Доступ к полям: com.google.common.net.InternetDomainName.publicSuffixIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.google.common.net.InternetDomainName topPrivateDomain() {
        // Байткод инструкций: 19
        // Строковые константы: "Not under a public suffix: %s"
        // Вызовы методов: com.google.common.net.InternetDomainName.isTopPrivateDomain, com.google.common.net.InternetDomainName.isUnderPublicSuffix, com.google.common.base.Preconditions.checkState, com.google.common.net.InternetDomainName.ancestor
        // Доступ к полям: com.google.common.net.InternetDomainName.name, com.google.common.net.InternetDomainName.publicSuffixIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasParent() {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.ImmutableList.size
        // Доступ к полям: com.google.common.net.InternetDomainName.parts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.google.common.net.InternetDomainName parent() {
        // Байткод инструкций: 10
        // Строковые константы: "Domain '%s' has no parent"
        // Вызовы методов: com.google.common.net.InternetDomainName.hasParent, com.google.common.base.Preconditions.checkState, com.google.common.net.InternetDomainName.ancestor
        // Доступ к полям: com.google.common.net.InternetDomainName.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.google.common.net.InternetDomainName ancestor(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.ImmutableList.size, com.google.common.collect.ImmutableList.subList, com.google.common.base.Joiner.join, com.google.common.net.InternetDomainName.from
        // Доступ к полям: com.google.common.net.InternetDomainName.DOT_JOINER, com.google.common.net.InternetDomainName.parts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.net.InternetDomainName child(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "."
        // Вызовы методов: java.lang.StringBuilder.<init>, com.google.common.base.Preconditions.checkNotNull, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.google.common.net.InternetDomainName.from
        // Доступ к полям: com.google.common.net.InternetDomainName.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isValid(java.lang.String arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.net.InternetDomainName.from
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean matchesWildcardPublicSuffix(java.lang.String arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "\."
        // Вызовы методов: java.lang.String.split, com.google.common.collect.ImmutableMap.containsKey
        // Доступ к полям: com.google.thirdparty.publicsuffix.PublicSuffixPatterns.UNDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.net.InternetDomainName.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.String.equals
        // Доступ к полям: com.google.common.net.InternetDomainName.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.String.hashCode
        // Доступ к полям: com.google.common.net.InternetDomainName.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
