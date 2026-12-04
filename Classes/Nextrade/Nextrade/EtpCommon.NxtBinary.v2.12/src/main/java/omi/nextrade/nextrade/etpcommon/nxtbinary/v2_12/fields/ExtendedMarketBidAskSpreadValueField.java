package omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.fields;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.types.Field;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.types.FieldKind;
import omi.nextrade.nextrade.etpcommon.nxtbinary.v2_12.types.PrintOptions;

/**
 * The bid-ask spread interval or ratio at which LP/MM quoting obligations apply in extended markets (Pre-Market/After-Market).
 *
 * <p>An IEEE 754 binary128 little-endian floating-point value, read as the nearest double. The bytes re-encode as they arrived.</p>
 */
public final class ExtendedMarketBidAskSpreadValueField extends Field {

    /**
     * This field's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * This field's declared name.
     */
    public static final String NAME = "ExtendedMarketBidAskSpreadValue";

    /**
     * Whether the wire value is stored least significant byte first.
     */
    public static final boolean LITTLE_ENDIAN = true;

    private double value;

    /**
     * The undecoded wire bytes, retained so the field re-encodes exactly as it arrived.
     */
    private final byte[] wire = new byte[BYTE_LENGTH];

    /**
     * Returns the decoded value, the double nearest the binary128 the wire holds.
     *
     * @return the decoded value, zero when the field has not decoded
     */
    public double value() {
        return value;
    }

    /**
     * Sets the value, writing the binary128 equal to it.
     *
     * @param value the value to encode
     */
    public void value(double value) {
        this.value = value;
        toWire(value, wire);
        markSet(true);
    }

    /**
     * Returns a copy of the undecoded wire bytes.
     *
     * @return the bytes exactly as they appeared on the wire
     */
    public byte[] rawValue() {
        return wire.clone();
    }

    private static double toDouble(byte[] wire) {
        long high = 0;
        long low = 0;
        for (int i = 0; i < 8; i++) {
            high = high << 8 | (wire[LITTLE_ENDIAN ? 15 - i : i] & 0xFF);
            low = low << 8 | (wire[LITTLE_ENDIAN ? 7 - i : 8 + i] & 0xFF);
        }
        int exponent = (int) (high >>> 48) & 0x7FFF;
        long fraction = high & 0xFFFFFFFFFFFFL;
        if (exponent == 0x7FFF) {
            return fraction != 0 || low != 0 ? Double.NaN : high < 0 ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY;
        }
        BigInteger significand = BigInteger.valueOf(exponent == 0 ? fraction : fraction | 1L << 48).shiftLeft(64).or(new BigInteger(Long.toUnsignedString(low)));
        double magnitude = Math.scalb(significand.doubleValue(), Math.max(exponent, 1) - 16383 - 112);
        return high < 0 ? -magnitude : magnitude;
    }

    private static void toWire(double value, byte[] wire) {
        long bits = Double.doubleToRawLongBits(value);
        int exponent = (int) (bits >>> 52) & 0x7FF;
        long fraction = bits & 0xFFFFFFFFFFFFFL;
        long high = bits & Long.MIN_VALUE;
        if (exponent == 0x7FF) {
            high |= 0x7FFFL << 48;
        } else if (exponent != 0 || fraction != 0) {
            if (exponent == 0) {
                // a double subnormal is a normal binary128
                int shift = Long.numberOfLeadingZeros(fraction) - 11;
                fraction = fraction << shift & 0xFFFFFFFFFFFFFL;
                exponent = 1 - shift;
            }
            high |= (long) (exponent - 1023 + 16383) << 48;
        }
        high |= fraction >>> 4;
        long low = fraction << 60;
        for (int i = 0; i < 8; i++) {
            wire[LITTLE_ENDIAN ? 15 - i : i] = (byte) (high >>> 56 - 8 * i);
            wire[LITTLE_ENDIAN ? 7 - i : 8 + i] = (byte) (low >>> 56 - 8 * i);
        }
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public FieldKind kind() {
        return FieldKind.FLOAT;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    @Override
    public boolean parse(byte[] data, int offset) {
        if (offset < 0 || offset + BYTE_LENGTH > data.length) {
            return false;
        }

        System.arraycopy(data, offset, wire, 0, BYTE_LENGTH);
        this.value = toDouble(wire);
        markDecoded(data, offset);
        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        System.arraycopy(wire, 0, data, offset, BYTE_LENGTH);
        return offset + BYTE_LENGTH;
    }

    @Override
    public void reset() {
        super.reset();
        this.value = 0;
        Arrays.fill(wire, (byte) 0);
    }

    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        builder.append(NAME).append(": ");
        if (!hasValue()) {
            builder.append("<unset>");
            return;
        }

        builder.append(value);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtendedMarketBidAskSpreadValueField field)) {
            return false;
        }
        return hasValue() == field.hasValue() && Arrays.equals(wire, field.wire);
    }

    @Override
    public int hashCode() {
        return Objects.hash(hasValue(), Arrays.hashCode(wire));
    }
}
