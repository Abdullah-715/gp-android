package com.gp.customer.model.main;

import androidx.databinding.BaseObservable;
import androidx.databinding.Bindable;

import com.gp.customer.BR;


public class HomeObservable extends BaseObservable {
    public boolean newsLetterEmailError = false;

    @Bindable
    public boolean isNewsLetterEmailError() {
        return newsLetterEmailError;
    }

    public void setNewsLetterEmailError(boolean newsLetterEmailError) {
        this.newsLetterEmailError = newsLetterEmailError;
        notifyPropertyChanged(BR.newsLetterEmailError);
    }
}
