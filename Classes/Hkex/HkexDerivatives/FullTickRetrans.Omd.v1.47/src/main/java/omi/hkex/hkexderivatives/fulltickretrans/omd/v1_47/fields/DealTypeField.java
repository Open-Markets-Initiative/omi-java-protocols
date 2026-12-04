package omi.hkex.hkexderivatives.fulltickretrans.omd.v1_47.fields;

import java.util.Objects;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v1_47.types.ByteOps;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v1_47.types.Field;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v1_47.types.FieldKind;
import omi.hkex.hkexderivatives.fulltickretrans.omd.v1_47.types.PrintOptions;

/**
 * Deal type bitmap
 *
 * <p>A 1-byte packed bitfield; each accessor masks its own bit range out of the container.</p>
 */
public final class DealTypeField extends Field {

    /**
     * This field's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * This field's declared name.
     */
    public static final String NAME = "DealType";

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
     * Printable
     *
     * @return bit 0 of the container
     */
    public boolean printable() {
        return (value & 1L) != 0L;
    }

    /**
     * Occurred at Cross
     *
     * @return bit 1 of the container
     */
    public boolean occurredAtCross() {
        return ((value >>> 1) & 1L) != 0L;
    }

    /**
     * Reported Trade
     *
     * @return bit 2 of the container
     */
    public boolean reportedTrade() {
        return ((value >>> 2) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 3 through 7 of the container
     */
    public int unused() {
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
        if (!(other instanceof DealTypeField field)) {
            return false;
        }
        return hasValue() == field.hasValue() && value == field.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hasValue(), value);
    }
}
