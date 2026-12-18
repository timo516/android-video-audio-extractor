package com.mediakit.app;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J \u0010E\u001a\u00020\"2\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020\b2\u0006\u0010I\u001a\u00020\bH\u0002J\u0010\u0010J\u001a\u00020\"2\u0006\u0010F\u001a\u00020GH\u0014J\u0010\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020NH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R0\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0013\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u0012@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0012X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\"\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010'\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u0010.\u001a\u00020-2\u0006\u0010\n\u001a\u00020-@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u000e\u00103\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R$\u00104\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u0012@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0015\"\u0004\b6\u0010\u0017R\u000e\u00107\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010<\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u0012@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u0015\"\u0004\b>\u0010\u0017R\u000e\u0010?\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010@\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u0012@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0015\"\u0004\bB\u0010\u0017R\u000e\u0010C\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000"}, d2 = {"Lcom/mediakit/app/WaveView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "bgPaint", "Landroid/graphics/Paint;", "d", "", "delPaint", "v", "", "Lkotlin/ranges/LongRange;", "deleted", "getDeleted", "()Ljava/util/List;", "setDeleted", "(Ljava/util/List;)V", "", "durationMs", "getDurationMs", "()J", "setDurationMs", "(J)V", "grab", "gripPaint", "handleHalf", "handlePaint", "inset", "minSelMs", "mode", "", "onSeek", "Lkotlin/Function1;", "", "getOnSeek", "()Lkotlin/jvm/functions/Function1;", "setOnSeek", "(Lkotlin/jvm/functions/Function1;)V", "onSelectionChanged", "Lkotlin/Function0;", "getOnSelectionChanged", "()Lkotlin/jvm/functions/Function0;", "setOnSelectionChanged", "(Lkotlin/jvm/functions/Function0;)V", "", "peaks", "getPeaks", "()[F", "setPeaks", "([F)V", "playPaint", "playheadMs", "getPlayheadMs", "setPlayheadMs", "pressEndMs", "pressStartMs", "pressX", "rect", "Landroid/graphics/RectF;", "selEndMs", "getSelEndMs", "setSelEndMs", "selFillPaint", "selStartMs", "getSelStartMs", "setSelStartMs", "wavePaint", "waveSelPaint", "drawHandle", "canvas", "Landroid/graphics/Canvas;", "x", "h", "onDraw", "onTouchEvent", "", "event", "Landroid/view/MotionEvent;"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes.dex */
public final class WaveView extends View {
    private final Paint bgPaint;
    private final float d;
    private final Paint delPaint;
    private List<LongRange> deleted;
    private long durationMs;
    private final float grab;
    private final Paint gripPaint;
    private final float handleHalf;
    private final Paint handlePaint;
    private final float inset;
    private final long minSelMs;
    private int mode;
    private Function1<Long, Unit> onSeek;
    private Function0<Unit> onSelectionChanged;
    private float[] peaks;
    private final Paint playPaint;
    private long playheadMs;
    private long pressEndMs;
    private long pressStartMs;
    private float pressX;
    private final RectF rect;
    private long selEndMs;
    private final Paint selFillPaint;
    private long selStartMs;
    private final Paint wavePaint;
    private final Paint waveSelPaint;

    public WaveView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.peaks = new float[0];
        this.deleted = CollectionsKt.emptyList();
        setContentDescription("音频波形时间轴");
        float f = getResources().getDisplayMetrics().density;
        this.d = f;
        this.inset = 14.0f * f;
        this.handleHalf = 9.0f * f;
        this.grab = 30.0f * f;
        this.minSelMs = 300L;
        Paint paint = new Paint(1);
        paint.setColor(context.getColor(R.color.wave_bg));
        this.bgPaint = paint;
        Paint paint2 = new Paint();
        paint2.setColor(context.getColor(R.color.wave_line));
        this.wavePaint = paint2;
        Paint paint3 = new Paint();
        paint3.setColor(context.getColor(R.color.wave_sel));
        this.waveSelPaint = paint3;
        Paint paint4 = new Paint();
        paint4.setColor(context.getColor(R.color.wave_del));
        this.delPaint = paint4;
        Paint paint5 = new Paint();
        paint5.setColor(context.getColor(R.color.wave_sel_fill));
        this.selFillPaint = paint5;
        Paint paint6 = new Paint(1);
        paint6.setColor(context.getColor(R.color.wave_sel));
        this.handlePaint = paint6;
        Paint paint7 = new Paint();
        paint7.setColor(context.getColor(R.color.wave_grip));
        paint7.setStrokeWidth(1.6f * f);
        this.gripPaint = paint7;
        Paint paint8 = new Paint();
        paint8.setColor(context.getColor(R.color.wave_playhead));
        paint8.setStrokeWidth(f * 2.0f);
        this.playPaint = paint8;
        this.rect = new RectF();
    }

    public final void applyDark(boolean z) {
        if (z) {
            this.bgPaint.setColor(Color.parseColor("#2A1C17"));
            this.wavePaint.setColor(Color.parseColor("#8C5A47"));
            this.waveSelPaint.setColor(Color.parseColor("#E6835F"));
            this.delPaint.setColor(Color.parseColor("#59EF8B7F"));
            this.selFillPaint.setColor(Color.parseColor("#33E6835F"));
            this.handlePaint.setColor(Color.parseColor("#E6835F"));
            this.gripPaint.setColor(Color.parseColor("#1C110B"));
            this.playPaint.setColor(Color.parseColor("#EFE9DC"));
        } else {
            this.bgPaint.setColor(Color.parseColor("#FBEFE6"));
            this.wavePaint.setColor(Color.parseColor("#D9A18F"));
            this.waveSelPaint.setColor(Color.parseColor("#B8422A"));
            this.delPaint.setColor(Color.parseColor("#40A32A22"));
            this.selFillPaint.setColor(Color.parseColor("#26B8422A"));
            this.handlePaint.setColor(Color.parseColor("#B8422A"));
            this.gripPaint.setColor(Color.parseColor("#FFFAF4"));
            this.playPaint.setColor(Color.parseColor("#171512"));
        }
        invalidate();
    }

    public final long getDurationMs() {
        return this.durationMs;
    }

    public final void setDurationMs(long j) {
        this.durationMs = j;
        invalidate();
    }

    public final float[] getPeaks() {
        return this.peaks;
    }

    public final void setPeaks(float[] v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.peaks = v;
        invalidate();
    }

    public final long getSelStartMs() {
        return this.selStartMs;
    }

    public final void setSelStartMs(long j) {
        long j2 = this.durationMs;
        this.selStartMs = j2 > 0 ? RangesKt.coerceIn(j, 0L, j2) : RangesKt.coerceAtLeast(j, 0L);
        invalidate();
    }

    public final long getSelEndMs() {
        return this.selEndMs;
    }

    public final void setSelEndMs(long j) {
        long j2 = this.durationMs;
        this.selEndMs = j2 > 0 ? RangesKt.coerceIn(j, 0L, j2) : RangesKt.coerceAtLeast(j, 0L);
        invalidate();
    }

    public final long getPlayheadMs() {
        return this.playheadMs;
    }

    public final void setPlayheadMs(long j) {
        this.playheadMs = j;
        invalidate();
    }

    public final List<LongRange> getDeleted() {
        return this.deleted;
    }

    public final void setDeleted(List<LongRange> v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.deleted = v;
        invalidate();
    }

    public final Function1<Long, Unit> getOnSeek() {
        return this.onSeek;
    }

    public final void setOnSeek(Function1<Long, Unit> function1) {
        this.onSeek = function1;
    }

    public final Function0<Unit> getOnSelectionChanged() {
        return this.onSelectionChanged;
    }

    public final void setOnSelectionChanged(Function0<Unit> function0) {
        this.onSelectionChanged = function0;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Paint paint;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float f = this.inset;
        float f2 = width - f;
        float f3 = f2 - f;
        if (f3 > 0.0f) {
            long j = this.durationMs;
            this.rect.set(f, 0.0f, f2, height);
            RectF rectF = this.rect;
            float f4 = this.d * 8.0f;
            canvas.drawRoundRect(rectF, f4, f4, this.bgPaint);
            if (j > 0) {
                if (this.peaks.length != 0) {
                    float cy = height / 2.0f;
                    float maxH = cy - (4.0f * this.d);
                    Path wavePath = buildWavePath(f, f2, cy, maxH);
                    canvas.drawPath(wavePath, this.wavePaint);
                    if (this.selEndMs > this.selStartMs) {
                        float selL = f + (f3 * (this.selStartMs / (float) j));
                        float selR = f + (f3 * (this.selEndMs / (float) j));
                        canvas.save();
                        canvas.clipRect(selL, 0.0f, selR, height);
                        canvas.drawPath(wavePath, this.waveSelPaint);
                        canvas.restore();
                    }
                } else {
                    float f13 = height / 2.0f;
                    canvas.drawLine(f, f13, f2, f13, this.wavePaint);
                }
            } else {
                float f14 = height / 2.0f;
                canvas.drawLine(f, f14, f2, f14, this.wavePaint);
            }
            if (j > 0) {
                for (LongRange longRange : this.deleted) {
                    float f15 = j;
                    canvas.drawRect(((longRange.getFirst() / f15) * f3) + f, 0.0f, f + ((longRange.getLast() / f15) * f3), height, this.delPaint);
                }
                float f16 = j;
                float f17 = f + ((this.selStartMs / f16) * f3);
                float f18 = f + ((this.selEndMs / f16) * f3);
                canvas.drawRect(f17, 0.0f, f18, height, this.selFillPaint);
                drawHandle(canvas, f17, height);
                drawHandle(canvas, f18, height);
                float f19 = f + (f3 * (this.playheadMs / f16));
                canvas.drawLine(f19, 0.0f, f19, height, this.playPaint);
            }
        }
    }

    private final Path buildWavePath(float left, float right, float cy, float maxH) {
        Path path = new Path();
        int n = Math.max(2, this.peaks.length);
        float step = (right - left) / n;
        path.moveTo(left, cy);
        for (int i = 0; i <= n; i++) {
            int idx = RangesKt.coerceIn((int) (this.peaks.length * (i / (float) n)), 0, this.peaks.length - 1);
            float amp = Math.max(this.d * 1.0f, RangesKt.coerceIn(this.peaks[idx], 0.0f, 1.0f) * maxH);
            path.lineTo(left + (step * i), cy - amp);
        }
        for (int i = n; i >= 0; i--) {
            int idx = RangesKt.coerceIn((int) (this.peaks.length * (i / (float) n)), 0, this.peaks.length - 1);
            float amp = Math.max(this.d * 1.0f, RangesKt.coerceIn(this.peaks[idx], 0.0f, 1.0f) * maxH);
            path.lineTo(left + (step * i), cy + amp);
        }
        path.close();
        return path;
    }

    private final void drawHandle(Canvas canvas, float x, float h) {
        RectF rectF = this.rect;
        float f = this.handleHalf;
        rectF.set(x - f, 0.0f, f + x, h);
        RectF rectF2 = this.rect;
        float f2 = this.handleHalf;
        canvas.drawRoundRect(rectF2, f2, f2, this.handlePaint);
        float f3 = h / 2.0f;
        float f4 = this.d;
        float f5 = f4 * 4.0f;
        float f6 = f3 - (f4 * 8.0f);
        canvas.drawLine(x - f5, f6, f5 + x, f6, this.gripPaint);
        float f7 = this.d * 4.0f;
        canvas.drawLine(x - f7, f3, x + f7, f3, this.gripPaint);
        float f8 = this.d;
        float f9 = 4.0f * f8;
        float f10 = (f8 * 8.0f) + f3;
        canvas.drawLine(x - f9, f10, x + f9, f10, this.gripPaint);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.durationMs <= 0) {
            return false;
        }
        float f = this.inset;
        float width = (getWidth() - this.inset) - f;
        if (width <= 0.0f) {
            return false;
        }
        long j = this.durationMs;
        int actionMasked = event.getActionMasked();
        int i = 2;
        if (actionMasked == 0) {
            float x = event.getX();
            float f2 = j;
            float f3 = ((this.selStartMs / f2) * width) + f;
            float f4 = ((this.selEndMs / f2) * width) + f;
            float abs = Math.abs(x - f3);
            float abs2 = Math.abs(x - f4);
            float f5 = this.grab;
            if (abs <= f5 && abs <= abs2) {
                i = 1;
            } else if (abs2 > f5) {
                i = (x <= f3 || x >= f4) ? 4 : 3;
            }
            this.mode = i;
            this.pressX = x;
            this.pressStartMs = this.selStartMs;
            this.pressEndMs = this.selEndMs;
            if (i == 4) {
                long onTouchEvent$msOf = onTouchEvent$msOf(f, width, j, x);
                setPlayheadMs(onTouchEvent$msOf);
                Function1<Long, Unit> function1 = this.onSeek;
                if (function1 != null) {
                    function1.invoke(Long.valueOf(onTouchEvent$msOf));
                }
            }
            ViewParent parent = getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        } else if (actionMasked == 1) {
            this.mode = 0;
            ViewParent parent2 = getParent();
            if (parent2 != null) {
                parent2.requestDisallowInterceptTouchEvent(false);
            }
            setContentDescription("波形，选区 " + Fmt.INSTANCE.clock(this.selStartMs) + " 到 " + Fmt.INSTANCE.clock(this.selEndMs) + "，全长 " + Fmt.INSTANCE.clock(this.durationMs));
        } else if (actionMasked == 2) {
            float x2 = event.getX();
            int i2 = this.mode;
            if (i2 == 1) {
                setSelStartMs(RangesKt.coerceIn(onTouchEvent$msOf(f, width, j, x2), 0L, RangesKt.coerceAtLeast(this.selEndMs - this.minSelMs, 0L)));
                Function0<Unit> function0 = this.onSelectionChanged;
                if (function0 != null) {
                    function0.invoke();
                }
            } else if (i2 == 2) {
                setSelEndMs(RangesKt.coerceIn(onTouchEvent$msOf(f, width, j, x2), RangesKt.coerceAtMost(this.selStartMs + this.minSelMs, j), j));
                Function0<Unit> function02 = this.onSelectionChanged;
                if (function02 != null) {
                    function02.invoke();
                }
            } else if (i2 == 3) {
                long j2 = this.pressEndMs;
                long j3 = this.pressStartMs;
                long j4 = j2 - j3;
                long j5 = j3 + ((long) (((x2 - this.pressX) / width) * j));
                if (j5 < 0) {
                    j5 = 0;
                }
                if (j5 + j4 > j) {
                    j5 = j - j4;
                }
                long j6 = j5 >= 0 ? j5 : 0L;
                setSelStartMs(j6);
                setSelEndMs(j6 + j4);
                Function0<Unit> function03 = this.onSelectionChanged;
                if (function03 != null) {
                    function03.invoke();
                }
            } else if (i2 == 4) {
                long onTouchEvent$msOf2 = onTouchEvent$msOf(f, width, j, x2);
                setPlayheadMs(onTouchEvent$msOf2);
                Function1<Long, Unit> function12 = this.onSeek;
                if (function12 != null) {
                    function12.invoke(Long.valueOf(onTouchEvent$msOf2));
                }
            }
        } else {
            if (actionMasked != 3) {
                return super.onTouchEvent(event);
            }
            this.mode = 0;
            ViewParent parent3 = getParent();
            if (parent3 != null) {
                parent3.requestDisallowInterceptTouchEvent(false);
            }
            setContentDescription("波形，选区 " + Fmt.INSTANCE.clock(this.selStartMs) + " 到 " + Fmt.INSTANCE.clock(this.selEndMs) + "，全长 " + Fmt.INSTANCE.clock(this.durationMs));
        }
        return true;
    }

    private static final long onTouchEvent$msOf(float f, float f2, long j, float f3) {
        return (long) (RangesKt.coerceIn((f3 - f) / f2, 0.0f, 1.0f) * j);
    }
}
