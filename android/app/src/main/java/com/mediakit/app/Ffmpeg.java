package com.mediakit.app;

import android.content.Context;
import android.os.Build;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bJ:\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000"}, d2 = {"Lcom/mediakit/app/Ffmpeg;", "", "()V", "cached", "Ljava/io/File;", "available", "", "ctx", "Landroid/content/Context;", "bin", "run", "", "args", "", "totalUs", "", "onProgress", "Lkotlin/Function1;", "", ""}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes.dex */
public final class Ffmpeg {
    public static final Ffmpeg INSTANCE = new Ffmpeg();
    private static volatile File cached;

    private Ffmpeg() {
    }

    public final File bin(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        File file = cached;
        if (file != null) {
            return file;
        }
        File file2 = new File(ctx.getApplicationInfo().nativeLibraryDir, "libffmpeg.so");
        cached = file2;
        return file2;
    }

    public final boolean available(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        File bin = bin(ctx);
        return bin.exists() && bin.canExecute();
    }

    public final String run(Context ctx, List<String> args, long totalUs, Function1<? super Float, Unit> onProgress) {
        int i;
        List takeLast;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(onProgress, "onProgress");
        ArrayList arrayList = new ArrayList(args.size() + 8);
        arrayList.add(bin(ctx).getAbsolutePath());
        arrayList.addAll(args);
        arrayList.addAll(CollectionsKt.listOf((Object[]) new String[]{"-progress", "pipe:1", "-nostats", "-loglevel", "error", "-hide_banner"}));
        ProcessBuilder processBuilder = new ProcessBuilder(arrayList);
        processBuilder.directory(ctx.getCacheDir());
        try {
            Process start = processBuilder.start();
            long coerceIn = totalUs > 0 ? RangesKt.coerceIn(((totalUs / 1000) << 2) + 120000, 180000L, 21600000L) : 1800000L;
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
            Thread thread = new Thread(new AnonymousClass1(atomicBoolean2, coerceIn, atomicBoolean, start));
            thread.setDaemon(true);
            thread.start();
            List synchronizedList = Collections.synchronizedList(new ArrayList(256));
            Thread thread2 = new Thread(new AnonymousClass2(start, synchronizedList));
            thread2.setDaemon(true);
            thread2.start();
            try {
                try {
                    InputStream inputStream = start.getInputStream();
                    Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                    Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
                    TextStreamsKt.forEachLine(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, ConstantsKt.DEFAULT_BUFFER_SIZE), new AnonymousClass3(onProgress, totalUs));
                } catch (Throwable unused) {
                    start.destroy();
                }
            } catch (Throwable unused2) {
            }
            try {
                i = start.waitFor();
            } catch (Throwable unused3) {
                start.destroy();
                i = -1;
            }
            atomicBoolean2.set(true);
            try {
                thread2.join(1000L);
            } catch (Throwable unused4) {
            }
            try {
                start.getInputStream().close();
            } catch (Throwable unused5) {
            }
            try {
                start.getErrorStream().close();
            } catch (Throwable unused6) {
            }
            if (atomicBoolean.get()) {
                return "处理超时（超过 " + (coerceIn / LongTask.THRESHOLD_MS) + " 分钟），已强制停止。文件可能损坏或太大";
            }
            if (i == 0) {
                return null;
            }
            Intrinsics.checkNotNull(synchronizedList);
            synchronized (synchronizedList) {
                takeLast = CollectionsKt.takeLast(synchronizedList, 6);
            }
            String charSequence = StringsKt.trim((CharSequence) Ffmpeg$$ExternalSyntheticBackport0.m("\n", takeLast)).toString();
            if (charSequence.length() != 0) {
                return charSequence;
            }
            return "ffmpeg 退出码 " + i;
        } catch (Throwable th) {
            return "启动失败: " + th.getMessage();
        }
    }

    /* renamed from: com.mediakit.app.Ffmpeg$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ AtomicBoolean val$atomicBoolean;
        final /* synthetic */ AtomicBoolean val$atomicBoolean2;
        final /* synthetic */ long val$jCoerceIn;
        final /* synthetic */ Process val$processStart;

        AnonymousClass1(AtomicBoolean atomicBoolean, long j, AtomicBoolean atomicBoolean2, Process process) {
            this.val$atomicBoolean2 = atomicBoolean;
            this.val$jCoerceIn = j;
            this.val$atomicBoolean = atomicBoolean2;
            this.val$processStart = process;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Ffmpeg.run$lambda$1(this.val$atomicBoolean2, this.val$jCoerceIn, this.val$atomicBoolean, this.val$processStart);
        }
    }

    /* renamed from: com.mediakit.app.Ffmpeg$2, reason: invalid class name */
    class AnonymousClass2 implements Runnable {
        final /* synthetic */ List val$listSynchronizedList;
        final /* synthetic */ Process val$processStart;

        AnonymousClass2(Process process, List list) {
            this.val$processStart = process;
            this.val$listSynchronizedList = list;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Ffmpeg.run$lambda$2(this.val$processStart, this.val$listSynchronizedList);
        }
    }

    /* renamed from: com.mediakit.app.Ffmpeg$3, reason: invalid class name */
    class AnonymousClass3 implements Function1<String, Unit> {
        final /* synthetic */ Function1 val$onProgress;
        final /* synthetic */ long val$totalUs;

        AnonymousClass3(Function1 function1, long j) {
            this.val$onProgress = function1;
            this.val$totalUs = j;
        }

        @Override // kotlin.jvm.functions.Function1
        public Unit invoke(String str) {
            invoke2(str);
            return Unit.INSTANCE;
        }

        public final void invoke2(String line) {
            Intrinsics.checkNotNullParameter(line, "line");
            int indexOf = line.indexOf(61);
            if (indexOf > 0) {
                String substring = line.substring(0, indexOf);
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                String substring2 = line.substring(indexOf + 1);
                Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                int hashCode = substring.hashCode();
                if (hashCode != -1577371545) {
                    if (hashCode == -1577371297) {
                        if (!substring.equals("out_time_us")) {
                            return;
                        }
                    } else {
                        if (hashCode == -1001078227 && substring.equals("progress") && Intrinsics.areEqual(StringsKt.trim((CharSequence) substring2).toString(), "end")) {
                            this.val$onProgress.invoke(Float.valueOf(1.0f));
                            return;
                        }
                        return;
                    }
                } else if (!substring.equals("out_time_ms")) {
                    return;
                }
                Long longOrNull = StringsKt.toLongOrNull(substring2);
                if (longOrNull == null || longOrNull.longValue() < 0 || this.val$totalUs <= 0) {
                    return;
                }
                this.val$onProgress.invoke(Float.valueOf(RangesKt.coerceIn(longOrNull.longValue() / this.val$totalUs, 0.0f, 1.0f)));
            }
        }
    }

    static final void run$lambda$1(AtomicBoolean finished, long j, AtomicBoolean timedOut, Process process) {
        Intrinsics.checkNotNullParameter(finished, "$finished");
        Intrinsics.checkNotNullParameter(timedOut, "$timedOut");
        long currentTimeMillis = System.currentTimeMillis();
        while (!finished.get()) {
            try {
                Thread.sleep(500L);
                if (System.currentTimeMillis() - currentTimeMillis > j) {
                    timedOut.set(true);
                    if (Build.VERSION.SDK_INT >= 26) {
                        process.destroyForcibly();
                    } else {
                        process.destroy();
                    }
                    return;
                }
            } catch (Throwable unused) {
                return;
            }
        }
    }

    static final void run$lambda$2(Process process, List list) {
        try {
            InputStream errorStream = process.getErrorStream();
            Intrinsics.checkNotNullExpressionValue(errorStream, "getErrorStream(...)");
            Reader inputStreamReader = new InputStreamReader(errorStream, Charsets.UTF_8);
            TextStreamsKt.forEachLine(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, ConstantsKt.DEFAULT_BUFFER_SIZE), new AnonymousClass4(list));
        } catch (Throwable unused) {
        }
    }

    /* renamed from: com.mediakit.app.Ffmpeg$4, reason: invalid class name */
    static class AnonymousClass4 implements Function1<String, Unit> {
        final /* synthetic */ List val$list;

        AnonymousClass4(List list) {
            this.val$list = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public Unit invoke(String str) {
            invoke2(str);
            return Unit.INSTANCE;
        }

        public final void invoke2(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (this.val$list.size() < 200) {
                this.val$list.add(it);
            }
        }
    }
}
