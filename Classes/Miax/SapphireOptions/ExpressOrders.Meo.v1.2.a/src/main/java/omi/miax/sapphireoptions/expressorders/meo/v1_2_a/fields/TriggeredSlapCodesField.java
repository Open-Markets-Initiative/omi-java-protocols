package omi.miax.sapphireoptions.expressorders.meo.v1_2_a.fields;

import java.util.Objects;
import omi.miax.sapphireoptions.expressorders.meo.v1_2_a.types.ByteOps;
import omi.miax.sapphireoptions.expressorders.meo.v1_2_a.types.Field;
import omi.miax.sapphireoptions.expressorders.meo.v1_2_a.types.FieldKind;
import omi.miax.sapphireoptions.expressorders.meo.v1_2_a.types.PrintOptions;

/**
 * SLAP codes currently purged and not reset, one bit per code; bit 0 is the least significant bit
 *
 * <p>A 1-byte packed bitfield; each accessor masks its own bit range out of the container.</p>
 */
public final class TriggeredSlapCodesField extends Field {

    /**
     * This field's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * This field's declared name.
     */
    public static final String NAME = "TriggeredSlapCodes";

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
     * Bit 0: SLAP Code 1
     *
     * @return bit 0 of the container
     */
    public boolean slapCode1() {
        return (value & 1L) != 0L;
    }

    /**
     * Bit 1: SLAP Code 2
     *
     * @return bit 1 of the container
     */
    public boolean slapCode2() {
        return ((value >>> 1) & 1L) != 0L;
    }

    /**
     * Bit 2: SLAP Code 3
     *
     * @return bit 2 of the container
     */
    public boolean slapCode3() {
        return ((value >>> 2) & 1L) != 0L;
    }

    /**
     * Bit 3: SLAP Code 4
     *
     * @return bit 3 of the container
     */
    public boolean slapCode4() {
        return ((value >>> 3) & 1L) != 0L;
    }

    /**
     * Bit 4: SLAP Code 5
     *
     * @return bit 4 of the container
     */
    public boolean slapCode5() {
        return ((value >>> 4) & 1L) != 0L;
    }

    /**
     * Bit 5: SLAP Code 6
     *
     * @return bit 5 of the container
     */
    public boolean slapCode6() {
        return ((value >>> 5) & 1L) != 0L;
    }

    /**
     * Bit 6: SLAP Code 7
     *
     * @return bit 6 of the container
     */
    public boolean slapCode7() {
        return ((value >>> 6) & 1L) != 0L;
    }

    /**
     * Bit 7: SLAP Code 8
     *
     * @return bit 7 of the container
     */
    public boolean slapCode8() {
        return ((value >>> 7) & 1L) != 0L;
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
        if (!(other instanceof TriggeredSlapCodesField field)) {
            return false;
        }
        return hasValue() == field.hasValue() && value == field.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hasValue(), value);
    }
}
