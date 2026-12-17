package com.mediakit.app;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import java.util.ArrayDeque;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0014\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\"\u0010\r\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0016"}, d2 = {"Lcom/mediakit/app/WorkService;", "Landroid/app/Service;", "", WorkService.EXTRA_TITLE, "", "startForegroundCompat", "Landroid/content/Intent;", "intent", "Landroid/os/IBinder;", "onBind", "", "flags", "startId", "onStartCommand", "onDestroy", "<init>", "()V", "Companion"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class WorkService extends Service {
    private static final String CHANNEL = "work";
    public static final String EXTRA_TITLE = "title";
    private static final int NOTIF_ID = 1;
    public static final Companion INSTANCE = new Companion(null);
    private static final ArrayDeque<Function2<Boolean, String, Unit>> pending = new ArrayDeque<>();

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J2\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00042\u001a\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\f0\nJ\u000e\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fJ\u001e\u0010\u0013\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\f\u0018\u00010\nH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R(\u0010\b\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\f0\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000"}, d2 = {"Lcom/mediakit/app/WorkService$Companion;", "", "()V", "CHANNEL", "", "EXTRA_TITLE", "NOTIF_ID", "", "pending", "Ljava/util/ArrayDeque;", "Lkotlin/Function2;", "", "", "start", "ctx", "Landroid/content/Context;", WorkService.EXTRA_TITLE, "onResult", "stop", "takeCallback"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean start(Context ctx, String title, Function2<? super Boolean, ? super String, Unit> onResult) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(onResult, "onResult");
            Intent putExtra = new Intent(ctx, (Class<?>) WorkService.class).putExtra(WorkService.EXTRA_TITLE, title);
            Intrinsics.checkNotNullExpressionValue(putExtra, "putExtra(...)");
            synchronized (WorkService.pending) {
                if (WorkService.pending.size() >= 8) {
                    WorkService.pending.pollFirst();
                }
                WorkService.pending.addLast((Function2<Boolean, String, Unit>) onResult);
                Unit unit = Unit.INSTANCE;
            }
            try {
                if (Build.VERSION.SDK_INT >= 26) {
                    ctx.startForegroundService(putExtra);
                    return true;
                }
                ctx.startService(putExtra);
                return true;
            } catch (Throwable th) {
                synchronized (WorkService.pending) {
                    Function2 function2 = (Function2) WorkService.pending.pollLast();
                    if (function2 != null) {
                        Boolean bool = Boolean.FALSE;
                        String message = th.getMessage();
                        if (message == null) {
                            message = th.getClass().getSimpleName();
                        }
                        function2.invoke(bool, message);
                    }
                    return false;
                }
            }
        }

        public final void stop(Context ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            try {
                ctx.stopService(new Intent(ctx, (Class<?>) WorkService.class));
            } catch (Throwable unused) {
            }
        }

        public final Function2<Boolean, String, Unit> takeCallback() {
            Function2<Boolean, String, Unit> function2;
            synchronized (WorkService.pending) {
                function2 = (Function2) WorkService.pending.pollFirst();
            }
            return function2;
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        String str;
        Function2<Boolean, String, Unit> takeCallback = INSTANCE.takeCallback();
        if (intent == null || (str = intent.getStringExtra(EXTRA_TITLE)) == null) {
            str = "处理中";
        }
        try {
            startForegroundCompat(str);
            if (takeCallback == null) {
                return 2;
            }
            takeCallback.invoke(Boolean.TRUE, null);
            return 2;
        } catch (Throwable th) {
            if (takeCallback != null) {
                Boolean bool = Boolean.FALSE;
                String message = th.getMessage();
                if (message == null) {
                    message = th.getClass().getSimpleName();
                }
                takeCallback.invoke(bool, message);
            }
            stopSelf(startId);
            return 2;
        }
    }

    private final void startForegroundCompat(String title) {
        Notification.Builder builder;
        NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
        if (Build.VERSION.SDK_INT >= 26 && notificationManager.getNotificationChannel(CHANNEL) == null) {
            notificationManager.createNotificationChannel(new NotificationChannel(CHANNEL, "处理任务", 2));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            builder = new Notification.Builder(this, CHANNEL);
        } else {
            builder = new Notification.Builder(this);
        }
        Notification build = builder.setSmallIcon(android.R.drawable.stat_sys_download).setContentTitle(title).setContentText("处理中，请保持本页在前台").setOngoing(true).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        if (Build.VERSION.SDK_INT >= 29) {
            startForeground(1, build, 1);
        } else {
            startForeground(1, build);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        ArrayDeque<Function2<Boolean, String, Unit>> arrayDeque = pending;
        synchronized (arrayDeque) {
            arrayDeque.clear();
            Unit unit = Unit.INSTANCE;
        }
        super.onDestroy();
    }
}
