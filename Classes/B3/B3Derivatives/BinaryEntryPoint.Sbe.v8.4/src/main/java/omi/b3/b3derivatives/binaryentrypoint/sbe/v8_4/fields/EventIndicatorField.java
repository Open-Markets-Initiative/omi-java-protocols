package omi.b3.b3derivatives.binaryentrypoint.sbe.v8_4.fields;

import java.util.Objects;
import omi.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.ByteOps;
import omi.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.Field;
import omi.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.FieldKind;
import omi.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.PrintOptions;

/**
 * EventIndicator bit set
 *
 * <p>A 1-byte packed bitfield; each accessor masks its own bit range out of the container.</p>
 */
public final class EventIndicatorField extends Field {

    /**
     * This field's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * This field's declared name.
     */
    public static final String NAME = "EventIndicator";

    private byte value;

    /**
     * Returns the whole bitfield container. Prefer the named accessors below.
     *
     * @return the decoded value, zero when the field has not decoded
     */
    public byte value() {
        return value;
    }

    /**
     * Sets the value to encode.
     *
     * @param value the value to encode
     */
    public void value(byte value) {
        this.value = value;
        markSet(true);
    }

    /**
     * PossResend
     *
     * @return bit 0 of the container
     */
    public boolean possResend() {
        return (value & 1L) != 0L;
    }

    /**
     * LowPriority
     *
     * @return bit 1 of the container
     */
    public boolean lowPriority() {
        return ((value >>> 1) & 1L) != 0L;
    }

    /**
     * 6 reserved bits
     *
     * @return bits 2 through 7 of the container
     */
    public int reserved3To() {
        return (int) ((value >>> 2) & 0x3FL);
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public FieldKind kind() {
        return FieldKind.BITFIELD;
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

        this.value = (byte) ByteOps.unsigned(data, offset, BYTE_LENGTH, false);
        markDecoded(data, offset);
        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        ByteOps.put(data, offset, BYTE_LENGTH, value, false);
        return offset + BYTE_LENGTH;
    }

    @Override
    public void reset() {
        super.reset();
        this.value = (byte) 0;
    }

    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        builder.append(NAME).append(": ");
        if (!hasValue()) {
            builder.append("<unset>");
            return;
        }

        builder.append("0x").append(Integer.toHexString(value & 0xFF));
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventIndicatorField field)) {
            return false;
        }
        return hasValue() == field.hasValue() && value == field.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hasValue(), value);
    }
}
