package omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.messages.application;

import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.enums.IsOfficial;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.types.Codec;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.types.Flyweight;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.types.Message;

/**
 * Represents the SettlementPriceMessage message from the Mdf protocol.
 *
 * <p>
 * Settlement prices could be official or unofficial. For a given market, the exchange usually sends out unofficial price before the official one.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SettlementPriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Settlement Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 37;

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
     * Where {@link #settlementPrice()} starts, from the message's start.
     */
    public static final int SETTLEMENT_PRICE_OFFSET = 29;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SettlementPriceMessage() {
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
     * SettlePriceDenominator for the market should be applied to get the real settlement price.
     *
     * @return the value
     */
    public long settlementPrice() {
        return Codec.getLongBE(buffer, offset + SETTLEMENT_PRICE_OFFSET);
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
        builder.append(", settlementPrice=").append(settlementPrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
