package omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.messages.application;

import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.enums.HaltReason;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.enums.InstrumentSide;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.enums.TradingStatus;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.types.Codec;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.types.Flyweight;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.types.Message;

/**
 * Represents the TradingStatusUpdateMessage message from the MarketDataApi protocol.
 *
 * <p>
 * TradingStatusUpdateMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradingStatusUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trading Status Update Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 40;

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
     * Where {@link #limitDownPrice()} starts, from the message's start.
     */
    public static final int LIMIT_DOWN_PRICE_OFFSET = 22;

    /**
     * The decimal places of {@link #limitDownPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LIMIT_DOWN_PRICE_DECIMALS = 9;

    /**
     * Where {@link #limitUpPrice()} starts, from the message's start.
     */
    public static final int LIMIT_UP_PRICE_OFFSET = 30;

    /**
     * The decimal places of {@link #limitUpPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LIMIT_UP_PRICE_DECIMALS = 9;

    /**
     * Where {@link #tradingStatus()} starts, from the message's start.
     */
    public static final int TRADING_STATUS_OFFSET = 38;

    /**
     * Where {@link #haltReason()} starts, from the message's start.
     */
    public static final int HALT_REASON_OFFSET = 39;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradingStatusUpdateMessage() {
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
     * limitDownPrice
     *
     * @return the raw integer, the value times ten to the power of LIMIT_DOWN_PRICE_DECIMALS
     */
    public long limitDownPrice() {
        return Codec.getLongLE(buffer, offset + LIMIT_DOWN_PRICE_OFFSET);
    }

    /**
     * limitUpPrice
     *
     * @return the raw integer, the value times ten to the power of LIMIT_UP_PRICE_DECIMALS
     */
    public long limitUpPrice() {
        return Codec.getLongLE(buffer, offset + LIMIT_UP_PRICE_OFFSET);
    }

    /**
     * tradingStatus
     *
     * @return the value, or null when the protocol declares none for {@link #tradingStatusRaw()}
     */
    public TradingStatus tradingStatus() {
        return TradingStatus.get(tradingStatusRaw());
    }

    /**
     * tradingStatus
     *
     * @return the value as it was sent
     */
    public byte tradingStatusRaw() {
        return buffer.getByte(offset + TRADING_STATUS_OFFSET);
    }

    /**
     * haltReason
     *
     * @return the value, or null when the protocol declares none for {@link #haltReasonRaw()}
     */
    public HaltReason haltReason() {
        return HaltReason.get(haltReasonRaw());
    }

    /**
     * haltReason
     *
     * @return the value as it was sent
     */
    public short haltReasonRaw() {
        return (short) (buffer.getByte(offset + HALT_REASON_OFFSET) & 0xFF);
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
        builder.append(", limitDownPrice=").append(limitDownPrice());
        builder.append(", limitUpPrice=").append(limitUpPrice());
        TradingStatus tradingStatus = tradingStatus();
        if (tradingStatus == null) {
            builder.append(", tradingStatus=").append(tradingStatusRaw());
        }
        else {
            builder.append(", tradingStatus=").append(tradingStatus.name());
        }
        HaltReason haltReason = haltReason();
        if (haltReason == null) {
            builder.append(", haltReason=").append(haltReasonRaw());
        }
        else {
            builder.append(", haltReason=").append(haltReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
