package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application;

import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.enums.TradingSessionId;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.enums.TrdSubType;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.types.Message;

/**
 * Represents the LastTradePrice27Message message from the BinaryUmdf protocol.
 *
 * <p>
 * LastTradePrice_27Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LastTradePrice27Message extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Last Trade Price 27 Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 68;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #matchEventIndicator()} starts, from the message's start.
     */
    public static final int MATCH_EVENT_INDICATOR_OFFSET = 8;

    /**
     * Where {@link #tradingSessionId()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_ID_OFFSET = 9;

    /**
     * Where {@link #tradeCondition()} starts, from the message's start.
     */
    public static final int TRADE_CONDITION_OFFSET = 10;

    /**
     * Where {@link #mdFuturePrice()} starts, from the message's start.
     */
    public static final int MD_FUTURE_PRICE_OFFSET = 12;

    /**
     * The decimal places of {@link #mdFuturePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MD_FUTURE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #mdEntrySize()} starts, from the message's start.
     */
    public static final int MD_ENTRY_SIZE_OFFSET = 20;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 28;

    /**
     * Where {@link #mdEntryBuyer()} starts, from the message's start.
     */
    public static final int MD_ENTRY_BUYER_OFFSET = 32;

    /**
     * Where {@link #mdEntrySeller()} starts, from the message's start.
     */
    public static final int MD_ENTRY_SELLER_OFFSET = 36;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 40;

    /**
     * Where {@link #mdEntryTimestamp()} starts, from the message's start.
     */
    public static final int MD_ENTRY_TIMESTAMP_OFFSET = 42;

    /**
     * Where {@link #rptSeq()} starts, from the message's start.
     */
    public static final int RPT_SEQ_OFFSET = 50;

    /**
     * Where {@link #sellerDays()} starts, from the message's start.
     */
    public static final int SELLER_DAYS_OFFSET = 54;

    /**
     * Where {@link #mdEntryInterestRate()} starts, from the message's start.
     */
    public static final int MD_ENTRY_INTEREST_RATE_OFFSET = 56;

    /**
     * The decimal places of {@link #mdEntryInterestRate()}: its raw integer is the value times ten to this power.
     */
    public static final int MD_ENTRY_INTEREST_RATE_DECIMALS = 4;

    /**
     * Where {@link #trdSubType()} starts, from the message's start.
     */
    public static final int TRD_SUB_TYPE_OFFSET = 64;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LastTradePrice27Message() {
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
     * securityID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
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
     * TradeCondition bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short tradeCondition() {
        return Codec.getShortLE(buffer, offset + TRADE_CONDITION_OFFSET);
    }

    /**
     * OpeningPrice
     *
     * @return bit 0 of {@link #tradeCondition()}
     */
    public boolean tradeConditionOpeningPrice() {
        return (tradeCondition() & 1L) != 0L;
    }

    /**
     * Crossed
     *
     * @return bit 1 of {@link #tradeCondition()}
     */
    public boolean tradeConditionCrossed() {
        return ((tradeCondition() >>> 1) & 1L) != 0L;
    }

    /**
     * LastTradeAtTheSamePrice
     *
     * @return bit 2 of {@link #tradeCondition()}
     */
    public boolean tradeConditionLastTradeAtTheSamePrice() {
        return ((tradeCondition() >>> 2) & 1L) != 0L;
    }

    /**
     * OutOfSequence
     *
     * @return bit 3 of {@link #tradeCondition()}
     */
    public boolean tradeConditionOutOfSequence() {
        return ((tradeCondition() >>> 3) & 1L) != 0L;
    }

    /**
     * 2 unused bits
     *
     * @return bits 4 through 5 of {@link #tradeCondition()}
     */
    public int tradeConditionUnusedBits5To() {
        return (int) ((tradeCondition() >>> 4) & 0x3L);
    }

    /**
     * TradeOnBehalf
     *
     * @return bit 6 of {@link #tradeCondition()}
     */
    public boolean tradeConditionTradeOnBehalf() {
        return ((tradeCondition() >>> 6) & 1L) != 0L;
    }

    /**
     * 6 unused bits
     *
     * @return bits 7 through 12 of {@link #tradeCondition()}
     */
    public int tradeConditionUnusedBits8To() {
        return (int) ((tradeCondition() >>> 7) & 0x3FL);
    }

    /**
     * RegularTrade
     *
     * @return bit 13 of {@link #tradeCondition()}
     */
    public boolean tradeConditionRegularTrade() {
        return ((tradeCondition() >>> 13) & 1L) != 0L;
    }

    /**
     * BlockTrade
     *
     * @return bit 14 of {@link #tradeCondition()}
     */
    public boolean tradeConditionBlockTrade() {
        return ((tradeCondition() >>> 14) & 1L) != 0L;
    }

    /**
     * 1 reserved bit
     *
     * @return bit 15 of {@link #tradeCondition()}
     */
    public boolean tradeConditionReserved() {
        return ((tradeCondition() >>> 15) & 1L) != 0L;
    }

    /**
     * mDEntryPx
     *
     * @return the raw integer, the value times ten to the power of MD_FUTURE_PRICE_DECIMALS
     */
    public long mdFuturePrice() {
        return Codec.getLongLE(buffer, offset + MD_FUTURE_PRICE_OFFSET);
    }

    /**
     * mDEntrySize
     *
     * @return the value
     */
    public long mdEntrySize() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_SIZE_OFFSET);
    }

    /**
     * tradeID
     *
     * @return the value
     */
    public long tradeId() {
        return Codec.getIntLE(buffer, offset + TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * mDEntryBuyer
     *
     * @return the value
     */
    public long mdEntryBuyer() {
        return Codec.getIntLE(buffer, offset + MD_ENTRY_BUYER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * mDEntrySeller
     *
     * @return the value
     */
    public long mdEntrySeller() {
        return Codec.getIntLE(buffer, offset + MD_ENTRY_SELLER_OFFSET) & 0xFFFFFFFFL;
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
     * mDEntryTimestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long mdEntryTimestamp() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_TIMESTAMP_OFFSET);
    }

    /**
     * rptSeq
     *
     * @return the value
     */
    public long rptSeq() {
        return Codec.getIntLE(buffer, offset + RPT_SEQ_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * sellerDays
     *
     * @return the value
     */
    public int sellerDays() {
        return Codec.getShortLE(buffer, offset + SELLER_DAYS_OFFSET) & 0xFFFF;
    }

    /**
     * mDEntryInterestRate
     *
     * @return the raw integer, the value times ten to the power of MD_ENTRY_INTEREST_RATE_DECIMALS
     */
    public long mdEntryInterestRate() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_INTEREST_RATE_OFFSET);
    }

    /**
     * trdSubType
     *
     * @return the value, or null when the protocol declares none for {@link #trdSubTypeRaw()}
     */
    public TrdSubType trdSubType() {
        return TrdSubType.get(trdSubTypeRaw());
    }

    /**
     * trdSubType
     *
     * @return the value as it was sent
     */
    public short trdSubTypeRaw() {
        return (short) (buffer.getByte(offset + TRD_SUB_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityId=").append(Long.toUnsignedString(securityId()));
        builder.append(", matchEventIndicator=").append(matchEventIndicator());
        TradingSessionId tradingSessionId = tradingSessionId();
        if (tradingSessionId == null) {
            builder.append(", tradingSessionId=").append(tradingSessionIdRaw());
        }
        else {
            builder.append(", tradingSessionId=").append(tradingSessionId.name());
        }
        builder.append(", tradeCondition=").append(tradeCondition());
        builder.append(", mdFuturePrice=").append(mdFuturePrice());
        builder.append(", mdEntrySize=").append(mdEntrySize());
        builder.append(", tradeId=").append(tradeId());
        builder.append(", mdEntryBuyer=").append(mdEntryBuyer());
        builder.append(", mdEntrySeller=").append(mdEntrySeller());
        builder.append(", tradeDate=").append(tradeDate());
        builder.append(", mdEntryTimestamp=").append(mdEntryTimestamp());
        builder.append(", rptSeq=").append(rptSeq());
        builder.append(", sellerDays=").append(sellerDays());
        builder.append(", mdEntryInterestRate=").append(mdEntryInterestRate());
        TrdSubType trdSubType = trdSubType();
        if (trdSubType == null) {
            builder.append(", trdSubType=").append(trdSubTypeRaw());
        }
        else {
            builder.append(", trdSubType=").append(trdSubType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
