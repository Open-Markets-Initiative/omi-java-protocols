package omi.flyweights.lseg.tradeecho.level2incrementalrecovery.gtp.v26_1_2.types;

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
     * @param buffer the bytes
     * @param index where the integer starts
     * @param width how many bytes it spans
     * @return the integer, its bits as they arrived when it spans eight bytes
     */
    public static long getUnsignedLE(DirectBuffer buffer, int index, int width) {
        long value = 0L;
        for (int at = width - 1; at >= 0; at--) {
            value = (value << 8) | (buffer.getByte(index + at) & 0xFFL);
        }
        return value;
    }

    /**
     * Reads an unsigned integer of one to eight bytes, most significant byte first.
     *
     * @param buffer the bytes
     * @param index where the integer starts
     * @param width how many bytes it spans
     * @return the integer, its bits as they arrived when it spans eight bytes
     */
    public static long getUnsignedBE(DirectBuffer buffer, int index, int width) {
        long value = 0L;
        for (int at = 0; at < width; at++) {
            value = (value << 8) | (buffer.getByte(index + at) & 0xFFL);
        }
        return value;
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
     * Reads a sign and magnitude integer of one to eight bytes, least significant byte first: the top bit of its width
     * is its sign, the bits below it its magnitude. A set sign over a zero magnitude reads as zero.
     *
     * @param buffer the bytes
     * @param index where the integer starts
     * @param width how many bytes it spans
     * @return the integer
     */
    public static long getSignMagnitudeLE(DirectBuffer buffer, int index, int width) {
        return signMagnitude(getUnsignedLE(buffer, index, width), width);
    }

    /**
     * Reads a sign and magnitude integer of one to eight bytes, most significant byte first: the top bit of its width
     * is its sign, the bits below it its magnitude. A set sign over a zero magnitude reads as zero.
     *
     * @param buffer the bytes
     * @param index where the integer starts
     * @param width how many bytes it spans
     * @return the integer
     */
    public static long getSignMagnitudeBE(DirectBuffer buffer, int index, int width) {
        return signMagnitude(getUnsignedBE(buffer, index, width), width);
    }

    private static long signMagnitude(long value, int width) {
        long sign = 1L << (8 * width - 1);
        long magnitude = value & (sign - 1);
        return (value & sign) == 0 ? magnitude : -magnitude;
    }
}

