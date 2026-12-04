package omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.fields;

import java.util.Objects;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.ByteOps;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Field;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.FieldKind;
import omi.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.PrintOptions;

/**
 * Market Level Bitfield, Bit 0 first
 *
 * <p>A 1-byte packed bitfield; each accessor masks its own bit range out of the container.</p>
 */
public final class MarketLevelBitfieldField extends Field {

    /**
     * This field's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * This field's declared name.
     */
    public static final String NAME = "MarketLevelBitfield";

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
     * 1: Bid Price has changed
     *
     * @return bit 0 of the container
     */
    public boolean bidPriceChanged() {
        return (value & 1L) != 0L;
    }

    /**
     * 1: Bid Size has changed
     *
     * @return bit 1 of the container
     */
    public boolean bidSizeChanged() {
        return ((value >>> 1) & 1L) != 0L;
    }

    /**
     * 1: Ask Price has changed
     *
     * @return bit 2 of the container
     */
    public boolean askPriceChanged() {
        return ((value >>> 2) & 1L) != 0L;
    }

    /**
     * 1: Ask Size has changed
     *
     * @return bit 3 of the container
     */
    public boolean askSizeChanged() {
        return ((value >>> 3) & 1L) != 0L;
    }

    /**
     * 1: PC Presence on Bid (Level 1)
     *
     * @return bit 4 of the container
     */
    public boolean pcPresenceOnBid() {
        return ((value >>> 4) & 1L) != 0L;
    }

    /**
     * 1: PC Presence on Ask (Level 1)
     *
     * @return bit 5 of the container
     */
    public boolean pcPresenceOnAsk() {
        return ((value >>> 5) & 1L) != 0L;
    }

    /**
     * 1: Implied present on Bid Side
     *
     * @return bit 6 of the container
     */
    public boolean impliedOnBidSide() {
        return ((value >>> 6) & 1L) != 0L;
    }

    /**
     * 1: Implied present on Ask Side
     *
     * @return bit 7 of the container
     */
    public boolean impliedOnAskSide() {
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
        if (!(other instanceof MarketLevelBitfieldField field)) {
            return false;
        }
        return hasValue() == field.hasValue() && value == field.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hasValue(), value);
    }
}
