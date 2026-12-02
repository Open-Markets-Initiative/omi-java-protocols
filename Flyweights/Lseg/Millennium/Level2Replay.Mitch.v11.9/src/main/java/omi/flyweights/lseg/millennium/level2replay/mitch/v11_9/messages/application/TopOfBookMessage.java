package omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.messages.application;

import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.types.Codec;
import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.types.Flyweight;
import omi.flyweights.lseg.millennium.level2replay.mitch.v11_9.types.Message;

/**
 * Represents the TopOfBookMessage message from the Level2Replay protocol.
 *
 * <p>
 * Used to disseminate top of book changes when the instrument is in a scheduled level 1 only auction.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TopOfBookMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Top Of Book Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #nanosecond()} starts, from the message's start.
     */
    public static final int NANOSECOND_OFFSET = 0;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 4;

    /**
     * Where {@link #buyLimitPrice()} starts, from the message's start.
     */
    public static final int BUY_LIMIT_PRICE_OFFSET = 8;

    /**
     * The decimal places of {@link #buyLimitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BUY_LIMIT_PRICE_DECIMALS = 8;

    /**
     * Where {@link #buyLimitSize()} starts, from the message's start.
     */
    public static final int BUY_LIMIT_SIZE_OFFSET = 16;

    /**
     * Where {@link #sellLimitPrice()} starts, from the message's start.
     */
    public static final int SELL_LIMIT_PRICE_OFFSET = 20;

    /**
     * The decimal places of {@link #sellLimitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int SELL_LIMIT_PRICE_DECIMALS = 8;

    /**
     * Where {@link #sellLimitSize()} starts, from the message's start.
     */
    public static final int SELL_LIMIT_SIZE_OFFSET = 28;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TopOfBookMessage() {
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
     * Nanoseconds since last message, accurate to the nearest microsecond.
     *
     * @return the value
     */
    public long nanosecond() {
        return Codec.getIntLE(buffer, offset + NANOSECOND_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Instrument's symbol.
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Best bid price. Will contain zero if there are no visible limit orders on the buy side
     *
     * @return the raw integer, the value times ten to the power of BUY_LIMIT_PRICE_DECIMALS
     */
    public long buyLimitPrice() {
        return Codec.getLongLE(buffer, offset + BUY_LIMIT_PRICE_OFFSET);
    }

    /**
     * Cumulative visible size at best bid price. Will contain zero if there are no visible limit orders on the buy side
     *
     * @return the value
     */
    public long buyLimitSize() {
        return Codec.getIntLE(buffer, offset + BUY_LIMIT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Best offer price. Will contain zero if there are no visible limit orders on the sell side
     *
     * @return the raw integer, the value times ten to the power of SELL_LIMIT_PRICE_DECIMALS
     */
    public long sellLimitPrice() {
        return Codec.getLongLE(buffer, offset + SELL_LIMIT_PRICE_OFFSET);
    }

    /**
     * Cumulative visible size at best offer price. Will contain zero if there are no visible limit orders on the sell side
     *
     * @return the value
     */
    public long sellLimitSize() {
        return Codec.getIntLE(buffer, offset + SELL_LIMIT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanosecond=").append(nanosecond());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", buyLimitPrice=").append(buyLimitPrice());
        builder.append(", buyLimitSize=").append(buyLimitSize());
        builder.append(", sellLimitPrice=").append(sellLimitPrice());
        builder.append(", sellLimitSize=").append(sellLimitSize());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
