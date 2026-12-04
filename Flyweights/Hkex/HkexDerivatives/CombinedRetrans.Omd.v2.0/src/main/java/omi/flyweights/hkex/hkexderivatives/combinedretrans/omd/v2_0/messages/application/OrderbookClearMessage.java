package omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.messages.application;

import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.types.Codec;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.types.Flyweight;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v2_0.types.Message;

/**
 * Represents the OrderbookClearMessage message from the CombinedRetrans protocol.
 *
 * <p>
 * The Orderbook Clear message is used to inform clients that all existing orders should be removed from both the bid and ask sides of the specified orderbook
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderbookClearMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Orderbook Clear Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * Where {@link #orderbookId()} starts, from the message's start.
     */
    public static final int ORDERBOOK_ID_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderbookClearMessage() {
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
     * Uniquely identifies an instrument available for trading
     *
     * @return the value
     */
    public long orderbookId() {
        return Codec.getIntLE(buffer, offset + ORDERBOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderbookId=").append(orderbookId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
