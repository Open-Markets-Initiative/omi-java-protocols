package omi.flyweights.txse.txseequities.feed.rake.v1_1.messages.application;

import omi.flyweights.txse.txseequities.feed.rake.v1_1.enums.MarketHoursState;
import omi.flyweights.txse.txseequities.feed.rake.v1_1.enums.SessionTradingState;
import omi.flyweights.txse.txseequities.feed.rake.v1_1.enums.TradingSessionStatusOperationalHaltReason;
import omi.flyweights.txse.txseequities.feed.rake.v1_1.enums.TradingSessionStatusRegulatoryHaltReason;
import omi.flyweights.txse.txseequities.feed.rake.v1_1.types.Codec;
import omi.flyweights.txse.txseequities.feed.rake.v1_1.types.Flyweight;
import omi.flyweights.txse.txseequities.feed.rake.v1_1.types.Message;

/**
 * Represents the TradingSessionStatusMessage message from the Feed protocol.
 *
 * <p>
 * Market-wide status representing the overall state of the trading session.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradingSessionStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trading Session Status Message";

    /**
     * The least length of the message in bytes: its members always on the wire, its optional members and its payload left out.
     */
    public static final int MINIMUM_BYTE_LENGTH = 11;

    /**
     * Where {@link #tradingSessionStatusPresenceBits()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_STATUS_PRESENCE_BITS_OFFSET = 0;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 1;

    /**
     * Where {@link #marketHoursState()} starts, from the message's start.
     */
    public static final int MARKET_HOURS_STATE_OFFSET = 9;

    /**
     * Where {@link #sessionTradingState()} starts, from the message's start.
     */
    public static final int SESSION_TRADING_STATE_OFFSET = 10;

    /**
     * Where {@link #tradingSessionStatusOperationalHaltReason()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_STATUS_OPERATIONAL_HALT_REASON_OFFSET = 11;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradingSessionStatusMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire, its optional members that are on it.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     */
    @Override
    public int byteLength() {
        long length = MINIMUM_BYTE_LENGTH;
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradingSessionStatusOperationalHaltReason()) {
            length += 1;
        }
        if (end - offset < length) {
            return (int) length;
        }
        if (hasTradingSessionStatusRegulatoryHaltReason()) {
            length += 1;
        }
        return (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Presence bit flags for optional fields in the enclosing message.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte tradingSessionStatusPresenceBits() {
        return buffer.getByte(offset + TRADING_SESSION_STATUS_PRESENCE_BITS_OFFSET);
    }

    /**
     * Set when tradingSessionStatusOperationalHaltReason is present.
     *
     * @return bit 0 of {@link #tradingSessionStatusPresenceBits()}
     */
    public boolean tradingSessionStatusPresenceBitsHasTradingSessionStatusOperationalHaltReason() {
        return (tradingSessionStatusPresenceBits() & 1L) != 0L;
    }

    /**
     * Set when tradingSessionStatusRegulatoryHaltReason is present.
     *
     * @return bit 1 of {@link #tradingSessionStatusPresenceBits()}
     */
    public boolean tradingSessionStatusPresenceBitsHasTradingSessionStatusRegulatoryHaltReason() {
        return ((tradingSessionStatusPresenceBits() >>> 1) & 1L) != 0L;
    }

    /**
     * Reserved for future use.
     *
     * @return bits 2 through 7 of {@link #tradingSessionStatusPresenceBits()}
     */
    public int tradingSessionStatusPresenceBitsReserved() {
        return (int) ((tradingSessionStatusPresenceBits() >>> 2) & 0x3FL);
    }

    /**
     * Transaction time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Enum MarketHoursState. Current phase of the market trading day.
     *
     * @return the value, or null when the protocol declares none for {@link #marketHoursStateRaw()}
     */
    public MarketHoursState marketHoursState() {
        return MarketHoursState.get(marketHoursStateRaw());
    }

    /**
     * Enum MarketHoursState. Current phase of the market trading day.
     *
     * @return the value as it was sent
     */
    public byte marketHoursStateRaw() {
        return buffer.getByte(offset + MARKET_HOURS_STATE_OFFSET);
    }

    /**
     * Enum SessionTradingState. Market-wide trading state indicating the default state for all symbols (individual symbols may have additional restrictions).
     *
     * @return the value, or null when the protocol declares none for {@link #sessionTradingStateRaw()}
     */
    public SessionTradingState sessionTradingState() {
        return SessionTradingState.get(sessionTradingStateRaw());
    }

    /**
     * Enum SessionTradingState. Market-wide trading state indicating the default state for all symbols (individual symbols may have additional restrictions).
     *
     * @return the value as it was sent
     */
    public byte sessionTradingStateRaw() {
        return buffer.getByte(offset + SESSION_TRADING_STATE_OFFSET);
    }

    /**
     * Gets whether {@link #tradingSessionStatusOperationalHaltReason()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradingSessionStatusOperationalHaltReason() {
        return tradingSessionStatusPresenceBitsHasTradingSessionStatusOperationalHaltReason();
    }

    /**
     * Enum TradingSessionStatusOperationalHaltReason. Operational and technical reasons for trading halts initiated by the Exchange.
     *
     * @return the value, or null when the protocol declares none for {@link #tradingSessionStatusOperationalHaltReasonRaw()}
     * @throws IllegalStateException when {@link #hasTradingSessionStatusOperationalHaltReason()} says it is not on the wire
     */
    public TradingSessionStatusOperationalHaltReason tradingSessionStatusOperationalHaltReason() {
        return TradingSessionStatusOperationalHaltReason.get(tradingSessionStatusOperationalHaltReasonRaw());
    }

    /**
     * Enum TradingSessionStatusOperationalHaltReason. Operational and technical reasons for trading halts initiated by the Exchange.
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasTradingSessionStatusOperationalHaltReason()} says it is not on the wire
     */
    public byte tradingSessionStatusOperationalHaltReasonRaw() {
        if (!hasTradingSessionStatusOperationalHaltReason()) {
            throw new IllegalStateException("Trading Session Status Operational Halt Reason is not on the wire");
        }
        return buffer.getByte(offset + TRADING_SESSION_STATUS_OPERATIONAL_HALT_REASON_OFFSET);
    }

    /**
     * Gets whether {@link #tradingSessionStatusRegulatoryHaltReason()} is on the wire: the fields before it put it there, as the protocol's rule states.
     *
     * @return whether it is on the wire
     */
    public boolean hasTradingSessionStatusRegulatoryHaltReason() {
        return tradingSessionStatusPresenceBitsHasTradingSessionStatusRegulatoryHaltReason();
    }

    /**
     * Enum TradingSessionStatusRegulatoryHaltReason. Regulatory reasons for trading halts and pauses.
     *
     * @return the value, or null when the protocol declares none for {@link #tradingSessionStatusRegulatoryHaltReasonRaw()}
     * @throws IllegalStateException when {@link #hasTradingSessionStatusRegulatoryHaltReason()} says it is not on the wire
     */
    public TradingSessionStatusRegulatoryHaltReason tradingSessionStatusRegulatoryHaltReason() {
        return TradingSessionStatusRegulatoryHaltReason.get(tradingSessionStatusRegulatoryHaltReasonRaw());
    }

    /**
     * Enum TradingSessionStatusRegulatoryHaltReason. Regulatory reasons for trading halts and pauses.
     *
     * @return the value as it was sent
     * @throws IllegalStateException when {@link #hasTradingSessionStatusRegulatoryHaltReason()} says it is not on the wire
     */
    public byte tradingSessionStatusRegulatoryHaltReasonRaw() {
        if (!hasTradingSessionStatusRegulatoryHaltReason()) {
            throw new IllegalStateException("Trading Session Status Regulatory Halt Reason is not on the wire");
        }
        return buffer.getByte(offset + offsetOfTradingSessionStatusRegulatoryHaltReason());
    }

    private int offsetOfTradingSessionStatusRegulatoryHaltReason() {
        return 11 + (hasTradingSessionStatusOperationalHaltReason() ? 1 : 0);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tradingSessionStatusPresenceBits=").append(tradingSessionStatusPresenceBits());
        builder.append(", transactTime=").append(transactTime());
        MarketHoursState marketHoursState = marketHoursState();
        if (marketHoursState == null) {
            builder.append(", marketHoursState=").append(marketHoursStateRaw());
        }
        else {
            builder.append(", marketHoursState=").append(marketHoursState.name());
        }
        SessionTradingState sessionTradingState = sessionTradingState();
        if (sessionTradingState == null) {
            builder.append(", sessionTradingState=").append(sessionTradingStateRaw());
        }
        else {
            builder.append(", sessionTradingState=").append(sessionTradingState.name());
        }
        if (hasTradingSessionStatusOperationalHaltReason()) {
            TradingSessionStatusOperationalHaltReason tradingSessionStatusOperationalHaltReason = tradingSessionStatusOperationalHaltReason();
            if (tradingSessionStatusOperationalHaltReason == null) {
                builder.append(", tradingSessionStatusOperationalHaltReason=").append(tradingSessionStatusOperationalHaltReasonRaw());
            }
            else {
                builder.append(", tradingSessionStatusOperationalHaltReason=").append(tradingSessionStatusOperationalHaltReason.name());
            }
        }
        if (hasTradingSessionStatusRegulatoryHaltReason()) {
            TradingSessionStatusRegulatoryHaltReason tradingSessionStatusRegulatoryHaltReason = tradingSessionStatusRegulatoryHaltReason();
            if (tradingSessionStatusRegulatoryHaltReason == null) {
                builder.append(", tradingSessionStatusRegulatoryHaltReason=").append(tradingSessionStatusRegulatoryHaltReasonRaw());
            }
            else {
                builder.append(", tradingSessionStatusRegulatoryHaltReason=").append(tradingSessionStatusRegulatoryHaltReason.name());
            }
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
