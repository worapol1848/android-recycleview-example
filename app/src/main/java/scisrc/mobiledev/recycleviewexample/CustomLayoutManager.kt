package scisrc.mobiledev.recycleviewexample

import androidx.recyclerview.widget.RecyclerView

class CustomLayoutManager : RecyclerView.LayoutManager() {
    override fun generateDefaultLayoutParams(): RecyclerView.LayoutParams {
        return RecyclerView.LayoutParams(
            RecyclerView.LayoutParams.WRAP_CONTENT,
            RecyclerView.LayoutParams.WRAP_CONTENT
        )
    }

    override fun onLayoutChildren(recycler: RecyclerView.Recycler, state: RecyclerView.State) {
        // Remove all attached views
        detachAndScrapAttachedViews(recycler)

        // Exit if there are no items
        if (itemCount == 0) return

        var currentPosition = 0
        var currentX = 0
        var currentY = 0
        val viewWidth = width / 2 // Each item takes half the width

        while (currentPosition < itemCount && currentY < height) {
            val view = recycler.getViewForPosition(currentPosition)
            addView(view)

            measureChildWithMargins(view, viewWidth, 0)

            val viewHeight = getDecoratedMeasuredHeight(view)
            layoutDecorated(
                view,
                currentX,
                currentY,
                currentX + viewWidth,
                currentY + viewHeight
            )

            if (currentX + viewWidth >= width) {
                currentX = 0
                currentY += viewHeight
            } else {
                currentX += viewWidth
            }

            currentPosition++
        }
    }

    override fun canScrollVertically(): Boolean = true

    override fun scrollVerticallyBy(
        dy: Int,
        recycler: RecyclerView.Recycler,
        state: RecyclerView.State
    ): Int {
        offsetChildrenVertical(-dy)
        return dy
    }
}
