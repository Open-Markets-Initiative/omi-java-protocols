package omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.messages.application;

import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.enums.InstrumentSide;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.types.Codec;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.types.Flyweight;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.types.Message;

/**
 * Represents the SpreadTradeAmendMessage message from the MarketDataApi protocol.
 *
 * <p>
 * SpreadTradeAmendMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SpreadTradeAmendMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Spread Trade Amend Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 94;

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
     * Where {@link #matchId()} starts, from the message's start.
     */
    public static final int MATCH_ID_OFFSET = 22;

    /**
     * Where {@link #buyOrderId()} starts, from the message's start.
     */
    public static final int BUY_ORDER_ID_OFFSET = 30;

    /**
     * Where {@link #sellOrderId()} starts, from the message's start.
     */
    public static final int SELL_ORDER_ID_OFFSET = 38;

    /**
     * Where {@link #oldPrice()} starts, from the message's start.
     */
    public static final int OLD_PRICE_OFFSET = 46;

    /**
     * The decimal places of {@link #oldPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int OLD_PRICE_DECIMALS = 9;

    /**
     * Where {@link #newPrice()} starts, from the message's start.
     */
    public static final int NEW_PRICE_OFFSET = 54;

    /**
     * The decimal places of {@link #newPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int NEW_PRICE_DECIMALS = 9;

    /**
     * Where {@link #oldLeg1Price()} starts, from the message's start.
     */
    public static final int OLD_LEG_1_PRICE_OFFSET = 62;

    /**
     * The decimal places of {@link #oldLeg1Price()}: its raw integer is the value times ten to this power.
     */
    public static final int OLD_LEG_1_PRICE_DECIMALS = 9;

    /**
     * Where {@link #newLeg1Price()} starts, from the message's start.
     */
    public static final int NEW_LEG_1_PRICE_OFFSET = 70;

    /**
     * The decimal places of {@link #newLeg1Price()}: its raw integer is the value times ten to this power.
     */
    public static final int NEW_LEG_1_PRICE_DECIMALS = 9;

    /**
     * Where {@link #oldLeg2Price()} starts, from the message's start.
     */
    public static final int OLD_LEG_2_PRICE_OFFSET = 78;

    /**
     * The decimal places of {@link #oldLeg2Price()}: its raw integer is the value times ten to this power.
     */
    public static final int OLD_LEG_2_PRICE_DECIMALS = 9;

    /**
     * Where {@link #newLeg2Price()} starts, from the message's start.
     */
    public static final int NEW_LEG_2_PRICE_OFFSET = 86;

    /**
     * The decimal places of {@link #newLeg2Price()}: its raw integer is the value times ten to this power.
     */
    public static final int NEW_LEG_2_PRICE_DECIMALS = 9;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SpreadTradeAmendMessage() {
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
     * matchId
     *
     * @return the value
     */
    public long matchId() {
        return Codec.getLongLE(buffer, offset + MATCH_ID_OFFSET);
    }

    /**
     * buyOrderId
     *
     * @return the value
     */
    public long buyOrderId() {
        return Codec.getLongLE(buffer, offset + BUY_ORDER_ID_OFFSET);
    }

    /**
     * sellOrderId
     *
     * @return the value
     */
    public long sellOrderId() {
        return Codec.getLongLE(buffer, offset + SELL_ORDER_ID_OFFSET);
    }

    /**
     * oldPrice
     *
     * @return the raw integer, the value times ten to the power of OLD_PRICE_DECIMALS
     */
    public long oldPrice() {
        return Codec.getLongLE(buffer, offset + OLD_PRICE_OFFSET);
    }

    /**
     * newPrice
     *
     * @return the raw integer, the value times ten to the power of NEW_PRICE_DECIMALS
     */
    public long newPrice() {
        return Codec.getLongLE(buffer, offset + NEW_PRICE_OFFSET);
    }

    /**
     * oldLeg1Price
     *
     * @return the raw integer, the value times ten to the power of OLD_LEG_1_PRICE_DECIMALS
     */
    public long oldLeg1Price() {
        return Codec.getLongLE(buffer, offset + OLD_LEG_1_PRICE_OFFSET);
    }

    /**
     * newLeg1Price
     *
     * @return the raw integer, the value times ten to the power of NEW_LEG_1_PRICE_DECIMALS
     */
    public long newLeg1Price() {
        return Codec.getLongLE(buffer, offset + NEW_LEG_1_PRICE_OFFSET);
    }

    /**
     * oldLeg2Price
     *
     * @return the raw integer, the value times ten to the power of OLD_LEG_2_PRICE_DECIMALS
     */
    public long oldLeg2Price() {
        return Codec.getLongLE(buffer, offset + OLD_LEG_2_PRICE_OFFSET);
    }

    /**
     * newLeg2Price
     *
     * @return the raw integer, the value times ten to the power of NEW_LEG_2_PRICE_DECIMALS
     */
    public long newLeg2Price() {
        return Codec.getLongLE(buffer, offset + NEW_LEG_2_PRICE_OFFSET);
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
        builder.append(", matchId=").append(matchId());
        builder.append(", buyOrderId=").append(buyOrderId());
        builder.append(", sellOrderId=").append(sellOrderId());
        builder.append(", oldPrice=").append(oldPrice());
        builder.append(", newPrice=").append(newPrice());
        builder.append(", oldLeg1Price=").append(oldLeg1Price());
        builder.append(", newLeg1Price=").append(newLeg1Price());
        builder.append(", oldLeg2Price=").append(oldLeg2Price());
        builder.append(", newLeg2Price=").append(newLeg2Price());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
