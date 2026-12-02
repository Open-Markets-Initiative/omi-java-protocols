package omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application;

import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.enums.EventCode;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.enums.OffMarketTradeIndicator;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.enums.OptionType;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.types.Codec;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.types.Flyweight;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.types.Message;

/**
 * Represents the OldStyleOptionsTradeAndMarketStatsMessage message from the Mdf protocol.
 *
 * <p>
 * Option settlement prices could be official or unofficial. For a given market, the exchange usually sends out unofficial price before the official one.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OldStyleOptionsTradeAndMarketStatsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Old Style Options Trade And Market Stats Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 83;

    /**
     * Where {@link #underlyingMarketId()} starts, from the message's start.
     */
    public static final int UNDERLYING_MARKET_ID_OFFSET = 0;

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
     * Where {@link #offMarketTradeIndicator()} starts, from the message's start.
     */
    public static final int OFF_MARKET_TRADE_INDICATOR_OFFSET = 24;

    /**
     * Where {@link #transactDateTime()} starts, from the message's start.
     */
    public static final int TRANSACT_DATE_TIME_OFFSET = 25;

    /**
     * Where {@link #optionType()} starts, from the message's start.
     */
    public static final int OPTION_TYPE_OFFSET = 33;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 34;

    /**
     * Where {@link #eventCode()} starts, from the message's start.
     */
    public static final int EVENT_CODE_OFFSET = 42;

    /**
     * Where {@link #totalVolume()} starts, from the message's start.
     */
    public static final int TOTAL_VOLUME_OFFSET = 43;

    /**
     * Where {@link #blockVolume()} starts, from the message's start.
     */
    public static final int BLOCK_VOLUME_OFFSET = 47;

    /**
     * Where {@link #efsVolume()} starts, from the message's start.
     */
    public static final int EFS_VOLUME_OFFSET = 51;

    /**
     * Where {@link #efpVolume()} starts, from the message's start.
     */
    public static final int EFP_VOLUME_OFFSET = 55;

    /**
     * Where {@link #high()} starts, from the message's start.
     */
    public static final int HIGH_OFFSET = 59;

    /**
     * Where {@link #low()} starts, from the message's start.
     */
    public static final int LOW_OFFSET = 67;

    /**
     * Where {@link #vwap()} starts, from the message's start.
     */
    public static final int VWAP_OFFSET = 75;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OldStyleOptionsTradeAndMarketStatsMessage() {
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
     * Unique identifier of the underlying market
     *
     * @return the value
     */
    public int underlyingMarketId() {
        return Codec.getIntBE(buffer, offset + UNDERLYING_MARKET_ID_OFFSET);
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
     * Legacy field that supports all single character trade types on ICE. The new 3-character “OffMarketTradeType” field replaces this field. In the future (no earlier than 2015), ICE anticipates the introduction of 3 character trade types that will only be available in the new field. Trade types that are longer than a single character will be represented with “#” in this field.
     *
     * @return the value, or null when the protocol declares none for {@link #offMarketTradeIndicatorRaw()}
     */
    public OffMarketTradeIndicator offMarketTradeIndicator() {
        return OffMarketTradeIndicator.get(offMarketTradeIndicatorRaw());
    }

    /**
     * Legacy field that supports all single character trade types on ICE. The new 3-character “OffMarketTradeType” field replaces this field. In the future (no earlier than 2015), ICE anticipates the introduction of 3 character trade types that will only be available in the new field. Trade types that are longer than a single character will be represented with “#” in this field.
     *
     * @return the value as it was sent
     */
    public char offMarketTradeIndicatorRaw() {
        return (char) (buffer.getByte(offset + OFF_MARKET_TRADE_INDICATOR_OFFSET) & 0xFF);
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
     * “C” – Call, “P” – Put
     *
     * @return the value, or null when the protocol declares none for {@link #optionTypeRaw()}
     */
    public OptionType optionType() {
        return OptionType.get(optionTypeRaw());
    }

    /**
     * “C” – Call, “P” – Put
     *
     * @return the value as it was sent
     */
    public char optionTypeRaw() {
        return (char) (buffer.getByte(offset + OPTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Strike Price of the option. Used in conjunction with the NumDecimalsStrikePrice. This is often different from the premium price decimals.
     *
     * @return the value
     */
    public long strikePrice() {
        return Codec.getLongBE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * Event code: ‘0’ – Normal trade, ‘1’ – Cancelled trade, ‘2’ – Adjusted trade
     *
     * @return the value, or null when the protocol declares none for {@link #eventCodeRaw()}
     */
    public EventCode eventCode() {
        return EventCode.get(eventCodeRaw());
    }

    /**
     * Event code: ‘0’ – Normal trade, ‘1’ – Cancelled trade, ‘2’ – Adjusted trade
     *
     * @return the value as it was sent
     */
    public char eventCodeRaw() {
        return (char) (buffer.getByte(offset + EVENT_CODE_OFFSET) & 0xFF);
    }

    /**
     * N/A if set to -1
     *
     * @return the value
     */
    public int totalVolume() {
        return Codec.getIntBE(buffer, offset + TOTAL_VOLUME_OFFSET);
    }

    /**
     * Block Volume
     *
     * @return the value
     */
    public int blockVolume() {
        return Codec.getIntBE(buffer, offset + BLOCK_VOLUME_OFFSET);
    }

    /**
     * Efs Volume
     *
     * @return the value
     */
    public int efsVolume() {
        return Codec.getIntBE(buffer, offset + EFS_VOLUME_OFFSET);
    }

    /**
     * Efp Volume
     *
     * @return the value
     */
    public int efpVolume() {
        return Codec.getIntBE(buffer, offset + EFP_VOLUME_OFFSET);
    }

    /**
     * DealPriceDenominator for the market should be applied to get the real price.
     *
     * @return the value
     */
    public long high() {
        return Codec.getLongBE(buffer, offset + HIGH_OFFSET);
    }

    /**
     * DealPriceDenominator for the market should be applied to get the real price.
     *
     * @return the value
     */
    public long low() {
        return Codec.getLongBE(buffer, offset + LOW_OFFSET);
    }

    /**
     * Weighted Average Price. DealPriceDenominator for the market should be applied to get the real price.
     *
     * @return the value
     */
    public long vwap() {
        return Codec.getLongBE(buffer, offset + VWAP_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("underlyingMarketId=").append(underlyingMarketId());
        builder.append(", tradeId=").append(tradeId());
        builder.append(", price=").append(price());
        builder.append(", quantity=").append(quantity());
        OffMarketTradeIndicator offMarketTradeIndicator = offMarketTradeIndicator();
        if (offMarketTradeIndicator == null) {
            builder.append(", offMarketTradeIndicator=").append(offMarketTradeIndicatorRaw());
        }
        else {
            builder.append(", offMarketTradeIndicator=").append(offMarketTradeIndicator.name());
        }
        builder.append(", transactDateTime=").append(transactDateTime());
        OptionType optionType = optionType();
        if (optionType == null) {
            builder.append(", optionType=").append(optionTypeRaw());
        }
        else {
            builder.append(", optionType=").append(optionType.name());
        }
        builder.append(", strikePrice=").append(strikePrice());
        EventCode eventCode = eventCode();
        if (eventCode == null) {
            builder.append(", eventCode=").append(eventCodeRaw());
        }
        else {
            builder.append(", eventCode=").append(eventCode.name());
        }
        builder.append(", totalVolume=").append(totalVolume());
        builder.append(", blockVolume=").append(blockVolume());
        builder.append(", efsVolume=").append(efsVolume());
        builder.append(", efpVolume=").append(efpVolume());
        builder.append(", high=").append(high());
        builder.append(", low=").append(low());
        builder.append(", vwap=").append(vwap());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
