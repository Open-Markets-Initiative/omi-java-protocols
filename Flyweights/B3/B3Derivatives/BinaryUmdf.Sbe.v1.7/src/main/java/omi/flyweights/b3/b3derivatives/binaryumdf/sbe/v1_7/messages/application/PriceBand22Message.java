package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_7.messages.application;

import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_7.enums.PriceBandMidpointPriceType;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_7.enums.PriceBandType;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_7.enums.PriceLimitType;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_7.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_7.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_7.types.Message;

/**
 * Represents the PriceBand22Message message from the BinaryUmdf protocol.
 *
 * <p>
 * PriceBand_22Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PriceBand22Message extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Price Band 22 Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #matchEventIndicator()} starts, from the message's start.
     */
    public static final int MATCH_EVENT_INDICATOR_OFFSET = 8;

    /**
     * Where {@link #priceBandType()} starts, from the message's start.
     */
    public static final int PRICE_BAND_TYPE_OFFSET = 9;

    /**
     * Where {@link #priceLimitType()} starts, from the message's start.
     */
    public static final int PRICE_LIMIT_TYPE_OFFSET = 10;

    /**
     * Where {@link #priceBandMidpointPriceType()} starts, from the message's start.
     */
    public static final int PRICE_BAND_MIDPOINT_PRICE_TYPE_OFFSET = 11;

    /**
     * Where {@link #lowLimitPrice()} starts, from the message's start.
     */
    public static final int LOW_LIMIT_PRICE_OFFSET = 12;

    /**
     * The decimal places of {@link #lowLimitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_LIMIT_PRICE_DECIMALS = 4;

    /**
     * Where {@link #highLimitPrice()} starts, from the message's start.
     */
    public static final int HIGH_LIMIT_PRICE_OFFSET = 20;

    /**
     * The decimal places of {@link #highLimitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_LIMIT_PRICE_DECIMALS = 4;

    /**
     * Where {@link #tradingReferencePriceOptional()} starts, from the message's start.
     */
    public static final int TRADING_REFERENCE_PRICE_OPTIONAL_OFFSET = 28;

    /**
     * The decimal places of {@link #tradingReferencePriceOptional()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADING_REFERENCE_PRICE_OPTIONAL_DECIMALS = 8;

    /**
     * Where {@link #mdEntryTimestamp()} starts, from the message's start.
     */
    public static final int MD_ENTRY_TIMESTAMP_OFFSET = 36;

    /**
     * Where {@link #rptSeq()} starts, from the message's start.
     */
    public static final int RPT_SEQ_OFFSET = 44;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PriceBand22Message() {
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
     * priceBandType
     *
     * @return the value, or null when the protocol declares none for {@link #priceBandTypeRaw()}
     */
    public PriceBandType priceBandType() {
        return PriceBandType.get(priceBandTypeRaw());
    }

    /**
     * priceBandType
     *
     * @return the value as it was sent
     */
    public short priceBandTypeRaw() {
        return (short) (buffer.getByte(offset + PRICE_BAND_TYPE_OFFSET) & 0xFF);
    }

    /**
     * priceLimitType
     *
     * @return the value, or null when the protocol declares none for {@link #priceLimitTypeRaw()}
     */
    public PriceLimitType priceLimitType() {
        return PriceLimitType.get(priceLimitTypeRaw());
    }

    /**
     * priceLimitType
     *
     * @return the value as it was sent
     */
    public short priceLimitTypeRaw() {
        return (short) (buffer.getByte(offset + PRICE_LIMIT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * priceBandMidpointPriceType
     *
     * @return the value, or null when the protocol declares none for {@link #priceBandMidpointPriceTypeRaw()}
     */
    public PriceBandMidpointPriceType priceBandMidpointPriceType() {
        return PriceBandMidpointPriceType.get(priceBandMidpointPriceTypeRaw());
    }

    /**
     * priceBandMidpointPriceType
     *
     * @return the value as it was sent
     */
    public short priceBandMidpointPriceTypeRaw() {
        return (short) (buffer.getByte(offset + PRICE_BAND_MIDPOINT_PRICE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * lowLimitPrice
     *
     * @return the raw integer, the value times ten to the power of LOW_LIMIT_PRICE_DECIMALS
     */
    public long lowLimitPrice() {
        return Codec.getLongLE(buffer, offset + LOW_LIMIT_PRICE_OFFSET);
    }

    /**
     * highLimitPrice
     *
     * @return the raw integer, the value times ten to the power of HIGH_LIMIT_PRICE_DECIMALS
     */
    public long highLimitPrice() {
        return Codec.getLongLE(buffer, offset + HIGH_LIMIT_PRICE_OFFSET);
    }

    /**
     * tradingReferencePrice
     *
     * @return the raw integer, the value times ten to the power of TRADING_REFERENCE_PRICE_OPTIONAL_DECIMALS
     */
    public long tradingReferencePriceOptional() {
        return Codec.getLongLE(buffer, offset + TRADING_REFERENCE_PRICE_OPTIONAL_OFFSET);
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

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityId=").append(Long.toUnsignedString(securityId()));
        builder.append(", matchEventIndicator=").append(matchEventIndicator());
        PriceBandType priceBandType = priceBandType();
        if (priceBandType == null) {
            builder.append(", priceBandType=").append(priceBandTypeRaw());
        }
        else {
            builder.append(", priceBandType=").append(priceBandType.name());
        }
        PriceLimitType priceLimitType = priceLimitType();
        if (priceLimitType == null) {
            builder.append(", priceLimitType=").append(priceLimitTypeRaw());
        }
        else {
            builder.append(", priceLimitType=").append(priceLimitType.name());
        }
        PriceBandMidpointPriceType priceBandMidpointPriceType = priceBandMidpointPriceType();
        if (priceBandMidpointPriceType == null) {
            builder.append(", priceBandMidpointPriceType=").append(priceBandMidpointPriceTypeRaw());
        }
        else {
            builder.append(", priceBandMidpointPriceType=").append(priceBandMidpointPriceType.name());
        }
        builder.append(", lowLimitPrice=").append(lowLimitPrice());
        builder.append(", highLimitPrice=").append(highLimitPrice());
        builder.append(", tradingReferencePriceOptional=").append(tradingReferencePriceOptional());
        builder.append(", mdEntryTimestamp=").append(mdEntryTimestamp());
        builder.append(", rptSeq=").append(rptSeq());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
