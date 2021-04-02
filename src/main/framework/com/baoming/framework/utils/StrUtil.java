package com.baoming.framework.utils;

import org.apache.commons.lang3.StringUtils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * <p>描述：自定义字符串工具类</p>
 * <p>文件名：StrUtil.java</p>
 * <p>包名：com.china.software.util</p>
 * <p>项目名：platform</p>
 * <p>创建时间：2018-11-15</p>
 * <p>版本：1.0</p>
 *
 * @author zhouwq
 */
public class StrUtil {
    /**
     * 首字母大写
     * @param str 待操作的字符串
     * @return 操作后的字符串
     */
    public static String upperFirstChar(String str) {
        char[] ch = str.toCharArray();
        if (ch.length > 0 && ch[0] >= 'a' && ch[0] <= 'z') {
            ch[0] = (char) (ch[0] - 0X20);
        }
        return new String(ch);
    }

    /**
     * 首字母小写
     * @param str 待操作的字符串
     * @return 操作后的字符串
     */
    public static String lowerFirstChar(String str) {
        char[] ch = str.toCharArray();
        if (ch.length > 0 && ch[0] >= 'A' && ch[0] <= 'Z') {
            ch[0] = (char) (ch[0] + 0X20);
        }
        return new String(ch);
    }

    /**
     * 下划线转驼峰
     * @param str 待转换的字符串
     * @return 转换结果
     */
    public static String underline2Camel(String str) {
        StringBuilder sb = new StringBuilder();
        if (StringUtils.isBlank(str)) {
            return sb.toString();
        }
        Pattern pattern = Pattern.compile("(_)([^_]*)");
        Matcher matcher = pattern.matcher(str);
        boolean b = matcher.find();
        if (b) {
            sb.append(str.substring(0, matcher.start()));
            for (; b; b = matcher.find()) {
                sb.append(upperFirstChar(matcher.group(2)));
            }
        } else {
            return str;
        }
        return sb.toString();
    }

    /**
     * 驼峰转下划线
     * @param str 待转换的字符串
     * @return 转换结果
     */
    public static String camel2Underline(String str) {
        StringBuilder sb = new StringBuilder();
        if (StringUtils.isBlank(str)) {
            return sb.toString();
        }
        Pattern pattern = Pattern.compile("([A-Z])([^A-Z]*)");
        Matcher matcher = pattern.matcher(str);
        boolean b = matcher.find();
        if (b) {
            sb.append(str.substring(0, matcher.start()));
            for (; b; b = matcher.find()) {
                sb.append("_").append(lowerFirstChar(matcher.group()));
            }
        } else {
            return str;
        }
        return sb.toString();
    }
}
