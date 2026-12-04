package omi.otcmarkets.linkats.quotebookglobalotc.link.v4_13.fields;

import java.util.Objects;
import omi.otcmarkets.linkats.quotebookglobalotc.link.v4_13.types.ByteOps;
import omi.otcmarkets.linkats.quotebookglobalotc.link.v4_13.types.Field;
import omi.otcmarkets.linkats.quotebookglobalotc.link.v4_13.types.FieldKind;
import omi.otcmarkets.linkats.quotebookglobalotc.link.v4_13.types.PrintOptions;

/**
 * Extended Quote Information
 *
 * <p>A 1-byte packed bitfield; each accessor masks its own bit range out of the container.</p>
 */
public final class ExtendedQuoteFlagsField extends Field {

    /**
     * This field's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * This field's declared name.
     */
    public static final String NAME = "ExtendedQuoteFlags";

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
     * Determines whether the quote should be considered for the inside price.
     *
     * @return bit 0 of the container
     */
    public boolean quoteSaturated() {
        return (value & 1L) != 0L;
    }

    /**
     * If the AutoEx flag is set for the bid side, responses to OTC Link trade messages are immediate.
     *
     * @return bit 1 of the container
     */
    public boolean bidAutoEx() {
        return ((value >>> 1) & 1L) != 0L;
    }

    /**
     * If the AutoEx flag is set for the offer side, responses to OTC Link trade messages are immediate.
     *
     * @return bit 2 of the container
     */
    public boolean offerAutoEx() {
        return ((value >>> 2) & 1L) != 0L;
    }

    /**
     * The displayed quote size is a round lot at least two times greater than the minimum round lot size and cannot be partially filled.
     *
     * @return bit 3 of the container
     */
    public boolean nmsConditionalQuote() {
        return ((value >>> 3) & 1L) != 0L;
    }

    /**
     * Indicates whether or not the quoting participant accepts fractional size trade messages.
     *
     * @return bit 4 of the container
     */
    public boolean acceptsFractionalTradeMessagesFlag() {
        return ((value >>> 4) & 1L) != 0L;
    }

    /**
     * Reserved Extended Quote Flag Bits
     *
     * @return bits 5 through 7 of the container
     */
    public int reserved() {
        return (int) ((value >>> 5) & 0x7L);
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
        if (!(other instanceof ExtendedQuoteFlagsField field)) {
            return false;
        }
        return hasValue() == field.hasValue() && value == field.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hasValue(), value);
    }
}
