package omi.miax.miaxoptions.expressinterface.mei.v2_10_a.fields;

import java.util.Objects;
import omi.miax.miaxoptions.expressinterface.mei.v2_10_a.types.ByteOps;
import omi.miax.miaxoptions.expressinterface.mei.v2_10_a.types.Field;
import omi.miax.miaxoptions.expressinterface.mei.v2_10_a.types.FieldKind;
import omi.miax.miaxoptions.expressinterface.mei.v2_10_a.types.PrintOptions;

/**
 * Expected time of start of the event as specified below: When trading status=”H”, this will be 0 (zero). When trading status =”C”, this will be the time at which Closing rotation will start for this Product When trading status = “R”, this will be the time at which the reopening process will start for this Product
 *
 * <p>An unsigned 64-bit integer. The long holds the raw bits: compare with Long.compareUnsigned and format with Long.toUnsignedString.</p>
 */
public final class ExpectedEventTimeField extends Field {

    /**
     * This field's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * This field's declared name.
     */
    public static final String NAME = "ExpectedEventTime";

    /**
     * Whether the wire value is stored least significant byte first.
     */
    public static final boolean LITTLE_ENDIAN = true;

    private long value;

    /**
     * Returns the decoded value.
     *
     * <p>This field is 64 bits wide and unsigned, and Java has no wider type to widen into, so the returned {@code long} carries the raw bit pattern: a value above {@link Long#MAX_VALUE} reads as negative. Compare it with {@link Long#compareUnsigned} and format it with {@link Long#toUnsignedString}. Widths of one to seven bytes return the mathematical value and need none of this.</p>
     *
     * @return the decoded value, zero when the field has not decoded
     */
    public long value() {
        return value;
    }

    /**
     * Sets the value to encode.
     *
     * @param value the value to encode
     */
    public void value(long value) {
        this.value = value;
        markSet(true);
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

        this.value = ByteOps.unsigned(data, offset, BYTE_LENGTH, LITTLE_ENDIAN);
        markDecoded(data, offset);
        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        ByteOps.put(data, offset, BYTE_LENGTH, value, LITTLE_ENDIAN);
        return offset + BYTE_LENGTH;
    }

    @Override
    public void reset() {
        super.reset();
        this.value = 0L;
    }

    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        builder.append(NAME).append(": ");
        if (!hasValue()) {
            builder.append("<unset>");
            return;
        }

        builder.append(Long.toUnsignedString(value));
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExpectedEventTimeField field)) {
            return false;
        }
        return hasValue() == field.hasValue() && value == field.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hasValue(), value);
    }
}
