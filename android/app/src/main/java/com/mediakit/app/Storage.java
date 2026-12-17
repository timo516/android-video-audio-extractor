package com.mediakit.app;

import android.content.Context;
import android.os.StatFs;
import java.io.File;
import kotlin.Metadata;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004J\u0016\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0004J\u000e\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000"}, d2 = {"Lcom/mediakit/app/Storage;", "", "()V", "HEADROOM", "", "aacBytes", "durationMs", "clearWorkDir", "", "ctx", "Landroid/content/Context;", "pcmBytes", "requireFree", "dir", "Ljava/io/File;", "needBytes", "workDir"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes.dex */
public final class Storage {
    private static final long HEADROOM = 52428800;
    public static final Storage INSTANCE = new Storage();

    public final long aacBytes(long durationMs) {
        if (durationMs > 0) {
            return durationMs * 24;
        }
        return 0L;
    }

    public final long pcmBytes(long durationMs) {
        if (durationMs > 0) {
            return durationMs << 4;
        }
        return 0L;
    }

    private Storage() {
    }

    public final void requireFree(File dir, long needBytes) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        if (needBytes > 0) {
            try {
                long availableBytes = new StatFs(dir.getAbsolutePath()).getAvailableBytes();
                if (availableBytes >= needBytes + HEADROOM) {
                    return;
                }
                throw new IllegalStateException("空间不够：这次需要约 " + Fmt.INSTANCE.humanSize(needBytes) + "（含临时文件余量 " + Fmt.INSTANCE.humanSize(HEADROOM) + "），可用只有 " + Fmt.INSTANCE.humanSize(availableBytes) + "。清点空间再试。");
            } catch (Throwable unused) {
            }
        }
    }

    public final File workDir(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        File file = new File(ctx.getCacheDir(), "audio_work");
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        throw new IllegalStateException("无法创建临时目录");
    }

    public final void clearWorkDir(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            FilesKt.deleteRecursively(new File(ctx.getCacheDir(), "audio_work"));
        } catch (Throwable unused) {
        }
    }
}
