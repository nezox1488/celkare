package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/SCSU.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

abstract interface SCSU {

    // ========== ПОЛЯ ==========
    public static final int COMPRESSIONOFFSET = 128;
    public static final int NUMWINDOWS = 8;
    public static final int NUMSTATICWINDOWS = 8;
    public static final int INVALIDWINDOW = -1;
    public static final int INVALIDCHAR = -1;
    public static final int SINGLEBYTEMODE = 0;
    public static final int UNICODEMODE = 1;
    public static final int MAXINDEX = 255;
    public static final int RESERVEDINDEX = 0;
    public static final int LATININDEX = 249;
    public static final int IPAEXTENSIONINDEX = 250;
    public static final int GREEKINDEX = 251;
    public static final int ARMENIANINDEX = 252;
    public static final int HIRAGANAINDEX = 253;
    public static final int KATAKANAINDEX = 254;
    public static final int HALFWIDTHKATAKANAINDEX = 255;
    public static final int SDEFINEX = 11;
    public static final int SRESERVED = 12;
    public static final int SQUOTEU = 14;
    public static final int SCHANGEU = 15;
    public static final int SQUOTE0 = 1;
    public static final int SQUOTE1 = 2;
    public static final int SQUOTE2 = 3;
    public static final int SQUOTE3 = 4;
    public static final int SQUOTE4 = 5;
    public static final int SQUOTE5 = 6;
    public static final int SQUOTE6 = 7;
    public static final int SQUOTE7 = 8;
    public static final int SCHANGE0 = 16;
    public static final int SCHANGE1 = 17;
    public static final int SCHANGE2 = 18;
    public static final int SCHANGE3 = 19;
    public static final int SCHANGE4 = 20;
    public static final int SCHANGE5 = 21;
    public static final int SCHANGE6 = 22;
    public static final int SCHANGE7 = 23;
    public static final int SDEFINE0 = 24;
    public static final int SDEFINE1 = 25;
    public static final int SDEFINE2 = 26;
    public static final int SDEFINE3 = 27;
    public static final int SDEFINE4 = 28;
    public static final int SDEFINE5 = 29;
    public static final int SDEFINE6 = 30;
    public static final int SDEFINE7 = 31;
    public static final int UCHANGE0 = 224;
    public static final int UCHANGE1 = 225;
    public static final int UCHANGE2 = 226;
    public static final int UCHANGE3 = 227;
    public static final int UCHANGE4 = 228;
    public static final int UCHANGE5 = 229;
    public static final int UCHANGE6 = 230;
    public static final int UCHANGE7 = 231;
    public static final int UDEFINE0 = 232;
    public static final int UDEFINE1 = 233;
    public static final int UDEFINE2 = 234;
    public static final int UDEFINE3 = 235;
    public static final int UDEFINE4 = 236;
    public static final int UDEFINE5 = 237;
    public static final int UDEFINE6 = 238;
    public static final int UDEFINE7 = 239;
    public static final int UQUOTEU = 240;
    public static final int UDEFINEX = 241;
    public static final int URESERVED = 242;
    public static final int[] sOffsetTable;
    public static final int[] sOffsets;

    // ========== МЕТОДЫ ==========

}
