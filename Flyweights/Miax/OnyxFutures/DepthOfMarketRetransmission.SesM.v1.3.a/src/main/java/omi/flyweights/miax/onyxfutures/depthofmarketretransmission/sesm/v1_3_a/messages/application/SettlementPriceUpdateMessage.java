package omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.messages.application;

import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.enums.SettlementPriceType;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.enums.SettlementPriceTypeCalcMethod;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.types.Codec;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.types.Flyweight;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.types.Message;

/**
 * Represents the SettlementPriceUpdateMessage message from the DepthOfMarketRetransmission protocol.
 *
 * <p>
 * Settlement Price Update
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SettlementPriceUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Settlement Price Update Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 8;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 10;

    /**
     * Where {@link #settlementPrice()} starts, from the message's start.
     */
    public static final int SETTLEMENT_PRICE_OFFSET = 14;

    /**
     * The decimal places of {@link #settlementPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int SETTLEMENT_PRICE_DECIMALS = 9;

    /**
     * Where {@link #settlementPriceType()} starts, from the message's start.
     */
    public static final int SETTLEMENT_PRICE_TYPE_OFFSET = 22;

    /**
     * Where {@link #settlementPriceTypeCalcMethod()} starts, from the message's start.
     */
    public static final int SETTLEMENT_PRICE_TYPE_CALC_METHOD_OFFSET = 23;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SettlementPriceUpdateMessage() {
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
     * Matching Engine time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Trade Date
     *
     * @return the value
     */
    public int tradeDate() {
        return Codec.getShortLE(buffer, offset + TRADE_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Unique numeric ID assigned by MIAX Futures Onyx for a Simple instrument and is permanent for the life of a Simple instrument
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The previous day
     *
     * @return the raw integer, the value times ten to the power of SETTLEMENT_PRICE_DECIMALS
     */
    public long settlementPrice() {
        return Codec.getLongLE(buffer, offset + SETTLEMENT_PRICE_OFFSET);
    }

    /**
     * Daily or Final Settlement Price Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #settlementPriceTypeRaw()}
     */
    public SettlementPriceType settlementPriceType() {
        return SettlementPriceType.get(settlementPriceTypeRaw());
    }

    /**
     * Daily or Final Settlement Price Indicator
     *
     * @return the value as it was sent
     */
    public char settlementPriceTypeRaw() {
        return (char) (buffer.getByte(offset + SETTLEMENT_PRICE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Actual or Theoretical Settlement Price Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #settlementPriceTypeCalcMethodRaw()}
     */
    public SettlementPriceTypeCalcMethod settlementPriceTypeCalcMethod() {
        return SettlementPriceTypeCalcMethod.get(settlementPriceTypeCalcMethodRaw());
    }

    /**
     * Actual or Theoretical Settlement Price Indicator
     *
     * @return the value as it was sent
     */
    public char settlementPriceTypeCalcMethodRaw() {
        return (char) (buffer.getByte(offset + SETTLEMENT_PRICE_TYPE_CALC_METHOD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", tradeDate=").append(tradeDate());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", settlementPrice=").append(settlementPrice());
        SettlementPriceType settlementPriceType = settlementPriceType();
        if (settlementPriceType == null) {
            builder.append(", settlementPriceType=").append(settlementPriceTypeRaw());
        }
        else {
            builder.append(", settlementPriceType=").append(settlementPriceType.name());
        }
        SettlementPriceTypeCalcMethod settlementPriceTypeCalcMethod = settlementPriceTypeCalcMethod();
        if (settlementPriceTypeCalcMethod == null) {
            builder.append(", settlementPriceTypeCalcMethod=").append(settlementPriceTypeCalcMethodRaw());
        }
        else {
            builder.append(", settlementPriceTypeCalcMethod=").append(settlementPriceTypeCalcMethod.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
