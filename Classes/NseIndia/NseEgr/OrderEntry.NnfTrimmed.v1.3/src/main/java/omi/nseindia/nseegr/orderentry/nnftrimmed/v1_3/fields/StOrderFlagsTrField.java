package omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.fields;

import java.util.Objects;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.types.ByteOps;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.types.Field;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.types.FieldKind;
import omi.nseindia.nseegr.orderentry.nnftrimmed.v1_3.types.PrintOptions;

/**
 * Attributes of the trimmed order entry request
 *
 * <p>A 2-byte packed bitfield; each accessor masks its own bit range out of the container.</p>
 */
public final class StOrderFlagsTrField extends Field {

    /**
     * This field's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 2;

    /**
     * This field's declared name.
     */
    public static final String NAME = "StOrderFlagsTr";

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
     * Reserved
     *
     * @return bit 0 of the container
     */
    public boolean orderFlagsReservedOne() {
        return (value & 1L) != 0L;
    }

    /**
     * If 0, an order resulting in self trade is cancelled as the exchange's default action; if 1, the active order resulting in self trade is cancelled
     *
     * @return bit 1 of the container
     */
    public boolean stpc() {
        return ((value >>> 1) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bit 2 of the container
     */
    public boolean orderFlagsReservedThree() {
        return ((value >>> 2) & 1L) != 0L;
    }

    /**
     * If 1, a Preopen session order; if 0, a Normal Market Open order
     *
     * @return bit 3 of the container
     */
    public boolean preopen() {
        return ((value >>> 3) & 1L) != 0L;
    }

    /**
     * Order has gone for a freeze
     *
     * @return bit 4 of the container
     */
    public boolean frozen() {
        return ((value >>> 4) & 1L) != 0L;
    }

    /**
     * Order is modified
     *
     * @return bit 5 of the container
     */
    public boolean modified() {
        return ((value >>> 5) & 1L) != 0L;
    }

    /**
     * Order is traded partially or fully
     *
     * @return bit 6 of the container
     */
    public boolean traded() {
        return ((value >>> 6) & 1L) != 0L;
    }

    /**
     * Reserved, an output
     *
     * @return bit 7 of the container
     */
    public boolean matchedInd() {
        return ((value >>> 7) & 1L) != 0L;
    }

    /**
     * Minimum Fill attribute, set when the minimum fill quantity is given
     *
     * @return bit 8 of the container
     */
    public boolean mf() {
        return ((value >>> 8) & 1L) != 0L;
    }

    /**
     * All or None attribute
     *
     * @return bit 9 of the container
     */
    public boolean aon() {
        return ((value >>> 9) & 1L) != 0L;
    }

    /**
     * Immediate or Cancel attribute
     *
     * @return bit 10 of the container
     */
    public boolean ioc() {
        return ((value >>> 10) & 1L) != 0L;
    }

    /**
     * Good Till Cancel attribute
     *
     * @return bit 11 of the container
     */
    public boolean gtc() {
        return ((value >>> 11) & 1L) != 0L;
    }

    /**
     * Day attribute, the default
     *
     * @return bit 12 of the container
     */
    public boolean day() {
        return ((value >>> 12) & 1L) != 0L;
    }

    /**
     * Stop Loss attribute
     *
     * @return bit 13 of the container
     */
    public boolean onStop() {
        return ((value >>> 13) & 1L) != 0L;
    }

    /**
     * Market order, set in the response
     *
     * @return bit 14 of the container
     */
    public boolean mkt() {
        return ((value >>> 14) & 1L) != 0L;
    }

    /**
     * Market order in the preopen, set in the response
     *
     * @return bit 15 of the container
     */
    public boolean ato() {
        return ((value >>> 15) & 1L) != 0L;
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
        if (!(other instanceof StOrderFlagsTrField field)) {
            return false;
        }
        return hasValue() == field.hasValue() && value == field.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hasValue(), value);
    }
}
