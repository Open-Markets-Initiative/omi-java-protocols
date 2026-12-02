package omi.flyweights.bse.bseindia.eobi.fbe.v1_4.messages.application;

import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.enums.FastMarketIndicator;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.enums.SecurityStatus;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.enums.SecurityTradingStatus;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.types.Codec;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.types.Flyweight;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.types.Message;

/**
 * Represents the InstrumentStateChangeMessage message from the Eobi protocol.
 *
 * <p>
 * Provides state information for a single instrument.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InstrumentStateChangeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Instrument State Change Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 24;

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
     * Where {@link #fastMarketIndicator()} starts, from the message's start.
     */
    public static final int FAST_MARKET_INDICATOR_OFFSET = 10;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 16;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InstrumentStateChangeMessage() {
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
     * Unique instrument identifier.
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Instrument status.
     *
     * @return the value, or null when the protocol declares none for {@link #securityStatusRaw()}
     */
    public SecurityStatus securityStatus() {
        return SecurityStatus.get(securityStatusRaw());
    }

    /**
     * Instrument status.
     *
     * @return the value as it was sent
     */
    public short securityStatusRaw() {
        return (short) (buffer.getByte(offset + SECURITY_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Instrument state status.
     *
     * @return the value, or null when the protocol declares none for {@link #securityTradingStatusRaw()}
     */
    public SecurityTradingStatus securityTradingStatus() {
        return SecurityTradingStatus.get(securityTradingStatusRaw());
    }

    /**
     * Instrument state status.
     *
     * @return the value as it was sent
     */
    public short securityTradingStatusRaw() {
        return (short) (buffer.getByte(offset + SECURITY_TRADING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Indicates if product is in the state Fast Market.
     *
     * @return the value, or null when the protocol declares none for {@link #fastMarketIndicatorRaw()}
     */
    public FastMarketIndicator fastMarketIndicator() {
        return FastMarketIndicator.get(fastMarketIndicatorRaw());
    }

    /**
     * Indicates if product is in the state Fast Market.
     *
     * @return the value as it was sent
     */
    public short fastMarketIndicatorRaw() {
        return (short) (buffer.getByte(offset + FAST_MARKET_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Transaction timestamp.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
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
        FastMarketIndicator fastMarketIndicator = fastMarketIndicator();
        if (fastMarketIndicator == null) {
            builder.append(", fastMarketIndicator=").append(fastMarketIndicatorRaw());
        }
        else {
            builder.append(", fastMarketIndicator=").append(fastMarketIndicator.name());
        }
        builder.append(", transactTime=").append(transactTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
