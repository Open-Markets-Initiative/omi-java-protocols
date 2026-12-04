package omi._24x._24xequities.memo.sbe.v2_0.fields;

import java.util.Objects;
import omi._24x._24xequities.memo.sbe.v2_0.types.ByteOps;
import omi._24x._24xequities.memo.sbe.v2_0.types.Field;
import omi._24x._24xequities.memo.sbe.v2_0.types.FieldKind;
import omi._24x._24xequities.memo.sbe.v2_0.types.PrintOptions;

/**
 * ExecutionDetailsType bit set
 *
 * <p>A 2-byte packed bitfield; each accessor masks its own bit range out of the container.</p>
 */
public final class ExecutionDetailsField extends Field {

    /**
     * This field's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 2;

    /**
     * This field's declared name.
     */
    public static final String NAME = "ExecutionDetails";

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
     * OnEntry
     *
     * @return bit 0 of the container
     */
    public boolean onEntry() {
        return (value & 1L) != 0L;
    }

    /**
     * NBBOJoiner
     *
     * @return bit 1 of the container
     */
    public boolean nbboJoiner() {
        return ((value >>> 1) & 1L) != 0L;
    }

    /**
     * NBBOSetter
     *
     * @return bit 2 of the container
     */
    public boolean nbboSetter() {
        return ((value >>> 2) & 1L) != 0L;
    }

    /**
     * HiddenQuantity
     *
     * @return bit 3 of the container
     */
    public boolean hiddenQuantity() {
        return ((value >>> 3) & 1L) != 0L;
    }

    /**
     * DisplayedQuantity
     *
     * @return bit 4 of the container
     */
    public boolean displayedQuantity() {
        return ((value >>> 4) & 1L) != 0L;
    }

    /**
     * MidpointOrder
     *
     * @return bit 5 of the container
     */
    public boolean midpointOrder() {
        return ((value >>> 5) & 1L) != 0L;
    }

    /**
     * ImmediateOrder
     *
     * @return bit 6 of the container
     */
    public boolean immediateOrder() {
        return ((value >>> 6) & 1L) != 0L;
    }

    /**
     * RetailOrder
     *
     * @return bit 7 of the container
     */
    public boolean retailOrder() {
        return ((value >>> 7) & 1L) != 0L;
    }

    /**
     * TradedAtMidpoint
     *
     * @return bit 8 of the container
     */
    public boolean tradedAtMidpoint() {
        return ((value >>> 8) & 1L) != 0L;
    }

    /**
     * PriceImprovement
     *
     * @return bit 9 of the container
     */
    public boolean priceImprovement() {
        return ((value >>> 9) & 1L) != 0L;
    }

    /**
     * TradedAgainstRetail
     *
     * @return bit 10 of the container
     */
    public boolean tradedAgainstRetail() {
        return ((value >>> 10) & 1L) != 0L;
    }

    /**
     * TradedAgainstHidden
     *
     * @return bit 11 of the container
     */
    public boolean tradedAgainstHidden() {
        return ((value >>> 11) & 1L) != 0L;
    }

    /**
     * 4 reserved bits
     *
     * @return bits 12 through 15 of the container
     */
    public int reserved13To() {
        return (int) ((value >>> 12) & 0xFL);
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
        if (!(other instanceof ExecutionDetailsField field)) {
            return false;
        }
        return hasValue() == field.hasValue() && value == field.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hasValue(), value);
    }
}
