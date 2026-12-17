package com.mediakit.app

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * 撤销/重做回归。
 *
 * 1.1.0 的 bug：撤销只是 `deleted.removeAt(last)`。删除区间一旦被 Timeline.merge 合并
 * （重叠、相邻都会合并），撤销一次就把整段合并结果抹掉，用户上一步真正删的段恢复不了。
 * 下面的用例都是围绕这个场景写的。
 */
class EditHistoryTest {

    private fun empty() = ArrayList<LongRange>()

    /** 模拟 Activity 的一次删除：先算新状态，再把修改前的快照压栈。 */
    private fun delete(h: EditHistory, d: MutableList<LongRange>, r: LongRange, duration: Long = 1000L) {
        val before = ArrayList(d)
        val next = Timeline.add(d, r, duration)
        if (next == d) return
        h.record(before)
        d.clear()
        d.addAll(next)
    }

    /** 模拟「只留这段」：一次操作、一步历史。 */
    private fun keepOnly(h: EditHistory, d: MutableList<LongRange>, s: Long, e: Long, duration: Long = 1000L) {
        val before = ArrayList(d)
        val next = Timeline.keepOnly(s, e, duration)
        if (next == d) return
        h.record(before)
        d.clear()
        d.addAll(next)
    }

    @Test
    fun `undo restores the segment merged away by an overlapping delete`() {
        val h = EditHistory()
        val d = empty()
        delete(h, d, 100L..200L)
        assertEquals(listOf(100L..200L), d)
        // 与已有段重叠 -> merge 成 100..300
        delete(h, d, 150L..300L)
        assertEquals(listOf(100L..300L), d)

        val undo1 = h.undo(d)!!
        assertEquals(listOf(100L..200L), undo1)
        val undo2 = h.undo(undo1)!!
        assertEquals(emptyList<LongRange>(), undo2)
    }

    @Test
    fun `undo restores the segments merged away by an adjacent delete`() {
        val h = EditHistory()
        val d = empty()
        delete(h, d, 100L..200L)
        // 首尾相接：Timeline.merge 会把它们并成一段
        delete(h, d, 200L..300L)
        assertEquals(listOf(100L..300L), d)

        val restored = h.undo(d)!!
        assertEquals(listOf(100L..200L), restored)
    }

    @Test
    fun `keep only selection is one undoable step`() {
        val h = EditHistory()
        val d = empty()
        keepOnly(h, d, 300L, 700L)
        assertEquals(listOf(0L..300L, 700L..1000L), d)
        assertEquals(1, h.undoDepth)

        val restored = h.undo(d)!!
        assertEquals(emptyList<LongRange>(), restored)
    }

    @Test
    fun `consecutive undo walks all the way back`() {
        val h = EditHistory()
        val d = empty()
        delete(h, d, 0L..100L)
        delete(h, d, 500L..600L)
        delete(h, d, 900L..1000L)
        assertEquals(3, h.undoDepth)

        var cur: List<LongRange> = d
        cur = h.undo(cur)!!
        assertEquals(listOf(0L..100L, 500L..600L), cur)
        cur = h.undo(cur)!!
        assertEquals(listOf(0L..100L), cur)
        cur = h.undo(cur)!!
        assertEquals(emptyList<LongRange>(), cur)
        assertNull(h.undo(cur))
        assertFalse(h.canUndo())
    }

    @Test
    fun `redo replays the undone steps in order`() {
        val h = EditHistory()
        val d = empty()
        delete(h, d, 100L..200L)
        delete(h, d, 500L..600L)

        var cur: List<LongRange> = h.undo(d)!!
        assertEquals(listOf(100L..200L), cur)
        cur = h.undo(cur)!!
        assertEquals(emptyList<LongRange>(), cur)

        cur = h.redo(cur)!!
        assertEquals(listOf(100L..200L), cur)
        cur = h.redo(cur)!!
        assertEquals(listOf(100L..200L, 500L..600L), cur)
        assertNull(h.redo(cur))
        assertFalse(h.canRedo())
    }

    @Test
    fun `a new edit clears the redo chain`() {
        val h = EditHistory()
        val d = empty()
        delete(h, d, 100L..200L)
        val back = h.undo(d)!!
        assertTrue(h.canRedo())

        delete(h, d, 700L..800L)
        assertFalse(h.canRedo())
        assertEquals(emptyList<LongRange>(), back)
    }

    @Test
    fun `history keeps only the newest entries up to the limit`() {
        val h = EditHistory(limit = 2)
        val d = empty()
        delete(h, d, 0L..10L)
        delete(h, d, 20L..30L)
        delete(h, d, 40L..50L)
        assertEquals(2, h.undoDepth)
    }

    @Test
    fun `record copies the state instead of aliasing the live list`() {
        val h = EditHistory()
        val live = ArrayList<LongRange>()
        live.add(0L..100L)
        h.record(live)
        live.clear()
        val restored = h.undo(live)!!
        assertEquals(listOf(0L..100L), restored)
    }
}
