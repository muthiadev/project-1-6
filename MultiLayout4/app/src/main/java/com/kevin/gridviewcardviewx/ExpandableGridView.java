package com.kevin.gridviewcardviewx;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.GridView;

/**
 * GridView yang tingginya mengikuti seluruh isi, supaya bisa
 * ditaruh di dalam ScrollView tanpa terpotong.
 */
public class ExpandableGridView extends GridView {

    public ExpandableGridView(Context context) {
        super(context);
    }

    public ExpandableGridView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public ExpandableGridView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int expandSpec = MeasureSpec.makeMeasureSpec(Integer.MAX_VALUE >> 2, MeasureSpec.AT_MOST);
        super.onMeasure(widthMeasureSpec, expandSpec);
    }
}
