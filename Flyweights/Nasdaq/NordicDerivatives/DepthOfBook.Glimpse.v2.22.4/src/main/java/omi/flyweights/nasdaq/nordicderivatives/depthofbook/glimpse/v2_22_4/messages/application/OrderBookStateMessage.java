package omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.messages.application;

import omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.types.Codec;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.types.Flyweight;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.types.Message;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.glimpse.v2_22_4.types.TextView;

/**
 * Represents the OrderBookStateMessage message from the DepthOfBook protocol.
 *
 * <p>
 * The Order book state message relays information on state changes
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
     * Where {@link #orderBookId()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_ID_OFFSET = 4;

    /**
     * Where {@link #stateName()} starts, from the message's start.
     */
    public static final int STATE_NAME_OFFSET = 8;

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
     * Timestamp - Nanoseconds. Nanoseconds portion of the timestamp
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the primary identifier of an order book. NOTE: Expired Order book IDs may be reused for new instruments
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Name of Order Book State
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
        builder.append(", orderBookId=").append(orderBookId());
        builder.append(", stateName=").append(stateName());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
