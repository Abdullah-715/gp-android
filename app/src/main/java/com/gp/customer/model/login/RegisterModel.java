package com.gp.customer.model.login;

import android.content.Context;

import androidx.databinding.BaseObservable;
import androidx.databinding.Bindable;

import com.gp.customer.BR;
import com.gp.customer.R;

import java.util.regex.Pattern;


public class RegisterModel extends BaseObservable {
    public static final Pattern EMAIL_PATTERN = Pattern.compile("^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@" + "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$");
    private String email = "";
    private String password = "";
    private String confirmPassword = "";
    private String emailError = "";
    private String passwordError = "";
    private String confirmPasswordError = "";
    private Context context;
    private boolean errorShow = false;
    private boolean emailErrorShow = false;
    private boolean passwordErrorShow = false;
    private boolean confPasswordErrorShow = false;

    private boolean gdprAggrement = false;

    public RegisterModel(Context context) {
        this.context = context;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
        if (!emailErrorShow) {
            errorShow = true;
            notifyPropertyChanged(BR.emailError);
        }
    }

    public String getPassword() {
        return password.trim();
    }

    public void setPassword(String password) {
        this.password = password;
        if (!passwordErrorShow) {
            errorShow = true;
            notifyPropertyChanged(BR.passwordError);
        }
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
        if (password == null || password.trim().isEmpty())
            passwordError = context.getString(R.string.password_required);
        else if (password.trim().length() < 4)
            passwordError = context.getResources().getString(R.string.password) + " " + context.getResources().getString(R.string.alert_password_length);
        else
            passwordError = "";

        return passwordError;
    }

    public void setPasswordError(String passwordError) {

        this.passwordError = passwordError;
    }

    @Bindable
    public String getConfirmPasswordError() {
        if (!errorShow)
            return null;
        if (confirmPassword == null || confirmPassword.trim().isEmpty())
            confirmPasswordError = context.getString(R.string.confirm_password) + " " + context.getString(R.string.is_require_text);
        else if (!password.trim().equals(confirmPassword.trim())) {
            confirmPasswordError = context.getResources().getString(R.string.password_shud_match);
        } else
            confirmPasswordError = "";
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
        notifyPropertyChanged(BR.errorShow);
        notifyPropertyChanged(BR.emailError);
        notifyPropertyChanged(BR.passwordError);
        notifyPropertyChanged(BR.confirmPasswordError);
    }

    public String getConfirmPassword() {
        return confirmPassword.trim();
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
        if (!confPasswordErrorShow) {
            errorShow = true;
            notifyPropertyChanged(BR.confirmPasswordError);
        }
    }

    public boolean isGdprAggrement() {
        return gdprAggrement;
    }

    public void setGdprAggrement(boolean gdprAggrement) {
        this.gdprAggrement = gdprAggrement;
    }
}
