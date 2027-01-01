package omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.fields;

import java.util.Objects;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.types.ByteOps;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.types.Field;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.types.FieldKind;
import omi.nseindia.nseix.dropcopy.nnfdirect.v1_6.types.PrintOptions;

/**
 * Time the last message was received by the user, taken from Time Stamp1 of the last order or trade confirmation's Message Header; zero to retrieve from the beginning of the trading day
 *
 * <p>An IEEE 754 binary64 big-endian floating-point value carrying a whole number. A value that is not a whole number from 0 to 2^53 reads as none; the bits re-encode as they arrived.</p>
 */
public final class OrderTradeSequenceNumberField extends Field {

    /**
     * This field's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * This field's declared name.
     */
    public static final String NAME = "OrderTradeSequenceNumber";

    /**
     * Whether the wire value is stored least significant byte first.
     */
    public static final boolean LITTLE_ENDIAN = false;

    /**
     * The largest whole number the field carries: a double holds every whole number up to it exactly.
     */
    public static final long LARGEST = 1L << 53;

    private Long value;

    /**
     * The undecoded wire value, retained so the field re-encodes exactly as it arrived.
     */
    private long rawValue;

    /**
     * Returns the whole number the double carries.
     *
     * @return the decoded value, or null when the field has not decoded or its double is no whole number from 0 to LARGEST
     */
    public Long value() {
        return value;
    }

    /**
     * Sets the value, writing its whole number as a double.
     *
     * @param value the value to encode, or null to clear the field
     * @throws ArithmeticException when the value is negative or past LARGEST
     */
    public void value(Long value) {
        long whole = value == null ? 0L : value;
        if (whole < 0 || whole > LARGEST) {
            throw new ArithmeticException(NAME + " carries whole numbers from 0 to " + LARGEST + ", not " + whole);
        }
        this.value = value;
        this.rawValue = Double.doubleToRawLongBits((double) whole);
        markSet(value != null);
    }

    /**
     * Returns the undecoded wire value.
     *
     * @return the value exactly as it appeared on the wire
     */
    public long rawValue() {
        return rawValue;
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public FieldKind kind() {
        return FieldKind.UNSIGNED_INTEGER;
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

        this.rawValue = ByteOps.unsigned(data, offset, BYTE_LENGTH, LITTLE_ENDIAN);
        double carried = Double.longBitsToDouble(rawValue);
        boolean whole = carried >= 0 && carried <= LARGEST && carried == Math.rint(carried);
        this.value = whole ? Long.valueOf((long) carried) : null;
        markDecoded(data, offset);
        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        ByteOps.put(data, offset, BYTE_LENGTH, rawValue, LITTLE_ENDIAN);
        return offset + BYTE_LENGTH;
    }

    @Override
    public void reset() {
        super.reset();
        this.value = null;
        this.rawValue = 0L;
    }

    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        builder.append(NAME).append(": ");
        if (!hasValue()) {
            builder.append("<unset>");
            return;
        }

        if (value != null) {
            builder.append(value);
        } else {
            builder.append(Double.longBitsToDouble(rawValue));
        }
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderTradeSequenceNumberField field)) {
            return false;
        }
        return hasValue() == field.hasValue() && rawValue == field.rawValue;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hasValue(), rawValue);
    }
}
