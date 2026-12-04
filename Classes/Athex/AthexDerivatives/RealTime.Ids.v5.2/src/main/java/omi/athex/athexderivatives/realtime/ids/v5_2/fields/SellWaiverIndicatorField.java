package omi.athex.athexderivatives.realtime.ids.v5_2.fields;

import java.util.Objects;
import omi.athex.athexderivatives.realtime.ids.v5_2.types.ByteOps;
import omi.athex.athexderivatives.realtime.ids.v5_2.types.Field;
import omi.athex.athexderivatives.realtime.ids.v5_2.types.FieldKind;
import omi.athex.athexderivatives.realtime.ids.v5_2.types.PrintOptions;

/**
 * Waiver flags for the sell side, a bit mask spelled as four numeric characters
 *
 * <p>A 4-byte packed bitfield; each accessor masks its own bit range out of the container.</p>
 */
public final class SellWaiverIndicatorField extends Field {

    /**
     * This field's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * This field's declared name.
     */
    public static final String NAME = "SellWaiverIndicator";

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
     * Reference price waiver
     *
     * @return bit 0 of the container
     */
    public boolean rfpt() {
        return (value & 1L) != 0L;
    }

    /**
     * Negotiated transaction in liquid instruments waiver
     *
     * @return bit 1 of the container
     */
    public boolean nliq() {
        return ((value >>> 1) & 1L) != 0L;
    }

    /**
     * Negotiated transaction in illiquid instruments waiver
     *
     * @return bit 2 of the container
     */
    public boolean oilq() {
        return ((value >>> 2) & 1L) != 0L;
    }

    /**
     * Negotiated transaction subject to conditions other than the current market price waiver
     *
     * @return bit 3 of the container
     */
    public boolean pric() {
        return ((value >>> 3) & 1L) != 0L;
    }

    /**
     * Above specified size waiver
     *
     * @return bit 4 of the container
     */
    public boolean size() {
        return ((value >>> 4) & 1L) != 0L;
    }

    /**
     * Illiquid instrument waiver
     *
     * @return bit 5 of the container
     */
    public boolean ilqd() {
        return ((value >>> 5) & 1L) != 0L;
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
        if (!(other instanceof SellWaiverIndicatorField field)) {
            return false;
        }
        return hasValue() == field.hasValue() && value == field.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hasValue(), value);
    }
}
