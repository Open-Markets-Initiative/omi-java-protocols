package omi.flyweights.jnx.jnxequities.pts.glimpse.v2_01.messages.application;

import omi.flyweights.jnx.jnxequities.pts.glimpse.v2_01.enums.ShortSellingState;
import omi.flyweights.jnx.jnxequities.pts.glimpse.v2_01.types.Codec;
import omi.flyweights.jnx.jnxequities.pts.glimpse.v2_01.types.Flyweight;
import omi.flyweights.jnx.jnxequities.pts.glimpse.v2_01.types.Message;
import omi.flyweights.jnx.jnxequities.pts.glimpse.v2_01.types.TextView;

/**
 * Represents the ShortSellingPriceRestrictionStateMessage message from the Pts protocol.
 *
 * <p>
 * A Short Selling Price Restriction State Message indicates the current short selling price restriction state of an order book.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ShortSellingPriceRestrictionStateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Short Selling Price Restriction State Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 13;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderbookId()} starts, from the message's start.
     */
    public static final int ORDERBOOK_ID_OFFSET = 4;

    /**
     * Where {@link #group()} starts, from the message's start.
     */
    public static final int GROUP_OFFSET = 8;

    /**
     * Where {@link #shortSellingState()} starts, from the message's start.
     */
    public static final int SHORT_SELLING_STATE_OFFSET = 12;

    private final TextView orderbookIdView = new TextView(4, (byte) ' ', false, true);

    private final TextView groupView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ShortSellingPriceRestrictionStateMessage() {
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
     * Number of nanoseconds since last Timestamp – Seconds Message.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Securities Identification Code Committee (SICC) code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderbookId() {
        return orderbookIdView.wrap(buffer, offset + ORDERBOOK_ID_OFFSET);
    }

    /**
     * Securities Identification Code Committee (SICC) code.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long orderbookIdRaw() {
        return (Codec.getIntBE(buffer, offset + ORDERBOOK_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Order book group identifier. Blank if system-wide event.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView group() {
        return groupView.wrap(buffer, offset + GROUP_OFFSET);
    }

    /**
     * Order book group identifier. Blank if system-wide event.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long groupRaw() {
        return (Codec.getIntBE(buffer, offset + GROUP_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Current short selling price restriction state.
     *
     * @return the value, or null when the protocol declares none for {@link #shortSellingStateRaw()}
     */
    public ShortSellingState shortSellingState() {
        return ShortSellingState.get(shortSellingStateRaw());
    }

    /**
     * Current short selling price restriction state.
     *
     * @return the value as it was sent
     */
    public char shortSellingStateRaw() {
        return (char) (buffer.getByte(offset + SHORT_SELLING_STATE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", orderbookId=").append(orderbookId());
        builder.append(", group=").append(group());
        ShortSellingState shortSellingState = shortSellingState();
        if (shortSellingState == null) {
            builder.append(", shortSellingState=").append(shortSellingStateRaw());
        }
        else {
            builder.append(", shortSellingState=").append(shortSellingState.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
