package com.baoming.framework.utils;


import java.security.MessageDigest;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class StringUtils {
    private static final int[] ESCAPE_CODES;
    public static final String LINE_SEPARATOR;
    public static final String FILE_SEPARATOR;
    public static final String JOIN_SEPARATOR = ",";
    private static final String EMPTY = "";
    private static final int PAD_LIMIT = 8192;
    private static Object initLock;
    private static Random randGen;
    private static char[] numbersAndLetters;
    private static final Pattern INDEX_FORMAT_PATTERN;
    private static final char[] HEX_CHARS;

    static {
        int[] table = new int[128];

        for(int i = 0; i < 32; ++i) {
            table[i] = -1;
        }

        table[34] = 34;
        table[92] = 92;
        table[8] = 98;
        table[9] = 116;
        table[12] = 102;
        table[10] = 110;
        table[13] = 114;
        ESCAPE_CODES = table;
        LINE_SEPARATOR = System.getProperty("line.separator");
        FILE_SEPARATOR = System.getProperty("file.separator");
        initLock = new Object();
        randGen = null;
        numbersAndLetters = null;
        INDEX_FORMAT_PATTERN = Pattern.compile("\\{([1-9]\\d*)\\}");
        HEX_CHARS = "0123456789ABCDEF".toCharArray();
    }

    public StringUtils() {
    }

    public static String left(String str, int len) {
        return str == null?null:(len < 0?"":(str.length() <= len?str:str.substring(0, len)));
    }

    public static String right(String str, int len) {
        return str == null?null:(len < 0?"":(str.length() <= len?str:str.substring(str.length() - len)));
    }

    public static String getExt(String name){
        if(name == null || "".equals(name) || !name.contains("."))
            return "";
        return name.substring(name.lastIndexOf(".")+1);
    }

    public static String mid(String str, int pos, int len) {
        if(str == null) {
            return null;
        } else if(len >= 0 && pos <= str.length()) {
            if(pos < 0) {
                pos = 0;
            }

            return str.length() <= pos + len?str.substring(pos):str.substring(pos, pos + len);
        } else {
            return "";
        }
    }

    public static String replace(String line, String oldString, String newString) {
        if(line == null) {
            return null;
        } else {
            int i = 0;
            if((i = line.indexOf(oldString, i)) < 0) {
                return line;
            } else {
                char[] line2 = line.toCharArray();
                char[] newString2 = newString.toCharArray();
                int oLength = oldString.length();
                StringBuffer buf = new StringBuffer(line2.length);
                buf.append(line2, 0, i).append(newString2);
                i += oLength;

                int j;
                for(j = i; (i = line.indexOf(oldString, i)) > 0; j = i) {
                    buf.append(line2, j, i - j).append(newString2);
                    i += oLength;
                }

                buf.append(line2, j, line2.length - j);
                return buf.toString();
            }
        }
    }

    public static String replaceIgnoreCase(String line, String oldString, String newString) {
        if(line == null) {
            return null;
        } else {
            String lcLine = line.toLowerCase();
            String lcOldString = oldString.toLowerCase();
            int i = 0;
            if((i = lcLine.indexOf(lcOldString, i)) < 0) {
                return line;
            } else {
                char[] line2 = line.toCharArray();
                char[] newString2 = newString.toCharArray();
                int oLength = oldString.length();
                StringBuffer buf = new StringBuffer(line2.length);
                buf.append(line2, 0, i).append(newString2);
                i += oLength;

                int j;
                for(j = i; (i = lcLine.indexOf(lcOldString, i)) > 0; j = i) {
                    buf.append(line2, j, i - j).append(newString2);
                    i += oLength;
                }

                buf.append(line2, j, line2.length - j);
                return buf.toString();
            }
        }
    }

    public static String randomString(int length) {
        if(length < 1) {
            return null;
        } else {
            if(randGen == null) {
                Object var1 = initLock;
                synchronized(initLock) {
                    if(randGen == null) {
                        randGen = new Random();
                        numbersAndLetters = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
                    }
                }
            }

            int numbersAndLettersSize = numbersAndLetters.length - 1;
            char[] randBuffer = new char[length];

            for(int i = 0; i < randBuffer.length; ++i) {
                randBuffer[i] = numbersAndLetters[randGen.nextInt(numbersAndLettersSize)];
            }

            return new String(randBuffer);
        }
    }

    public static String highlightWords(String string, String[] words, String startHighlight, String endHighlight) {
        if(string != null && words != null && startHighlight != null && endHighlight != null) {
            for(int x = 0; x < words.length; ++x) {
                String lcString = string.toLowerCase();
                char[] string2 = string.toCharArray();
                String word = words[x].toLowerCase();
                int i = 0;
                if((i = lcString.indexOf(word, i)) >= 0) {
                    int oLength = word.length();
                    StringBuffer buf = new StringBuffer(string2.length);
                    boolean startSpace = false;
                    char startChar = 32;
                    if(i - 1 > 0) {
                        startChar = string2[i - 1];
                        if(!Character.isLetter(startChar)) {
                            startSpace = true;
                        }
                    }

                    boolean endSpace = false;
                    char endChar = 32;
                    if(i + oLength < string2.length) {
                        endChar = string2[i + oLength];
                        if(!Character.isLetter(endChar)) {
                            endSpace = true;
                        }
                    }

                    if((!startSpace || !endSpace) && (i != 0 || !endSpace)) {
                        buf.append(string2, 0, i);
                        buf.append(string2, i, oLength);
                    } else {
                        buf.append(string2, 0, i);
                        if(startSpace && startChar == 32) {
                            buf.append(startChar);
                        }

                        buf.append(startHighlight);
                        buf.append(string2, i, oLength).append(endHighlight);
                        if(endSpace && endChar == 32) {
                            buf.append(endChar);
                        }
                    }

                    i += oLength;

                    int j;
                    for(j = i; (i = lcString.indexOf(word, i)) > 0; j = i) {
                        startSpace = false;
                        startChar = string2[i - 1];
                        if(!Character.isLetter(startChar)) {
                            startSpace = true;
                        }

                        endSpace = false;
                        if(i + oLength < string2.length) {
                            endChar = string2[i + oLength];
                            if(!Character.isLetter(endChar)) {
                                endSpace = true;
                            }
                        }

                        if((!startSpace || !endSpace) && i + oLength != string2.length) {
                            buf.append(string2, j, i - j);
                            buf.append(string2, i, oLength);
                        } else {
                            buf.append(string2, j, i - j);
                            if(startSpace && startChar == 32) {
                                buf.append(startChar);
                            }

                            buf.append(startHighlight);
                            buf.append(string2, i, oLength).append(endHighlight);
                            if(endSpace && endChar == 32) {
                                buf.append(endChar);
                            }
                        }

                        i += oLength;
                    }

                    buf.append(string2, j, string2.length - j);
                    string = buf.toString();
                }
            }

            return string;
        } else {
            return null;
        }
    }

    public static boolean isNullOrEmpty(String s) {
        boolean b = false;
        if(s == null) {
            b = true;
        } else if("".equals(s)) {
            b = true;
        }

        return b;
    }

    public static boolean isNotEmpty(String s) {
        return !isNullOrEmpty(s);
    }

    public static boolean startsWithIgnoreCase(String str, String prefix) {
        if(str != null && prefix != null) {
            if(str.startsWith(prefix)) {
                return true;
            } else if(str.length() < prefix.length()) {
                return false;
            } else {
                String strPrefix = str.substring(0, prefix.length()).toLowerCase();
                String _prefix = prefix.toLowerCase();
                return strPrefix.equals(_prefix);
            }
        } else {
            return false;
        }
    }

    public static boolean endsWithIgnoreCase(String str, String suffix) {
        if(str != null && suffix != null) {
            if(str.endsWith(suffix)) {
                return true;
            } else if(str.length() < suffix.length()) {
                return false;
            } else {
                String strSuffix = str.substring(str.length() - suffix.length()).toLowerCase();
                String _suffix = suffix.toLowerCase();
                return strSuffix.equals(_suffix);
            }
        } else {
            return false;
        }
    }

    public static int countOccurrencesOf(String str, String sub) {
        if(str != null && sub != null && !"".equals(str) && !"".equals(sub)) {
            int count = 0;
            int pos = 0;

            int idx;
            for(boolean var4 = false; (idx = str.indexOf(sub, pos)) != -1; pos = idx + sub.length()) {
                ++count;
            }

            return count;
        } else {
            return 0;
        }
    }

    public static String quote(String str) {
        return str == null?null:"'" + str + "'";
    }


    public static String upperFirstLetter(String input) {
        if(!isNullOrEmpty(input)) {
            String firstLetter = input.trim().substring(0, 1);
            return firstLetter.toUpperCase() + input.substring(1);
        } else {
            return null;
        }
    }

    public static String toHex(byte[] b) {
        StringBuilder sb = new StringBuilder(b.length * 2);

        for(int i = 0; i < b.length; ++i) {
            sb.append(Character.forDigit((b[i] & 240) >> 4, 16));
            sb.append(Character.forDigit(b[i] & 15, 16));
        }

        return sb.toString().toUpperCase();
    }

    public static String generateUniqueID() {
        try {
            byte[] b1 = randomString(6).getBytes();
            byte[] b2 = (new Long(System.currentTimeMillis())).toString().getBytes();
            MessageDigest md = MessageDigest.getInstance("MD5");
            md.update(b1);
            md.update(b2);
            return toHex(md.digest());
        } catch (Exception var3) {
            return null;
        }
    }

    /** @deprecated */
    @Deprecated
    public static String connectStringArray(String[] arr) {
        if(arr != null && arr.length != 0) {
            StringBuilder sb = new StringBuilder();

            for(int i = 0; i < arr.length; ++i) {
                if(i > 0) {
                    sb.append(",");
                }

                sb.append(arr[i]);
            }

            return sb.toString();
        } else {
            return "";
        }
    }

    public static String repeat(char ch, int repeat) {
        char[] buf = new char[repeat];

        for(int i = repeat - 1; i >= 0; --i) {
            buf[i] = ch;
        }

        return new String(buf);
    }

    public static String leftPad(String str, int size) {
        return leftPad(str, size, ' ');
    }

    public static String leftPad(String str, int size, char padChar) {
        if(str == null) {
            return null;
        } else {
            int pads = size - str.length();
            return pads <= 0?str:(pads > 8192?leftPad(str, size, String.valueOf(padChar)):repeat(padChar, pads).concat(str));
        }
    }

    public static String leftPad(String str, int size, String padStr) {
        if(str == null) {
            return null;
        } else {
            if(isNullOrEmpty(padStr)) {
                padStr = " ";
            }

            int padLen = padStr.length();
            int strLen = str.length();
            int pads = size - strLen;
            if(pads <= 0) {
                return str;
            } else if(padLen == 1 && pads <= 8192) {
                return leftPad(str, size, padStr.charAt(0));
            } else if(pads == padLen) {
                return padStr.concat(str);
            } else if(pads < padLen) {
                return padStr.substring(0, pads).concat(str);
            } else {
                char[] padding = new char[pads];
                char[] padChars = padStr.toCharArray();

                for(int i = 0; i < pads; ++i) {
                    padding[i] = padChars[i % padLen];
                }

                return (new String(padding)).concat(str);
            }
        }
    }

    public static String rightPad(String str, int size) {
        return rightPad(str, size, ' ');
    }

    public static String rightPad(String str, int size, char padChar) {
        if(str == null) {
            return null;
        } else {
            int pads = size - str.length();
            return pads <= 0?str:(pads > 8192?rightPad(str, size, String.valueOf(padChar)):str.concat(repeat(padChar, pads)));
        }
    }

    public static String rightPad(String str, int size, String padStr) {
        if(str == null) {
            return null;
        } else {
            if(isNullOrEmpty(padStr)) {
                padStr = " ";
            }

            int padLen = padStr.length();
            int strLen = str.length();
            int pads = size - strLen;
            if(pads <= 0) {
                return str;
            } else if(padLen == 1 && pads <= 8192) {
                return rightPad(str, size, padStr.charAt(0));
            } else if(pads == padLen) {
                return str.concat(padStr);
            } else if(pads < padLen) {
                return str.concat(padStr.substring(0, pads));
            } else {
                char[] padding = new char[pads];
                char[] padChars = padStr.toCharArray();

                for(int i = 0; i < pads; ++i) {
                    padding[i] = padChars[i % padLen];
                }

                return str.concat(new String(padding));
            }
        }
    }

    public static String[] asArray(String input, String separator) {
        return isNullOrEmpty(input)?new String[0]:input.split(separator);
    }

    public static List<String> asList(String input, String separator) {
        List<String> list = New.list();
        if(isNullOrEmpty(input)) {
            return list;
        } else {
            if(isNullOrEmpty(separator)) {
                separator = ",";
            }

            String[] tt = input.split(separator);
            String t = "";

            for(int i = 0; i < tt.length; ++i) {
                t = tt[i];
                if(isNotEmpty(t)) {
                    list.add(t);
                }
            }

            return list;
        }
    }

    public static Set<String> asSet(String input, String separator) {
        Set<String> set = New.set();
        if(isNullOrEmpty(input)) {
            return set;
        } else {
            if(isNullOrEmpty(separator)) {
                separator = ",";
            }

            String[] tt = input.split(separator);
            String t = "";

            for(int i = 0; i < tt.length; ++i) {
                t = tt[i];
                if(isNotEmpty(t)) {
                    set.add(t);
                }
            }

            return set;
        }
    }

    public static Set<String> asLSet(String input, String separator) {
        Set<String> set = New.lset();
        if(isNullOrEmpty(input)) {
            return set;
        } else {
            if(isNullOrEmpty(separator)) {
                separator = ",";
            }

            String[] tt = input.split(separator);
            String t = "";

            for(int i = 0; i < tt.length; ++i) {
                t = tt[i];
                if(isNotEmpty(t)) {
                    set.add(t);
                }
            }

            return set;
        }
    }

    public static String format(String format, Object[] args) {
        if(isNullOrEmpty(format)) {
            return format;
        } else if(args != null && args.length != 0) {
            Matcher m = INDEX_FORMAT_PATTERN.matcher(format);
            StringBuffer sb = new StringBuffer();

            while(m.find()) {
                int index = Integer.parseInt(m.group(1));
                Object value = args[index - 1];
                if(value == null) {
                    throw new RuntimeException(String.format("String.format not found args[%s] in args.", new Object[]{Integer.valueOf(index)}));
                }

                m.appendReplacement(sb, String.valueOf(value));
            }

            m.appendTail(sb);
            return sb.toString();
        } else {
            throw new RuntimeException("StringUtils.format must specify args ,and args.length must has format str's placeholer.");
        }
    }

    public static String format(String format, Map<String, ?> args) {
        return format(format, args, "\\$\\{(\\w+)\\}");
    }

    private static String format(String format, Map<String, ?> args, String pattern) {
        if(args != null && args.size() != 0) {
            Pattern p = Pattern.compile(pattern);
            Matcher m = p.matcher(format);
            StringBuffer sb = new StringBuffer();

            while(m.find()) {
                String key = m.group(1);
                if(!args.containsKey(key)) {
                    throw new RuntimeException("String.format not found key [" + key + "] in map.");
                }

                Object value = args.get(key);
                if(value == null) {
                    value = "";
                }

                String temp = String.valueOf(value);
                m.appendReplacement(sb, temp);
            }

            m.appendTail(sb);
            return sb.toString();
        } else {
            throw new RuntimeException("StringUtils.format must specify args ,and args.length must has format str's placeholer.");
        }
    }

    public static boolean hasText(String str) {
        if(!isNotEmpty(str)) {
            return false;
        } else {
            int strLen = str.length();

            for(int i = 0; i < strLen; ++i) {
                if(!Character.isWhitespace(str.charAt(i))) {
                    return true;
                }
            }

            return false;
        }
    }

    public static boolean isAlpha(CharSequence cs) {
        if(cs != null && cs.length() != 0) {
            int sz = cs.length();

            for(int i = 0; i < sz; ++i) {
                if(!Character.isLetter(cs.charAt(i))) {
                    return false;
                }
            }

            return true;
        } else {
            return false;
        }
    }

    public static boolean isAlphaSpace(CharSequence cs) {
        if(cs == null) {
            return false;
        } else {
            int sz = cs.length();

            for(int i = 0; i < sz; ++i) {
                if(!Character.isLetter(cs.charAt(i)) && cs.charAt(i) != 32) {
                    return false;
                }
            }

            return true;
        }
    }

    public static boolean isAlphanumeric(CharSequence cs) {
        if(cs != null && cs.length() != 0) {
            int sz = cs.length();

            for(int i = 0; i < sz; ++i) {
                if(!Character.isLetterOrDigit(cs.charAt(i))) {
                    return false;
                }
            }

            return true;
        } else {
            return false;
        }
    }

    public static boolean isAlphanumericSpace(CharSequence cs) {
        if(cs == null) {
            return false;
        } else {
            int sz = cs.length();

            for(int i = 0; i < sz; ++i) {
                if(!Character.isLetterOrDigit(cs.charAt(i)) && cs.charAt(i) != 32) {
                    return false;
                }
            }

            return true;
        }
    }

    public static boolean isNumeric(CharSequence cs) {
        if(cs != null && cs.length() != 0) {
            int sz = cs.length();

            for(int i = 0; i < sz; ++i) {
                if(!Character.isDigit(cs.charAt(i))) {
                    return false;
                }
            }

            return true;
        } else {
            return false;
        }
    }

    public static boolean isNumericSpace(CharSequence cs) {
        if(cs == null) {
            return false;
        } else {
            int sz = cs.length();

            for(int i = 0; i < sz; ++i) {
                if(!Character.isDigit(cs.charAt(i)) && cs.charAt(i) != 32) {
                    return false;
                }
            }

            return true;
        }
    }

    public static boolean isWhitespace(CharSequence cs) {
        if(cs == null) {
            return false;
        } else {
            int sz = cs.length();

            for(int i = 0; i < sz; ++i) {
                if(!Character.isWhitespace(cs.charAt(i))) {
                    return false;
                }
            }

            return true;
        }
    }

    public static boolean isAllLowerCase(CharSequence cs) {
        if(cs != null && cs.length() != 0) {
            int sz = cs.length();

            for(int i = 0; i < sz; ++i) {
                if(!Character.isLowerCase(cs.charAt(i))) {
                    return false;
                }
            }

            return true;
        } else {
            return false;
        }
    }

    public static boolean isAllUpperCase(CharSequence cs) {
        if(cs != null && cs.length() != 0) {
            int sz = cs.length();

            for(int i = 0; i < sz; ++i) {
                if(!Character.isUpperCase(cs.charAt(i))) {
                    return false;
                }
            }

            return true;
        } else {
            return false;
        }
    }

    public static String valueOf(Object obj) {
        return obj == null?"":String.valueOf(obj);
    }

    public static String escape(String src) {
        StringBuffer tmp = new StringBuffer();
        tmp.ensureCapacity(src.length() * 6);

        for(int i = 0; i < src.length(); ++i) {
            char j = src.charAt(i);
            if(!Character.isDigit(j) && !Character.isLowerCase(j) && !Character.isUpperCase(j)) {
                if(j < 256) {
                    tmp.append("%");
                    if(j < 16) {
                        tmp.append("0");
                    }

                    tmp.append(Integer.toString(j, 16));
                } else {
                    tmp.append("%u");
                    tmp.append(Integer.toString(j, 16));
                }
            } else {
                tmp.append(j);
            }
        }

        return tmp.toString();
    }

    public static String unescape(String src) {
        StringBuffer tmp = new StringBuffer();
        tmp.ensureCapacity(src.length());
        int lastPos = 0;
        boolean var3 = false;

        while(lastPos < src.length()) {
            int pos = src.indexOf("%", lastPos);
            if(pos == lastPos) {
                char ch;
                if(src.charAt(pos + 1) == 117) {
                    ch = (char)Integer.parseInt(src.substring(pos + 2, pos + 6), 16);
                    tmp.append(ch);
                    lastPos = pos + 6;
                } else {
                    ch = (char)Integer.parseInt(src.substring(pos + 1, pos + 3), 16);
                    tmp.append(ch);
                    lastPos = pos + 3;
                }
            } else if(pos == -1) {
                tmp.append(src.substring(lastPos));
                lastPos = src.length();
            } else {
                tmp.append(src.substring(lastPos, pos));
                lastPos = pos;
            }
        }

        return tmp.toString();
    }

    private static void writeUnicodeEscape(StringBuilder s, char c) {
        s.append('\\');
        s.append('u');
        s.append(HEX_CHARS[c >> 12 & 15]);
        s.append(HEX_CHARS[c >> 8 & 15]);
        s.append(HEX_CHARS[c >> 4 & 15]);
        s.append(HEX_CHARS[c & 15]);
    }

    public static String toUnicode(String str) {
        StringBuilder s = new StringBuilder();
        char[] var5;
        int var4 = (var5 = str.toCharArray()).length;

        for(int var3 = 0; var3 < var4; ++var3) {
            char c = var5[var3];
            if(c >= 128) {
                writeUnicodeEscape(s, c);
            } else {
                int code = c < ESCAPE_CODES.length?ESCAPE_CODES[c]:0;
                if(code == 0) {
                    s.append(c);
                } else if(code < 0) {
                    writeUnicodeEscape(s, (char)(-code - 1));
                } else {
                    s.append('\\');
                    s.append((char)code);
                }
            }
        }

        return s.toString();
    }

    public static String join(Object[] array, final String separator) {
        final StringBuilder sb = new StringBuilder();
        ForUtils.foreach(array, new ForUtils.ForHandler<Object>() {
            public int doFor(int index, Object item) {
                if(index > 0) {
                    sb.append(separator);
                }

                sb.append(item);
                return 0;
            }
        });
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println(toUnicode("长ab大def芭夺夺左"));
    }
}
