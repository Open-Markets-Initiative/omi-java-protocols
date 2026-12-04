package omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.messages.application;

import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums.FastMarketIndicator;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums.MarketCondition;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums.SecurityStatus;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums.SecurityTradingEvent;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums.SecurityTradingStatus;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums.SoldOutIndicator;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums.TesSecurityStatus;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.types.Codec;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.types.Flyweight;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.types.Message;

/**
 * Represents the InstrumentStateChange message from the Eobi protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InstrumentStateChange extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Instrument State Change";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #securityStatus()} starts, from the message's start.
     */
    public static final int SECURITY_STATUS_OFFSET = 8;

    /**
     * Where {@link #securityTradingStatus()} starts, from the message's start.
     */
    public static final int SECURITY_TRADING_STATUS_OFFSET = 9;

    /**
     * Where {@link #marketCondition()} starts, from the message's start.
     */
    public static final int MARKET_CONDITION_OFFSET = 10;

    /**
     * Where {@link #fastMarketIndicator()} starts, from the message's start.
     */
    public static final int FAST_MARKET_INDICATOR_OFFSET = 11;

    /**
     * Where {@link #securityTradingEvent()} starts, from the message's start.
     */
    public static final int SECURITY_TRADING_EVENT_OFFSET = 12;

    /**
     * Where {@link #soldOutIndicator()} starts, from the message's start.
     */
    public static final int SOLD_OUT_INDICATOR_OFFSET = 13;

    /**
     * Where {@link #highPx()} starts, from the message's start.
     */
    public static final int HIGH_PX_OFFSET = 16;

    /**
     * The decimal places of {@link #highPx()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_PX_DECIMALS = 8;

    /**
     * Where {@link #lowPx()} starts, from the message's start.
     */
    public static final int LOW_PX_OFFSET = 24;

    /**
     * The decimal places of {@link #lowPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_PX_DECIMALS = 8;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 32;

    /**
     * Where {@link #tesSecurityStatus()} starts, from the message's start.
     */
    public static final int TES_SECURITY_STATUS_OFFSET = 40;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InstrumentStateChange() {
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
     * Unique instrument identifier
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Security Status
     *
     * @return the value, or null when the protocol declares none for {@link #securityStatusRaw()}
     */
    public SecurityStatus securityStatus() {
        return SecurityStatus.get(securityStatusRaw());
    }

    /**
     * Security Status
     *
     * @return the value as it was sent
     */
    public short securityStatusRaw() {
        return (short) (buffer.getByte(offset + SECURITY_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Security Trading Status
     *
     * @return the value, or null when the protocol declares none for {@link #securityTradingStatusRaw()}
     */
    public SecurityTradingStatus securityTradingStatus() {
        return SecurityTradingStatus.get(securityTradingStatusRaw());
    }

    /**
     * Security Trading Status
     *
     * @return the value as it was sent
     */
    public short securityTradingStatusRaw() {
        return (short) (buffer.getByte(offset + SECURITY_TRADING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Market Condition
     *
     * @return the value, or null when the protocol declares none for {@link #marketConditionRaw()}
     */
    public MarketCondition marketCondition() {
        return MarketCondition.get(marketConditionRaw());
    }

    /**
     * Market Condition
     *
     * @return the value as it was sent
     */
    public short marketConditionRaw() {
        return (short) (buffer.getByte(offset + MARKET_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Fast Market Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #fastMarketIndicatorRaw()}
     */
    public FastMarketIndicator fastMarketIndicator() {
        return FastMarketIndicator.get(fastMarketIndicatorRaw());
    }

    /**
     * Fast Market Indicator
     *
     * @return the value as it was sent
     */
    public short fastMarketIndicatorRaw() {
        return (short) (buffer.getByte(offset + FAST_MARKET_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Security Trading Event
     *
     * @return the value, or null when the protocol declares none for {@link #securityTradingEventRaw()}
     */
    public SecurityTradingEvent securityTradingEvent() {
        return SecurityTradingEvent.get(securityTradingEventRaw());
    }

    /**
     * Security Trading Event
     *
     * @return the value as it was sent
     */
    public short securityTradingEventRaw() {
        return (short) (buffer.getByte(offset + SECURITY_TRADING_EVENT_OFFSET) & 0xFF);
    }

    /**
     * Sold Out Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #soldOutIndicatorRaw()}
     */
    public SoldOutIndicator soldOutIndicator() {
        return SoldOutIndicator.get(soldOutIndicatorRaw());
    }

    /**
     * Sold Out Indicator
     *
     * @return the value as it was sent
     */
    public short soldOutIndicatorRaw() {
        return (short) (buffer.getByte(offset + SOLD_OUT_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * High Px
     *
     * @return the raw integer, the value times ten to the power of HIGH_PX_DECIMALS
     */
    public long highPx() {
        return Codec.getLongLE(buffer, offset + HIGH_PX_OFFSET);
    }

    /**
     * Low Px
     *
     * @return the raw integer, the value times ten to the power of LOW_PX_DECIMALS
     */
    public long lowPx() {
        return Codec.getLongLE(buffer, offset + LOW_PX_OFFSET);
    }

    /**
     * Matching-engine transaction time in nanoseconds since Unix epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Tes Security Status
     *
     * @return the value, or null when the protocol declares none for {@link #tesSecurityStatusRaw()}
     */
    public TesSecurityStatus tesSecurityStatus() {
        return TesSecurityStatus.get(tesSecurityStatusRaw());
    }

    /**
     * Tes Security Status
     *
     * @return the value as it was sent
     */
    public short tesSecurityStatusRaw() {
        return (short) (buffer.getByte(offset + TES_SECURITY_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityId=").append(securityId());
        SecurityStatus securityStatus = securityStatus();
        if (securityStatus == null) {
            builder.append(", securityStatus=").append(securityStatusRaw());
        }
        else {
            builder.append(", securityStatus=").append(securityStatus.name());
        }
        SecurityTradingStatus securityTradingStatus = securityTradingStatus();
        if (securityTradingStatus == null) {
            builder.append(", securityTradingStatus=").append(securityTradingStatusRaw());
        }
        else {
            builder.append(", securityTradingStatus=").append(securityTradingStatus.name());
        }
        MarketCondition marketCondition = marketCondition();
        if (marketCondition == null) {
            builder.append(", marketCondition=").append(marketConditionRaw());
        }
        else {
            builder.append(", marketCondition=").append(marketCondition.name());
        }
        FastMarketIndicator fastMarketIndicator = fastMarketIndicator();
        if (fastMarketIndicator == null) {
            builder.append(", fastMarketIndicator=").append(fastMarketIndicatorRaw());
        }
        else {
            builder.append(", fastMarketIndicator=").append(fastMarketIndicator.name());
        }
        SecurityTradingEvent securityTradingEvent = securityTradingEvent();
        if (securityTradingEvent == null) {
            builder.append(", securityTradingEvent=").append(securityTradingEventRaw());
        }
        else {
            builder.append(", securityTradingEvent=").append(securityTradingEvent.name());
        }
        SoldOutIndicator soldOutIndicator = soldOutIndicator();
        if (soldOutIndicator == null) {
            builder.append(", soldOutIndicator=").append(soldOutIndicatorRaw());
        }
        else {
            builder.append(", soldOutIndicator=").append(soldOutIndicator.name());
        }
        builder.append(", highPx=").append(highPx());
        builder.append(", lowPx=").append(lowPx());
        builder.append(", transactTime=").append(transactTime());
        TesSecurityStatus tesSecurityStatus = tesSecurityStatus();
        if (tesSecurityStatus == null) {
            builder.append(", tesSecurityStatus=").append(tesSecurityStatusRaw());
        }
        else {
            builder.append(", tesSecurityStatus=").append(tesSecurityStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
