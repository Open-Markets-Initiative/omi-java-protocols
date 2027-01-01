package omi.flyweights.cboe.cxaequities.multicasttopofbook.pitch.v1_0_10.messages.application;

import omi.flyweights.cboe.cxaequities.multicasttopofbook.pitch.v1_0_10.enums.ValueCategory;
import omi.flyweights.cboe.cxaequities.multicasttopofbook.pitch.v1_0_10.types.Codec;
import omi.flyweights.cboe.cxaequities.multicasttopofbook.pitch.v1_0_10.types.Flyweight;
import omi.flyweights.cboe.cxaequities.multicasttopofbook.pitch.v1_0_10.types.Message;
import omi.flyweights.cboe.cxaequities.multicasttopofbook.pitch.v1_0_10.types.TextView;

/**
 * Represents the CalculatedValueMessage message from the MulticastTopOfBook protocol.
 *
 * <p>
 * Sent when CXA calculates market values for a specified symbol or when a calculated market value is reported to CXA. The specified symbol may not trade on CXA, but instead could represent index or iNAV values reported to CXA from third parties as indicated by the Value Category field. The index values will be reported on each of the unitised CXA TOP feeds and are not specific to an individual unit. Calculated Value messages will be included in a spin response.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CalculatedValueMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Calculated Value Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 31;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 8;

    /**
     * Where {@link #valueCategory()} starts, from the message's start.
     */
    public static final int VALUE_CATEGORY_OFFSET = 14;

    /**
     * Where {@link #value()} starts, from the message's start.
     */
    public static final int VALUE_OFFSET = 15;

    /**
     * The decimal places of {@link #value()}: its raw integer is the value times ten to this power.
     */
    public static final int VALUE_DECIMALS = 7;

    /**
     * Where {@link #valueTimestamp()} starts, from the message's start.
     */
    public static final int VALUE_TIMESTAMP_OFFSET = 23;

    private final TextView symbolView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CalculatedValueMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Nanoseconds since epoch.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Symbol (right padded with spaces).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Symbol (right padded with spaces).
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Category of the calculated value.
     *
     * @return the value, or null when the protocol declares none for {@link #valueCategoryRaw()}
     */
    public ValueCategory valueCategory() {
        return ValueCategory.get(valueCategoryRaw());
    }

    /**
     * Category of the calculated value.
     *
     * @return the value as it was sent
     */
    public char valueCategoryRaw() {
        return (char) (buffer.getByte(offset + VALUE_CATEGORY_OFFSET) & 0xFF);
    }

    /**
     * The calculated value.
     *
     * @return the raw integer, the value times ten to the power of VALUE_DECIMALS
     */
    public long value() {
        return Codec.getLongLE(buffer, offset + VALUE_OFFSET);
    }

    /**
     * Timestamp when the calculated value was generated in nanoseconds since epoch.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long valueTimestamp() {
        return Codec.getLongLE(buffer, offset + VALUE_TIMESTAMP_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", symbol=").append(symbol());
        ValueCategory valueCategory = valueCategory();
        if (valueCategory == null) {
            builder.append(", valueCategory=").append(valueCategoryRaw());
        }
        else {
            builder.append(", valueCategory=").append(valueCategory.name());
        }
        builder.append(", value=").append(Long.toUnsignedString(value()));
        builder.append(", valueTimestamp=").append(valueTimestamp());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
