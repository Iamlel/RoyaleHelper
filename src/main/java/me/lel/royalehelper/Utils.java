package me.lel.royalehelper;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Utils {

    // Credit: https://stackoverflow.com/a/80977
    public static <T> T[] join(T[]... arrays) {
        // calculate size of target array
        int size = 0;
        for (T[] array : arrays) {
            size += array.length;
        }

        // create list of appropriate size
        List list = new ArrayList(size);

        // add arrays
        for (Object[] array : arrays) {
            list.addAll(Arrays.asList(array));
        }

        // create and return final array
        return (T[]) list.toArray(new String[size]);
    }
    public static <T> T defaultIfNull(T object, T defaultValue) {
        if (object == null) {
            return defaultValue;
        } else {
            return object;
        }
    }

    public static <T> T nullIfException(SafeMethod<T> r) {
        try {
            return r.execute();
        } catch (Exception e) {
            return null;
        }
    }

    @FunctionalInterface
    public interface SafeMethod<T> {
        T execute() throws Exception;
    }

    public static void ignoreException(RunnableExc r) {
        try {
            r.run();
        } catch (Exception ignored) {}
    }
    @FunctionalInterface
    public interface RunnableExc {
        void run() throws Exception;
    }
}