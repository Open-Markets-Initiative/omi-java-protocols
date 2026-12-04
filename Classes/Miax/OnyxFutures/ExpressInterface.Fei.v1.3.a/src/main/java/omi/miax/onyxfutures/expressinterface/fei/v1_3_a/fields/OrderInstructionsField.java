package omi.miax.onyxfutures.expressinterface.fei.v1_3_a.fields;

import java.util.Objects;
import omi.miax.onyxfutures.expressinterface.fei.v1_3_a.types.ByteOps;
import omi.miax.onyxfutures.expressinterface.fei.v1_3_a.types.Field;
import omi.miax.onyxfutures.expressinterface.fei.v1_3_a.types.FieldKind;
import omi.miax.onyxfutures.expressinterface.fei.v1_3_a.types.PrintOptions;

/**
 * Order Instructions
 *
 * <p>A 2-byte packed bitfield; each accessor masks its own bit range out of the container.</p>
 */
public final class OrderInstructionsField extends Field {

    /**
     * This field's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 2;

    /**
     * This field's declared name.
     */
    public static final String NAME = "OrderInstructions";

    /**
     * Whether the container is stored least significant byte first.
     *
     * <p>A bitfield container carries an endianness trait only when the model states one; absent that, the bitfield convention of least significant byte first applies.</p>
     */
    public static final boolean LITTLE_ENDIAN = true;

    private short value;

    /**
     * Returns the whole bitfield container. Prefer the named accessors below.
     *
     * @return the decoded value, zero when the field has not decoded
     */
    public short value() {
        return value;
    }

    /**
     * Sets the value to encode.
     *
     * @param value the value to encode
     */
    public void value(short value) {
        this.value = value;
        markSet(true);
    }

    /**
     * Side
     *
     * @return bit 0 of the container
     */
    public boolean side() {
        return (value & 1L) != 0L;
    }

    /**
     * Reserve Order Replenishment Timing Instruction. This field must be set to 0 if order is not a Reserve Order.
     *
     * @return bit 1 of the container
     */
    public boolean reserveOrderReplenishmentTimingInstruction() {
        return ((value >>> 1) & 1L) != 0L;
    }

    /**
     * Reserved for future use
     *
     * @return bits 2 through 15 of the container
     */
    public int unused() {
        return (int) ((value >>> 2) & 0x3FFFL);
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

        this.value = (short) ByteOps.unsigned(data, offset, BYTE_LENGTH, LITTLE_ENDIAN);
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
        this.value = (short) 0;
    }

    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        builder.append(NAME).append(": ");
        if (!hasValue()) {
            builder.append("<unset>");
            return;
        }

        builder.append("0x").append(Integer.toHexString(value & 0xFFFF));
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderInstructionsField field)) {
            return false;
        }
        return hasValue() == field.hasValue() && value == field.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hasValue(), value);
    }
}
