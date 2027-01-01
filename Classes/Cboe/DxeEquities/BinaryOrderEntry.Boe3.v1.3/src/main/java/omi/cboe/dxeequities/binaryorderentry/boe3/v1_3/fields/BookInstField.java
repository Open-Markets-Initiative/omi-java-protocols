package omi.cboe.dxeequities.binaryorderentry.boe3.v1_3.fields;

import java.util.Objects;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_3.types.ByteOps;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_3.types.Field;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_3.types.FieldKind;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_3.types.PrintOptions;

/**
 * Per-book behaviour options
 *
 * <p>A 2-byte packed bitfield; each accessor masks its own bit range out of the container.</p>
 */
public final class BookInstField extends Field {

    /**
     * This field's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 2;

    /**
     * This field's declared name.
     */
    public static final String NAME = "BookInst";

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
     * Bit 0: reject rather than remove visible liquidity
     *
     * @return bit 0 of the container
     */
    public boolean postOnly() {
        return (value & 1L) != 0L;
    }

    /**
     * Bits 1-3: Lit book options, unused
     *
     * @return bits 1 through 3 of the container
     */
    public int reservedBits1To() {
        return (int) ((value >>> 1) & 0x7L);
    }

    /**
     * Bits 4-7: Reserved
     *
     * @return bits 4 through 7 of the container
     */
    public int reservedBits4To() {
        return (int) ((value >>> 4) & 0xFL);
    }

    /**
     * Bit 8: a Good For Auction order left unexecuted after a Periodic Auction is re-entered as a Dark midpoint peg IOC
     *
     * @return bit 8 of the container
     */
    public boolean darkOnExpiry() {
        return ((value >>> 8) & 1L) != 0L;
    }

    /**
     * Bit 9: the remaining quantity executes in full in an auction or not at all
     *
     * @return bit 9 of the container
     */
    public boolean allOrNone() {
        return ((value >>> 9) & 1L) != 0L;
    }

    /**
     * Bit 10: the order cannot be cancelled while a Periodic Auction is active and it is priced at or through the indicative price
     *
     * @return bit 10 of the container
     */
    public boolean lockAuction() {
        return ((value >>> 10) & 1L) != 0L;
    }

    /**
     * Bit 11: Broker Preferencing
     *
     * @return bit 11 of the container
     */
    public boolean brokerPreferencing() {
        return ((value >>> 11) & 1L) != 0L;
    }

    /**
     * Bits 12-15: Reserved
     *
     * @return bits 12 through 15 of the container
     */
    public int reservedBits12To() {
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
        if (!(other instanceof BookInstField field)) {
            return false;
        }
        return hasValue() == field.hasValue() && value == field.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hasValue(), value);
    }
}
