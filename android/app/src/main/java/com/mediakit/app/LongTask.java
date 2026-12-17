package com.mediakit.app;

import android.app.Activity;
import android.content.Context;
import android.widget.Toast;
import com.mediakit.app.WorkService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0004J\u000e\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0004J8\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u001e\b\u0002\u0010\u0011\u001a\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\f\u0018\u00010\u0012J\u000e\u0010\u0013\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000"}, d2 = {"Lcom/mediakit/app/LongTask;", "", "()V", "THRESHOLD_BYTES", "", "THRESHOLD_MS", "isLong", "", "ms", "isLongBytes", "bytes", "start", "", "activity", "Landroid/app/Activity;", WorkService.EXTRA_TITLE, "", "onResult", "Lkotlin/Function2;", "stop"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes.dex */
public final class LongTask {
    public static final LongTask INSTANCE = new LongTask();
    public static final long THRESHOLD_BYTES = 157286400;
    public static final long THRESHOLD_MS = 60000;

    public final boolean isLong(long ms) {
        return ms >= THRESHOLD_MS;
    }

    public final boolean isLongBytes(long bytes) {
        return bytes >= THRESHOLD_BYTES;
    }

    private LongTask() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void start$default(LongTask longTask, Activity activity, String str, Function2 function2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "处理中";
        }
        if ((i & 4) != 0) {
            function2 = null;
        }
        longTask.start(activity, str, function2);
    }

    public final void start(Activity activity, String title, Function2<? super Boolean, ? super String, Unit> onResult) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(title, "title");
        try {
            activity.getWindow().addFlags(128);
        } catch (Throwable unused) {
        }
        WorkService.Companion companion = WorkService.INSTANCE;
        Context applicationContext = activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        companion.start(applicationContext, title, new AnonymousClass1(activity, onResult));
    }

    /* renamed from: com.mediakit.app.LongTask$1, reason: invalid class name */
    class AnonymousClass1 implements Function2<Boolean, String, Unit> {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ Function2 val$onResult;

        AnonymousClass1(Activity activity, Function2 function2) {
            this.val$activity = activity;
            this.val$onResult = function2;
        }

        @Override // kotlin.jvm.functions.Function2
        public Unit invoke(Boolean bool, String str) {
            invoke(bool.booleanValue(), str);
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z, String str) {
            String str2;
            String str3;
            if (z) {
                str3 = "⏳ 长任务：后台保护已开启，切走也不会被系统中断（别手动划掉本应用）";
            } else {
                if (str == null || StringsKt.isBlank(str)) {
                    str2 = "";
                } else {
                    str2 = "：" + str;
                }
                str3 = "⚠️ 后台保护没能开启" + str2 + "。请保持本页在前台";
            }
            try {
                Toast.makeText(this.val$activity.getApplicationContext(), str3, 1).show();
            } catch (Throwable unused) {
            }
            Function2 function2 = this.val$onResult;
            if (function2 != null) {
                function2.invoke(Boolean.valueOf(z), str);
            }
        }
    }

    public final void stop(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            activity.getWindow().clearFlags(128);
        } catch (Throwable unused) {
        }
        WorkService.Companion companion = WorkService.INSTANCE;
        Context applicationContext = activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        companion.stop(applicationContext);
    }
}
