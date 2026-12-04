package omi.moex.asts.orderlistincremental.simba.v1_13.fields;

import java.util.Objects;
import omi.moex.asts.orderlistincremental.simba.v1_13.types.ByteOps;
import omi.moex.asts.orderlistincremental.simba.v1_13.types.Field;
import omi.moex.asts.orderlistincremental.simba.v1_13.types.FieldKind;
import omi.moex.asts.orderlistincremental.simba.v1_13.types.PrintOptions;

/**
 * MDFlagSet bit set
 *
 * <p>A 4-byte packed bitfield; each accessor masks its own bit range out of the container.</p>
 */
public final class MdFlagsField extends Field {

    /**
     * This field's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * This field's declared name.
     */
    public static final String NAME = "MdFlags";

    /**
     * Whether the container is stored least significant byte first.
     *
     * <p>A bitfield container carries an endianness trait only when the model states one; absent that, the bitfield convention of least significant byte first applies.</p>
     */
    public static final boolean LITTLE_ENDIAN = true;

    private int value;

    /**
     * Returns the whole bitfield container. Prefer the named accessors below.
     *
     * @return the decoded value, zero when the field has not decoded
     */
    public int value() {
        return value;
    }

    /**
     * Sets the value to encode.
     *
     * @param value the value to encode
     */
    public void value(int value) {
        this.value = value;
        markSet(true);
    }

    /**
     * Order
     *
     * @return bit 0 of the container
     */
    public boolean order() {
        return (value & 1L) != 0L;
    }

    /**
     * Quote
     *
     * @return bit 1 of the container
     */
    public boolean quote() {
        return ((value >>> 1) & 1L) != 0L;
    }

    /**
     * MarketInAuction
     *
     * @return bit 2 of the container
     */
    public boolean marketInAuction() {
        return ((value >>> 2) & 1L) != 0L;
    }

    /**
     * LastFragment
     *
     * @return bit 3 of the container
     */
    public boolean mdLastFragment() {
        return ((value >>> 3) & 1L) != 0L;
    }

    /**
     * Negotiated
     *
     * @return bit 4 of the container
     */
    public boolean negotiated() {
        return ((value >>> 4) & 1L) != 0L;
    }

    /**
     * Confirmed
     *
     * @return bit 5 of the container
     */
    public boolean confirmed() {
        return ((value >>> 5) & 1L) != 0L;
    }

    /**
     * DarkPool
     *
     * @return bit 6 of the container
     */
    public boolean darkPool() {
        return ((value >>> 6) & 1L) != 0L;
    }

    /**
     * AuctionResult
     *
     * @return bit 7 of the container
     */
    public boolean auctionResult() {
        return ((value >>> 7) & 1L) != 0L;
    }

    /**
     * 24 reserved bits
     *
     * @return bits 8 through 31 of the container
     */
    public int reserved9To() {
        return (int) ((value >>> 8) & 0xFFFFFFL);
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

        this.value = (int) ByteOps.unsigned(data, offset, BYTE_LENGTH, LITTLE_ENDIAN);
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
        this.value = 0;
    }

    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        builder.append(NAME).append(": ");
        if (!hasValue()) {
            builder.append("<unset>");
            return;
        }

        builder.append("0x").append(Integer.toHexString(value));
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MdFlagsField field)) {
            return false;
        }
        return hasValue() == field.hasValue() && value == field.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hasValue(), value);
    }
}
