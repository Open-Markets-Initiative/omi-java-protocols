package omi.hkex.hkexderivatives.combinedretrans.omd.v1_47.fields;

import java.util.Objects;
import omi.hkex.hkexderivatives.combinedretrans.omd.v1_47.types.ByteOps;
import omi.hkex.hkexderivatives.combinedretrans.omd.v1_47.types.Field;
import omi.hkex.hkexderivatives.combinedretrans.omd.v1_47.types.FieldKind;
import omi.hkex.hkexderivatives.combinedretrans.omd.v1_47.types.PrintOptions;

/**
 * Trade condition bitmap
 *
 * <p>A 2-byte packed bitfield; each accessor masks its own bit range out of the container.</p>
 */
public final class TradeConditionField extends Field {

    /**
     * This field's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 2;

    /**
     * This field's declared name.
     */
    public static final String NAME = "TradeCondition";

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
     * Late Trade
     *
     * @return bit 0 of the container
     */
    public boolean lateTrade() {
        return (value & 1L) != 0L;
    }

    /**
     * Internal Trade / Crossing
     *
     * @return bit 1 of the container
     */
    public boolean internalTradeOrCross() {
        return ((value >>> 1) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bit 2 of the container
     */
    public boolean unused1() {
        return ((value >>> 2) & 1L) != 0L;
    }

    /**
     * Buy Write
     *
     * @return bit 3 of the container
     */
    public boolean buyWrite() {
        return ((value >>> 3) & 1L) != 0L;
    }

    /**
     * Off Market
     *
     * @return bit 4 of the container
     */
    public boolean offMarket() {
        return ((value >>> 4) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 5 through 15 of the container
     */
    public int unused11() {
        return (int) ((value >>> 5) & 0x7FFL);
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
        if (!(other instanceof TradeConditionField field)) {
            return false;
        }
        return hasValue() == field.hasValue() && value == field.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hasValue(), value);
    }
}
