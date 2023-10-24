package com.gp.customer.exception;

import java.io.IOException;

/**
 * Created by ashwini.gupta on 16/8/17.
 */

public class NoConnectivityException extends IOException {

    @Override
    public String getMessage() {
        return "No connectivity exception";
    }

}