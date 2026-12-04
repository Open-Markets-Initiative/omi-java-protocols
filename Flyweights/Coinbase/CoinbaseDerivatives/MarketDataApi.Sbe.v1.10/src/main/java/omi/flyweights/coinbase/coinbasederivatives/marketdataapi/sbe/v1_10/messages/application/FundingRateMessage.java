package omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.messages.application;

import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.enums.InstrumentSide;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.types.Codec;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.types.Flyweight;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.types.Message;

/**
 * Represents the FundingRateMessage message from the MarketDataApi protocol.
 *
 * <p>
 * FundingRateMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FundingRateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Funding Rate Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 71;

    /**
     * Where {@link #instrumentFlags()} starts, from the message's start.
     */
    public static final int INSTRUMENT_FLAGS_OFFSET = 0;

    /**
     * Where {@link #instrumentSide()} starts, from the message's start.
     */
    public static final int INSTRUMENT_SIDE_OFFSET = 1;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 2;

    /**
     * Where {@link #instrSeqNum()} starts, from the message's start.
     */
    public static final int INSTR_SEQ_NUM_OFFSET = 6;

    /**
     * Where {@link #tradingSessionDate()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_DATE_OFFSET = 10;

    /**
     * Where {@link #reserved()} starts, from the message's start.
     */
    public static final int RESERVED_OFFSET = 12;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 14;

    /**
     * Where {@link #fundingRate()} starts, from the message's start.
     */
    public static final int FUNDING_RATE_OFFSET = 22;

    /**
     * The decimal places of {@link #fundingRate()}: its raw integer is the value times ten to this power.
     */
    public static final int FUNDING_RATE_DECIMALS = 9;

    /**
     * Where {@link #futuresMarkPrice()} starts, from the message's start.
     */
    public static final int FUTURES_MARK_PRICE_OFFSET = 30;

    /**
     * The decimal places of {@link #futuresMarkPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int FUTURES_MARK_PRICE_DECIMALS = 9;

    /**
     * Where {@link #spotMarkPrice()} starts, from the message's start.
     */
    public static final int SPOT_MARK_PRICE_OFFSET = 38;

    /**
     * The decimal places of {@link #spotMarkPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int SPOT_MARK_PRICE_DECIMALS = 9;

    /**
     * Where {@link #fairValue()} starts, from the message's start.
     */
    public static final int FAIR_VALUE_OFFSET = 46;

    /**
     * The decimal places of {@link #fairValue()}: its raw integer is the value times ten to this power.
     */
    public static final int FAIR_VALUE_DECIMALS = 9;

    /**
     * Where {@link #finalFundingRateTimestamp()} starts, from the message's start.
     */
    public static final int FINAL_FUNDING_RATE_TIMESTAMP_OFFSET = 54;

    /**
     * Where {@link #correlationId()} starts, from the message's start.
     */
    public static final int CORRELATION_ID_OFFSET = 62;

    /**
     * Where {@link #flags()} starts, from the message's start.
     */
    public static final int FLAGS_OFFSET = 70;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FundingRateMessage() {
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
     * Bitset marking where the transaction begins and ends: 0x01 start of transaction, 0x02 end of transaction, 0x04 clear book
     *
     * @return the value
     */
    public short instrumentFlags() {
        return (short) (buffer.getByte(offset + INSTRUMENT_FLAGS_OFFSET) & 0xFF);
    }

    /**
     * 1 buy, -1 sell, 0 opening fill, and -128 where side does not apply to the message
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentSideRaw()}
     */
    public InstrumentSide instrumentSide() {
        return InstrumentSide.get(instrumentSideRaw());
    }

    /**
     * 1 buy, -1 sell, 0 opening fill, and -128 where side does not apply to the message
     *
     * @return the value as it was sent
     */
    public byte instrumentSideRaw() {
        return buffer.getByte(offset + INSTRUMENT_SIDE_OFFSET);
    }

    /**
     * instrumentId
     *
     * @return the value
     */
    public int instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * instrSeqNum
     *
     * @return the value
     */
    public long instrSeqNum() {
        return Codec.getIntLE(buffer, offset + INSTR_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * tradingSessionDate
     *
     * @return the value
     */
    public int tradingSessionDate() {
        return Codec.getShortLE(buffer, offset + TRADING_SESSION_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Two bytes of padding, reserved for future use
     *
     * @return the value
     */
    public short reserved() {
        return Codec.getShortLE(buffer, offset + RESERVED_OFFSET);
    }

    /**
     * transactTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * fundingRate
     *
     * @return the raw integer, the value times ten to the power of FUNDING_RATE_DECIMALS
     */
    public long fundingRate() {
        return Codec.getLongLE(buffer, offset + FUNDING_RATE_OFFSET);
    }

    /**
     * futuresMarkPrice
     *
     * @return the raw integer, the value times ten to the power of FUTURES_MARK_PRICE_DECIMALS
     */
    public long futuresMarkPrice() {
        return Codec.getLongLE(buffer, offset + FUTURES_MARK_PRICE_OFFSET);
    }

    /**
     * spotMarkPrice
     *
     * @return the raw integer, the value times ten to the power of SPOT_MARK_PRICE_DECIMALS
     */
    public long spotMarkPrice() {
        return Codec.getLongLE(buffer, offset + SPOT_MARK_PRICE_OFFSET);
    }

    /**
     * fairValue
     *
     * @return the raw integer, the value times ten to the power of FAIR_VALUE_DECIMALS
     */
    public long fairValue() {
        return Codec.getLongLE(buffer, offset + FAIR_VALUE_OFFSET);
    }

    /**
     * finalFundingRateTimestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long finalFundingRateTimestamp() {
        return Codec.getLongLE(buffer, offset + FINAL_FUNDING_RATE_TIMESTAMP_OFFSET);
    }

    /**
     * correlationId
     *
     * @return the value
     */
    public long correlationId() {
        return Codec.getLongLE(buffer, offset + CORRELATION_ID_OFFSET);
    }

    /**
     * FundingRateFlags bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte flags() {
        return buffer.getByte(offset + FLAGS_OFFSET);
    }

    /**
     * isFinal
     *
     * @return bit 0 of {@link #flags()}
     */
    public boolean flagsIsFinal() {
        return (flags() & 1L) != 0L;
    }

    /**
     * 7 reserved bits
     *
     * @return bits 1 through 7 of {@link #flags()}
     */
    public int flagsReserved2To() {
        return (int) ((flags() >>> 1) & 0x7FL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentFlags=").append(instrumentFlags());
        InstrumentSide instrumentSide = instrumentSide();
        if (instrumentSide == null) {
            builder.append(", instrumentSide=").append(instrumentSideRaw());
        }
        else {
            builder.append(", instrumentSide=").append(instrumentSide.name());
        }
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", instrSeqNum=").append(instrSeqNum());
        builder.append(", tradingSessionDate=").append(tradingSessionDate());
        builder.append(", reserved=").append(reserved());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", fundingRate=").append(fundingRate());
        builder.append(", futuresMarkPrice=").append(futuresMarkPrice());
        builder.append(", spotMarkPrice=").append(spotMarkPrice());
        builder.append(", fairValue=").append(fairValue());
        builder.append(", finalFundingRateTimestamp=").append(finalFundingRateTimestamp());
        builder.append(", correlationId=").append(correlationId());
        builder.append(", flags=").append(flags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
