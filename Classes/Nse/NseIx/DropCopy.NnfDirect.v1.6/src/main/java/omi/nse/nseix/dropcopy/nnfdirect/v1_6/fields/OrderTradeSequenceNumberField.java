package omi.nse.nseix.dropcopy.nnfdirect.v1_6.fields;

import java.util.Objects;
import omi.nse.nseix.dropcopy.nnfdirect.v1_6.types.ByteOps;
import omi.nse.nseix.dropcopy.nnfdirect.v1_6.types.Field;
import omi.nse.nseix.dropcopy.nnfdirect.v1_6.types.FieldKind;
import omi.nse.nseix.dropcopy.nnfdirect.v1_6.types.PrintOptions;

/**
 * Time the last message was received by the user, taken from Time Stamp1 of the last order or trade confirmation's Message Header; zero to retrieve from the beginning of the trading day
 *
 * <p>An IEEE 754 binary64 big-endian floating-point value.</p>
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

    private double value;

    /**
     * The undecoded wire value, retained so the field re-encodes exactly as it arrived.
     */
    private long rawValue;

    /**
     * Returns the decoded value.
     *
     * @return the decoded value, zero when the field has not decoded
     */
    public double value() {
        return value;
    }

    /**
     * Sets the value, deriving the wire bits from it.
     *
     * @param value the value to encode
     */
    public void value(double value) {
        this.value = value;
        this.rawValue = Double.doubleToRawLongBits(value);
        markSet(true);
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

        this.rawValue = ByteOps.unsigned(data, offset, BYTE_LENGTH, LITTLE_ENDIAN);
        this.value = Double.longBitsToDouble(rawValue);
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
        this.value = 0;
        this.rawValue = 0L;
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
