package com.bold.cincuentazo.exceptions;

import java.io.IOException;

public class ViewLoadException extends IOException {
    public ViewLoadException(String message) {
        super(message);
    }

    public ViewLoadException(String message, Throwable cause) {
        super(message, cause);
    }
}
