package omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.messages.application;

import omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.types.Codec;
import omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.types.Flyweight;
import omi.flyweights.jpx.osederivatives.geniuminet.glimpse.v2_2.types.Message;

/**
 * Represents the TickSizeDataMessage message from the GeniumInet protocol.
 *
 * <p>
 * Provides the tick size of a trading instrument.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TickSizeDataMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Tick Size Data Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderBookId()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_ID_OFFSET = 4;

    /**
     * Where {@link #tickSize()} starts, from the message's start.
     */
    public static final int TICK_SIZE_OFFSET = 8;

    /**
     * Where {@link #priceFrom()} starts, from the message's start.
     */
    public static final int PRICE_FROM_OFFSET = 16;

    /**
     * Where {@link #priceTo()} starts, from the message's start.
     */
    public static final int PRICE_TO_OFFSET = 20;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TickSizeDataMessage() {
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
     * A timestamp is set in nanoseconds
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * A series ID is set
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * A tick size that is between the values in Price From and Price to is set
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tickSize() {
        return Codec.getLongBE(buffer, offset + TICK_SIZE_OFFSET);
    }

    /**
     * The smallest value within the price range to which the applicable order price applies is set
     *
     * @return the value
     */
    public int priceFrom() {
        return Codec.getIntBE(buffer, offset + PRICE_FROM_OFFSET);
    }

    /**
     * The largest value within the price range to which the applicable order price applies is set
     *
     * @return the value
     */
    public int priceTo() {
        return Codec.getIntBE(buffer, offset + PRICE_TO_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", orderBookId=").append(orderBookId());
        builder.append(", tickSize=").append(Long.toUnsignedString(tickSize()));
        builder.append(", priceFrom=").append(priceFrom());
        builder.append(", priceTo=").append(priceTo());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
