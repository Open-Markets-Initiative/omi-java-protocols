package omi.euronext.optiq.orderentrygateway.sbe.v5_31.fields;

import java.util.Objects;
import omi.euronext.optiq.orderentrygateway.sbe.v5_31.types.ByteOps;
import omi.euronext.optiq.orderentrygateway.sbe.v5_31.types.Field;
import omi.euronext.optiq.orderentrygateway.sbe.v5_31.types.FieldKind;
import omi.euronext.optiq.orderentrygateway.sbe.v5_31.types.PrintOptions;

/**
 * TargetCounterparties_set bit set
 *
 * <p>A 2-byte packed bitfield; each accessor masks its own bit range out of the container.</p>
 */
public final class TargetCounterpartiesField extends Field {

    /**
     * This field's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 2;

    /**
     * This field's declared name.
     */
    public static final String NAME = "TargetCounterparties";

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
     * EuronextDataDriven
     *
     * @return bit 0 of the container
     */
    public boolean euronextDataDriven() {
        return (value & 1L) != 0L;
    }

    /**
     * InterestLists
     *
     * @return bit 1 of the container
     */
    public boolean interestLists() {
        return ((value >>> 1) & 1L) != 0L;
    }

    /**
     * Holdings
     *
     * @return bit 2 of the container
     */
    public boolean holdings() {
        return ((value >>> 2) & 1L) != 0L;
    }

    /**
     * BuySide
     *
     * @return bit 3 of the container
     */
    public boolean buySide() {
        return ((value >>> 3) & 1L) != 0L;
    }

    /**
     * SellSide
     *
     * @return bit 4 of the container
     */
    public boolean sellSide() {
        return ((value >>> 4) & 1L) != 0L;
    }

    /**
     * QualityOfSellSideCounterparty
     *
     * @return bit 5 of the container
     */
    public boolean qualityOfSellSideCounterparty() {
        return ((value >>> 5) & 1L) != 0L;
    }

    /**
     * LocalCommunityOfSpecialistAMS
     *
     * @return bit 6 of the container
     */
    public boolean localCommunityOfSpecialistAms() {
        return ((value >>> 6) & 1L) != 0L;
    }

    /**
     * LocalCommunityOfSpecialistPAR
     *
     * @return bit 7 of the container
     */
    public boolean localCommunityOfSpecialistPar() {
        return ((value >>> 7) & 1L) != 0L;
    }

    /**
     * LocalCommunityOfSpecialistBRU
     *
     * @return bit 8 of the container
     */
    public boolean localCommunityOfSpecialistBru() {
        return ((value >>> 8) & 1L) != 0L;
    }

    /**
     * LocalCommunityOfSpecialistLIS
     *
     * @return bit 9 of the container
     */
    public boolean localCommunityOfSpecialistLis() {
        return ((value >>> 9) & 1L) != 0L;
    }

    /**
     * 6 reserved bits
     *
     * @return bits 10 through 15 of the container
     */
    public int reserved11To() {
        return (int) ((value >>> 10) & 0x3FL);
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
        if (!(other instanceof TargetCounterpartiesField field)) {
            return false;
        }
        return hasValue() == field.hasValue() && value == field.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hasValue(), value);
    }
}
