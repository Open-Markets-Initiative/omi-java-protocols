package omi.asx.asxsecurities.trade.itch.v3_1.fields;

import java.util.Objects;
import omi.asx.asxsecurities.trade.itch.v3_1.types.ByteOps;
import omi.asx.asxsecurities.trade.itch.v3_1.types.Field;
import omi.asx.asxsecurities.trade.itch.v3_1.types.FieldKind;
import omi.asx.asxsecurities.trade.itch.v3_1.types.PrintOptions;

/**
 * Order Attributes
 *
 * <p>A 2-byte packed bitfield; each accessor masks its own bit range out of the container.</p>
 */
public final class ExchangeOrderTypeField extends Field {

    /**
     * This field's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 2;

    /**
     * This field's declared name.
     */
    public static final String NAME = "ExchangeOrderType";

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
     * @return bits 0 through 1 of the container
     */
    public int reserved2Bits() {
        return (int) (value & 0x3L);
    }

    /**
     * Market Bid
     *
     * @return bit 2 of the container
     */
    public boolean marketBid() {
        return ((value >>> 2) & 1L) != 0L;
    }

    /**
     * Price Stabilisation
     *
     * @return bit 3 of the container
     */
    public boolean priceStabilisation() {
        return ((value >>> 3) & 1L) != 0L;
    }

    /**
     * Reserved bit
     *
     * @return bit 4 of the container
     */
    public boolean reservedBit() {
        return ((value >>> 4) & 1L) != 0L;
    }

    /**
     * Undisclosed
     *
     * @return bit 5 of the container
     */
    public boolean undisclosed() {
        return ((value >>> 5) & 1L) != 0L;
    }

    /**
     * Reserved bit
     *
     * @return bits 6 through 12 of the container
     */
    public int reserved7Bits() {
        return (int) ((value >>> 6) & 0x7FL);
    }

    /**
     * Implied order
     *
     * @return bit 13 of the container
     */
    public boolean impliedOrder() {
        return ((value >>> 13) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 14 through 15 of the container
     */
    public int unusedReserved2Bits() {
        return (int) ((value >>> 14) & 0x3L);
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
        if (!(other instanceof ExchangeOrderTypeField field)) {
            return false;
        }
        return hasValue() == field.hasValue() && value == field.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hasValue(), value);
    }
}
