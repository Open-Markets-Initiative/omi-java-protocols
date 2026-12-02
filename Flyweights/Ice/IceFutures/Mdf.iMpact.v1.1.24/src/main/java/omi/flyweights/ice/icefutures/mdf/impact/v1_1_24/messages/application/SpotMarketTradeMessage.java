package omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.messages.application;

import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.enums.IsSystemPricedLeg;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.types.Codec;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.types.Flyweight;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_24.types.Message;

/**
 * Represents the SpotMarketTradeMessage message from the Mdf protocol.
 *
 * <p>
 * This message will be sent only upon trade in spot markets and it will be rendered on spot market channels.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SpotMarketTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Spot Market Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 50;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 0;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 4;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 12;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 20;

    /**
     * Where {@link #transactDateTime()} starts, from the message's start.
     */
    public static final int TRANSACT_DATE_TIME_OFFSET = 24;

    /**
     * Where {@link #extraFlags()} starts, from the message's start.
     */
    public static final int EXTRA_FLAGS_OFFSET = 32;

    /**
     * Where {@link #deliveryBeginDateTime()} starts, from the message's start.
     */
    public static final int DELIVERY_BEGIN_DATE_TIME_OFFSET = 33;

    /**
     * Where {@link #deliveryEndDateTime()} starts, from the message's start.
     */
    public static final int DELIVERY_END_DATE_TIME_OFFSET = 41;

    /**
     * Where {@link #isSystemPricedLeg()} starts, from the message's start.
     */
    public static final int IS_SYSTEM_PRICED_LEG_OFFSET = 49;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SpotMarketTradeMessage() {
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
     * Unique identifier of the trade message, unique per market.
     *
     * @return the value
     */
    public long tradeId() {
        return Codec.getLongBE(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * DealPriceDenominator for the market should be applied to get the real price.
     *
     * @return the value
     */
    public long price() {
        return Codec.getLongBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Quantity
     *
     * @return the value
     */
    public int quantity() {
        return Codec.getIntBE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * Deal date time
     *
     * @return the value
     */
    public long transactDateTime() {
        return Codec.getLongBE(buffer, offset + TRANSACT_DATE_TIME_OFFSET);
    }

    /**
     * Bit 0 (Least Significant Bit): IsRFCCrossing – indicate this is a RFC Crossing Deal if set to 1.
     *
     * @return the value
     */
    public byte extraFlags() {
        return buffer.getByte(offset + EXTRA_FLAGS_OFFSET);
    }

    /**
     * Delivery begin date time
     *
     * @return the value
     */
    public long deliveryBeginDateTime() {
        return Codec.getLongBE(buffer, offset + DELIVERY_BEGIN_DATE_TIME_OFFSET);
    }

    /**
     * Delivery end date time
     *
     * @return the value
     */
    public long deliveryEndDateTime() {
        return Codec.getLongBE(buffer, offset + DELIVERY_END_DATE_TIME_OFFSET);
    }

    /**
     * Indicate if it is a system priced leg, ‘Y’ or ‘N’
     *
     * @return the value, or null when the protocol declares none for {@link #isSystemPricedLegRaw()}
     */
    public IsSystemPricedLeg isSystemPricedLeg() {
        return IsSystemPricedLeg.get(isSystemPricedLegRaw());
    }

    /**
     * Indicate if it is a system priced leg, ‘Y’ or ‘N’
     *
     * @return the value as it was sent
     */
    public char isSystemPricedLegRaw() {
        return (char) (buffer.getByte(offset + IS_SYSTEM_PRICED_LEG_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketId=").append(marketId());
        builder.append(", tradeId=").append(tradeId());
        builder.append(", price=").append(price());
        builder.append(", quantity=").append(quantity());
        builder.append(", transactDateTime=").append(transactDateTime());
        builder.append(", extraFlags=").append(extraFlags());
        builder.append(", deliveryBeginDateTime=").append(deliveryBeginDateTime());
        builder.append(", deliveryEndDateTime=").append(deliveryEndDateTime());
        IsSystemPricedLeg isSystemPricedLeg = isSystemPricedLeg();
        if (isSystemPricedLeg == null) {
            builder.append(", isSystemPricedLeg=").append(isSystemPricedLegRaw());
        }
        else {
            builder.append(", isSystemPricedLeg=").append(isSystemPricedLeg.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
