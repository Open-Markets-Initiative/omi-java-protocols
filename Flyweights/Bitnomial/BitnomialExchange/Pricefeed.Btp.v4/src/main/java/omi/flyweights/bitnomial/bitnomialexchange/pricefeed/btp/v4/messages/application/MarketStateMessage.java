package omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.messages.application;

import omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.enums.MarketState;
import omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.types.Codec;
import omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.types.Flyweight;
import omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.types.Message;

/**
 * Represents the MarketStateMessage message from the Pricefeed protocol.
 *
 * <p>
 * Market state update, sent over the order entry and pricefeed connections with the same structure. Only Close is useful when constructing the book: it destroys the book, where Open and Halt do not alter it
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketStateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market State Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 17;

    /**
     * Where {@link #marketState()} starts, from the message's start.
     */
    public static final int MARKET_STATE_OFFSET = 0;

    /**
     * Where {@link #ackId()} starts, from the message's start.
     */
    public static final int ACK_ID_OFFSET = 1;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 9;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketStateMessage() {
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
     * See Market State Code
     *
     * @return the value, or null when the protocol declares none for {@link #marketStateRaw()}
     */
    public MarketState marketState() {
        return MarketState.get(marketStateRaw());
    }

    /**
     * See Market State Code
     *
     * @return the value as it was sent
     */
    public char marketStateRaw() {
        return (char) (buffer.getByte(offset + MARKET_STATE_OFFSET) & 0xFF);
    }

    /**
     * Ack ID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long ackId() {
        return Codec.getLongLE(buffer, offset + ACK_ID_OFFSET);
    }

    /**
     * Product ID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long productId() {
        return Codec.getLongLE(buffer, offset + PRODUCT_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        MarketState marketState = marketState();
        if (marketState == null) {
            builder.append("marketState=").append(marketStateRaw());
        }
        else {
            builder.append("marketState=").append(marketState.name());
        }
        builder.append(", ackId=").append(Long.toUnsignedString(ackId()));
        builder.append(", productId=").append(Long.toUnsignedString(productId()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
