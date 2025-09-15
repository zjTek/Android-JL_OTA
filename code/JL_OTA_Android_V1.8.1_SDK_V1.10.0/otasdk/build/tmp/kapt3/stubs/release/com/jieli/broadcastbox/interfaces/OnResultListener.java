package com.jieli.broadcastbox.interfaces;

/**
 * Des:
 * author: Bob
 * date: 2022/12/07
 * Copyright: Jieli Technology
 * Modify date:
 * Modified by:
 */
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0000H&\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007\u00c0\u0006\u0003"}, d2 = {"Lcom/jieli/broadcastbox/interfaces/OnResultListener;", "T", "", "onResult", "", "t", "(Ljava/lang/Object;)V", "PBOTA_V1.2_1_release"})
public abstract interface OnResultListener<T extends java.lang.Object> {
    
    public abstract void onResult(T t);
}