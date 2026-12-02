package omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.messages.application;

import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums.IsOfficial;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.types.Codec;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.types.Flyweight;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.types.Message;

/**
 * Represents the OptionSettlementPriceMessage message from the Mdf protocol.
 *
 * <p>
 * Option settlement prices could be official or unofficial. For a given market, the exchange usually sends out unofficial price before the official one.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OptionSettlementPriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Option Settlement Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 53;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 0;

    /**
     * Where {@link #settlementPriceWithDealPricePrecision()} starts, from the message's start.
     */
    public static final int SETTLEMENT_PRICE_WITH_DEAL_PRICE_PRECISION_OFFSET = 4;

    /**
     * Where {@link #messageDateTime()} starts, from the message's start.
     */
    public static final int MESSAGE_DATE_TIME_OFFSET = 12;

    /**
     * Where {@link #isOfficial()} starts, from the message's start.
     */
    public static final int IS_OFFICIAL_OFFSET = 20;

    /**
     * Where {@link #valuationDateTime()} starts, from the message's start.
     */
    public static final int VALUATION_DATE_TIME_OFFSET = 21;

    /**
     * Where {@link #volatility()} starts, from the message's start.
     */
    public static final int VOLATILITY_OFFSET = 29;

    /**
     * The decimal places of {@link #volatility()}: its raw integer is the value times ten to this power.
     */
    public static final int VOLATILITY_DECIMALS = 2;

    /**
     * Where {@link #settlementPrice()} starts, from the message's start.
     */
    public static final int SETTLEMENT_PRICE_OFFSET = 37;

    /**
     * Where {@link #delta()} starts, from the message's start.
     */
    public static final int DELTA_OFFSET = 45;

    /**
     * The decimal places of {@link #delta()}: its raw integer is the value times ten to this power.
     */
    public static final int DELTA_DECIMALS = 2;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OptionSettlementPriceMessage() {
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
     * Market Id
     *
     * @return the value
     */
    public int marketId() {
        return Codec.getIntBE(buffer, offset + MARKET_ID_OFFSET);
    }

    /**
     * DealPriceDenominator for the market should be applied to get this price.
     *
     * @return the value
     */
    public long settlementPriceWithDealPricePrecision() {
        return Codec.getLongBE(buffer, offset + SETTLEMENT_PRICE_WITH_DEAL_PRICE_PRECISION_OFFSET);
    }

    /**
     * Date time the trade was investigated
     *
     * @return the value
     */
    public long messageDateTime() {
        return Codec.getLongBE(buffer, offset + MESSAGE_DATE_TIME_OFFSET);
    }

    /**
     * Flag to indicate this is official settlement price or not
     *
     * @return the value, or null when the protocol declares none for {@link #isOfficialRaw()}
     */
    public IsOfficial isOfficial() {
        return IsOfficial.get(isOfficialRaw());
    }

    /**
     * Flag to indicate this is official settlement price or not
     *
     * @return the value as it was sent
     */
    public char isOfficialRaw() {
        return (char) (buffer.getByte(offset + IS_OFFICIAL_OFFSET) & 0xFF);
    }

    /**
     * Date time the settlement price is for
     *
     * @return the value
     */
    public long valuationDateTime() {
        return Codec.getLongBE(buffer, offset + VALUATION_DATE_TIME_OFFSET);
    }

    /**
     * Apply 2 as the denominator to get the real value. For example, volatility of 3.00 will be sent as 300.
     *
     * @return the raw integer, the value times ten to the power of VOLATILITY_DECIMALS
     */
    public long volatility() {
        return Codec.getLongBE(buffer, offset + VOLATILITY_OFFSET);
    }

    /**
     * SettlePriceDenominator for the market should be applied to get the real settlement price.
     *
     * @return the value
     */
    public long settlementPrice() {
        return Codec.getLongBE(buffer, offset + SETTLEMENT_PRICE_OFFSET);
    }

    /**
     * Apply 2 as the denominator to get the real value. For example, delta of 3.00 will be sent as 300.
     *
     * @return the raw integer, the value times ten to the power of DELTA_DECIMALS
     */
    public long delta() {
        return Codec.getLongBE(buffer, offset + DELTA_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketId=").append(marketId());
        builder.append(", settlementPriceWithDealPricePrecision=").append(settlementPriceWithDealPricePrecision());
        builder.append(", messageDateTime=").append(messageDateTime());
        IsOfficial isOfficial = isOfficial();
        if (isOfficial == null) {
            builder.append(", isOfficial=").append(isOfficialRaw());
        }
        else {
            builder.append(", isOfficial=").append(isOfficial.name());
        }
        builder.append(", valuationDateTime=").append(valuationDateTime());
        builder.append(", volatility=").append(volatility());
        builder.append(", settlementPrice=").append(settlementPrice());
        builder.append(", delta=").append(delta());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
