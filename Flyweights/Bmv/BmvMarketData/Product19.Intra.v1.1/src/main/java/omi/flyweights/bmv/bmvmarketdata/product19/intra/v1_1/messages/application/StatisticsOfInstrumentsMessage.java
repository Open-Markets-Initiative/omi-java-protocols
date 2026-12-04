package omi.flyweights.bmv.bmvmarketdata.product19.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product19.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product19.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product19.intra.v1_1.types.Message;

/**
 * Represents the StatisticsOfInstrumentsMessage message from the Product19 protocol.
 *
 * <p>
 * Update message from derivatives statistics sent each time there is an update on the trading floor at any level price.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StatisticsOfInstrumentsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Statistics Of Instruments Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 44;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #previousSettlementPrice()} starts, from the message's start.
     */
    public static final int PREVIOUS_SETTLEMENT_PRICE_OFFSET = 4;

    /**
     * The decimal places of {@link #previousSettlementPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PREVIOUS_SETTLEMENT_PRICE_DECIMALS = 8;

    /**
     * Where {@link #openingPrice()} starts, from the message's start.
     */
    public static final int OPENING_PRICE_OFFSET = 12;

    /**
     * The decimal places of {@link #openingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int OPENING_PRICE_DECIMALS = 8;

    /**
     * Where {@link #maxPriceOfTheDay()} starts, from the message's start.
     */
    public static final int MAX_PRICE_OF_THE_DAY_OFFSET = 20;

    /**
     * The decimal places of {@link #maxPriceOfTheDay()}: its raw integer is the value times ten to this power.
     */
    public static final int MAX_PRICE_OF_THE_DAY_DECIMALS = 8;

    /**
     * Where {@link #lowerPriceOfTheDay()} starts, from the message's start.
     */
    public static final int LOWER_PRICE_OF_THE_DAY_OFFSET = 28;

    /**
     * The decimal places of {@link #lowerPriceOfTheDay()}: its raw integer is the value times ten to this power.
     */
    public static final int LOWER_PRICE_OF_THE_DAY_DECIMALS = 8;

    /**
     * Where {@link #lastPriceOfTheDay()} starts, from the message's start.
     */
    public static final int LAST_PRICE_OF_THE_DAY_OFFSET = 36;

    /**
     * The decimal places of {@link #lastPriceOfTheDay()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PRICE_OF_THE_DAY_DECIMALS = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StatisticsOfInstrumentsMessage() {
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
     * Last day settlement price
     *
     * @return the raw integer, the value times ten to the power of PREVIOUS_SETTLEMENT_PRICE_DECIMALS
     */
    public long previousSettlementPrice() {
        return Codec.getLongBE(buffer, offset + PREVIOUS_SETTLEMENT_PRICE_OFFSET);
    }

    /**
     * First price of the day or opening price
     *
     * @return the raw integer, the value times ten to the power of OPENING_PRICE_DECIMALS
     */
    public long openingPrice() {
        return Codec.getLongBE(buffer, offset + OPENING_PRICE_OFFSET);
    }

    /**
     * Max price recorded on the day
     *
     * @return the raw integer, the value times ten to the power of MAX_PRICE_OF_THE_DAY_DECIMALS
     */
    public long maxPriceOfTheDay() {
        return Codec.getLongBE(buffer, offset + MAX_PRICE_OF_THE_DAY_OFFSET);
    }

    /**
     * Lower price recorded on the day
     *
     * @return the raw integer, the value times ten to the power of LOWER_PRICE_OF_THE_DAY_DECIMALS
     */
    public long lowerPriceOfTheDay() {
        return Codec.getLongBE(buffer, offset + LOWER_PRICE_OF_THE_DAY_OFFSET);
    }

    /**
     * Last price recorded on the day
     *
     * @return the raw integer, the value times ten to the power of LAST_PRICE_OF_THE_DAY_DECIMALS
     */
    public long lastPriceOfTheDay() {
        return Codec.getLongBE(buffer, offset + LAST_PRICE_OF_THE_DAY_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentNumber=").append(instrumentNumber());
        builder.append(", previousSettlementPrice=").append(previousSettlementPrice());
        builder.append(", openingPrice=").append(openingPrice());
        builder.append(", maxPriceOfTheDay=").append(maxPriceOfTheDay());
        builder.append(", lowerPriceOfTheDay=").append(lowerPriceOfTheDay());
        builder.append(", lastPriceOfTheDay=").append(lastPriceOfTheDay());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
