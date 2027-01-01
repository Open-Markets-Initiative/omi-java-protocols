package omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.messages.application;

import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums.AggressorSide;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums.IsSystemPricedLeg;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums.SystemPricedLegType;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.types.Codec;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.types.Flyweight;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.types.Message;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.types.TextView;

/**
 * Represents the TradeMessage message from the Mdf protocol.
 *
 * <p>
 * A trade with IsSystemPricedLeg equal to ‘Y’ should not be used for the last price, High, Low and Open. Also please refer to Appendix B on how to handle market stats for given OffTradeMarketType. This message will not be sent for trades in Endex Spot markets.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 54;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 0;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 4;

    /**
     * Where {@link #isSystemPricedLeg()} starts, from the message's start.
     */
    public static final int IS_SYSTEM_PRICED_LEG_OFFSET = 12;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 13;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 21;

    /**
     * Where {@link #oldOffMarketTradeType()} starts, from the message's start.
     */
    public static final int OLD_OFF_MARKET_TRADE_TYPE_OFFSET = 25;

    /**
     * Where {@link #transactDateTime()} starts, from the message's start.
     */
    public static final int TRANSACT_DATE_TIME_OFFSET = 26;

    /**
     * Where {@link #systemPricedLegType()} starts, from the message's start.
     */
    public static final int SYSTEM_PRICED_LEG_TYPE_OFFSET = 34;

    /**
     * Where {@link #isImpliedSpreadAtMarketOpen()} starts, from the message's start.
     */
    public static final int IS_IMPLIED_SPREAD_AT_MARKET_OPEN_OFFSET = 35;

    /**
     * Where {@link #isAdjustedTrade()} starts, from the message's start.
     */
    public static final int IS_ADJUSTED_TRADE_OFFSET = 36;

    /**
     * Where {@link #aggressorSide()} starts, from the message's start.
     */
    public static final int AGGRESSOR_SIDE_OFFSET = 37;

    /**
     * Where {@link #tradeFlags()} starts, from the message's start.
     */
    public static final int TRADE_FLAGS_OFFSET = 38;

    /**
     * Where {@link #offMarketTradeType()} starts, from the message's start.
     */
    public static final int OFF_MARKET_TRADE_TYPE_OFFSET = 39;

    /**
     * Where {@link #sequenceWithinMillis()} starts, from the message's start.
     */
    public static final int SEQUENCE_WITHIN_MILLIS_OFFSET = 42;

    /**
     * Where {@link #requestTradingEngineReceivedTimestamp()} starts, from the message's start.
     */
    public static final int REQUEST_TRADING_ENGINE_RECEIVED_TIMESTAMP_OFFSET = 46;

    private final TextView offMarketTradeTypeView = new TextView(3, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeMessage() {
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
     * @return the character
     */
    public char oldOffMarketTradeType() {
        return (char) (buffer.getByte(offset + OLD_OFF_MARKET_TRADE_TYPE_OFFSET) & 0xFF);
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
     * System Priced Leg Type
     *
     * @return the value, or null when the protocol declares none for {@link #systemPricedLegTypeRaw()}
     */
    public SystemPricedLegType systemPricedLegType() {
        return SystemPricedLegType.get(systemPricedLegTypeRaw());
    }

    /**
     * System Priced Leg Type
     *
     * @return the value as it was sent
     */
    public char systemPricedLegTypeRaw() {
        return (char) (buffer.getByte(offset + SYSTEM_PRICED_LEG_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Indicate if the trade happens at market open due to spread implied. When set to ‘Y’, such deal should not be included in market stats.
     *
     * @return the character
     */
    public char isImpliedSpreadAtMarketOpen() {
        return (char) (buffer.getByte(offset + IS_IMPLIED_SPREAD_AT_MARKET_OPEN_OFFSET) & 0xFF);
    }

    /**
     * Indicate if the trade is an adjusted trade, ‘Y’ or ‘N’
     *
     * @return the character
     */
    public char isAdjustedTrade() {
        return (char) (buffer.getByte(offset + IS_ADJUSTED_TRADE_OFFSET) & 0xFF);
    }

    /**
     * Aggressor Side
     *
     * @return the value, or null when the protocol declares none for {@link #aggressorSideRaw()}
     */
    public AggressorSide aggressorSide() {
        return AggressorSide.get(aggressorSideRaw());
    }

    /**
     * Aggressor Side
     *
     * @return the value as it was sent
     */
    public char aggressorSideRaw() {
        return (char) (buffer.getByte(offset + AGGRESSOR_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Trade Flags
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte tradeFlags() {
        return buffer.getByte(offset + TRADE_FLAGS_OFFSET);
    }

    /**
     * Indicate this is a RFC Crossing Deal
     *
     * @return bit 0 of {@link #tradeFlags()}
     */
    public boolean tradeFlagsIsRfcCrossing() {
        return (tradeFlags() & 1L) != 0L;
    }

    /**
     * Indicate the deal is outside of IPL
     *
     * @return bit 1 of {@link #tradeFlags()}
     */
    public boolean tradeFlagsIsLegDealOutsideIpl() {
        return ((tradeFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Indicate that the originator side of the deal resulted from implied order
     *
     * @return bit 2 of {@link #tradeFlags()}
     */
    public boolean tradeFlagsHasNoDirectOutrightOriginator() {
        return ((tradeFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * Indicates if the trade is a system priced leg from a composite strategy
     *
     * @return bit 3 of {@link #tradeFlags()}
     */
    public boolean tradeFlagsIsVerticalSplit() {
        return ((tradeFlags() >>> 3) & 1L) != 0L;
    }

    /**
     * Indicates that this trade has no outright taker order in the same market
     *
     * @return bit 4 of {@link #tradeFlags()}
     */
    public boolean tradeFlagsHasNoDirectOutrightTaker() {
        return ((tradeFlags() >>> 4) & 1L) != 0L;
    }

    /**
     * Indicates that this future trade is part of an option strategy
     *
     * @return bit 5 of {@link #tradeFlags()}
     */
    public boolean tradeFlagsIsOptionStrategyHedge() {
        return ((tradeFlags() >>> 5) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 6 through 7 of {@link #tradeFlags()}
     */
    public int tradeFlagsUnused() {
        return (int) ((tradeFlags() >>> 6) & 0x3L);
    }

    /**
     * Only for off market trade. The first character is ‘ ‘ when it is a regular trade. One or two null characters (‘\0’) will be appended to the end of this field when applicable.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView offMarketTradeType() {
        return offMarketTradeTypeView.wrap(buffer, offset + OFF_MARKET_TRADE_TYPE_OFFSET);
    }

    /**
     * Only for off market trade. The first character is ‘ ‘ when it is a regular trade. One or two null characters (‘\0’) will be appended to the end of this field when applicable.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long offMarketTradeTypeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + OFF_MARKET_TRADE_TYPE_OFFSET);
    }

    /**
     * Can be used in conjunction with TransactDateTime field for sequence of deals within same milliseconds time.
     *
     * @return the value
     */
    public int sequenceWithinMillis() {
        return Codec.getIntBE(buffer, offset + SEQUENCE_WITHIN_MILLIS_OFFSET);
    }

    /**
     * time the trading engine received the request that triggers this message
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestTradingEngineReceivedTimestamp() {
        return Codec.getLongBE(buffer, offset + REQUEST_TRADING_ENGINE_RECEIVED_TIMESTAMP_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketId=").append(marketId());
        builder.append(", tradeId=").append(tradeId());
        IsSystemPricedLeg isSystemPricedLeg = isSystemPricedLeg();
        if (isSystemPricedLeg == null) {
            builder.append(", isSystemPricedLeg=").append(isSystemPricedLegRaw());
        }
        else {
            builder.append(", isSystemPricedLeg=").append(isSystemPricedLeg.name());
        }
        builder.append(", price=").append(price());
        builder.append(", quantity=").append(quantity());
        builder.append(", oldOffMarketTradeType=").append(oldOffMarketTradeType());
        builder.append(", transactDateTime=").append(transactDateTime());
        SystemPricedLegType systemPricedLegType = systemPricedLegType();
        if (systemPricedLegType == null) {
            builder.append(", systemPricedLegType=").append(systemPricedLegTypeRaw());
        }
        else {
            builder.append(", systemPricedLegType=").append(systemPricedLegType.name());
        }
        builder.append(", isImpliedSpreadAtMarketOpen=").append(isImpliedSpreadAtMarketOpen());
        builder.append(", isAdjustedTrade=").append(isAdjustedTrade());
        AggressorSide aggressorSide = aggressorSide();
        if (aggressorSide == null) {
            builder.append(", aggressorSide=").append(aggressorSideRaw());
        }
        else {
            builder.append(", aggressorSide=").append(aggressorSide.name());
        }
        builder.append(", tradeFlags=").append(tradeFlags());
        builder.append(", offMarketTradeType=").append(offMarketTradeType());
        builder.append(", sequenceWithinMillis=").append(sequenceWithinMillis());
        builder.append(", requestTradingEngineReceivedTimestamp=").append(requestTradingEngineReceivedTimestamp());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
