package omi.nseindia.nsecd.orderentry.nnf.v6_4.fields;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;
import omi.nseindia.nsecd.orderentry.nnf.v6_4.types.ByteOps;
import omi.nseindia.nsecd.orderentry.nnf.v6_4.types.Field;
import omi.nseindia.nsecd.orderentry.nnf.v6_4.types.FieldKind;
import omi.nseindia.nsecd.orderentry.nnf.v6_4.types.PrintOptions;

/**
 * This field should contain user sell limit to be set (in lakhs) Valid values: 0 to 99999999999.99 This should be multiplied by (100000*10000000) before sending to the trading system
 *
 * <p>An IEEE 754 binary64 big-endian floating-point value carrying a whole number, scaled by 10^-12. A value that is not a whole number from 0 to 2^53 reads as none; the bits re-encode as they arrived.</p>
 */
public final class UserOrderSellValueLimitField extends Field {

    /**
     * This field's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * This field's declared name.
     */
    public static final String NAME = "UserOrderSellValueLimit";

    /**
     * Whether the wire value is stored least significant byte first.
     */
    public static final boolean LITTLE_ENDIAN = false;

    /**
     * The largest whole number the field carries: a double holds every whole number up to it exactly.
     */
    public static final long LARGEST = 1L << 53;

    /**
     * The number of implied decimal places the whole number is scaled by.
     */
    public static final int SCALE = 12;

    private BigDecimal value;

    /**
     * The undecoded wire value, retained so the field re-encodes exactly as it arrived.
     */
    private long rawValue;

    /**
     * Returns the whole number the double carries, scaled by the implied decimal places.
     *
     * @return the decoded value, or null when the field has not decoded or its double is no whole number from 0 to LARGEST
     */
    public BigDecimal value() {
        return value;
    }

    /**
     * Sets the value, writing its whole number as a double.
     *
     * @param value the value to encode, or null to clear the field
     * @throws ArithmeticException when the value has more decimal places than the field's scale, or its whole number is negative or past LARGEST
     */
    public void value(BigDecimal value) {
        long whole = value == null ? 0L : value.setScale(SCALE, RoundingMode.UNNECESSARY).unscaledValue().longValueExact();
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
        return FieldKind.DECIMAL;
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
        this.value = whole ? BigDecimal.valueOf((long) carried, SCALE) : null;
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
            builder.append(value.toPlainString());
        } else {
            builder.append(Double.longBitsToDouble(rawValue));
        }
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserOrderSellValueLimitField field)) {
            return false;
        }
        return hasValue() == field.hasValue() && rawValue == field.rawValue;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hasValue(), rawValue);
    }
}
