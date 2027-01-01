package omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_2.messages.application;

import omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_2.types.Codec;
import omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_2.types.Flyweight;
import omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_2.types.Message;
import omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_2.types.TextView;

/**
 * Represents the OrderBookStateMessage message from the Pts protocol.
 *
 * <p>
 * The Order Book State Message is used to communicate the state of an orderbook.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderBookStateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Book State Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 28;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderbookId()} starts, from the message's start.
     */
    public static final int ORDERBOOK_ID_OFFSET = 4;

    /**
     * Where {@link #stateName()} starts, from the message's start.
     */
    public static final int STATE_NAME_OFFSET = 8;

    private final TextView orderbookIdView = new TextView(4, (byte) ' ', false, true);

    private final TextView stateNameView = new TextView(20, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderBookStateMessage() {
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
     * Number of nanoseconds since last Timestamp Seconds Message.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Orderbook ID.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderbookId() {
        return orderbookIdView.wrap(buffer, offset + ORDERBOOK_ID_OFFSET);
    }

    /**
     * Orderbook ID.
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
     * Name of Orderbook State.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stateName() {
        return stateNameView.wrap(buffer, offset + STATE_NAME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", orderbookId=").append(orderbookId());
        builder.append(", stateName=").append(stateName());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
