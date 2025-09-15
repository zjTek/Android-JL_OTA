package com.jieli.otasdk;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.jieli.otasdk.databinding.FragmentDialogDownloadFileBindingImpl;
import com.jieli.otasdk.databinding.FragmentDialogFileTransferBindingImpl;
import com.jieli.otasdk.databinding.FragmentDialogOtaBindingImpl;
import com.jieli.otasdk.databinding.FragmentDialogSeekBarBindingImpl;
import com.jieli.otasdk.databinding.FragmentFileDetailBindingImpl;
import com.jieli.otasdk.databinding.FragmentFileListBindingImpl;
import com.jieli.otasdk.databinding.ViewTopBarBindingImpl;
import java.lang.IllegalArgumentException;
import java.lang.Integer;
import java.lang.Object;
import java.lang.Override;
import java.lang.RuntimeException;
import java.lang.String;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class DataBinderMapperImpl extends DataBinderMapper {
  private static final int LAYOUT_FRAGMENTDIALOGDOWNLOADFILE = 1;

  private static final int LAYOUT_FRAGMENTDIALOGFILETRANSFER = 2;

  private static final int LAYOUT_FRAGMENTDIALOGOTA = 3;

  private static final int LAYOUT_FRAGMENTDIALOGSEEKBAR = 4;

  private static final int LAYOUT_FRAGMENTFILEDETAIL = 5;

  private static final int LAYOUT_FRAGMENTFILELIST = 6;

  private static final int LAYOUT_VIEWTOPBAR = 7;

  private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP = new SparseIntArray(7);

  static {
    INTERNAL_LAYOUT_ID_LOOKUP.put(com.jieli.otasdk.R.layout.fragment_dialog_download_file, LAYOUT_FRAGMENTDIALOGDOWNLOADFILE);
    INTERNAL_LAYOUT_ID_LOOKUP.put(com.jieli.otasdk.R.layout.fragment_dialog_file_transfer, LAYOUT_FRAGMENTDIALOGFILETRANSFER);
    INTERNAL_LAYOUT_ID_LOOKUP.put(com.jieli.otasdk.R.layout.fragment_dialog_ota, LAYOUT_FRAGMENTDIALOGOTA);
    INTERNAL_LAYOUT_ID_LOOKUP.put(com.jieli.otasdk.R.layout.fragment_dialog_seek_bar, LAYOUT_FRAGMENTDIALOGSEEKBAR);
    INTERNAL_LAYOUT_ID_LOOKUP.put(com.jieli.otasdk.R.layout.fragment_file_detail, LAYOUT_FRAGMENTFILEDETAIL);
    INTERNAL_LAYOUT_ID_LOOKUP.put(com.jieli.otasdk.R.layout.fragment_file_list, LAYOUT_FRAGMENTFILELIST);
    INTERNAL_LAYOUT_ID_LOOKUP.put(com.jieli.otasdk.R.layout.view_top_bar, LAYOUT_VIEWTOPBAR);
  }

  @Override
  public ViewDataBinding getDataBinder(DataBindingComponent component, View view, int layoutId) {
    int localizedLayoutId = INTERNAL_LAYOUT_ID_LOOKUP.get(layoutId);
    if(localizedLayoutId > 0) {
      final Object tag = view.getTag();
      if(tag == null) {
        throw new RuntimeException("view must have a tag");
      }
      switch(localizedLayoutId) {
        case  LAYOUT_FRAGMENTDIALOGDOWNLOADFILE: {
          if ("layout/fragment_dialog_download_file_0".equals(tag)) {
            return new FragmentDialogDownloadFileBindingImpl(component, view);
          }
          throw new IllegalArgumentException("The tag for fragment_dialog_download_file is invalid. Received: " + tag);
        }
        case  LAYOUT_FRAGMENTDIALOGFILETRANSFER: {
          if ("layout/fragment_dialog_file_transfer_0".equals(tag)) {
            return new FragmentDialogFileTransferBindingImpl(component, view);
          }
          throw new IllegalArgumentException("The tag for fragment_dialog_file_transfer is invalid. Received: " + tag);
        }
        case  LAYOUT_FRAGMENTDIALOGOTA: {
          if ("layout/fragment_dialog_ota_0".equals(tag)) {
            return new FragmentDialogOtaBindingImpl(component, view);
          }
          throw new IllegalArgumentException("The tag for fragment_dialog_ota is invalid. Received: " + tag);
        }
        case  LAYOUT_FRAGMENTDIALOGSEEKBAR: {
          if ("layout/fragment_dialog_seek_bar_0".equals(tag)) {
            return new FragmentDialogSeekBarBindingImpl(component, view);
          }
          throw new IllegalArgumentException("The tag for fragment_dialog_seek_bar is invalid. Received: " + tag);
        }
        case  LAYOUT_FRAGMENTFILEDETAIL: {
          if ("layout/fragment_file_detail_0".equals(tag)) {
            return new FragmentFileDetailBindingImpl(component, view);
          }
          throw new IllegalArgumentException("The tag for fragment_file_detail is invalid. Received: " + tag);
        }
        case  LAYOUT_FRAGMENTFILELIST: {
          if ("layout/fragment_file_list_0".equals(tag)) {
            return new FragmentFileListBindingImpl(component, view);
          }
          throw new IllegalArgumentException("The tag for fragment_file_list is invalid. Received: " + tag);
        }
        case  LAYOUT_VIEWTOPBAR: {
          if ("layout/view_top_bar_0".equals(tag)) {
            return new ViewTopBarBindingImpl(component, view);
          }
          throw new IllegalArgumentException("The tag for view_top_bar is invalid. Received: " + tag);
        }
      }
    }
    return null;
  }

  @Override
  public ViewDataBinding getDataBinder(DataBindingComponent component, View[] views, int layoutId) {
    if(views == null || views.length == 0) {
      return null;
    }
    int localizedLayoutId = INTERNAL_LAYOUT_ID_LOOKUP.get(layoutId);
    if(localizedLayoutId > 0) {
      final Object tag = views[0].getTag();
      if(tag == null) {
        throw new RuntimeException("view must have a tag");
      }
      switch(localizedLayoutId) {
      }
    }
    return null;
  }

  @Override
  public int getLayoutId(String tag) {
    if (tag == null) {
      return 0;
    }
    Integer tmpVal = InnerLayoutIdLookup.sKeys.get(tag);
    return tmpVal == null ? 0 : tmpVal;
  }

  @Override
  public String convertBrIdToString(int localId) {
    String tmpVal = InnerBrLookup.sKeys.get(localId);
    return tmpVal;
  }

  @Override
  public List<DataBinderMapper> collectDependencies() {
    ArrayList<DataBinderMapper> result = new ArrayList<DataBinderMapper>(2);
    result.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
    result.add(new com.chad.library.DataBinderMapperImpl());
    return result;
  }

  private static class InnerBrLookup {
    static final SparseArray<String> sKeys = new SparseArray<String>(1);

    static {
      sKeys.put(0, "_all");
    }
  }

  private static class InnerLayoutIdLookup {
    static final HashMap<String, Integer> sKeys = new HashMap<String, Integer>(7);

    static {
      sKeys.put("layout/fragment_dialog_download_file_0", com.jieli.otasdk.R.layout.fragment_dialog_download_file);
      sKeys.put("layout/fragment_dialog_file_transfer_0", com.jieli.otasdk.R.layout.fragment_dialog_file_transfer);
      sKeys.put("layout/fragment_dialog_ota_0", com.jieli.otasdk.R.layout.fragment_dialog_ota);
      sKeys.put("layout/fragment_dialog_seek_bar_0", com.jieli.otasdk.R.layout.fragment_dialog_seek_bar);
      sKeys.put("layout/fragment_file_detail_0", com.jieli.otasdk.R.layout.fragment_file_detail);
      sKeys.put("layout/fragment_file_list_0", com.jieli.otasdk.R.layout.fragment_file_list);
      sKeys.put("layout/view_top_bar_0", com.jieli.otasdk.R.layout.view_top_bar);
    }
  }
}
