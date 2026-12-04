package omi.flyweights.bmv.bmvmarketdata.product10.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product10.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product10.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product10.intra.v1_1.types.Message;

/**
 * Represents the WeightedAveragePriceSettlementPricesMessage message from the Product10 protocol.
 *
 * <p>
 * For equities market, this message will be sent for each operation containing weighted average price per instrument generated within WAP calculation period (last 20 minutes of trading).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class WeightedAveragePriceSettlementPricesMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Weighted Average Price Settlement Prices Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #weightedAveragePrice()} starts, from the message's start.
     */
    public static final int WEIGHTED_AVERAGE_PRICE_OFFSET = 4;

    /**
     * The decimal places of {@link #weightedAveragePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int WEIGHTED_AVERAGE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #volatility()} starts, from the message's start.
     */
    public static final int VOLATILITY_OFFSET = 12;

    /**
     * The decimal places of {@link #volatility()}: its raw integer is the value times ten to this power.
     */
    public static final int VOLATILITY_DECIMALS = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public WeightedAveragePriceSettlementPricesMessage() {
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
     * Always zero
     *
     * @return the value
     */
    public int instrumentNumber() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_NUMBER_OFFSET);
    }

    /**
     * Average price instrument.
     *
     * @return the raw integer, the value times ten to the power of WEIGHTED_AVERAGE_PRICE_DECIMALS
     */
    public long weightedAveragePrice() {
        return Codec.getLongBE(buffer, offset + WEIGHTED_AVERAGE_PRICE_OFFSET);
    }

    /**
     * Volatility instrument.
     *
     * @return the raw integer, the value times ten to the power of VOLATILITY_DECIMALS
     */
    public long volatility() {
        return Codec.getLongBE(buffer, offset + VOLATILITY_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentNumber=").append(instrumentNumber());
        builder.append(", weightedAveragePrice=").append(weightedAveragePrice());
        builder.append(", volatility=").append(volatility());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
