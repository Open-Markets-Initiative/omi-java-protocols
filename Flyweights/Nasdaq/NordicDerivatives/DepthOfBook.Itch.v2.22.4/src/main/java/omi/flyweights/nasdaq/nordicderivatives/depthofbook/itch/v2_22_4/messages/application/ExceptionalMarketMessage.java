package omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.messages.application;

import omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.enums.ExceptionalMarket;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.types.Codec;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.types.Flyweight;
import omi.flyweights.nasdaq.nordicderivatives.depthofbook.itch.v2_22_4.types.Message;

/**
 * Represents the ExceptionalMarketMessage message from the DepthOfBook protocol.
 *
 * <p>
 * The Exceptional Market Message is sent whenever the Exceptional Market state has changed
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExceptionalMarketMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Exceptional Market Message";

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
     * Where {@link #exceptionalMarket()} starts, from the message's start.
     */
    public static final int EXCEPTIONAL_MARKET_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExceptionalMarketMessage() {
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
     * Values: Y = Yes, exceptional market is active. N = No, exceptional market is not active
     *
     * @return the value, or null when the protocol declares none for {@link #exceptionalMarketRaw()}
     */
    public ExceptionalMarket exceptionalMarket() {
        return ExceptionalMarket.get(exceptionalMarketRaw());
    }

    /**
     * Values: Y = Yes, exceptional market is active. N = No, exceptional market is not active
     *
     * @return the value as it was sent
     */
    public char exceptionalMarketRaw() {
        return (char) (buffer.getByte(offset + EXCEPTIONAL_MARKET_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", orderBookId=").append(orderBookId());
        ExceptionalMarket exceptionalMarket = exceptionalMarket();
        if (exceptionalMarket == null) {
            builder.append(", exceptionalMarket=").append(exceptionalMarketRaw());
        }
        else {
            builder.append(", exceptionalMarket=").append(exceptionalMarket.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
