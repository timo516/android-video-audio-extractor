package com.mediakit.app

/**
 * 删除区间的撤销/重做历史。
 *
 * 1.1.0 的撤销是 `deleted.removeAt(last)`：多段删除被 [Timeline.merge] 合并成一段后，
 * 「撤销」只把那一个合并区间删掉，用户上一步真正删的那段恢复不了 ——
 * 比如先删 10s–20s、再删 30s–40s，两次都还在；但只要删的段和已有段重叠/相邻，
 * 合并结果就只剩一段，撤销一次等于把两次删除全抹掉。
 *
 * 现在改成「整份快照」：每次修改前把 deleted 的完整状态压栈，撤销/重做都是恢复
 * 一份完整状态，和区间怎么合并完全无关。多区间删除（「只留这段」一次标两段）
 * 由调用方合成一次 commit，因此只占一步。
 *
 * 纯逻辑、不碰 Android API，可直接在 JVM 上单测。
 */
class EditHistory(private val limit: Int = 100) {

    private val undoStack = ArrayList<List<LongRange>>()
    private val redoStack = ArrayList<List<LongRange>>()

    val undoDepth: Int get() = undoStack.size
    val redoDepth: Int get() = redoStack.size

    fun canUndo(): Boolean = undoStack.isNotEmpty()

    fun canRedo(): Boolean = redoStack.isNotEmpty()

    /** 每次改 deleted 之前调用，传入改动前的完整状态。 */
    fun record(before: List<LongRange>) {
        undoStack.add(ArrayList(before))
        // 历史有上限：连续删几百段不该把内存吃掉
        if (undoStack.size > limit) undoStack.removeAt(0)
        // 新的修改会截断重做链，这是标准编辑器行为
        redoStack.clear()
    }

    /** 撤销：返回上一步的完整状态；没有可撤销的返回 null。 */
    fun undo(current: List<LongRange>): List<LongRange>? {
        if (undoStack.isEmpty()) return null
        val prev = undoStack.removeAt(undoStack.size - 1)
        redoStack.add(ArrayList(current))
        return prev
    }

    /** 重做：返回下一步的完整状态；没有可重做的返回 null。 */
    fun redo(current: List<LongRange>): List<LongRange>? {
        if (redoStack.isEmpty()) return null
        val next = redoStack.removeAt(redoStack.size - 1)
        undoStack.add(ArrayList(current))
        return next
    }

    fun clear() {
        undoStack.clear()
        redoStack.clear()
    }
}
