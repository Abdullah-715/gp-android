package com.gp.customer.connection;

import android.content.Context;

import com.gp.customer.activity.BaseActivity;

import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

import io.reactivex.Observer;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.Disposable;

/**
 * Created by ashwini.gupta on 8/8/18.
 */

public class CustomSubscriber<T> implements Observer<T>, Subscriber<T> {

    @SuppressWarnings("unused")
    private static final String TAG = "CustomSubscriber";

    private Context mContext;

    public CustomSubscriber(Context context) {
        mContext = context;
    }

    @Override
    public void onSubscribe(@NonNull Disposable disposable) {
        ((BaseActivity) mContext).mCompositeDisposable.add(disposable);
    }

    @Override
    public void onSubscribe(Subscription subscription) {
    }

    @Override
    public void onNext(T t) {
//        AlertDialogHelper.dismiss(mContext);
    }

    @Override
    public void onError(Throwable t) {
//        NetworkHelper.onFailure(t, (BaseActivity)mContext);
        t.printStackTrace();
    }

    @Override
    public void onComplete() {
    }
}