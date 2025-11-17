package com.fureverfiles.utils;

import java.util.function.Consumer;

public class Utils {

    public static void updateIfNotBlank(Consumer<String> setter, String value) {
        if (value != null && !value.trim().isEmpty()) {
            setter.accept(value);
        }
    }

    public static <T> void updateIfNotNull(Consumer<T> setter, T value) {
        if (value != null) {
            setter.accept(value);
        }
    }
}
