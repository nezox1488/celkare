package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/WinNT.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface WinNT implements com.sun.jna.platform.win32.WinError, com.sun.jna.platform.win32.WinDef, com.sun.jna.platform.win32.WinBase, com.sun.jna.platform.win32.BaseTSD {

    // ========== ПОЛЯ ==========
    public static final int DELETE = 65536;
    public static final int READ_CONTROL = 131072;
    public static final int WRITE_DAC = 262144;
    public static final int WRITE_OWNER = 524288;
    public static final int SYNCHRONIZE = 1048576;
    public static final int STANDARD_RIGHTS_REQUIRED = 983040;
    public static final int STANDARD_RIGHTS_READ = 131072;
    public static final int STANDARD_RIGHTS_WRITE = 131072;
    public static final int STANDARD_RIGHTS_EXECUTE = 131072;
    public static final int STANDARD_RIGHTS_ALL = 2031616;
    public static final int SPECIFIC_RIGHTS_ALL = 65535;
    public static final int TOKEN_ASSIGN_PRIMARY = 1;
    public static final int TOKEN_DUPLICATE = 2;
    public static final int TOKEN_IMPERSONATE = 4;
    public static final int TOKEN_QUERY = 8;
    public static final int TOKEN_QUERY_SOURCE = 16;
    public static final int TOKEN_ADJUST_PRIVILEGES = 32;
    public static final int TOKEN_ADJUST_GROUPS = 64;
    public static final int TOKEN_ADJUST_DEFAULT = 128;
    public static final int TOKEN_ADJUST_SESSIONID = 256;
    public static final int TOKEN_ALL_ACCESS_P = 983295;
    public static final int TOKEN_ALL_ACCESS = 983551;
    public static final int TOKEN_READ = 131080;
    public static final int TOKEN_WRITE = 131296;
    public static final int TOKEN_EXECUTE = 131072;
    public static final int THREAD_TERMINATE = 1;
    public static final int THREAD_SUSPEND_RESUME = 2;
    public static final int THREAD_GET_CONTEXT = 8;
    public static final int THREAD_SET_CONTEXT = 16;
    public static final int THREAD_QUERY_INFORMATION = 64;
    public static final int THREAD_SET_INFORMATION = 32;
    public static final int THREAD_SET_THREAD_TOKEN = 128;
    public static final int THREAD_IMPERSONATE = 256;
    public static final int THREAD_DIRECT_IMPERSONATION = 512;
    public static final int THREAD_SET_LIMITED_INFORMATION = 1024;
    public static final int THREAD_QUERY_LIMITED_INFORMATION = 2048;
    public static final int THREAD_ALL_ACCESS = 2032639;
    public static final int FILE_READ_DATA = 1;
    public static final int FILE_LIST_DIRECTORY = 1;
    public static final int FILE_WRITE_DATA = 2;
    public static final int FILE_ADD_FILE = 2;
    public static final int FILE_APPEND_DATA = 4;
    public static final int FILE_ADD_SUBDIRECTORY = 4;
    public static final int FILE_CREATE_PIPE_INSTANCE = 4;
    public static final int FILE_READ_EA = 8;
    public static final int FILE_WRITE_EA = 16;
    public static final int FILE_EXECUTE = 32;
    public static final int FILE_TRAVERSE = 32;
    public static final int FILE_DELETE_CHILD = 64;
    public static final int FILE_READ_ATTRIBUTES = 128;
    public static final int FILE_WRITE_ATTRIBUTES = 256;
    public static final int FILE_ALL_ACCESS = 2032127;
    public static final int FILE_GENERIC_READ = 1179785;
    public static final int FILE_GENERIC_WRITE = 1179926;
    public static final int FILE_GENERIC_EXECUTE = 1179808;
    public static final int CREATE_NEW = 1;
    public static final int CREATE_ALWAYS = 2;
    public static final int OPEN_EXISTING = 3;
    public static final int OPEN_ALWAYS = 4;
    public static final int TRUNCATE_EXISTING = 5;
    public static final int FILE_FLAG_WRITE_THROUGH = -2147483648;
    public static final int FILE_FLAG_OVERLAPPED = 1073741824;
    public static final int FILE_FLAG_NO_BUFFERING = 536870912;
    public static final int FILE_FLAG_RANDOM_ACCESS = 268435456;
    public static final int FILE_FLAG_SEQUENTIAL_SCAN = 134217728;
    public static final int FILE_FLAG_DELETE_ON_CLOSE = 67108864;
    public static final int FILE_FLAG_BACKUP_SEMANTICS = 33554432;
    public static final int FILE_FLAG_POSIX_SEMANTICS = 16777216;
    public static final int FILE_FLAG_OPEN_REPARSE_POINT = 2097152;
    public static final int FILE_FLAG_OPEN_NO_RECALL = 1048576;
    public static final int GENERIC_READ = -2147483648;
    public static final int GENERIC_WRITE = 1073741824;
    public static final int GENERIC_EXECUTE = 536870912;
    public static final int GENERIC_ALL = 268435456;
    public static final int ACCESS_SYSTEM_SECURITY = 16777216;
    public static final int PAGE_READONLY = 2;
    public static final int PAGE_READWRITE = 4;
    public static final int PAGE_WRITECOPY = 8;
    public static final int PAGE_EXECUTE = 16;
    public static final int PAGE_EXECUTE_READ = 32;
    public static final int PAGE_EXECUTE_READWRITE = 64;
    public static final int SECTION_QUERY = 1;
    public static final int SECTION_MAP_WRITE = 2;
    public static final int SECTION_MAP_READ = 4;
    public static final int SECTION_MAP_EXECUTE = 8;
    public static final int SECTION_EXTEND_SIZE = 16;
    public static final int FILE_SHARE_READ = 1;
    public static final int FILE_SHARE_WRITE = 2;
    public static final int FILE_SHARE_DELETE = 4;
    public static final int FILE_ATTRIBUTE_READONLY = 1;
    public static final int FILE_ATTRIBUTE_HIDDEN = 2;
    public static final int FILE_ATTRIBUTE_SYSTEM = 4;
    public static final int FILE_ATTRIBUTE_DIRECTORY = 16;
    public static final int FILE_ATTRIBUTE_ARCHIVE = 32;
    public static final int FILE_ATTRIBUTE_DEVICE = 64;
    public static final int FILE_ATTRIBUTE_NORMAL = 128;
    public static final int FILE_ATTRIBUTE_TEMPORARY = 256;
    public static final int FILE_ATTRIBUTE_SPARSE_FILE = 512;
    public static final int FILE_ATTRIBUTE_REPARSE_POINT = 1024;
    public static final int FILE_ATTRIBUTE_COMPRESSED = 2048;
    public static final int FILE_ATTRIBUTE_OFFLINE = 4096;
    public static final int FILE_ATTRIBUTE_NOT_CONTENT_INDEXED = 8192;
    public static final int FILE_ATTRIBUTE_ENCRYPTED = 16384;
    public static final int FILE_ATTRIBUTE_VIRTUAL = 65536;
    public static final int FILE_NOTIFY_CHANGE_FILE_NAME = 1;
    public static final int FILE_NOTIFY_CHANGE_DIR_NAME = 2;
    public static final int FILE_NOTIFY_CHANGE_NAME = 3;
    public static final int FILE_NOTIFY_CHANGE_ATTRIBUTES = 4;
    public static final int FILE_NOTIFY_CHANGE_SIZE = 8;
    public static final int FILE_NOTIFY_CHANGE_LAST_WRITE = 16;
    public static final int FILE_NOTIFY_CHANGE_LAST_ACCESS = 32;
    public static final int FILE_NOTIFY_CHANGE_CREATION = 64;
    public static final int FILE_NOTIFY_CHANGE_SECURITY = 256;
    public static final int FILE_ACTION_ADDED = 1;
    public static final int FILE_ACTION_REMOVED = 2;
    public static final int FILE_ACTION_MODIFIED = 3;
    public static final int FILE_ACTION_RENAMED_OLD_NAME = 4;
    public static final int FILE_ACTION_RENAMED_NEW_NAME = 5;
    public static final int FILE_CASE_SENSITIVE_SEARCH = 1;
    public static final int FILE_CASE_PRESERVED_NAMES = 2;
    public static final int FILE_UNICODE_ON_DISK = 4;
    public static final int FILE_PERSISTENT_ACLS = 8;
    public static final int FILE_FILE_COMPRESSION = 16;
    public static final int FILE_VOLUME_QUOTAS = 32;
    public static final int FILE_SUPPORTS_SPARSE_FILES = 64;
    public static final int FILE_SUPPORTS_REPARSE_POINTS = 128;
    public static final int FILE_SUPPORTS_REMOTE_STORAGE = 256;
    public static final int FILE_VOLUME_IS_COMPRESSED = 32768;
    public static final int FILE_SUPPORTS_OBJECT_IDS = 65536;
    public static final int FILE_SUPPORTS_ENCRYPTION = 131072;
    public static final int FILE_NAMED_STREAMS = 262144;
    public static final int FILE_READ_ONLY_VOLUME = 524288;
    public static final int FILE_SEQUENTIAL_WRITE_ONCE = 1048576;
    public static final int FILE_SUPPORTS_TRANSACTIONS = 2097152;
    public static final int KEY_QUERY_VALUE = 1;
    public static final int KEY_SET_VALUE = 2;
    public static final int KEY_CREATE_SUB_KEY = 4;
    public static final int KEY_ENUMERATE_SUB_KEYS = 8;
    public static final int KEY_NOTIFY = 16;
    public static final int KEY_CREATE_LINK = 32;
    public static final int KEY_WOW64_32KEY = 512;
    public static final int KEY_WOW64_64KEY = 256;
    public static final int KEY_WOW64_RES = 768;
    public static final int KEY_READ = 131097;
    public static final int KEY_WRITE = 131078;
    public static final int KEY_EXECUTE = 131097;
    public static final int KEY_ALL_ACCESS = 2031679;
    public static final int REG_OPTION_RESERVED = 0;
    public static final int REG_OPTION_NON_VOLATILE = 0;
    public static final int REG_OPTION_VOLATILE = 1;
    public static final int REG_OPTION_CREATE_LINK = 2;
    public static final int REG_OPTION_BACKUP_RESTORE = 4;
    public static final int REG_OPTION_OPEN_LINK = 8;
    public static final int REG_LEGAL_OPTION = 15;
    public static final int REG_CREATED_NEW_KEY = 1;
    public static final int REG_OPENED_EXISTING_KEY = 2;
    public static final int REG_STANDARD_FORMAT = 1;
    public static final int REG_LATEST_FORMAT = 2;
    public static final int REG_NO_COMPRESSION = 4;
    public static final int REG_WHOLE_HIVE_VOLATILE = 1;
    public static final int REG_REFRESH_HIVE = 2;
    public static final int REG_NO_LAZY_FLUSH = 4;
    public static final int REG_FORCE_RESTORE = 8;
    public static final int REG_APP_HIVE = 16;
    public static final int REG_PROCESS_PRIVATE = 32;
    public static final int REG_START_JOURNAL = 64;
    public static final int REG_HIVE_EXACT_FILE_GROWTH = 128;
    public static final int REG_HIVE_NO_RM = 256;
    public static final int REG_HIVE_SINGLE_LOG = 512;
    public static final int REG_FORCE_UNLOAD = 1;
    public static final int REG_NOTIFY_CHANGE_NAME = 1;
    public static final int REG_NOTIFY_CHANGE_ATTRIBUTES = 2;
    public static final int REG_NOTIFY_CHANGE_LAST_SET = 4;
    public static final int REG_NOTIFY_CHANGE_SECURITY = 8;
    public static final int REG_LEGAL_CHANGE_FILTER = 15;
    public static final int REG_NONE = 0;
    public static final int REG_SZ = 1;
    public static final int REG_EXPAND_SZ = 2;
    public static final int REG_BINARY = 3;
    public static final int REG_DWORD = 4;
    public static final int REG_DWORD_LITTLE_ENDIAN = 4;
    public static final int REG_DWORD_BIG_ENDIAN = 5;
    public static final int REG_LINK = 6;
    public static final int REG_MULTI_SZ = 7;
    public static final int REG_RESOURCE_LIST = 8;
    public static final int REG_FULL_RESOURCE_DESCRIPTOR = 9;
    public static final int REG_RESOURCE_REQUIREMENTS_LIST = 10;
    public static final int REG_QWORD = 11;
    public static final int REG_QWORD_LITTLE_ENDIAN = 11;
    public static final int SID_REVISION = 1;
    public static final int SID_MAX_SUB_AUTHORITIES = 15;
    public static final int SID_RECOMMENDED_SUB_AUTHORITIES = 1;
    public static final int SECURITY_MAX_SID_SIZE = 68;
    public static final int VER_EQUAL = 1;
    public static final int VER_GREATER = 2;
    public static final int VER_GREATER_EQUAL = 3;
    public static final int VER_LESS = 4;
    public static final int VER_LESS_EQUAL = 5;
    public static final int VER_AND = 6;
    public static final int VER_OR = 7;
    public static final int VER_CONDITION_MASK = 7;
    public static final int VER_NUM_BITS_PER_CONDITION_MASK = 3;
    public static final int VER_MINORVERSION = 1;
    public static final int VER_MAJORVERSION = 2;
    public static final int VER_BUILDNUMBER = 4;
    public static final int VER_PLATFORMID = 8;
    public static final int VER_SERVICEPACKMINOR = 16;
    public static final int VER_SERVICEPACKMAJOR = 32;
    public static final int VER_SUITENAME = 64;
    public static final int VER_PRODUCT_TYPE = 128;
    public static final int VER_NT_WORKSTATION = 1;
    public static final int VER_NT_DOMAIN_CONTROLLER = 2;
    public static final int VER_NT_SERVER = 3;
    public static final int VER_PLATFORM_WIN32s = 0;
    public static final int VER_PLATFORM_WIN32_WINDOWS = 1;
    public static final int VER_PLATFORM_WIN32_NT = 2;
    public static final int EVENTLOG_SEQUENTIAL_READ = 1;
    public static final int EVENTLOG_SEEK_READ = 2;
    public static final int EVENTLOG_FORWARDS_READ = 4;
    public static final int EVENTLOG_BACKWARDS_READ = 8;
    public static final int EVENTLOG_SUCCESS = 0;
    public static final int EVENTLOG_ERROR_TYPE = 1;
    public static final int EVENTLOG_WARNING_TYPE = 2;
    public static final int EVENTLOG_INFORMATION_TYPE = 4;
    public static final int EVENTLOG_AUDIT_SUCCESS = 8;
    public static final int EVENTLOG_AUDIT_FAILURE = 16;
    public static final int SERVICE_KERNEL_DRIVER = 1;
    public static final int SERVICE_FILE_SYSTEM_DRIVER = 2;
    public static final int SERVICE_ADAPTER = 4;
    public static final int SERVICE_RECOGNIZER_DRIVER = 8;
    public static final int SERVICE_DRIVER = 11;
    public static final int SERVICE_WIN32_OWN_PROCESS = 16;
    public static final int SERVICE_WIN32_SHARE_PROCESS = 32;
    public static final int SERVICE_WIN32 = 48;
    public static final int SERVICE_INTERACTIVE_PROCESS = 256;
    public static final int SERVICE_TYPE_ALL = 319;
    public static final int STATUS_PENDING = 259;
    public static final java.lang.String SE_CREATE_TOKEN_NAME = "SeCreateTokenPrivilege";
    public static final java.lang.String SE_ASSIGNPRIMARYTOKEN_NAME = "SeAssignPrimaryTokenPrivilege";
    public static final java.lang.String SE_LOCK_MEMORY_NAME = "SeLockMemoryPrivilege";
    public static final java.lang.String SE_INCREASE_QUOTA_NAME = "SeIncreaseQuotaPrivilege";
    public static final java.lang.String SE_UNSOLICITED_INPUT_NAME = "SeUnsolicitedInputPrivilege";
    public static final java.lang.String SE_MACHINE_ACCOUNT_NAME = "SeMachineAccountPrivilege";
    public static final java.lang.String SE_TCB_NAME = "SeTcbPrivilege";
    public static final java.lang.String SE_SECURITY_NAME = "SeSecurityPrivilege";
    public static final java.lang.String SE_TAKE_OWNERSHIP_NAME = "SeTakeOwnershipPrivilege";
    public static final java.lang.String SE_LOAD_DRIVER_NAME = "SeLoadDriverPrivilege";
    public static final java.lang.String SE_SYSTEM_PROFILE_NAME = "SeSystemProfilePrivilege";
    public static final java.lang.String SE_SYSTEMTIME_NAME = "SeSystemtimePrivilege";
    public static final java.lang.String SE_PROF_SINGLE_PROCESS_NAME = "SeProfileSingleProcessPrivilege";
    public static final java.lang.String SE_INC_BASE_PRIORITY_NAME = "SeIncreaseBasePriorityPrivilege";
    public static final java.lang.String SE_CREATE_PAGEFILE_NAME = "SeCreatePagefilePrivilege";
    public static final java.lang.String SE_CREATE_PERMANENT_NAME = "SeCreatePermanentPrivilege";
    public static final java.lang.String SE_BACKUP_NAME = "SeBackupPrivilege";
    public static final java.lang.String SE_RESTORE_NAME = "SeRestorePrivilege";
    public static final java.lang.String SE_SHUTDOWN_NAME = "SeShutdownPrivilege";
    public static final java.lang.String SE_DEBUG_NAME = "SeDebugPrivilege";
    public static final java.lang.String SE_AUDIT_NAME = "SeAuditPrivilege";
    public static final java.lang.String SE_SYSTEM_ENVIRONMENT_NAME = "SeSystemEnvironmentPrivilege";
    public static final java.lang.String SE_CHANGE_NOTIFY_NAME = "SeChangeNotifyPrivilege";
    public static final java.lang.String SE_REMOTE_SHUTDOWN_NAME = "SeRemoteShutdownPrivilege";
    public static final java.lang.String SE_UNDOCK_NAME = "SeUndockPrivilege";
    public static final java.lang.String SE_SYNC_AGENT_NAME = "SeSyncAgentPrivilege";
    public static final java.lang.String SE_ENABLE_DELEGATION_NAME = "SeEnableDelegationPrivilege";
    public static final java.lang.String SE_MANAGE_VOLUME_NAME = "SeManageVolumePrivilege";
    public static final java.lang.String SE_IMPERSONATE_NAME = "SeImpersonatePrivilege";
    public static final java.lang.String SE_CREATE_GLOBAL_NAME = "SeCreateGlobalPrivilege";
    public static final int SE_PRIVILEGE_ENABLED_BY_DEFAULT = 1;
    public static final int SE_PRIVILEGE_ENABLED = 2;
    public static final int SE_PRIVILEGE_REMOVED = 4;
    public static final int SE_PRIVILEGE_USED_FOR_ACCESS = -2147483648;
    public static final int PROCESS_TERMINATE = 1;
    public static final int PROCESS_SYNCHRONIZE = 1048576;
    public static final int OWNER_SECURITY_INFORMATION = 1;
    public static final int GROUP_SECURITY_INFORMATION = 2;
    public static final int DACL_SECURITY_INFORMATION = 4;
    public static final int SACL_SECURITY_INFORMATION = 8;
    public static final int LABEL_SECURITY_INFORMATION = 16;
    public static final int PROTECTED_DACL_SECURITY_INFORMATION = -2147483648;
    public static final int PROTECTED_SACL_SECURITY_INFORMATION = 1073741824;
    public static final int UNPROTECTED_DACL_SECURITY_INFORMATION = 536870912;
    public static final int UNPROTECTED_SACL_SECURITY_INFORMATION = 268435456;
    public static final byte ACCESS_ALLOWED_ACE_TYPE = 0;
    public static final byte ACCESS_DENIED_ACE_TYPE = 1;
    public static final byte SYSTEM_AUDIT_ACE_TYPE = 2;
    public static final byte SYSTEM_ALARM_ACE_TYPE = 3;
    public static final byte ACCESS_ALLOWED_COMPOUND_ACE_TYPE = 4;
    public static final byte ACCESS_ALLOWED_OBJECT_ACE_TYPE = 5;
    public static final byte ACCESS_DENIED_OBJECT_ACE_TYPE = 6;
    public static final byte SYSTEM_AUDIT_OBJECT_ACE_TYPE = 7;
    public static final byte SYSTEM_ALARM_OBJECT_ACE_TYPE = 8;
    public static final byte ACCESS_ALLOWED_CALLBACK_ACE_TYPE = 9;
    public static final byte ACCESS_DENIED_CALLBACK_ACE_TYPE = 10;
    public static final byte ACCESS_ALLOWED_CALLBACK_OBJECT_ACE_TYPE = 11;
    public static final byte ACCESS_DENIED_CALLBACK_OBJECT_ACE_TYPE = 12;
    public static final byte SYSTEM_AUDIT_CALLBACK_ACE_TYPE = 13;
    public static final byte SYSTEM_ALARM_CALLBACK_ACE_TYPE = 14;
    public static final byte SYSTEM_AUDIT_CALLBACK_OBJECT_ACE_TYPE = 15;
    public static final byte SYSTEM_ALARM_CALLBACK_OBJECT_ACE_TYPE = 16;
    public static final byte SYSTEM_MANDATORY_LABEL_ACE_TYPE = 17;
    public static final byte OBJECT_INHERIT_ACE = 1;
    public static final byte CONTAINER_INHERIT_ACE = 2;
    public static final byte NO_PROPAGATE_INHERIT_ACE = 4;
    public static final byte INHERIT_ONLY_ACE = 8;
    public static final byte INHERITED_ACE = 16;
    public static final byte VALID_INHERIT_FLAGS = 31;

    // ========== МЕТОДЫ ==========

    public abstract com.sun.jna.Pointer LocalFree(com.sun.jna.Pointer arg0);

    public abstract com.sun.jna.Pointer GlobalFree(com.sun.jna.Pointer arg0);

    public abstract com.sun.jna.platform.win32.WinDef$HMODULE GetModuleHandle(java.lang.String arg0);

    public abstract void GetSystemTime(com.sun.jna.platform.win32.WinBase$SYSTEMTIME arg0);

    public abstract int GetTickCount();

    public abstract int GetCurrentThreadId();

    public abstract com.sun.jna.platform.win32.WinNT$HANDLE GetCurrentThread();

    public abstract int GetCurrentProcessId();

    public abstract com.sun.jna.platform.win32.WinNT$HANDLE GetCurrentProcess();

    public abstract int GetProcessId(com.sun.jna.platform.win32.WinNT$HANDLE arg0);

    public abstract int GetProcessVersion(int arg0);

    public abstract boolean GetExitCodeProcess(com.sun.jna.platform.win32.WinNT$HANDLE arg0, com.sun.jna.ptr.IntByReference arg1);

    public abstract boolean TerminateProcess(com.sun.jna.platform.win32.WinNT$HANDLE arg0, int arg1);

    public abstract int GetLastError();

    public abstract void SetLastError(int arg0);

    public abstract int GetDriveType(java.lang.String arg0);

    public abstract int FormatMessage(int arg0, com.sun.jna.Pointer arg1, int arg2, int arg3, com.sun.jna.Pointer arg4, int arg5, com.sun.jna.Pointer arg6);

    public abstract int FormatMessage(int arg0, com.sun.jna.Pointer arg1, int arg2, int arg3, com.sun.jna.ptr.PointerByReference arg4, int arg5, com.sun.jna.Pointer arg6);

    public abstract com.sun.jna.platform.win32.WinNT$HANDLE CreateFile(java.lang.String arg0, int arg1, int arg2, com.sun.jna.platform.win32.WinBase$SECURITY_ATTRIBUTES arg3, int arg4, int arg5, com.sun.jna.platform.win32.WinNT$HANDLE arg6);

    public abstract boolean CopyFile(java.lang.String arg0, java.lang.String arg1, boolean arg2);

    public abstract boolean MoveFile(java.lang.String arg0, java.lang.String arg1);

    public abstract boolean MoveFileEx(java.lang.String arg0, java.lang.String arg1, com.sun.jna.platform.win32.WinDef$DWORD arg2);

    public abstract boolean CreateDirectory(java.lang.String arg0, com.sun.jna.platform.win32.WinBase$SECURITY_ATTRIBUTES arg1);

    public abstract boolean ReadFile(com.sun.jna.platform.win32.WinNT$HANDLE arg0, com.sun.jna.Pointer arg1, int arg2, com.sun.jna.ptr.IntByReference arg3, com.sun.jna.platform.win32.WinBase$OVERLAPPED arg4);

    public abstract com.sun.jna.platform.win32.WinNT$HANDLE CreateIoCompletionPort(com.sun.jna.platform.win32.WinNT$HANDLE arg0, com.sun.jna.platform.win32.WinNT$HANDLE arg1, com.sun.jna.Pointer arg2, int arg3);

    public abstract boolean GetQueuedCompletionStatus(com.sun.jna.platform.win32.WinNT$HANDLE arg0, com.sun.jna.ptr.IntByReference arg1, com.sun.jna.platform.win32.BaseTSD$ULONG_PTRByReference arg2, com.sun.jna.ptr.PointerByReference arg3, int arg4);

    public abstract boolean PostQueuedCompletionStatus(com.sun.jna.platform.win32.WinNT$HANDLE arg0, int arg1, com.sun.jna.Pointer arg2, com.sun.jna.platform.win32.WinBase$OVERLAPPED arg3);

    public abstract int WaitForSingleObject(com.sun.jna.platform.win32.WinNT$HANDLE arg0, int arg1);

    public abstract int WaitForMultipleObjects(int arg0, com.sun.jna.platform.win32.WinNT$HANDLE[] arg1, boolean arg2, int arg3);

    public abstract boolean DuplicateHandle(com.sun.jna.platform.win32.WinNT$HANDLE arg0, com.sun.jna.platform.win32.WinNT$HANDLE arg1, com.sun.jna.platform.win32.WinNT$HANDLE arg2, com.sun.jna.platform.win32.WinNT$HANDLEByReference arg3, int arg4, boolean arg5, int arg6);

    public abstract boolean CloseHandle(com.sun.jna.platform.win32.WinNT$HANDLE arg0);

    public abstract boolean ReadDirectoryChangesW(com.sun.jna.platform.win32.WinNT$HANDLE arg0, com.sun.jna.platform.win32.WinNT$FILE_NOTIFY_INFORMATION arg1, int arg2, boolean arg3, int arg4, com.sun.jna.ptr.IntByReference arg5, com.sun.jna.platform.win32.WinBase$OVERLAPPED arg6, com.sun.jna.platform.win32.WinNT$OVERLAPPED_COMPLETION_ROUTINE arg7);

    public abstract int GetShortPathName(java.lang.String arg0, char[] arg1, int arg2);

    public abstract com.sun.jna.Pointer LocalAlloc(int arg0, int arg1);

    public abstract boolean WriteFile(com.sun.jna.platform.win32.WinNT$HANDLE arg0, byte[] arg1, int arg2, com.sun.jna.ptr.IntByReference arg3, com.sun.jna.platform.win32.WinBase$OVERLAPPED arg4);

    public abstract com.sun.jna.platform.win32.WinNT$HANDLE CreateEvent(com.sun.jna.platform.win32.WinBase$SECURITY_ATTRIBUTES arg0, boolean arg1, boolean arg2, java.lang.String arg3);

    public abstract boolean SetEvent(com.sun.jna.platform.win32.WinNT$HANDLE arg0);

    public abstract boolean PulseEvent(com.sun.jna.platform.win32.WinNT$HANDLE arg0);

    public abstract com.sun.jna.platform.win32.WinNT$HANDLE CreateFileMapping(com.sun.jna.platform.win32.WinNT$HANDLE arg0, com.sun.jna.platform.win32.WinBase$SECURITY_ATTRIBUTES arg1, int arg2, int arg3, int arg4, java.lang.String arg5);

    public abstract com.sun.jna.Pointer MapViewOfFile(com.sun.jna.platform.win32.WinNT$HANDLE arg0, int arg1, int arg2, int arg3, int arg4);

    public abstract boolean UnmapViewOfFile(com.sun.jna.Pointer arg0);

    public abstract boolean GetComputerName(char[] arg0, com.sun.jna.ptr.IntByReference arg1);

    public abstract com.sun.jna.platform.win32.WinNT$HANDLE OpenThread(int arg0, boolean arg1, int arg2);

    public abstract boolean CreateProcess(java.lang.String arg0, java.lang.String arg1, com.sun.jna.platform.win32.WinBase$SECURITY_ATTRIBUTES arg2, com.sun.jna.platform.win32.WinBase$SECURITY_ATTRIBUTES arg3, boolean arg4, com.sun.jna.platform.win32.WinDef$DWORD arg5, com.sun.jna.Pointer arg6, java.lang.String arg7, com.sun.jna.platform.win32.WinBase$STARTUPINFO arg8, com.sun.jna.platform.win32.WinBase$PROCESS_INFORMATION$ByReference arg9);

    public abstract com.sun.jna.platform.win32.WinNT$HANDLE OpenProcess(int arg0, boolean arg1, int arg2);

    public abstract com.sun.jna.platform.win32.WinDef$DWORD GetTempPath(com.sun.jna.platform.win32.WinDef$DWORD arg0, char[] arg1);

    public abstract boolean SetEnvironmentVariable(java.lang.String arg0, java.lang.String arg1);

    public abstract com.sun.jna.platform.win32.WinDef$DWORD GetVersion();

    public abstract boolean GetVersionEx(com.sun.jna.platform.win32.WinNT$OSVERSIONINFO arg0);

    public abstract boolean GetVersionEx(com.sun.jna.platform.win32.WinNT$OSVERSIONINFOEX arg0);

    public abstract void GetSystemInfo(com.sun.jna.platform.win32.WinBase$SYSTEM_INFO arg0);

    public abstract void GetNativeSystemInfo(com.sun.jna.platform.win32.WinBase$SYSTEM_INFO arg0);

    public abstract boolean IsWow64Process(com.sun.jna.platform.win32.WinNT$HANDLE arg0, com.sun.jna.ptr.IntByReference arg1);

    public abstract boolean GlobalMemoryStatusEx(com.sun.jna.platform.win32.WinBase$MEMORYSTATUSEX arg0);

    public abstract boolean GetFileTime(com.sun.jna.platform.win32.WinNT$HANDLE arg0, com.sun.jna.platform.win32.WinBase$FILETIME$ByReference arg1, com.sun.jna.platform.win32.WinBase$FILETIME$ByReference arg2, com.sun.jna.platform.win32.WinBase$FILETIME$ByReference arg3);

    public abstract int SetFileTime(com.sun.jna.platform.win32.WinNT$HANDLE arg0, com.sun.jna.platform.win32.WinBase$FILETIME arg1, com.sun.jna.platform.win32.WinBase$FILETIME arg2, com.sun.jna.platform.win32.WinBase$FILETIME arg3);

    public abstract boolean SetFileAttributes(java.lang.String arg0, com.sun.jna.platform.win32.WinDef$DWORD arg1);

    public abstract com.sun.jna.platform.win32.WinDef$DWORD GetLogicalDriveStrings(com.sun.jna.platform.win32.WinDef$DWORD arg0, char[] arg1);

    public abstract boolean GetDiskFreeSpaceEx(java.lang.String arg0, com.sun.jna.platform.win32.WinNT$LARGE_INTEGER$ByReference arg1, com.sun.jna.platform.win32.WinNT$LARGE_INTEGER$ByReference arg2, com.sun.jna.platform.win32.WinNT$LARGE_INTEGER$ByReference arg3);

    public abstract boolean DeleteFile(java.lang.String arg0);

    public abstract boolean CreatePipe(com.sun.jna.platform.win32.WinNT$HANDLEByReference arg0, com.sun.jna.platform.win32.WinNT$HANDLEByReference arg1, com.sun.jna.platform.win32.WinBase$SECURITY_ATTRIBUTES arg2, int arg3);

    public abstract boolean SetHandleInformation(com.sun.jna.platform.win32.WinNT$HANDLE arg0, int arg1, int arg2);

    public abstract int GetFileAttributes(java.lang.String arg0);

    public abstract boolean DeviceIoControl(com.sun.jna.platform.win32.WinNT$HANDLE arg0, int arg1, com.sun.jna.Pointer arg2, int arg3, com.sun.jna.Pointer arg4, int arg5, com.sun.jna.ptr.IntByReference arg6, com.sun.jna.Pointer arg7);

    public abstract boolean GetDiskFreeSpaceEx(java.lang.String arg0, com.sun.jna.ptr.LongByReference arg1, com.sun.jna.ptr.LongByReference arg2, com.sun.jna.ptr.LongByReference arg3);

    public abstract com.sun.jna.platform.win32.WinNT$HANDLE CreateToolhelp32Snapshot(com.sun.jna.platform.win32.WinDef$DWORD arg0, com.sun.jna.platform.win32.WinDef$DWORD arg1);

    public abstract boolean Process32First(com.sun.jna.platform.win32.WinNT$HANDLE arg0, com.sun.jna.platform.win32.Tlhelp32$PROCESSENTRY32$ByReference arg1);

    public abstract boolean Process32Next(com.sun.jna.platform.win32.WinNT$HANDLE arg0, com.sun.jna.platform.win32.Tlhelp32$PROCESSENTRY32$ByReference arg1);

}
