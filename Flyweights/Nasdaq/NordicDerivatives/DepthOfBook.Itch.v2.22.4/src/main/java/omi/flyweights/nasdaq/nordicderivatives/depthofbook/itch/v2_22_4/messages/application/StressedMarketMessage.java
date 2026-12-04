package omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.messages.application;

import omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.enums.StressedMarket;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.types.Codec;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.types.Flyweight;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.types.Message;

/**
 * Represents the StressedMarketMessage message from the DepthOfBook protocol.
 *
 * <p>
 * The Stressed Market Message is sent whenever the Stressed Market state has changed
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StressedMarketMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Stressed Market Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderBookId()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_ID_OFFSET = 4;

    /**
     * Where {@link #stressedMarket()} starts, from the message's start.
     */
    public static final int STRESSED_MARKET_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StressedMarketMessage() {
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
     * Values: Y = Yes, stressed market is active. N = No, stressed market is not active
     *
     * @return the value, or null when the protocol declares none for {@link #stressedMarketRaw()}
     */
    public StressedMarket stressedMarket() {
        return StressedMarket.get(stressedMarketRaw());
    }

    /**
     * Values: Y = Yes, stressed market is active. N = No, stressed market is not active
     *
     * @return the value as it was sent
     */
    public char stressedMarketRaw() {
        return (char) (buffer.getByte(offset + STRESSED_MARKET_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", orderBookId=").append(orderBookId());
        StressedMarket stressedMarket = stressedMarket();
        if (stressedMarket == null) {
            builder.append(", stressedMarket=").append(stressedMarketRaw());
        }
        else {
            builder.append(", stressedMarket=").append(stressedMarket.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
