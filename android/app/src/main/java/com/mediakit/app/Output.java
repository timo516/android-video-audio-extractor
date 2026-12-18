package com.mediakit.app;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.widget.Toast;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002J*\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0015\u001a\u00020\u0005H\u0002J\u0010\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0005H\u0002J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005J\u0016\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005J&\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0005J(\u0010!\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0005H\u0002J(\u0010\"\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0005H\u0003J\u0018\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0005H\u0002J\u001a\u0010%\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020\u0012H\u0002J\u0018\u0010'\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\r2\u0006\u0010$\u001a\u00020\u0010H\u0002J\u0010\u0010(\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0002J\b\u0010)\u001a\u0004\u0018\u00010\u0005J\u0018\u0010*\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010+\u001a\u00020\u0005H\u0002J\u0018\u0010,\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020\u0005H\u0002J\u0016\u0010/\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t"}, d2 = {"Lcom/mediakit/app/Output;", "", "()V", "FILE_MANAGERS", "", "", "<set-?>", "lastSaved", "getLastSaved", "()Ljava/lang/String;", "copyPath", "", "activity", "Landroid/app/Activity;", "savedPath", "dirIntent", "Landroid/content/Intent;", "dirUri", "Landroid/net/Uri;", "type", "pkg", "rel", "documentDirUri", "openFolder", "", "promptSaved", "publish", "ctx", "Landroid/content/Context;", "src", "Ljava/io/File;", "displayName", "mime", "publishLegacy", "publishScoped", "putPathExtras", "intent", "queryDisplayName", "uri", "startQuietly", "storageRelDir", "takeLastSaved", "toast", "msg", "uniqueFile", "dir", "name", "viewInFileManager"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes.dex */
public final class Output {
    private static volatile String lastSaved;
    public static final Output INSTANCE = new Output();
    private static final List<String> FILE_MANAGERS = java.util.Arrays.asList("com.android.fileexplorer", "com.mi.android.globalFileexplorer", "com.oplus.filemanager", "com.coloros.filemanager", "com.oppo.filemanager", "com.oneplus.filemanager", "com.vivo.filemanager", "com.bbk.fileexplorer", "com.huawei.hidisk", "com.huawei.filemanager", "com.hihonor.filemanager", "com.sec.android.app.myfiles", "com.meizu.filemanager", "com.zui.filemanager", "com.android.documentsui", "com.google.android.documentsui");

    private Output() {
    }

    public final String getLastSaved() {
        return lastSaved;
    }

    public final String takeLastSaved() {
        String str = lastSaved;
        lastSaved = null;
        return str;
    }

    public final String publish(Context ctx, File src, String displayName, String mime) throws IOException {
        String publishLegacy;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(mime, "mime");
        if (Build.VERSION.SDK_INT >= 29) {
            publishLegacy = publishScoped(ctx, src, displayName, mime);
        } else {
            publishLegacy = publishLegacy(ctx, src, displayName, mime);
        }
        lastSaved = publishLegacy;
        return publishLegacy;
    }

    private final String publishScoped(Context ctx, File src, String displayName, String mime) {
        ContentResolver contentResolver = ctx.getContentResolver();
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", displayName);
        contentValues.put("mime_type", mime);
        contentValues.put("relative_path", Environment.DIRECTORY_DOWNLOADS + "/");
        contentValues.put("is_pending", (Integer) 1);
        Uri insert = contentResolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues);
        if (insert == null) {
            throw new IllegalStateException("创建文件失败（没有写入权限？）");
        }
        try {
            OutputStream openOutputStream = contentResolver.openOutputStream(insert);
            if (openOutputStream != null) {
                try {
                    FileInputStream fileInputStream = new FileInputStream(src);
                    try {
                        ByteStreamsKt.copyTo(fileInputStream, openOutputStream, 8192);
                        CloseableKt.closeFinally(fileInputStream, null);
                        CloseableKt.closeFinally(openOutputStream, null);
                        ContentValues contentValues2 = new ContentValues();
                        contentValues2.put("is_pending", (Integer) 0);
                        Unit unit = Unit.INSTANCE;
                        contentResolver.update(insert, contentValues2, null, null);
                        String queryDisplayName = queryDisplayName(ctx, insert);
                        if (queryDisplayName != null) {
                            displayName = queryDisplayName;
                        }
                        return "Download/" + displayName;
                    } finally {
                    }
                } finally {
                }
            } else {
                throw new IllegalStateException("打开输出流失败");
            }
        } catch (Throwable th) {
            try {
                contentResolver.delete(insert, null, null);
            } catch (Throwable unused) {
            }
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th.getMessage(), th);
        }
    }

    private final String queryDisplayName(Context ctx, Uri uri) {
        try {
            Cursor query = ctx.getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
            if (query != null) {
                try {
                    String string = query.moveToFirst() ? query.getString(0) : null;
                    CloseableKt.closeFinally(query, null);
                    return string;
                } finally {
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private final String publishLegacy(Context ctx, File src, String displayName, String mime) throws IOException {
        File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
        if (!externalStoragePublicDirectory.exists() && !externalStoragePublicDirectory.mkdirs()) {
            throw new IllegalStateException("无法创建目录 " + externalStoragePublicDirectory.getAbsolutePath());
        }
        Intrinsics.checkNotNull(externalStoragePublicDirectory);
        File uniqueFile = uniqueFile(externalStoragePublicDirectory, displayName);
        FileInputStream fileInputStream = new FileInputStream(src);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(uniqueFile);
            try {
                ByteStreamsKt.copyTo(fileInputStream, fileOutputStream, 8192);
                CloseableKt.closeFinally(fileOutputStream, null);
                CloseableKt.closeFinally(fileInputStream, null);
                if (uniqueFile.length() == 0) {
                    uniqueFile.delete();
                    throw new IllegalStateException("写出来的文件是空的");
                }
                MediaScannerConnection.scanFile(ctx, new String[]{uniqueFile.getAbsolutePath()}, new String[]{mime}, null);
                String absolutePath = uniqueFile.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                return absolutePath;
            } finally {
            }
        } finally {
        }
    }

    private final File uniqueFile(File dir, String name) {
        String str;
        String str2;
        File file = new File(dir, name);
        if (file.exists()) {
            int lastIndexOf = name.lastIndexOf(46);
            if (lastIndexOf > 0) {
                str = name.substring(0, lastIndexOf);
                Intrinsics.checkNotNullExpressionValue(str, "substring(...)");
                str2 = name.substring(lastIndexOf);
                Intrinsics.checkNotNullExpressionValue(str2, "substring(...)");
            } else {
                str = name;
                str2 = "";
            }
            int i = 1;
            while (file.exists()) {
                file = new File(dir, str + " (" + i + ")" + str2);
                i++;
            }
        }
        return file;
    }

    public final void promptSaved(Activity activity, String savedPath) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(savedPath, "savedPath");
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        String substringAfterLast = StringsKt.substringAfterLast(savedPath, '/', "");
        new AlertDialog.Builder(activity).setTitle("✅ 已保存").setMessage(substringAfterLast + "\n\n位置：" + savedPath).setPositiveButton("查看", new AnonymousClass1(activity, savedPath)).setNegativeButton("知道了", (DialogInterface.OnClickListener) null).show();
    }

    /* renamed from: com.mediakit.app.Output$1, reason: invalid class name */
    class AnonymousClass1 implements DialogInterface.OnClickListener {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ String val$savedPath;

        AnonymousClass1(Activity activity, String str) {
            this.val$activity = activity;
            this.val$savedPath = str;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            Output.promptSaved$lambda$7(this.val$activity, this.val$savedPath, dialogInterface, i);
        }
    }

    static final void promptSaved$lambda$7(Activity activity, String savedPath, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(activity, "$activity");
        Intrinsics.checkNotNullParameter(savedPath, "$savedPath");
        INSTANCE.viewInFileManager(activity, savedPath);
    }

    public final void viewInFileManager(Activity activity, String savedPath) {
        boolean z;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(savedPath, "savedPath");
        try {
            z = openFolder(activity, savedPath);
        } catch (Throwable unused) {
            z = false;
        }
        if (z) {
            return;
        }
        copyPath(activity, savedPath);
        toast(activity, "没找到能打开的文件管理器；路径已复制到剪贴板");
    }

    public final boolean openFolder(Activity activity, String savedPath) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(savedPath, "savedPath");
        String storageRelDir = storageRelDir(savedPath);
        Uri documentDirUri = documentDirUri(storageRelDir);
        PackageManager packageManager = activity.getPackageManager();
        Iterator<String> it = FILE_MANAGERS.iterator();
        while (true) {
            Intent intent = null;
            if (!it.hasNext()) {
                return startQuietly(activity, dirIntent(documentDirUri, "vnd.android.document/directory", null, storageRelDir));
            }
            String next = it.next();
            if (startQuietly(activity, dirIntent(documentDirUri, "vnd.android.document/directory", next, storageRelDir)) || startQuietly(activity, dirIntent(documentDirUri, "resource/folder", next, storageRelDir))) {
                break;
            }
            try {
                intent = packageManager.getLaunchIntentForPackage(next);
            } catch (Throwable unused) {
            }
            if (intent != null) {
                intent.addFlags(268435456);
                putPathExtras(intent, storageRelDir);
                if (startQuietly(activity, intent)) {
                    break;
                }
            }
        }
        return true;
    }

    private final Intent dirIntent(Uri dirUri, String type, String pkg, String rel) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(dirUri, type);
        if (pkg != null) {
            intent.setPackage(pkg);
        }
        intent.addFlags(268435457);
        INSTANCE.putPathExtras(intent, rel);
        return intent;
    }

    private final void putPathExtras(Intent intent, String rel) {
        String absolutePath = new File(Environment.getExternalStorageDirectory(), rel).getAbsolutePath();
        intent.putExtra("explorer_path", absolutePath);
        intent.putExtra("currentPath", absolutePath);
        intent.putExtra("key_dir_path", absolutePath);
    }

    private final boolean startQuietly(Activity activity, Intent intent) {
        try {
            if (intent.resolveActivity(activity.getPackageManager()) == null) {
                return false;
            }
            activity.startActivity(intent);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private final Uri documentDirUri(String rel) {
        if (StringsKt.contains((CharSequence) rel, '/', false)) {
            rel = Uri.encode(rel);
        }
        Uri parse = Uri.parse("content://com.android.externalstorage.documents/document/primary:" + rel);
        Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
        return parse;
    }

    private final String storageRelDir(String savedPath) {
        String absolutePath = Environment.getExternalStorageDirectory().getAbsolutePath();
        String substringBeforeLast = StringsKt.substringBeforeLast(savedPath, '/', "");
        if (substringBeforeLast.startsWith(absolutePath + "/")) {
            return StringsKt.removePrefix(substringBeforeLast, (CharSequence) (absolutePath + "/"));
        }
        if (Intrinsics.areEqual(substringBeforeLast, absolutePath)) {
            return "";
        }
        if (substringBeforeLast.startsWith("/")) {
            String DIRECTORY_DOWNLOADS = Environment.DIRECTORY_DOWNLOADS;
            Intrinsics.checkNotNullExpressionValue(DIRECTORY_DOWNLOADS, "DIRECTORY_DOWNLOADS");
            return DIRECTORY_DOWNLOADS;
        }
        if (substringBeforeLast.length() != 0) {
            return substringBeforeLast;
        }
        String DIRECTORY_DOWNLOADS2 = Environment.DIRECTORY_DOWNLOADS;
        Intrinsics.checkNotNullExpressionValue(DIRECTORY_DOWNLOADS2, "DIRECTORY_DOWNLOADS");
        return DIRECTORY_DOWNLOADS2;
    }

    private final void copyPath(Activity activity, String savedPath) {
        try {
            Object systemService = activity.getSystemService("clipboard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("保存位置", savedPath));
        } catch (Throwable unused) {
        }
    }

    private final void toast(Activity activity, String msg) {
        try {
            Toast.makeText(activity, msg, 1).show();
        } catch (Throwable unused) {
        }
    }
}
