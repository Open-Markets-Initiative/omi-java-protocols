package omi.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.fields;

import java.util.Objects;
import omi.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.ByteOps;
import omi.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Field;
import omi.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.FieldKind;
import omi.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.PrintOptions;

/**
 * Bit flags indicating the filling of 'value', 'valueAsk', 'valueBid' attributes in the price update message
 *
 * <p>A 2-byte packed bitfield; each accessor masks its own bit range out of the container.</p>
 */
public final class PriceYtmPresenceField extends Field {

    /**
     * This field's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 2;

    /**
     * This field's declared name.
     */
    public static final String NAME = "PriceYtmPresence";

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
     * A price was provided
     *
     * @return bit 0 of the container
     */
    public boolean valuePriceYtmPresence() {
        return (value & 1L) != 0L;
    }

    /**
     * A bid price was provided
     *
     * @return bit 1 of the container
     */
    public boolean valueBidPriceYtmPresence() {
        return ((value >>> 1) & 1L) != 0L;
    }

    /**
     * An ask price was provided
     *
     * @return bit 2 of the container
     */
    public boolean valueAskPriceYtmPresence() {
        return ((value >>> 2) & 1L) != 0L;
    }

    /**
     * YTM was not provided due to the absence of its calculation
     *
     * @return bit 3 of the container
     */
    public boolean ytmNoCalc() {
        return ((value >>> 3) & 1L) != 0L;
    }

    /**
     * Bid YTM was not provided due to the absence of its calculation
     *
     * @return bit 4 of the container
     */
    public boolean ytmBidNoCalc() {
        return ((value >>> 4) & 1L) != 0L;
    }

    /**
     * Ask YTM was not provided due to the absence of its calculation
     *
     * @return bit 5 of the container
     */
    public boolean ytmAskNoCalc() {
        return ((value >>> 5) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 6 through 15 of the container
     */
    public int reserved() {
        return (int) ((value >>> 6) & 0x3FFL);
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
        if (!(other instanceof PriceYtmPresenceField field)) {
            return false;
        }
        return hasValue() == field.hasValue() && value == field.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hasValue(), value);
    }
}
