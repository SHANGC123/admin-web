package com.baoming.framework.utils;

import java.util.Iterator;
import java.util.Map;

/**
 * Created by moloch on 2017/9/30.
 */
public class ForUtils {
    public static final int CONTINUE = 1;
    public static final int OK = 0;
    public static final int BREAK = -1;

    public ForUtils() {
    }

    public static <T> void foreach(Iterable<T> iterable, ForUtils.ForHandler<T> handler) {
        if(handler == null) {
            throw new RuntimeException("ForUtils.foreach must specify ForHandler.");
        } else {
            if(iterable != null) {
                int i = 0;
                Iterator var5 = iterable.iterator();

                while(var5.hasNext()) {
                    T t = (T) var5.next();
                    int ret = handler.doFor(i, t);
                    if(ret == -1) {
                        break;
                    }

                    if(ret != 1) {
                        ++i;
                    }
                }
            }

        }
    }

    public static <T> void foreach(T[] array, ForUtils.ForHandler<T> handler) {
        if(handler == null) {
            throw new RuntimeException("ForUtils.foreach must specify ForHandler.");
        } else {
            if(array != null) {
                for(int i = 0; i < array.length; ++i) {
                    int ret = handler.doFor(i, array[i]);
                    if(ret == -1) {
                        break;
                    }
                }
            }

        }
    }

    public static <K, V> void forMap(Map<K, V> map, ForUtils.ForHandler<Map.Entry<K, V>> handler) {
        if(map != null) {
            foreach((Iterable)map.entrySet(), handler);
        }

    }

    public interface ForHandler<T> {
        int doFor(int var1, T var2);
    }
}
