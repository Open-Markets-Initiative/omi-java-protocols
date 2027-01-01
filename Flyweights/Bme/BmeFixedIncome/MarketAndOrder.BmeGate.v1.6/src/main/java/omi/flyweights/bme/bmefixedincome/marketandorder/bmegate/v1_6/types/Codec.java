package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types;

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

    private static final char[] HEX_DIGITS = "0123456789abcdef".toCharArray();

    /**
     * Appends bytes in hexadecimal, two digits to a byte, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the digits are appended
     * @param buffer the bytes
     * @param index where the bytes start
     * @param width how many there are
     * @return the builder
     */
    public static StringBuilder appendHex(StringBuilder builder, DirectBuffer buffer, int index, int width) {
        for (int at = index; at < index + width; at++) {
            int value = buffer.getByte(at) & 0xFF;
            builder.append(HEX_DIGITS[value >>> 4]).append(HEX_DIGITS[value & 0xF]);
        }
        return builder;
    }
}

