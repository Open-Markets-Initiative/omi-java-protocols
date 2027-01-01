package omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields;

import java.util.Objects;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.ByteOps;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.Field;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.FieldKind;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.PrintOptions;

/**
 * Purpose flags of the security
 *
 * <p>A 2-byte packed bitfield; each accessor masks its own bit range out of the container.</p>
 */
public final class StPurposeField extends Field {

    /**
     * This field's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 2;

    /**
     * This field's declared name.
     */
    public static final String NAME = "StPurpose";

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
     * @return bits 0 through 2 of the container
     */
    public int reserved() {
        return (int) (value & 0x7L);
    }

    /**
     * Record has been adjusted for a corporate action
     *
     * @return bit 3 of the container
     */
    public boolean isCorporateAdjusted() {
        return ((value >>> 3) & 1L) != 0L;
    }

    /**
     * Record describes the asset itself
     *
     * @return bit 4 of the container
     */
    public boolean isThisAsset() {
        return ((value >>> 4) & 1L) != 0L;
    }

    /**
     * Position liquidation allowed
     *
     * @return bit 5 of the container
     */
    public boolean plAllowed() {
        return ((value >>> 5) & 1L) != 0L;
    }

    /**
     * Exercise rejection allowed
     *
     * @return bit 6 of the container
     */
    public boolean exRejectionAllowed() {
        return ((value >>> 6) & 1L) != 0L;
    }

    /**
     * Exercise allowed
     *
     * @return bit 7 of the container
     */
    public boolean exAllowed() {
        return ((value >>> 7) & 1L) != 0L;
    }

    /**
     * Exercise style of the option
     *
     * @return bit 8 of the container
     */
    public boolean exerciseStyle() {
        return ((value >>> 8) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bit 9 of the container
     */
    public boolean purposeReserved() {
        return ((value >>> 9) & 1L) != 0L;
    }

    /**
     * Extraordinary general meeting
     *
     * @return bit 10 of the container
     */
    public boolean egm() {
        return ((value >>> 10) & 1L) != 0L;
    }

    /**
     * Annual general meeting
     *
     * @return bit 11 of the container
     */
    public boolean agm() {
        return ((value >>> 11) & 1L) != 0L;
    }

    /**
     * Interest
     *
     * @return bit 12 of the container
     */
    public boolean interest() {
        return ((value >>> 12) & 1L) != 0L;
    }

    /**
     * Bonus
     *
     * @return bit 13 of the container
     */
    public boolean bonus() {
        return ((value >>> 13) & 1L) != 0L;
    }

    /**
     * Rights
     *
     * @return bit 14 of the container
     */
    public boolean rights() {
        return ((value >>> 14) & 1L) != 0L;
    }

    /**
     * Dividend
     *
     * @return bit 15 of the container
     */
    public boolean dividend() {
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
        if (!(other instanceof StPurposeField field)) {
            return false;
        }
        return hasValue() == field.hasValue() && value == field.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hasValue(), value);
    }
}
