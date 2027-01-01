package omi.nyse.arcaequities.arcabook.xdp.v1_9_a.fields;

import java.util.Objects;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.types.ByteOps;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.types.Field;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.types.FieldKind;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.types.PrintOptions;

/**
 * A Trading session can be a combination of the three-bit values
 *
 * <p>A 1-byte packed bitfield; each accessor masks its own bit range out of the container.</p>
 */
public final class TradingSessionField extends Field {

    /**
     * This field's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * This field's declared name.
     */
    public static final String NAME = "TradingSession";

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
     * Ok for morning hours
     *
     * @return bit 0 of the container
     */
    public boolean okForMorningHours() {
        return (value & 1L) != 0L;
    }

    /**
     * Ok for national hours (core)
     *
     * @return bit 1 of the container
     */
    public boolean okForNationalHoursCore() {
        return ((value >>> 1) & 1L) != 0L;
    }

    /**
     * Ok for late hours
     *
     * @return bit 2 of the container
     */
    public boolean okForLateHours() {
        return ((value >>> 2) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 3 through 7 of the container
     */
    public int reserved() {
        return (int) ((value >>> 3) & 0x1FL);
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
        if (!(other instanceof TradingSessionField field)) {
            return false;
        }
        return hasValue() == field.hasValue() && value == field.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hasValue(), value);
    }
}
