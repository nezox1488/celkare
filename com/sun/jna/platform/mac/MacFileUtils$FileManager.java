package com.sun.jna.platform.mac;

// Декомпилировано с демаппингом из: com/sun/jna/platform/mac/MacFileUtils$FileManager.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface MacFileUtils$FileManager implements com.sun.jna.Library {

    // ========== ПОЛЯ ==========
    public static final int kFSFileOperationDefaultOptions = 0;
    public static final int kFSFileOperationsOverwrite = 1;
    public static final int kFSFileOperationsSkipSourcePermissionErrors = 2;
    public static final int kFSFileOperationsDoNotMoveAcrossVolumes = 4;
    public static final int kFSFileOperationsSkipPreflight = 8;
    public static final com.sun.jna.platform.mac.MacFileUtils$FileManager INSTANCE;

    // ========== МЕТОДЫ ==========

    public abstract int FSPathMoveObjectToTrashSync(java.lang.String arg0, com.sun.jna.ptr.PointerByReference arg1, int arg2);

}
