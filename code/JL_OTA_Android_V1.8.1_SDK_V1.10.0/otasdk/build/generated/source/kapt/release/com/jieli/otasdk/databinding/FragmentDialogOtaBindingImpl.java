package com.jieli.otasdk.databinding;
import com.jieli.otasdk.R;
import com.jieli.otasdk.BR;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.view.View;
@SuppressWarnings("unchecked")
public class FragmentDialogOtaBindingImpl extends FragmentDialogOtaBinding  {

    @Nullable
    private static final androidx.databinding.ViewDataBinding.IncludedLayouts sIncludes;
    @Nullable
    private static final android.util.SparseIntArray sViewsWithIds;
    static {
        sIncludes = null;
        sViewsWithIds = new android.util.SparseIntArray();
        sViewsWithIds.put(R.id.cl_ota_content, 1);
        sViewsWithIds.put(R.id.iv_upgrade_result_logo, 2);
        sViewsWithIds.put(R.id.pb_upgrade_progress, 3);
        sViewsWithIds.put(R.id.tv_auto_test_title, 4);
        sViewsWithIds.put(R.id.tv_upgrade_progress, 5);
        sViewsWithIds.put(R.id.tv_upgrade_hint, 6);
        sViewsWithIds.put(R.id.tv_scan_device_loading, 7);
        sViewsWithIds.put(R.id.tv_upgrade_result_tip, 8);
        sViewsWithIds.put(R.id.tv_upgrade_result_reason, 9);
        sViewsWithIds.put(R.id.tv_upgrade_result_hit, 10);
        sViewsWithIds.put(R.id.tv_sure_btn, 11);
        sViewsWithIds.put(R.id.view3, 12);
        sViewsWithIds.put(R.id.group_auto_test_title, 13);
        sViewsWithIds.put(R.id.group_upgrade, 14);
        sViewsWithIds.put(R.id.group_scan_device_loading, 15);
        sViewsWithIds.put(R.id.group_upgrade_result, 16);
        sViewsWithIds.put(R.id.tv_ota_file_name, 17);
        sViewsWithIds.put(R.id.av_scan_device_loading, 18);
    }
    // views
    @NonNull
    private final android.widget.FrameLayout mboundView0;
    // variables
    // values
    // listeners
    // Inverse Binding Event Handlers

    public FragmentDialogOtaBindingImpl(@Nullable androidx.databinding.DataBindingComponent bindingComponent, @NonNull View root) {
        this(bindingComponent, root, mapBindings(bindingComponent, root, 19, sIncludes, sViewsWithIds));
    }
    private FragmentDialogOtaBindingImpl(androidx.databinding.DataBindingComponent bindingComponent, View root, Object[] bindings) {
        super(bindingComponent, root, 0
            , (com.wang.avi.AVLoadingIndicatorView) bindings[18]
            , (androidx.constraintlayout.widget.ConstraintLayout) bindings[1]
            , (androidx.constraintlayout.widget.Group) bindings[13]
            , (androidx.constraintlayout.widget.Group) bindings[15]
            , (androidx.constraintlayout.widget.Group) bindings[14]
            , (androidx.constraintlayout.widget.Group) bindings[16]
            , (android.widget.ImageView) bindings[2]
            , (android.widget.ProgressBar) bindings[3]
            , (android.widget.TextView) bindings[4]
            , (com.jieli.otasdk.ui.widget.FocusTextView) bindings[17]
            , (android.widget.TextView) bindings[7]
            , (android.widget.TextView) bindings[11]
            , (android.widget.TextView) bindings[6]
            , (android.widget.TextView) bindings[5]
            , (android.widget.TextView) bindings[10]
            , (android.widget.TextView) bindings[9]
            , (android.widget.TextView) bindings[8]
            , (android.view.View) bindings[12]
            );
        this.mboundView0 = (android.widget.FrameLayout) bindings[0];
        this.mboundView0.setTag(null);
        setRootTag(root);
        // listeners
        invalidateAll();
    }

    @Override
    public void invalidateAll() {
        synchronized(this) {
                mDirtyFlags = 0x1L;
        }
        requestRebind();
    }

    @Override
    public boolean hasPendingBindings() {
        synchronized(this) {
            if (mDirtyFlags != 0) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean setVariable(int variableId, @Nullable Object variable)  {
        boolean variableSet = true;
            return variableSet;
    }

    @Override
    protected boolean onFieldChange(int localFieldId, Object object, int fieldId) {
        switch (localFieldId) {
        }
        return false;
    }

    @Override
    protected void executeBindings() {
        long dirtyFlags = 0;
        synchronized(this) {
            dirtyFlags = mDirtyFlags;
            mDirtyFlags = 0;
        }
        // batch finished
    }
    // Listener Stub Implementations
    // callback impls
    // dirty flag
    private  long mDirtyFlags = 0xffffffffffffffffL;
    /* flag mapping
        flag 0 (0x1L): null
    flag mapping end*/
    //end
}