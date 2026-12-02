package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.messages.application;

import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.enums.OpenCloseSettlFlag;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.enums.PriceType;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.enums.SettlPriceType;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8.types.Message;

/**
 * Represents the SettlementPrice28Message message from the BinaryUmdf protocol.
 *
 * <p>
 * SettlementPrice_28Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SettlementPrice28Message extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Settlement Price 28 Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 36;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #matchEventIndicator()} starts, from the message's start.
     */
    public static final int MATCH_EVENT_INDICATOR_OFFSET = 8;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 10;

    /**
     * Where {@link #mdFuturePrice()} starts, from the message's start.
     */
    public static final int MD_FUTURE_PRICE_OFFSET = 12;

    /**
     * The decimal places of {@link #mdFuturePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MD_FUTURE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #mdEntryTimestamp()} starts, from the message's start.
     */
    public static final int MD_ENTRY_TIMESTAMP_OFFSET = 20;

    /**
     * Where {@link #openCloseSettlFlag()} starts, from the message's start.
     */
    public static final int OPEN_CLOSE_SETTL_FLAG_OFFSET = 28;

    /**
     * Where {@link #priceType()} starts, from the message's start.
     */
    public static final int PRICE_TYPE_OFFSET = 29;

    /**
     * Where {@link #settlPriceType()} starts, from the message's start.
     */
    public static final int SETTL_PRICE_TYPE_OFFSET = 30;

    /**
     * Where {@link #rptSeq()} starts, from the message's start.
     */
    public static final int RPT_SEQ_OFFSET = 31;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SettlementPrice28Message() {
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
     * tradeDate
     *
     * @return the value
     */
    public int tradeDate() {
        return Codec.getShortLE(buffer, offset + TRADE_DATE_OFFSET) & 0xFFFF;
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
     * mDEntryTimestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long mdEntryTimestamp() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_TIMESTAMP_OFFSET);
    }

    /**
     * openCloseSettlFlag
     *
     * @return the value, or null when the protocol declares none for {@link #openCloseSettlFlagRaw()}
     */
    public OpenCloseSettlFlag openCloseSettlFlag() {
        return OpenCloseSettlFlag.get(openCloseSettlFlagRaw());
    }

    /**
     * openCloseSettlFlag
     *
     * @return the value as it was sent
     */
    public short openCloseSettlFlagRaw() {
        return (short) (buffer.getByte(offset + OPEN_CLOSE_SETTL_FLAG_OFFSET) & 0xFF);
    }

    /**
     * priceType
     *
     * @return the value, or null when the protocol declares none for {@link #priceTypeRaw()}
     */
    public PriceType priceType() {
        return PriceType.get(priceTypeRaw());
    }

    /**
     * priceType
     *
     * @return the value as it was sent
     */
    public short priceTypeRaw() {
        return (short) (buffer.getByte(offset + PRICE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * settlPriceType
     *
     * @return the value, or null when the protocol declares none for {@link #settlPriceTypeRaw()}
     */
    public SettlPriceType settlPriceType() {
        return SettlPriceType.get(settlPriceTypeRaw());
    }

    /**
     * settlPriceType
     *
     * @return the value as it was sent
     */
    public short settlPriceTypeRaw() {
        return (short) (buffer.getByte(offset + SETTL_PRICE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * rptSeq
     *
     * @return the value
     */
    public long rptSeq() {
        return Codec.getIntLE(buffer, offset + RPT_SEQ_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityId=").append(Long.toUnsignedString(securityId()));
        builder.append(", matchEventIndicator=").append(matchEventIndicator());
        builder.append(", tradeDate=").append(tradeDate());
        builder.append(", mdFuturePrice=").append(mdFuturePrice());
        builder.append(", mdEntryTimestamp=").append(mdEntryTimestamp());
        OpenCloseSettlFlag openCloseSettlFlag = openCloseSettlFlag();
        if (openCloseSettlFlag == null) {
            builder.append(", openCloseSettlFlag=").append(openCloseSettlFlagRaw());
        }
        else {
            builder.append(", openCloseSettlFlag=").append(openCloseSettlFlag.name());
        }
        PriceType priceType = priceType();
        if (priceType == null) {
            builder.append(", priceType=").append(priceTypeRaw());
        }
        else {
            builder.append(", priceType=").append(priceType.name());
        }
        SettlPriceType settlPriceType = settlPriceType();
        if (settlPriceType == null) {
            builder.append(", settlPriceType=").append(settlPriceTypeRaw());
        }
        else {
            builder.append(", settlPriceType=").append(settlPriceType.name());
        }
        builder.append(", rptSeq=").append(rptSeq());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
