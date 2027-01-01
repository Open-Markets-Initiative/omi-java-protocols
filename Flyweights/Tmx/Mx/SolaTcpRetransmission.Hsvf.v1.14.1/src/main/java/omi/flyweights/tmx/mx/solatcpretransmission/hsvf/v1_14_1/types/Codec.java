package omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_14_1.types;

import java.nio.ByteOrder;
import org.agrona.DirectBuffer;

/**
 * Reads integers out of a {@link DirectBuffer} at an absolute index, in either byte order.
 *
 * <p>Pure functions of the bytes they are given, as SBE's decoders read them: two, four and eight bytes are one
 * {@link DirectBuffer} read each, which the JIT inlines to a load and, for the order the platform does not use, a
 * byte swap. Odd widths are assembled byte by byte. Nothing here allocates.</p>
 */
public final class Codec {

    private Codec() {
    }

    /**
     * Reads a two-byte integer, least significant byte first.
     *
     * @param buffer the bytes
     * @param index where the integer starts
     * @return the integer
     */
    public static short getShortLE(DirectBuffer buffer, int index) {
        return buffer.getShort(index, ByteOrder.LITTLE_ENDIAN);
    }

    /**
     * Reads a two-byte integer, most significant byte first.
     *
     * @param buffer the bytes
     * @param index where the integer starts
     * @return the integer
     */
    public static short getShortBE(DirectBuffer buffer, int index) {
        return buffer.getShort(index, ByteOrder.BIG_ENDIAN);
    }

    /**
     * Reads a four-byte integer, least significant byte first.
     *
     * @param buffer the bytes
     * @param index where the integer starts
     * @return the integer
     */
    public static int getIntLE(DirectBuffer buffer, int index) {
        return buffer.getInt(index, ByteOrder.LITTLE_ENDIAN);
    }

    /**
     * Reads a four-byte integer, most significant byte first.
     *
     * @param buffer the bytes
     * @param index where the integer starts
     * @return the integer
     */
    public static int getIntBE(DirectBuffer buffer, int index) {
        return buffer.getInt(index, ByteOrder.BIG_ENDIAN);
    }

    /**
     * Reads an eight-byte integer, least significant byte first.
     *
     * @param buffer the bytes
     * @param index where the integer starts
     * @return the integer
     */
    public static long getLongLE(DirectBuffer buffer, int index) {
        return buffer.getLong(index, ByteOrder.LITTLE_ENDIAN);
    }

    /**
     * Reads an eight-byte integer, most significant byte first.
     *
     * @param buffer the bytes
     * @param index where the integer starts
     * @return the integer
     */
    public static long getLongBE(DirectBuffer buffer, int index) {
        return buffer.getLong(index, ByteOrder.BIG_ENDIAN);
    }

    /**
     * Reads an unsigned integer of one to eight bytes, least significant byte first.
     *
     * <p>Each width is read in at most three reads rather than byte by byte, as the buffer checks the bounds of each
     * read; a read of one width calls its own method, which is small enough for the JIT to inline freely.</p>
     *
     * @param buffer the bytes
     * @param index where the integer starts
     * @param width how many bytes it spans
     * @return the integer, its bits as they arrived when it spans eight bytes
     * @throws IllegalArgumentException when the width is not one to eight
     */
    public static long getUnsignedLE(DirectBuffer buffer, int index, int width) {
        switch (width) {
            case 1:
                return buffer.getByte(index) & 0xFFL;
            case 2:
                return buffer.getShort(index, ByteOrder.LITTLE_ENDIAN) & 0xFFFFL;
            case 3:
                return getUnsigned3LE(buffer, index);
            case 4:
                return buffer.getInt(index, ByteOrder.LITTLE_ENDIAN) & 0xFFFFFFFFL;
            case 5:
                return getUnsigned5LE(buffer, index);
            case 6:
                return getUnsigned6LE(buffer, index);
            case 7:
                return getUnsigned7LE(buffer, index);
            case 8:
                return buffer.getLong(index, ByteOrder.LITTLE_ENDIAN);
            default:
                throw new IllegalArgumentException("an integer of " + width + " bytes");
        }
    }

    /**
     * Reads an unsigned integer of one to eight bytes, most significant byte first.
     *
     * <p>Each width is read in at most three reads rather than byte by byte, as the buffer checks the bounds of each
     * read; a read of one width calls its own method, which is small enough for the JIT to inline freely.</p>
     *
     * @param buffer the bytes
     * @param index where the integer starts
     * @param width how many bytes it spans
     * @return the integer, its bits as they arrived when it spans eight bytes
     * @throws IllegalArgumentException when the width is not one to eight
     */
    public static long getUnsignedBE(DirectBuffer buffer, int index, int width) {
        switch (width) {
            case 1:
                return buffer.getByte(index) & 0xFFL;
            case 2:
                return buffer.getShort(index, ByteOrder.BIG_ENDIAN) & 0xFFFFL;
            case 3:
                return getUnsigned3BE(buffer, index);
            case 4:
                return buffer.getInt(index, ByteOrder.BIG_ENDIAN) & 0xFFFFFFFFL;
            case 5:
                return getUnsigned5BE(buffer, index);
            case 6:
                return getUnsigned6BE(buffer, index);
            case 7:
                return getUnsigned7BE(buffer, index);
            case 8:
                return buffer.getLong(index, ByteOrder.BIG_ENDIAN);
            default:
                throw new IllegalArgumentException("an integer of " + width + " bytes");
        }
    }

    /**
     * Reads an unsigned integer of 3 bytes, least significant byte first.
     *
     * @param buffer the bytes
     * @param index where the integer starts
     * @return the integer
     */
    public static long getUnsigned3LE(DirectBuffer buffer, int index) {
        return (buffer.getShort(index, ByteOrder.LITTLE_ENDIAN) & 0xFFFFL)
            | (buffer.getByte(index + 2) & 0xFFL) << 16;
    }

    /**
     * Reads an unsigned integer of 5 bytes, least significant byte first.
     *
     * @param buffer the bytes
     * @param index where the integer starts
     * @return the integer
     */
    public static long getUnsigned5LE(DirectBuffer buffer, int index) {
        return (buffer.getInt(index, ByteOrder.LITTLE_ENDIAN) & 0xFFFFFFFFL)
            | (buffer.getByte(index + 4) & 0xFFL) << 32;
    }

    /**
     * Reads an unsigned integer of 6 bytes, least significant byte first.
     *
     * @param buffer the bytes
     * @param index where the integer starts
     * @return the integer
     */
    public static long getUnsigned6LE(DirectBuffer buffer, int index) {
        return (buffer.getInt(index, ByteOrder.LITTLE_ENDIAN) & 0xFFFFFFFFL)
            | (buffer.getShort(index + 4, ByteOrder.LITTLE_ENDIAN) & 0xFFFFL) << 32;
    }

    /**
     * Reads an unsigned integer of 7 bytes, least significant byte first.
     *
     * @param buffer the bytes
     * @param index where the integer starts
     * @return the integer
     */
    public static long getUnsigned7LE(DirectBuffer buffer, int index) {
        return (buffer.getInt(index, ByteOrder.LITTLE_ENDIAN) & 0xFFFFFFFFL)
            | (buffer.getShort(index + 4, ByteOrder.LITTLE_ENDIAN) & 0xFFFFL) << 32
            | (buffer.getByte(index + 6) & 0xFFL) << 48;
    }

    /**
     * Reads an unsigned integer of 3 bytes, most significant byte first.
     *
     * @param buffer the bytes
     * @param index where the integer starts
     * @return the integer
     */
    public static long getUnsigned3BE(DirectBuffer buffer, int index) {
        return (buffer.getShort(index, ByteOrder.BIG_ENDIAN) & 0xFFFFL) << 8
            | buffer.getByte(index + 2) & 0xFFL;
    }

    /**
     * Reads an unsigned integer of 5 bytes, most significant byte first.
     *
     * @param buffer the bytes
     * @param index where the integer starts
     * @return the integer
     */
    public static long getUnsigned5BE(DirectBuffer buffer, int index) {
        return (buffer.getInt(index, ByteOrder.BIG_ENDIAN) & 0xFFFFFFFFL) << 8
            | buffer.getByte(index + 4) & 0xFFL;
    }

    /**
     * Reads an unsigned integer of 6 bytes, most significant byte first.
     *
     * @param buffer the bytes
     * @param index where the integer starts
     * @return the integer
     */
    public static long getUnsigned6BE(DirectBuffer buffer, int index) {
        return (buffer.getInt(index, ByteOrder.BIG_ENDIAN) & 0xFFFFFFFFL) << 16
            | buffer.getShort(index + 4, ByteOrder.BIG_ENDIAN) & 0xFFFFL;
    }

    /**
     * Reads an unsigned integer of 7 bytes, most significant byte first.
     *
     * @param buffer the bytes
     * @param index where the integer starts
     * @return the integer
     */
    public static long getUnsigned7BE(DirectBuffer buffer, int index) {
        return (buffer.getInt(index, ByteOrder.BIG_ENDIAN) & 0xFFFFFFFFL) << 24
            | (buffer.getShort(index + 4, ByteOrder.BIG_ENDIAN) & 0xFFFFL) << 8
            | buffer.getByte(index + 6) & 0xFFL;
    }

    /**
     * Reads a two's complement integer of one to eight bytes, least significant byte first.
     *
     * @param buffer the bytes
     * @param index where the integer starts
     * @param width how many bytes it spans
     * @return the integer, sign extended
     */
    public static long getSignedLE(DirectBuffer buffer, int index, int width) {
        int shift = 64 - 8 * width;
        return (getUnsignedLE(buffer, index, width) << shift) >> shift;
    }

    /**
     * Reads a two's complement integer of one to eight bytes, most significant byte first.
     *
     * @param buffer the bytes
     * @param index where the integer starts
     * @param width how many bytes it spans
     * @return the integer, sign extended
     */
    public static long getSignedBE(DirectBuffer buffer, int index, int width) {
        int shift = 64 - 8 * width;
        return (getUnsignedBE(buffer, index, width) << shift) >> shift;
    }

    /**
     * What {@link #getClock} reads when the characters are not a valid date or time.
     */
    public static final long NOT_SPELLED = Long.MIN_VALUE;

    private static final long NANOSECONDS_PER_DAY = 86_400_000_000_000L;

    // the days either side of 1970-01-01 a long of nanoseconds reaches
    private static final long NANOSECOND_DAYS = Long.MAX_VALUE / NANOSECONDS_PER_DAY;

    /**
     * Reads a whole number spelled in ASCII digits, the whitespace around them left out.
     *
     * @param buffer the bytes
     * @param index where the field starts
     * @param width how many bytes it spans
     * @return the number, or -1 when the field is blank, holds anything but digits inside its whitespace, or spells a
     *         number past {@link Long#MAX_VALUE}
     */
    public static long getDigits(DirectBuffer buffer, int index, int width) {
        int first = index;
        int last = index + width;
        while (first < last && isWhitespace(buffer.getByte(first))) {
            first++;
        }
        while (last > first && isWhitespace(buffer.getByte(last - 1))) {
            last--;
        }
        if (first == last) {
            return -1L;
        }
        long value = 0L;
        for (int at = first; at < last; at++) {
            int digit = buffer.getByte(at) - '0';
            if (digit < 0 || digit > 9 || value > (Long.MAX_VALUE - digit) / 10) {
                return -1L;
            }
            value = value * 10 + digit;
        }
        return value;
    }

    /**
     * Reads a date, a time of day, or both spelled in ASCII.
     *
     * <p>The format names the part each digit belongs to: {@code y} a year, {@code e} a year of two digits counted
     * from 2000, {@code o} a month, {@code d} a day, {@code h} an hour, {@code i} a minute, {@code s} a second and
     * {@code f} a fraction of a second. Any other character is a separator. A format with separators is read by
     * position, and the field must be the format, each separator in its place. One without is read as the number its
     * digits spell: the whitespace and NUL around them are left out, zeros before them beyond the format are allowed,
     * and fewer digits than the format read as zeros before them.</p>
     *
     * @param buffer the bytes
     * @param index where the field starts
     * @param width how many bytes it spans
     * @param format the part of each digit and each separator, in order
     * @return days since 1970-01-01 for a date, nanoseconds since midnight for a time of day, or nanoseconds since
     *         1970-01-01T00:00 for both; {@link #NOT_SPELLED} when the characters are not a valid date or time, or
     *         are a date and time a long of nanoseconds does not reach
     */
    public static long getClock(DirectBuffer buffer, int index, int width, String format) {
        int length = format.length();
        boolean positional = false;
        for (int at = 0; at < length; at++) {
            positional |= !isPart(format.charAt(at));
        }

        // where the format's first digit lies, and the first digit sent; any before the latter read as zero
        int start;
        int first;
        if (positional) {
            if (width != length) {
                return NOT_SPELLED;
            }
            for (int at = 0; at < length; at++) {
                char expected = format.charAt(at);
                byte sent = buffer.getByte(index + at);
                if (isPart(expected) ? !isDigit(sent) : sent != expected) {
                    return NOT_SPELLED;
                }
            }
            start = index;
            first = index;
        } else {
            first = index;
            int last = index + width;
            while (first < last && isFill(buffer.getByte(first))) {
                first++;
            }
            while (last > first && isFill(buffer.getByte(last - 1))) {
                last--;
            }
            if (first == last) {
                return NOT_SPELLED;
            }
            for (int at = first; at < last; at++) {
                if (!isDigit(buffer.getByte(at))) {
                    return NOT_SPELLED;
                }
            }
            start = last - length;
            for (int at = first; at < start; at++) {
                if (buffer.getByte(at) != '0') {
                    return NOT_SPELLED;
                }
            }
        }

        int year = 0;
        int month = 0;
        int day = 0;
        int hour = 0;
        int minute = 0;
        int second = 0;
        int nanosecond = 0;
        boolean dated = false;
        boolean timed = false;
        for (int at = 0; at < length;) {
            char part = format.charAt(at);
            if (!isPart(part)) {
                at++;
                continue;
            }
            int number = 0;
            int digits = 0;
            for (; at < length && format.charAt(at) == part; at++, digits++) {
                int position = start + at;
                number = number * 10 + (position < first ? 0 : buffer.getByte(position) - '0');
            }
            switch (part) {
                case 'y' -> year = number;
                case 'e' -> year = 2000 + number;
                case 'o' -> month = number;
                case 'd' -> {
                    day = number;
                    dated = true;
                }
                case 'h' -> {
                    hour = number;
                    timed = true;
                }
                case 'i' -> minute = number;
                case 's' -> second = number;
                default -> {
                    for (; digits < 9; digits++) {
                        number *= 10;
                    }
                    nanosecond = number;
                }
            }
        }

        if (dated && (month < 1 || month > 12 || day < 1 || day > daysIn(year, month))) {
            return NOT_SPELLED;
        }
        if (hour > 23 || minute > 59 || second > 59) {
            return NOT_SPELLED;
        }
        long nanosecondOfDay = ((hour * 60L + minute) * 60L + second) * 1_000_000_000L + nanosecond;
        if (!dated) {
            return nanosecondOfDay;
        }
        long epochDay = epochDay(year, month, day);
        if (!timed) {
            return epochDay;
        }
        if (epochDay > NANOSECOND_DAYS || epochDay < -NANOSECOND_DAYS
                || epochDay == NANOSECOND_DAYS && nanosecondOfDay > Long.MAX_VALUE - epochDay * NANOSECONDS_PER_DAY) {
            return NOT_SPELLED;
        }
        return epochDay * NANOSECONDS_PER_DAY + nanosecondOfDay;
    }

    /**
     * Reads a fixed-point decimal spelled in ASCII as its raw integer: the value times ten to the power of its scale.
     *
     * <p>The whitespace around the characters is left out. Without a point of its own the field spells the raw
     * integer, a minus sign before its digits where it is negative. With one, it spells the value: a sign, digits and
     * a point, as {@code -12.5}, {@code 3.} or {@code .25}, which is read at the scale given.</p>
     *
     * @param buffer the bytes
     * @param index where the field starts
     * @param width how many bytes it spans
     * @param scale the decimal places of the raw integer
     * @param point whether the text writes its own point
     * @return the raw integer, or {@link #NOT_SPELLED} when the characters are not a number, have more places than the
     *         scale, or spell one a long does not hold
     */
    public static long getTextDecimal(DirectBuffer buffer, int index, int width, int scale, boolean point) {
        int first = index;
        int last = index + width;
        while (first < last && isWhitespace(buffer.getByte(first))) {
            first++;
        }
        while (last > first && isWhitespace(buffer.getByte(last - 1))) {
            last--;
        }
        if (first == last) {
            return NOT_SPELLED;
        }

        int at = first;
        byte sign = buffer.getByte(at);
        boolean negative = sign == '-';
        if (negative || point && sign == '+') {
            at++;
        }

        long value = 0L;
        int digits = 0;
        int places = -1;
        for (; at < last; at++) {
            byte character = buffer.getByte(at);
            if (point && character == '.' && places < 0) {
                places = 0;
                continue;
            }
            int digit = character - '0';
            if (digit < 0 || digit > 9) {
                return NOT_SPELLED;
            }
            digits++;
            if (places >= scale) {
                // a place past the scale holds nothing a raw integer at it can
                if (digit != 0) {
                    return NOT_SPELLED;
                }
                continue;
            }
            if (places >= 0) {
                places++;
            }
            if (value > (Long.MAX_VALUE - digit) / 10) {
                return NOT_SPELLED;
            }
            value = value * 10 + digit;
        }
        if (digits == 0) {
            return NOT_SPELLED;
        }
        if (point) {
            for (int place = Math.max(places, 0); place < scale; place++) {
                if (value > Long.MAX_VALUE / 10) {
                    return NOT_SPELLED;
                }
                value *= 10;
            }
        }
        return negative ? -value : value;
    }

    /**
     * Appends the characters of a field spelled in ASCII, the whitespace and NUL around them left out, allocating
     * nothing beyond what the builder grows by.
     *
     * @param builder where the characters are appended
     * @param buffer the bytes
     * @param index where the field starts
     * @param width how many bytes it spans
     * @return the builder
     */
    public static StringBuilder appendText(StringBuilder builder, DirectBuffer buffer, int index, int width) {
        int first = index;
        int last = index + width;
        while (first < last && isFill(buffer.getByte(first))) {
            first++;
        }
        while (last > first && isFill(buffer.getByte(last - 1))) {
            last--;
        }
        for (int at = first; at < last; at++) {
            builder.append((char) (buffer.getByte(at) & 0xFF));
        }
        return builder;
    }

    private static boolean isPart(char letter) {
        return letter == 'y' || letter == 'e' || letter == 'o' || letter == 'd'
                || letter == 'h' || letter == 'i' || letter == 's' || letter == 'f';
    }

    private static boolean isDigit(byte character) {
        return character >= '0' && character <= '9';
    }

    // as String.strip() reads the bytes decoded as ASCII, where no byte past 0x7F is whitespace
    private static boolean isWhitespace(byte character) {
        return character >= 0 && Character.isWhitespace((char) character);
    }

    private static boolean isFill(byte character) {
        return character == 0 || isWhitespace(character);
    }

    private static int daysIn(int year, int month) {
        if (month == 2) {
            return (year % 4 == 0 && year % 100 != 0) || year % 400 == 0 ? 29 : 28;
        }
        return month == 4 || month == 6 || month == 9 || month == 11 ? 30 : 31;
    }

    // java.time's LocalDate.toEpochDay, for the years of no more than four digits a field spells
    private static long epochDay(int year, int month, int day) {
        long total = 365L * year + (year + 3) / 4 - (year + 99) / 100 + (year + 399) / 400
                + (367L * month - 362) / 12 + day - 1;
        if (month > 2) {
            total -= daysIn(year, 2) == 29 ? 1 : 2;
        }
        return total - 719_528L;
    }

    /**
     * Reads digits whose last character may be a code raising them by a power of ten (HSVF's indicator code:
     * {@code 1205C} is 120500), ignoring the whitespace and NUL around them, as the Classes target reads them.
     *
     * @param buffer the bytes
     * @param index where the field starts
     * @param width the field's width
     * @param codes the codes the last character may be
     * @param scales the power of ten each code raises the digits by, in the order of {@code codes}
     * @return the number, or -1 when the field is blank, holds anything but digits before its code, or spells a number
     *         past {@link Long#MAX_VALUE}
     */
    public static long getIndicated(DirectBuffer buffer, int index, int width, String codes, long[] scales) {
        int first = index;
        int last = index + width;
        while (first < last && isWhitespace(buffer.getByte(first))) {
            first++;
        }
        while (last > first && isWhitespace(buffer.getByte(last - 1))) {
            last--;
        }
        long scale = 1L;
        int code = first == last ? -1 : codes.indexOf(buffer.getByte(last - 1));
        if (code >= 0) {
            scale = scales[code];
            last--;
        }
        if (first == last) {
            return -1L;
        }
        long value = 0L;
        for (int at = first; at < last; at++) {
            int digit = buffer.getByte(at) - '0';
            if (digit < 0 || digit > 9 || value > (Long.MAX_VALUE - digit) / 10) {
                return -1L;
            }
            value = value * 10 + digit;
        }
        return value > Long.MAX_VALUE / scale ? -1L : value * scale;
    }
}

