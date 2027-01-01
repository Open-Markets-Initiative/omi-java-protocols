package omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v2_4.messages.application;

import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v2_4.enums.Session;
import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v2_4.types.Codec;
import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v2_4.types.Flyweight;
import omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v2_4.types.Message;

/**
 * Represents the TradeStatisticsMessage message from the StandardRefresh protocol.
 *
 * <p>
 * Trade information for completed deals
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeStatisticsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Statistics Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 56;

    /**
     * Where {@link #orderbookId()} starts, from the message's start.
     */
    public static final int ORDERBOOK_ID_OFFSET = 0;

    /**
     * Where {@link #lastPrice()} starts, from the message's start.
     */
    public static final int LAST_PRICE_OFFSET = 4;

    /**
     * Where {@link #session()} starts, from the message's start.
     */
    public static final int SESSION_OFFSET = 12;

    /**
     * Where {@link #openPrice()} starts, from the message's start.
     */
    public static final int OPEN_PRICE_OFFSET = 13;

    /**
     * Where {@link #highPrice()} starts, from the message's start.
     */
    public static final int HIGH_PRICE_OFFSET = 21;

    /**
     * Where {@link #lowPrice()} starts, from the message's start.
     */
    public static final int LOW_PRICE_OFFSET = 29;

    /**
     * Where {@link #blockTradeTurnover()} starts, from the message's start.
     */
    public static final int BLOCK_TRADE_TURNOVER_OFFSET = 37;

    /**
     * Where {@link #turnover()} starts, from the message's start.
     */
    public static final int TURNOVER_OFFSET = 45;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeStatisticsMessage() {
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

    /**
     * Last Traded Price
     *
     * @return the value
     */
    public long lastPrice() {
        return Codec.getLongLE(buffer, offset + LAST_PRICE_OFFSET);
    }

    /**
     * Session indicator used to distinguish between the T and T+1 sessions
     *
     * @return the value, or null when the protocol declares none for {@link #sessionRaw()}
     */
    public Session session() {
        return Session.get(sessionRaw());
    }

    /**
     * Session indicator used to distinguish between the T and T+1 sessions
     *
     * @return the value as it was sent
     */
    public short sessionRaw() {
        return (short) (buffer.getByte(offset + SESSION_OFFSET) & 0xFF);
    }

    /**
     * Price of the first committed Trade in the instrument during the respective Session
     *
     * @return the value
     */
    public long openPrice() {
        return Codec.getLongLE(buffer, offset + OPEN_PRICE_OFFSET);
    }

    /**
     * Highest price of normal trades in the session
     *
     * @return the value
     */
    public long highPrice() {
        return Codec.getLongLE(buffer, offset + HIGH_PRICE_OFFSET);
    }

    /**
     * Lowest price of normal trades in the session
     *
     * @return the value
     */
    public long lowPrice() {
        return Codec.getLongLE(buffer, offset + LOW_PRICE_OFFSET);
    }

    /**
     * Total turnover of block trades for the respective Session
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long blockTradeTurnover() {
        return Codec.getLongLE(buffer, offset + BLOCK_TRADE_TURNOVER_OFFSET);
    }

    /**
     * Cumulative turnover for the respective Session
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long turnover() {
        return Codec.getLongLE(buffer, offset + TURNOVER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderbookId=").append(orderbookId());
        builder.append(", lastPrice=").append(lastPrice());
        Session session = session();
        if (session == null) {
            builder.append(", session=").append(sessionRaw());
        }
        else {
            builder.append(", session=").append(session.name());
        }
        builder.append(", openPrice=").append(openPrice());
        builder.append(", highPrice=").append(highPrice());
        builder.append(", lowPrice=").append(lowPrice());
        builder.append(", blockTradeTurnover=").append(Long.toUnsignedString(blockTradeTurnover()));
        builder.append(", turnover=").append(Long.toUnsignedString(turnover()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
