package omi.blueoceanats.blueequities.memo.sbe.v1_13.fields;

import java.util.Objects;
import omi.blueoceanats.blueequities.memo.sbe.v1_13.types.ByteOps;
import omi.blueoceanats.blueequities.memo.sbe.v1_13.types.Field;
import omi.blueoceanats.blueequities.memo.sbe.v1_13.types.FieldKind;
import omi.blueoceanats.blueequities.memo.sbe.v1_13.types.PrintOptions;

/**
 * Instructions for order handling on exchange; a bit set where setting a bit enables its instruction and bit 0 is the least significant
 *
 * <p>A 2-byte packed bitfield; each accessor masks its own bit range out of the container.</p>
 */
public final class ExecInstField extends Field {

    /**
     * This field's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 2;

    /**
     * This field's declared name.
     */
    public static final String NAME = "ExecInst";

    /**
     * Whether the container is stored least significant byte first.
     *
     * <p>A bitfield container carries an endianness trait only when the model states one; absent that, the bitfield convention of least significant byte first applies.</p>
     */
    public static final boolean LITTLE_ENDIAN = false;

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
     * Post only, the order does not initiate an execution
     *
     * @return bit 0 of the container
     */
    public boolean participateDoNotInitiate() {
        return (value & 1L) != 0L;
    }

    /**
     * Intermarket sweep order
     *
     * @return bit 1 of the container
     */
    public boolean intermarketSweep() {
        return ((value >>> 1) & 1L) != 0L;
    }

    /**
     * Book only, the order is not externally routable
     *
     * @return bit 2 of the container
     */
    public boolean externalRoutingNotAllowed() {
        return ((value >>> 2) & 1L) != 0L;
    }

    /**
     * 13 reserved bits
     *
     * @return bits 3 through 15 of the container
     */
    public int reserved4To() {
        return (int) ((value >>> 3) & 0x1FFFL);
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
        if (!(other instanceof ExecInstField field)) {
            return false;
        }
        return hasValue() == field.hasValue() && value == field.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hasValue(), value);
    }
}
