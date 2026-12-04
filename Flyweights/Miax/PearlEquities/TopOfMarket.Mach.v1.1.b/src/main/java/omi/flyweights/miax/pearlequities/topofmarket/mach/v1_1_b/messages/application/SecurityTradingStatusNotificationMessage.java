package omi.flyweights.miax.pearlequities.topofmarket.mach.v1_1_b.messages.application;

import omi.flyweights.miax.pearlequities.topofmarket.mach.v1_1_b.enums.MarketState;
import omi.flyweights.miax.pearlequities.topofmarket.mach.v1_1_b.enums.ShortSaleRestriction;
import omi.flyweights.miax.pearlequities.topofmarket.mach.v1_1_b.enums.TradingStatus;
import omi.flyweights.miax.pearlequities.topofmarket.mach.v1_1_b.types.Codec;
import omi.flyweights.miax.pearlequities.topofmarket.mach.v1_1_b.types.Flyweight;
import omi.flyweights.miax.pearlequities.topofmarket.mach.v1_1_b.types.Message;

/**
 * Represents the SecurityTradingStatusNotificationMessage message from the TopOfMarket protocol.
 *
 * <p>
 * This is the message format that will be used to notify firms of changes to the trading status of a particular security.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityTradingStatusNotificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Trading Status Notification Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 11;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 4;

    /**
     * Where {@link #tradingStatus()} starts, from the message's start.
     */
    public static final int TRADING_STATUS_OFFSET = 8;

    /**
     * Where {@link #marketState()} starts, from the message's start.
     */
    public static final int MARKET_STATE_OFFSET = 9;

    /**
     * Where {@link #shortSaleRestriction()} starts, from the message's start.
     */
    public static final int SHORT_SALE_RESTRICTION_OFFSET = 10;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityTradingStatusNotificationMessage() {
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
     * Nanosecond part of Matching Engine time.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntLE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Symbol ID mapped to a given symbol. It is assigned per trading session and is valid for that session.
     *
     * @return the value
     */
    public long symbolId() {
        return Codec.getIntLE(buffer, offset + SYMBOL_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Current trading status of the security.
     *
     * @return the value, or null when the protocol declares none for {@link #tradingStatusRaw()}
     */
    public TradingStatus tradingStatus() {
        return TradingStatus.get(tradingStatusRaw());
    }

    /**
     * Current trading status of the security.
     *
     * @return the value as it was sent
     */
    public short tradingStatusRaw() {
        return (short) (buffer.getByte(offset + TRADING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Current market state.
     *
     * @return the value, or null when the protocol declares none for {@link #marketStateRaw()}
     */
    public MarketState marketState() {
        return MarketState.get(marketStateRaw());
    }

    /**
     * Current market state.
     *
     * @return the value as it was sent
     */
    public short marketStateRaw() {
        return (short) (buffer.getByte(offset + MARKET_STATE_OFFSET) & 0xFF);
    }

    /**
     * Current state of short sale restriction.
     *
     * @return the value, or null when the protocol declares none for {@link #shortSaleRestrictionRaw()}
     */
    public ShortSaleRestriction shortSaleRestriction() {
        return ShortSaleRestriction.get(shortSaleRestrictionRaw());
    }

    /**
     * Current state of short sale restriction.
     *
     * @return the value as it was sent
     */
    public char shortSaleRestrictionRaw() {
        return (char) (buffer.getByte(offset + SHORT_SALE_RESTRICTION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", symbolId=").append(symbolId());
        TradingStatus tradingStatus = tradingStatus();
        if (tradingStatus == null) {
            builder.append(", tradingStatus=").append(tradingStatusRaw());
        }
        else {
            builder.append(", tradingStatus=").append(tradingStatus.name());
        }
        MarketState marketState = marketState();
        if (marketState == null) {
            builder.append(", marketState=").append(marketStateRaw());
        }
        else {
            builder.append(", marketState=").append(marketState.name());
        }
        ShortSaleRestriction shortSaleRestriction = shortSaleRestriction();
        if (shortSaleRestriction == null) {
            builder.append(", shortSaleRestriction=").append(shortSaleRestrictionRaw());
        }
        else {
            builder.append(", shortSaleRestriction=").append(shortSaleRestriction.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
