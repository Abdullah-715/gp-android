package com.gp.customer.model.login;

import android.content.Context;

import androidx.databinding.BaseObservable;
import androidx.databinding.Bindable;

import com.gp.customer.R;

import java.util.regex.Pattern;


public class LoginModel extends BaseObservable {
    public static final Pattern EMAIL_PATTERN = Pattern.compile("^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@" + "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$");
    private String email = "";
    private String password = "";
    private String confirmPassword = "";
    private String emailError = "";
    private String passwordError = "";
    private String confirmPasswordError = "";
    private Context context;
    private boolean errorShow = false;

    public LoginModel(Context context) {
        this.context = context;
        this.email = context.getString(R.string.demo_username);
        this.password = context.getString(R.string.demo_password);
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
        if (errorShow)
            errorShow = true;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Bindable
    public String getEmailError() {
        if (!errorShow)
            return null;
        if (email == null || email.isEmpty())
            emailError = context.getString(R.string.email) + " " + context.getString(R.string.is_require_text);
        else if (!EMAIL_PATTERN.matcher(email).matches())
            emailError = context.getString(R.string.enter_valid_email);
        else
            emailError = null;
        return emailError;
    }

    public void setEmailError(String emailError) {
        this.emailError = emailError;
    }


    @Bindable
    public String getPasswordError() {
        if (!errorShow)
            return null;
        if (password == null || password.isEmpty())
            passwordError = context.getString(R.string.password_required);
        else
            passwordError = null;
        return passwordError;
    }

    public void setPasswordError(String passwordError) {

        this.passwordError = passwordError;
    }

    @Bindable
    public String getConfirmPasswordError() {
        if (confirmPassword == null || confirmPassword.isEmpty())
            confirmPasswordError = context.getString(R.string.confirm_password) + " " + context.getString(R.string.is_require_text);
        return confirmPasswordError;
    }

    public void setConfirmPasswordError(String confirmPasswordError) {
        this.confirmPasswordError = confirmPasswordError;
    }

    @Bindable
    public boolean isErrorShow() {
        return errorShow;
    }

    public void setErrorShow(boolean flag) {
        errorShow = flag;
       /* notifyPropertyChanged(BR.errorShow);
        notifyPropertyChanged(BR.emailError);
        notifyPropertyChanged(BR.passwordError);
        notifyPropertyChanged(BR.confirmPasswordError);*/
    }
}
