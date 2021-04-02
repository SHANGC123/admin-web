package com.baoming.framework.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/**
 * Created by tdk on 17/9/20.
 */
public class DateUtils {
    public static final String STRINGWEEKS = "一二三四五六日";
    public static final int YEAR = 1;
    public static final int MONTH = 2;
    public static final int DAY = 5;
    public static final int HOUR = 11;
    public static final int MINUTE = 12;
    public static final int SECOND = 13;

    public DateUtils() {
    }

    public static String getCurrentFormatedDate() {
        Date d = new Date();
        String s = format(d, "yyyy年MM月dd日");
        int week = getDayOfWeek(d);
        s = s + " 星期" + "一二三四五六日".split("")[week];
        return s;
    }

    public static Date toDate(String sdate, String format) {
        Date d = null;

        try {
            SimpleDateFormat sdf = new SimpleDateFormat(format);
            sdf.setLenient(false);
            d = sdf.parse(sdate);
            return d;
        } catch (IllegalArgumentException var4) {
            throw new RuntimeException("日期格式化异常:给定的格式化模式\"" + format + "\"是不正确的!");
        } catch (ParseException var5) {
            throw new RuntimeException("类型转换异常:不能将字符串\"" + sdate + "\"转换为相应的日期类型!");
        }
    }

    public static Date toDate(String sdate) {
        return toDate(sdate, "yyyy-MM-dd");
    }

    public static Date toDate(long time) {
        Date date = new Date(time);
        return date;
    }

    public static String format(Date date, String format) {
        String ret = "";
        if(date == null) {
            date = new Date();
        }

        try {
            SimpleDateFormat sdf = new SimpleDateFormat(format);
            sdf.setLenient(false);
            ret = sdf.format(date);
            return ret;
        } catch (IllegalArgumentException var4) {
            throw new RuntimeException("日期格式化异常:给定的格式化模式\"" + format + "\"是不正确的!");
        }
    }

    public static String format(Date date) {
        return format(date, "yyyy-MM-dd HH:mm:ss");
    }

    public static Date dateAdd(int addPart, Date date, int amount) {
        Calendar calendar = Calendar.getInstance();
        calendar.setLenient(false);
        calendar.setTime(date);
        calendar.add(addPart, amount);
        return calendar.getTime();
    }

    public static int dateDiff(int datePart, Date date1, Date date2) {
        long seconds = (date2.getTime() - date1.getTime()) / 1000L;
        int ret = 0;
        switch(datePart) {
            case 1:
                ret = (int)(seconds / 31536000L);
                break;
            case 2:
                ret = (int)(seconds / 2592000L);
            case 3:
            case 4:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            default:
                break;
            case 5:
                ret = (int)(seconds / 86400L);
                break;
            case 11:
                ret = (int)(seconds / 3600L);
                break;
            case 12:
                ret = (int)(seconds / 60L);
                break;
            case 13:
                ret = (int)seconds;
        }

        return ret;
    }

    public static boolean isSameDay(Date date1, Date date2) {
        if(date1 != null && date2 != null) {
            Calendar cal1 = Calendar.getInstance();
            cal1.setTime(date1);
            Calendar cal2 = Calendar.getInstance();
            cal2.setTime(date2);
            return cal1.get(0) == cal2.get(0) && cal1.get(1) == cal2.get(1) && cal1.get(6) == cal2.get(6);
        } else {
            throw new IllegalArgumentException("The date must not be null");
        }
    }

    public static boolean isSameMonth(Date date1, Date date2) {
        if(date1 != null && date2 != null) {
            Calendar cal1 = Calendar.getInstance();
            cal1.setTime(date1);
            Calendar cal2 = Calendar.getInstance();
            cal2.setTime(date2);
            return cal1.get(0) == cal2.get(0) && cal1.get(1) == cal2.get(1) && cal1.get(2) == cal2.get(2);
        } else {
            throw new IllegalArgumentException("The date must not be null");
        }
    }

    public static boolean isSameYear(Date date1, Date date2) {
        if(date1 != null && date2 != null) {
            Calendar cal1 = Calendar.getInstance();
            cal1.setTime(date1);
            Calendar cal2 = Calendar.getInstance();
            cal2.setTime(date2);
            return cal1.get(0) == cal2.get(0) && cal1.get(1) == cal2.get(1);
        } else {
            throw new IllegalArgumentException("The date must not be null");
        }
    }

    public static String toDateDiffString(Date date) {
        if(date == null) {
            throw new RuntimeException("指定的日期不能为空!");
        } else {
            long seconds = (System.currentTimeMillis() - date.getTime()) / 1000L;
            StringBuilder sb = new StringBuilder();
            if(seconds <= 30L) {
                sb.append("刚刚");
            } else if(seconds < 60L) {
                sb.append(seconds).append("秒前");
            } else {
                int t;
                if(seconds < 3600L) {
                    t = (int)Math.ceil((double)((float)seconds / 60.0F));
                    sb.append(t).append("分钟前");
                } else {
                    int hours;
                    if(seconds < 86400L) {
                        t = (int)(seconds / 3600L);
                        sb.append(t).append("小时");
                        hours = (int)Math.ceil((double)((float)(seconds % 3600L) / 60.0F));
                        if(hours > 1) {
                            sb.append(hours).append("分钟");
                        }

                        sb.append("前");
                    } else {
                        if(seconds > 259200L) {
                            return format(date, "yyyy-MM-dd hh:mm:ss");
                        }

                        t = (int)(seconds / 86400L);
                        sb.append(t).append("天");
                        hours = (int)(seconds % 3600L);
                        if(hours < 3600) {
                            hours = (int)Math.ceil((double)((float)hours / 60.0F));
                            sb.append(hours).append("分钟");
                        } else {
                            hours = (int)Math.ceil((double)((float)hours / 3600.0F));
                            sb.append(hours).append("小时");
                        }

                        sb.append("前");
                    }
                }
            }

            return sb.toString();
        }
    }

    public static int getYear(Date date) {
        if(date == null) {
            throw new RuntimeException("指定的日期为空!");
        } else {
            Calendar c = Calendar.getInstance();
            c.setTime(date);
            return c.get(1);
        }
    }

    public static int getMonth(Date date) {
        if(date == null) {
            throw new RuntimeException("指定的日期为空!");
        } else {
            Calendar c = Calendar.getInstance();
            c.setTime(date);
            return c.get(2) + 1;
        }
    }

    public static int getDayOfYear(Date date) {
        if(date == null) {
            throw new RuntimeException("指定的日期为空!");
        } else {
            Calendar c = Calendar.getInstance();
            c.setTime(date);
            return c.get(6);
        }
    }

    public static int getDayOfMonth(Date date) {
        if(date == null) {
            throw new RuntimeException("指定的日期为空!");
        } else {
            Calendar c = Calendar.getInstance();
            c.setTime(date);
            return c.get(5);
        }
    }

    public static int getDayOfWeek(Date date) {
        if(date == null) {
            throw new RuntimeException("指定的日期为空!");
        } else {
            Calendar c = Calendar.getInstance();
            c.setTime(date);
            int w = c.get(7);
            if(w == 1) {
                w = 7;
            } else {
                --w;
            }

            return w;
        }
    }

    public static int getHours(Date date) {
        if(date == null) {
            throw new RuntimeException("指定的日期为空!");
        } else {
            Calendar c = Calendar.getInstance();
            c.setTime(date);
            return c.get(11);
        }
    }

    public static int getMinutes(Date date) {
        if(date == null) {
            throw new RuntimeException("指定的日期为空!");
        } else {
            Calendar c = Calendar.getInstance();
            c.setTime(date);
            return c.get(12);
        }
    }

    public static int getSeconds(Date date) {
        if(date == null) {
            throw new RuntimeException("指定的日期为空!");
        } else {
            Calendar c = Calendar.getInstance();
            c.setTime(date);
            return c.get(13);
        }
    }

    public static Date getDateAddDay(Date date,int day){
        Calendar c = Calendar.getInstance();
        c.add(Calendar.DAY_OF_MONTH, 3);
        return c.getTime();
    }

    public static void main(String[] args) {
        String d = toDateDiffString(new Date(System.currentTimeMillis() - 87840000L));
        System.out.println(d);
    }
    
}
