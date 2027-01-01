package omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.messages.application;

import omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.enums.TakerSide;
import omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.types.Codec;
import omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.types.Flyweight;
import omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.types.Message;

/**
 * Represents the Trade message from the Pricefeed protocol.
 *
 * <p>
 * Trade. Customers are not expected to mutate the book upon a trade: each is accompanied by the level updates that do, and trade updates from a match event are sent before them
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class Trade extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 29;

    /**
     * Where {@link #ackId()} starts, from the message's start.
     */
    public static final int ACK_ID_OFFSET = 0;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 8;

    /**
     * Where {@link #takerSide()} starts, from the message's start.
     */
    public static final int TAKER_SIDE_OFFSET = 16;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 17;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 25;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public Trade() {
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

    /**
     * Taker side: `B` = bid, `A` = ask
     *
     * @return the value, or null when the protocol declares none for {@link #takerSideRaw()}
     */
    public TakerSide takerSide() {
        return TakerSide.get(takerSideRaw());
    }

    /**
     * Taker side: `B` = bid, `A` = ask
     *
     * @return the value as it was sent
     */
    public char takerSideRaw() {
        return (char) (buffer.getByte(offset + TAKER_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Price in ticks
     *
     * @return the value
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Quantity
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntLE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("ackId=").append(Long.toUnsignedString(ackId()));
        builder.append(", productId=").append(Long.toUnsignedString(productId()));
        TakerSide takerSide = takerSide();
        if (takerSide == null) {
            builder.append(", takerSide=").append(takerSideRaw());
        }
        else {
            builder.append(", takerSide=").append(takerSide.name());
        }
        builder.append(", price=").append(price());
        builder.append(", quantity=").append(quantity());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
