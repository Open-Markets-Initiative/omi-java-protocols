package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application;

import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.enums.SecurityTradingEvent;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.enums.TradingSessionId;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.enums.TradingSessionSubId;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.types.Message;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.types.TextView;

/**
 * Represents the SecurityGroupPhaseMessage message from the BinaryUmdf protocol.
 *
 * <p>
 * SecurityGroupPhase_10Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityGroupPhaseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Group Phase Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #securityGroup()} starts, from the message's start.
     */
    public static final int SECURITY_GROUP_OFFSET = 0;

    /**
     * Where {@link #matchEventIndicator()} starts, from the message's start.
     */
    public static final int MATCH_EVENT_INDICATOR_OFFSET = 8;

    /**
     * Where {@link #tradingSessionId()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_ID_OFFSET = 9;

    /**
     * Where {@link #tradingSessionSubId()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_SUB_ID_OFFSET = 10;

    /**
     * Where {@link #securityTradingEvent()} starts, from the message's start.
     */
    public static final int SECURITY_TRADING_EVENT_OFFSET = 11;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 12;

    /**
     * Where {@link #tradSesOpenTime()} starts, from the message's start.
     */
    public static final int TRAD_SES_OPEN_TIME_OFFSET = 16;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 24;

    private final TextView securityGroupView = new TextView(3, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityGroupPhaseMessage() {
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
     * securityGroup
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityGroup() {
        return securityGroupView.wrap(buffer, offset + SECURITY_GROUP_OFFSET);
    }

    /**
     * securityGroup
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityGroupRaw() {
        return Codec.getUnsigned3BE(buffer, offset + SECURITY_GROUP_OFFSET);
    }

    /**
     * MatchEventIndicator bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte matchEventIndicator() {
        return buffer.getByte(offset + MATCH_EVENT_INDICATOR_OFFSET);
    }

    /**
     * LastTradeMsg
     *
     * @return bit 0 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorLastTradeMsg() {
        return (matchEventIndicator() & 1L) != 0L;
    }

    /**
     * LastVolumeMsg
     *
     * @return bit 1 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorLastVolumeMsg() {
        return ((matchEventIndicator() >>> 1) & 1L) != 0L;
    }

    /**
     * LastQuoteMsg
     *
     * @return bit 2 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorLastQuoteMsg() {
        return ((matchEventIndicator() >>> 2) & 1L) != 0L;
    }

    /**
     * LastStatsMsg
     *
     * @return bit 3 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorLastStatsMsg() {
        return ((matchEventIndicator() >>> 3) & 1L) != 0L;
    }

    /**
     * LastImpliedMsg
     *
     * @return bit 4 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorLastImpliedMsg() {
        return ((matchEventIndicator() >>> 4) & 1L) != 0L;
    }

    /**
     * RecoveryMsg
     *
     * @return bit 5 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorRecoveryMsg() {
        return ((matchEventIndicator() >>> 5) & 1L) != 0L;
    }

    /**
     * 1 reserved bit
     *
     * @return bit 6 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorReserved() {
        return ((matchEventIndicator() >>> 6) & 1L) != 0L;
    }

    /**
     * EndOfEvent
     *
     * @return bit 7 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorEndOfEvent() {
        return ((matchEventIndicator() >>> 7) & 1L) != 0L;
    }

    /**
     * tradingSessionID
     *
     * @return the value, or null when the protocol declares none for {@link #tradingSessionIdRaw()}
     */
    public TradingSessionId tradingSessionId() {
        return TradingSessionId.get(tradingSessionIdRaw());
    }

    /**
     * tradingSessionID
     *
     * @return the value as it was sent
     */
    public short tradingSessionIdRaw() {
        return (short) (buffer.getByte(offset + TRADING_SESSION_ID_OFFSET) & 0xFF);
    }

    /**
     * tradingSessionSubID
     *
     * @return the value, or null when the protocol declares none for {@link #tradingSessionSubIdRaw()}
     */
    public TradingSessionSubId tradingSessionSubId() {
        return TradingSessionSubId.get(tradingSessionSubIdRaw());
    }

    /**
     * tradingSessionSubID
     *
     * @return the value as it was sent
     */
    public short tradingSessionSubIdRaw() {
        return (short) (buffer.getByte(offset + TRADING_SESSION_SUB_ID_OFFSET) & 0xFF);
    }

    /**
     * securityTradingEvent
     *
     * @return the value, or null when the protocol declares none for {@link #securityTradingEventRaw()}
     */
    public SecurityTradingEvent securityTradingEvent() {
        return SecurityTradingEvent.get(securityTradingEventRaw());
    }

    /**
     * securityTradingEvent
     *
     * @return the value as it was sent
     */
    public short securityTradingEventRaw() {
        return (short) (buffer.getByte(offset + SECURITY_TRADING_EVENT_OFFSET) & 0xFF);
    }

    /**
     * tradeDate
     *
     * @return the value
     */
    public int tradeDate() {
        return Codec.getShortLE(buffer, offset + TRADE_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * tradSesOpenTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long tradSesOpenTime() {
        return Codec.getLongLE(buffer, offset + TRAD_SES_OPEN_TIME_OFFSET);
    }

    /**
     * transactTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityGroup=").append(securityGroup());
        builder.append(", matchEventIndicator=").append(matchEventIndicator());
        TradingSessionId tradingSessionId = tradingSessionId();
        if (tradingSessionId == null) {
            builder.append(", tradingSessionId=").append(tradingSessionIdRaw());
        }
        else {
            builder.append(", tradingSessionId=").append(tradingSessionId.name());
        }
        TradingSessionSubId tradingSessionSubId = tradingSessionSubId();
        if (tradingSessionSubId == null) {
            builder.append(", tradingSessionSubId=").append(tradingSessionSubIdRaw());
        }
        else {
            builder.append(", tradingSessionSubId=").append(tradingSessionSubId.name());
        }
        SecurityTradingEvent securityTradingEvent = securityTradingEvent();
        if (securityTradingEvent == null) {
            builder.append(", securityTradingEvent=").append(securityTradingEventRaw());
        }
        else {
            builder.append(", securityTradingEvent=").append(securityTradingEvent.name());
        }
        builder.append(", tradeDate=").append(tradeDate());
        builder.append(", tradSesOpenTime=").append(tradSesOpenTime());
        builder.append(", transactTime=").append(transactTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
