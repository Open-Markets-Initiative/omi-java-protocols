package omi.txse.txseequities.seed.rake.v1_5.fields;

import java.util.Objects;
import omi.txse.txseequities.seed.rake.v1_5.types.ByteOps;
import omi.txse.txseequities.seed.rake.v1_5.types.Field;
import omi.txse.txseequities.seed.rake.v1_5.types.FieldKind;
import omi.txse.txseequities.seed.rake.v1_5.types.PrintOptions;

/**
 * Presence bit flags for optional fields in the enclosing message.
 *
 * <p>A 2-byte packed bitfield; each accessor masks its own bit range out of the container.</p>
 */
public final class OrderReplacedPresenceBitsField extends Field {

    /**
     * This field's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 2;

    /**
     * This field's declared name.
     */
    public static final String NAME = "OrderReplacedPresenceBits";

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
     * Set when orderReplacedPrice is present.
     *
     * @return bit 0 of the container
     */
    public boolean hasOrderReplacedPrice() {
        return (value & 1L) != 0L;
    }

    /**
     * Set when orderReplacedOrderQty is present.
     *
     * @return bit 1 of the container
     */
    public boolean hasOrderReplacedOrderQty() {
        return ((value >>> 1) & 1L) != 0L;
    }

    /**
     * Set when orderReplacedMaxFloorQty is present.
     *
     * @return bit 2 of the container
     */
    public boolean hasOrderReplacedMaxFloorQty() {
        return ((value >>> 2) & 1L) != 0L;
    }

    /**
     * Set when orderReplacedSelfMatchScope is present.
     *
     * @return bit 3 of the container
     */
    public boolean hasOrderReplacedSelfMatchScope() {
        return ((value >>> 3) & 1L) != 0L;
    }

    /**
     * Set when orderReplacedSelfMatchInstruction is present.
     *
     * @return bit 4 of the container
     */
    public boolean hasOrderReplacedSelfMatchInstruction() {
        return ((value >>> 4) & 1L) != 0L;
    }

    /**
     * Set when orderReplacedPriceSlideInstruction is present.
     *
     * @return bit 5 of the container
     */
    public boolean hasOrderReplacedPriceSlideInstruction() {
        return ((value >>> 5) & 1L) != 0L;
    }

    /**
     * Set when orderReplacedReferencePriceTarget is present.
     *
     * @return bit 6 of the container
     */
    public boolean hasOrderReplacedReferencePriceTarget() {
        return ((value >>> 6) & 1L) != 0L;
    }

    /**
     * Set when orderReplacedLocateBroker is present.
     *
     * @return bit 7 of the container
     */
    public boolean hasOrderReplacedLocateBroker() {
        return ((value >>> 7) & 1L) != 0L;
    }

    /**
     * Set when orderReplacedRankPrice is present.
     *
     * @return bit 8 of the container
     */
    public boolean hasOrderReplacedRankPrice() {
        return ((value >>> 8) & 1L) != 0L;
    }

    /**
     * Set when orderReplacedDisplayPrice is present.
     *
     * @return bit 9 of the container
     */
    public boolean hasOrderReplacedDisplayPrice() {
        return ((value >>> 9) & 1L) != 0L;
    }

    /**
     * Set when orderReplacedMinQty is present.
     *
     * @return bit 10 of the container
     */
    public boolean hasOrderReplacedMinQty() {
        return ((value >>> 10) & 1L) != 0L;
    }

    /**
     * Reserved for the future.
     *
     * @return bits 11 through 15 of the container
     */
    public int reserved() {
        return (int) ((value >>> 11) & 0x1FL);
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
        if (!(other instanceof OrderReplacedPresenceBitsField field)) {
            return false;
        }
        return hasValue() == field.hasValue() && value == field.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hasValue(), value);
    }
}
