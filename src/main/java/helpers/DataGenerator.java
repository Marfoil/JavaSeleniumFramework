package helpers;

import org.apache.commons.lang.RandomStringUtils;

import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

public final class DataGenerator {

    private static final String AB = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
    private static final int SECONDS_IN_A_YEAR = 12 * 30 * 24 * 60 * 60;
    static SecureRandom rnd = new SecureRandom();

    private DataGenerator() {
        throw new IllegalStateException("Utility class");
    }

    public static Instant generateDateModifiedByAmountOfSeconds(int amountOfSeconds) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.SECOND, -amountOfSeconds);
        return calendar.toInstant();
    }

    public static Instant generateRandomDate() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.SECOND, -ThreadLocalRandom.current().nextInt(0, SECONDS_IN_A_YEAR * 2));
        return calendar.toInstant();
    }

    public static String generateRandomString(Integer len) {
        StringBuilder sb = new StringBuilder(len);
        for (int i = 0; i < len; i++)
            sb.append(AB.charAt(rnd.nextInt(AB.length())));
        return sb.toString();
    }

    public static Integer generateRandomInteger(Integer min, Integer max) {
        return ThreadLocalRandom.current().nextInt(min, max);
    }

    public static String getDate(String format) {
        SimpleDateFormat ft = new SimpleDateFormat(format);
        Date date = new Date();
        return ft.format(date);
    }

    public static String getDateGTM(String format) {
        Date currentTime = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat(format);
        sdf.setTimeZone(TimeZone.getTimeZone("GMT"));
        return sdf.format(currentTime);
    }

    public static String addToCurrentDate(String format, String valueAndUnit, ZoneOffset timeZone) {
        return modifyDate(format, valueAndUnit, timeZone, true);
    }

    public static String addToGivenDate(String format, String valueAndUnit, ZoneOffset timeZone, String initialDateTime) {
        return modifyDateWithGivenDate(format, valueAndUnit, timeZone, LocalDateTime.parse(initialDateTime, DateTimeFormatter.ofPattern(format)), true);
    }

    public static String substractFromCurrentDate(String format, String valueAndUnit, ZoneOffset timeZone) {
        return modifyDate(format, valueAndUnit, timeZone, false);
    }

    private static String modifyDate(String format, String valueAndUnit, ZoneOffset timeZone, Boolean isAddDate) {
        try {
            var timeToActualDateArray = valueAndUnit.split(" ");
            var value = Integer.parseInt(timeToActualDateArray[0]);
            var timeUnit = timeToActualDateArray[1].toLowerCase();
            timeUnit = !timeUnit.endsWith("s") ? timeUnit + "s" : timeUnit;
            var unit = ChronoUnit.valueOf(timeUnit.toUpperCase(Locale.ROOT));

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
            LocalDateTime today = LocalDateTime.now();
            ZonedDateTime localZoneDateTime = today.atZone(ZoneId.systemDefault());
            ZonedDateTime zoneDateTime = localZoneDateTime.withZoneSameInstant(timeZone);
            ZonedDateTime result;

            switch (unit) {
                case YEARS:
                    result = Boolean.TRUE.equals(isAddDate) ? zoneDateTime.plusYears(value) : zoneDateTime.minusYears(value);
                    break;
                case MONTHS:
                    result = Boolean.TRUE.equals(isAddDate) ? zoneDateTime.plusMonths(value) : zoneDateTime.minusMonths(value);
                    break;
                case WEEKS:
                    result = Boolean.TRUE.equals(isAddDate) ? zoneDateTime.plusWeeks(value) : zoneDateTime.minusWeeks(value);
                    break;
                case DAYS:
                    result = Boolean.TRUE.equals(isAddDate) ? zoneDateTime.plusDays(value) : zoneDateTime.minusDays(value);
                    break;
                case HOURS:
                    result = Boolean.TRUE.equals(isAddDate) ? zoneDateTime.plusHours(value) : zoneDateTime.minusHours(value);
                    break;
                case MINUTES:
                    result = Boolean.TRUE.equals(isAddDate) ? zoneDateTime.plusMinutes(value) : zoneDateTime.minusMinutes(value);
                    break;
                case SECONDS:
                    result = Boolean.TRUE.equals(isAddDate) ? zoneDateTime.plusSeconds(value) : zoneDateTime.minusSeconds(value);
                    break;
                default:
                    result = zoneDateTime;
            }

            return result.format(formatter);
        } catch (Exception e) {
            throw new UnsupportedOperationException(String.format("Expected option '%s' to be SECONDS, MINUTES, DAYS, MONTHS or YEARS", valueAndUnit));
        }
    }

    private static String modifyDateWithGivenDate(String format, String valueAndUnit, ZoneOffset timeZone, LocalDateTime initialDateTime, boolean isAddDate) {
        try {
            var timeToActualDateArray = valueAndUnit.split(" ");
            var value = Integer.parseInt(timeToActualDateArray[0]);
            var timeUnit = timeToActualDateArray[1].toLowerCase();
            timeUnit = !timeUnit.endsWith("s") ? timeUnit + "s" : timeUnit;
            var unit = ChronoUnit.valueOf(timeUnit.toUpperCase(Locale.ROOT));
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
            ZonedDateTime localZoneDateTime = initialDateTime.atZone(ZoneOffset.UTC);
            ZonedDateTime zoneDateTime = localZoneDateTime.withZoneSameInstant(timeZone);
            ZonedDateTime result;
            switch (unit) {
                case YEARS:
                    result = isAddDate ? zoneDateTime.plusYears(value) : zoneDateTime.minusYears(value);
                    break;
                case MONTHS:
                    result = isAddDate ? zoneDateTime.plusMonths(value) : zoneDateTime.minusMonths(value);
                    break;
                case WEEKS:
                    result = isAddDate ? zoneDateTime.plusWeeks(value) : zoneDateTime.minusWeeks(value);
                    break;
                case DAYS:
                    result = isAddDate ? zoneDateTime.plusDays(value) : zoneDateTime.minusDays(value);
                    break;
                case HOURS:
                    result = isAddDate ? zoneDateTime.plusHours(value) : zoneDateTime.minusHours(value);
                    break;
                case MINUTES:
                    result = isAddDate ? zoneDateTime.plusMinutes(value) : zoneDateTime.minusMinutes(value);
                    break;
                case SECONDS:
                    result = isAddDate ? zoneDateTime.plusSeconds(value) : zoneDateTime.minusSeconds(value);
                    break;
                default:
                    result = zoneDateTime;
            }

            return result.format(formatter);
        } catch (Exception e) {
            throw new UnsupportedOperationException(String.format("Expected option '%s' to be SECONDS, MINUTES, DAYS, MONTHS or YEARS", valueAndUnit));
        }
    }

    public static String generateNotAllowedString() {
        String regex = "^(?:[a-zA-ZÀ-ÿ0-9\\s!\"·$%&/()=?¿ºª\\\\@#¬¨´^`'+\\[\\]{}\\-_:.,;<>¡*µ£§°ß])+$";
        String generatedString = "";

        Random random = new Random();
        while (true) {
            char randomChar = (char) random.nextInt(Character.MAX_VALUE + 1);
            if (!String.valueOf(randomChar).matches(regex)) {
                generatedString += randomChar;
                break;
            }
        }
        generatedString += "sample";
        return generatedString;
    }
}
