package com.google.common.net;

// Декомпилировано с демаппингом из: com/google/common/net/MediaType.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class MediaType {

    // ========== ПОЛЯ ==========
    private static final java.lang.String CHARSET_ATTRIBUTE = "charset";
    private static final com.google.common.collect.ImmutableListMultimap UTF_8_CONSTANT_PARAMETERS;
    private static final com.google.common.base.CharMatcher TOKEN_MATCHER;
    private static final com.google.common.base.CharMatcher QUOTED_TEXT_MATCHER;
    private static final com.google.common.base.CharMatcher LINEAR_WHITE_SPACE;
    private static final java.lang.String APPLICATION_TYPE = "application";
    private static final java.lang.String AUDIO_TYPE = "audio";
    private static final java.lang.String IMAGE_TYPE = "image";
    private static final java.lang.String TEXT_TYPE = "text";
    private static final java.lang.String VIDEO_TYPE = "video";
    private static final java.lang.String WILDCARD = "*";
    private static final java.util.Map KNOWN_TYPES;
    public static final com.google.common.net.MediaType ANY_TYPE;
    public static final com.google.common.net.MediaType ANY_TEXT_TYPE;
    public static final com.google.common.net.MediaType ANY_IMAGE_TYPE;
    public static final com.google.common.net.MediaType ANY_AUDIO_TYPE;
    public static final com.google.common.net.MediaType ANY_VIDEO_TYPE;
    public static final com.google.common.net.MediaType ANY_APPLICATION_TYPE;
    public static final com.google.common.net.MediaType CACHE_MANIFEST_UTF_8;
    public static final com.google.common.net.MediaType CSS_UTF_8;
    public static final com.google.common.net.MediaType CSV_UTF_8;
    public static final com.google.common.net.MediaType HTML_UTF_8;
    public static final com.google.common.net.MediaType I_CALENDAR_UTF_8;
    public static final com.google.common.net.MediaType PLAIN_TEXT_UTF_8;
    public static final com.google.common.net.MediaType TEXT_JAVASCRIPT_UTF_8;
    public static final com.google.common.net.MediaType TSV_UTF_8;
    public static final com.google.common.net.MediaType VCARD_UTF_8;
    public static final com.google.common.net.MediaType WML_UTF_8;
    public static final com.google.common.net.MediaType XML_UTF_8;
    public static final com.google.common.net.MediaType VTT_UTF_8;
    public static final com.google.common.net.MediaType BMP;
    public static final com.google.common.net.MediaType CRW;
    public static final com.google.common.net.MediaType GIF;
    public static final com.google.common.net.MediaType ICO;
    public static final com.google.common.net.MediaType JPEG;
    public static final com.google.common.net.MediaType PNG;
    public static final com.google.common.net.MediaType PSD;
    public static final com.google.common.net.MediaType SVG_UTF_8;
    public static final com.google.common.net.MediaType TIFF;
    public static final com.google.common.net.MediaType WEBP;
    public static final com.google.common.net.MediaType MP4_AUDIO;
    public static final com.google.common.net.MediaType MPEG_AUDIO;
    public static final com.google.common.net.MediaType OGG_AUDIO;
    public static final com.google.common.net.MediaType WEBM_AUDIO;
    public static final com.google.common.net.MediaType L24_AUDIO;
    public static final com.google.common.net.MediaType BASIC_AUDIO;
    public static final com.google.common.net.MediaType AAC_AUDIO;
    public static final com.google.common.net.MediaType VORBIS_AUDIO;
    public static final com.google.common.net.MediaType WMA_AUDIO;
    public static final com.google.common.net.MediaType WAX_AUDIO;
    public static final com.google.common.net.MediaType VND_REAL_AUDIO;
    public static final com.google.common.net.MediaType VND_WAVE_AUDIO;
    public static final com.google.common.net.MediaType MP4_VIDEO;
    public static final com.google.common.net.MediaType MPEG_VIDEO;
    public static final com.google.common.net.MediaType OGG_VIDEO;
    public static final com.google.common.net.MediaType QUICKTIME;
    public static final com.google.common.net.MediaType WEBM_VIDEO;
    public static final com.google.common.net.MediaType WMV;
    public static final com.google.common.net.MediaType FLV_VIDEO;
    public static final com.google.common.net.MediaType THREE_GPP_VIDEO;
    public static final com.google.common.net.MediaType THREE_GPP2_VIDEO;
    public static final com.google.common.net.MediaType APPLICATION_XML_UTF_8;
    public static final com.google.common.net.MediaType ATOM_UTF_8;
    public static final com.google.common.net.MediaType BZIP2;
    public static final com.google.common.net.MediaType DART_UTF_8;
    public static final com.google.common.net.MediaType APPLE_PASSBOOK;
    public static final com.google.common.net.MediaType EOT;
    public static final com.google.common.net.MediaType EPUB;
    public static final com.google.common.net.MediaType FORM_DATA;
    public static final com.google.common.net.MediaType KEY_ARCHIVE;
    public static final com.google.common.net.MediaType APPLICATION_BINARY;
    public static final com.google.common.net.MediaType GZIP;
    public static final com.google.common.net.MediaType JAVASCRIPT_UTF_8;
    public static final com.google.common.net.MediaType JSON_UTF_8;
    public static final com.google.common.net.MediaType MANIFEST_JSON_UTF_8;
    public static final com.google.common.net.MediaType KML;
    public static final com.google.common.net.MediaType KMZ;
    public static final com.google.common.net.MediaType MBOX;
    public static final com.google.common.net.MediaType APPLE_MOBILE_CONFIG;
    public static final com.google.common.net.MediaType MICROSOFT_EXCEL;
    public static final com.google.common.net.MediaType MICROSOFT_POWERPOINT;
    public static final com.google.common.net.MediaType MICROSOFT_WORD;
    public static final com.google.common.net.MediaType NACL_APPLICATION;
    public static final com.google.common.net.MediaType NACL_PORTABLE_APPLICATION;
    public static final com.google.common.net.MediaType OCTET_STREAM;
    public static final com.google.common.net.MediaType OGG_CONTAINER;
    public static final com.google.common.net.MediaType OOXML_DOCUMENT;
    public static final com.google.common.net.MediaType OOXML_PRESENTATION;
    public static final com.google.common.net.MediaType OOXML_SHEET;
    public static final com.google.common.net.MediaType OPENDOCUMENT_GRAPHICS;
    public static final com.google.common.net.MediaType OPENDOCUMENT_PRESENTATION;
    public static final com.google.common.net.MediaType OPENDOCUMENT_SPREADSHEET;
    public static final com.google.common.net.MediaType OPENDOCUMENT_TEXT;
    public static final com.google.common.net.MediaType PDF;
    public static final com.google.common.net.MediaType POSTSCRIPT;
    public static final com.google.common.net.MediaType PROTOBUF;
    public static final com.google.common.net.MediaType RDF_XML_UTF_8;
    public static final com.google.common.net.MediaType RTF_UTF_8;
    public static final com.google.common.net.MediaType SFNT;
    public static final com.google.common.net.MediaType SHOCKWAVE_FLASH;
    public static final com.google.common.net.MediaType SKETCHUP;
    public static final com.google.common.net.MediaType SOAP_XML_UTF_8;
    public static final com.google.common.net.MediaType TAR;
    public static final com.google.common.net.MediaType WOFF;
    public static final com.google.common.net.MediaType WOFF2;
    public static final com.google.common.net.MediaType XHTML_UTF_8;
    public static final com.google.common.net.MediaType XRD_UTF_8;
    public static final com.google.common.net.MediaType ZIP;
    private final java.lang.String type;
    private final java.lang.String subtype;
    private final com.google.common.collect.ImmutableListMultimap parameters;
    private java.lang.String toString;
    private int hashCode;
    private static final com.google.common.base.Joiner$MapJoiner PARAMETER_JOINER;

    // ========== МЕТОДЫ ==========

    private static com.google.common.net.MediaType createConstant(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.collect.ImmutableListMultimap.of, com.google.common.net.MediaType.<init>, com.google.common.net.MediaType.addKnownType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.net.MediaType createConstantUtf8(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.net.MediaType.<init>, com.google.common.net.MediaType.addKnownType
        // Доступ к полям: com.google.common.net.MediaType.UTF_8_CONSTANT_PARAMETERS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.net.MediaType addKnownType(com.google.common.net.MediaType arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Map.put
        // Доступ к полям: com.google.common.net.MediaType.KNOWN_TYPES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private MediaType(java.lang.String arg0, java.lang.String arg1, com.google.common.collect.ImmutableListMultimap arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.net.MediaType.type, com.google.common.net.MediaType.subtype, com.google.common.net.MediaType.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String type() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.net.MediaType.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String subtype() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.net.MediaType.subtype
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableListMultimap parameters() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.net.MediaType.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Map parametersAsMap() {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.ImmutableListMultimap.asMap, com.google.common.net.MediaType$1.<init>, com.google.common.collect.Maps.transformValues
        // Доступ к полям: com.google.common.net.MediaType.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.base.Optional charset() {
        // Байткод инструкций: 32
        // Строковые константы: "charset", "Multiple charset values define..."
        // Вызовы методов: com.google.common.collect.ImmutableListMultimap.get, com.google.common.collect.ImmutableSet.copyOf, com.google.common.collect.ImmutableSet.size, com.google.common.base.Optional.absent, com.google.common.collect.Iterables.getOnlyElement
        // Доступ к полям: com.google.common.net.MediaType.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.net.MediaType withoutParameters() {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.collect.ImmutableListMultimap.isEmpty, com.google.common.net.MediaType.create
        // Доступ к полям: com.google.common.net.MediaType.parameters, com.google.common.net.MediaType.type, com.google.common.net.MediaType.subtype
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.net.MediaType withParameters(com.google.common.collect.Multimap arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.net.MediaType.create
        // Доступ к полям: com.google.common.net.MediaType.type, com.google.common.net.MediaType.subtype
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.net.MediaType withParameter(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 65
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.net.MediaType.normalizeToken, com.google.common.collect.ImmutableListMultimap.builder, com.google.common.collect.ImmutableListMultimap.entries, com.google.common.collect.ImmutableCollection.iterator и другие...
        // Доступ к полям: com.google.common.net.MediaType.parameters, com.google.common.net.MediaType.type, com.google.common.net.MediaType.subtype, com.google.common.net.MediaType.KNOWN_TYPES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.net.MediaType withCharset(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "charset"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.nio.charset.Charset.name, com.google.common.net.MediaType.withParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasWildcard() {
        // Байткод инструкций: 17
        // Строковые константы: "*", "*"
        // Вызовы методов: java.lang.String.equals
        // Доступ к полям: com.google.common.net.MediaType.type, com.google.common.net.MediaType.subtype
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean method1(com.google.common.net.MediaType arg0) {
        // Байткод инструкций: 38
        // Строковые константы: "*", "*"
        // Вызовы методов: java.lang.String.equals, com.google.common.collect.ImmutableListMultimap.entries, com.google.common.collect.ImmutableCollection.containsAll
        // Доступ к полям: com.google.common.net.MediaType.type, com.google.common.net.MediaType.subtype, com.google.common.net.MediaType.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static com.google.common.net.MediaType create(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ImmutableListMultimap.of, com.google.common.net.MediaType.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.net.MediaType createApplicationType(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Строковые константы: "application"
        // Вызовы методов: com.google.common.net.MediaType.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.net.MediaType createAudioType(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Строковые константы: "audio"
        // Вызовы методов: com.google.common.net.MediaType.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.net.MediaType createImageType(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Строковые константы: "image"
        // Вызовы методов: com.google.common.net.MediaType.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.net.MediaType createTextType(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Строковые константы: "text"
        // Вызовы методов: com.google.common.net.MediaType.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.net.MediaType createVideoType(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Строковые константы: "video"
        // Вызовы методов: com.google.common.net.MediaType.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.net.MediaType create(java.lang.String arg0, java.lang.String arg1, com.google.common.collect.Multimap arg2) {
        // Байткод инструкций: 76
        // Строковые константы: "*", "*", "A wildcard type cannot be used..."
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.net.MediaType.normalizeToken, java.lang.String.equals, com.google.common.base.Preconditions.checkArgument, com.google.common.collect.ImmutableListMultimap.builder и другие...
        // Доступ к полям: com.google.common.net.MediaType.KNOWN_TYPES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String normalizeToken(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.CharMatcher.matchesAllOf, com.google.common.base.Preconditions.checkArgument, com.google.common.base.Ascii.toLowerCase
        // Доступ к полям: com.google.common.net.MediaType.TOKEN_MATCHER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String normalizeParameterValue(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 11
        // Строковые константы: "charset"
        // Вызовы методов: java.lang.String.equals, com.google.common.base.Ascii.toLowerCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.net.MediaType parse(java.lang.String arg0) {
        // Байткод инструкций: 133
        // Строковые константы: "Could not parse '", "'"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.net.MediaType$Tokenizer.<init>, com.google.common.net.MediaType$Tokenizer.consumeToken, com.google.common.net.MediaType$Tokenizer.consumeCharacter, com.google.common.collect.ImmutableListMultimap.builder и другие...
        // Доступ к полям: com.google.common.net.MediaType.TOKEN_MATCHER, com.google.common.net.MediaType.LINEAR_WHITE_SPACE, com.google.common.net.MediaType.QUOTED_TEXT_MATCHER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: java.lang.String.equals, com.google.common.net.MediaType.parametersAsMap, java.util.Map.equals
        // Доступ к полям: com.google.common.net.MediaType.type, com.google.common.net.MediaType.subtype
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 30
        // Вызовы методов: com.google.common.net.MediaType.parametersAsMap, com.google.common.base.Objects.hashCode
        // Доступ к полям: com.google.common.net.MediaType.hashCode, com.google.common.net.MediaType.type, com.google.common.net.MediaType.subtype
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.net.MediaType.computeToString
        // Доступ к полям: com.google.common.net.MediaType.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String computeToString() {
        // Байткод инструкций: 38
        // Строковые константы: "; "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.google.common.collect.ImmutableListMultimap.isEmpty, com.google.common.net.MediaType$2.<init>, com.google.common.collect.Multimaps.transformValues
        // Доступ к полям: com.google.common.net.MediaType.type, com.google.common.net.MediaType.subtype, com.google.common.net.MediaType.parameters, com.google.common.net.MediaType.PARAMETER_JOINER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String escapeAndQuote(java.lang.String arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: java.lang.String.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.charAt, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.base.CharMatcher access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.net.MediaType.TOKEN_MATCHER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String access$100(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.net.MediaType.escapeAndQuote
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
