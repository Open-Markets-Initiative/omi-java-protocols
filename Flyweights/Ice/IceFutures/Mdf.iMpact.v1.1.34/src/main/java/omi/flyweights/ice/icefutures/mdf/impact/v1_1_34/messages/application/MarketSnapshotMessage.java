package omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application;

import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.enums.HasPreviousDaySettlementPrice;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.enums.IsSettlePriceOfficial;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.enums.TradingStatus;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.types.Codec;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.types.Flyweight;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.types.Message;

/**
 * Represents the MarketSnapshotMessage message from the Mdf protocol.
 *
 * <p>
 * The market snapshot message is the same for full order depth and price level snapshot channel.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketSnapshotMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Snapshot Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 133;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 0;

    /**
     * Where {@link #marketType()} starts, from the message's start.
     */
    public static final int MARKET_TYPE_OFFSET = 4;

    /**
     * Where {@link #tradingStatus()} starts, from the message's start.
     */
    public static final int TRADING_STATUS_OFFSET = 6;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 7;

    /**
     * Where {@link #blockVolume()} starts, from the message's start.
     */
    public static final int BLOCK_VOLUME_OFFSET = 11;

    /**
     * Where {@link #efsVolume()} starts, from the message's start.
     */
    public static final int EFS_VOLUME_OFFSET = 15;

    /**
     * Where {@link #efpVolume()} starts, from the message's start.
     */
    public static final int EFP_VOLUME_OFFSET = 19;

    /**
     * Where {@link #openInterest()} starts, from the message's start.
     */
    public static final int OPEN_INTEREST_OFFSET = 23;

    /**
     * Where {@link #openingPrice()} starts, from the message's start.
     */
    public static final int OPENING_PRICE_OFFSET = 27;

    /**
     * Where {@link #settlementPriceWithDealPricePrecision()} starts, from the message's start.
     */
    public static final int SETTLEMENT_PRICE_WITH_DEAL_PRICE_PRECISION_OFFSET = 35;

    /**
     * Where {@link #high()} starts, from the message's start.
     */
    public static final int HIGH_OFFSET = 43;

    /**
     * Where {@link #low()} starts, from the message's start.
     */
    public static final int LOW_OFFSET = 51;

    /**
     * Where {@link #vwap()} starts, from the message's start.
     */
    public static final int VWAP_OFFSET = 59;

    /**
     * Where {@link #numOfBookEntries()} starts, from the message's start.
     */
    public static final int NUM_OF_BOOK_ENTRIES_OFFSET = 67;

    /**
     * Where {@link #lastTradePrice()} starts, from the message's start.
     */
    public static final int LAST_TRADE_PRICE_OFFSET = 71;

    /**
     * Where {@link #lastTradeQuantity()} starts, from the message's start.
     */
    public static final int LAST_TRADE_QUANTITY_OFFSET = 79;

    /**
     * Where {@link #lastTradeDateTime()} starts, from the message's start.
     */
    public static final int LAST_TRADE_DATE_TIME_OFFSET = 83;

    /**
     * Where {@link #settlePriceDateTime()} starts, from the message's start.
     */
    public static final int SETTLE_PRICE_DATE_TIME_OFFSET = 91;

    /**
     * Where {@link #lastMessageSequenceId()} starts, from the message's start.
     */
    public static final int LAST_MESSAGE_SEQUENCE_ID_OFFSET = 99;

    /**
     * Where {@link #openInterestDate()} starts, from the message's start.
     */
    public static final int OPEN_INTEREST_DATE_OFFSET = 105;

    /**
     * Where {@link #isSettlePriceOfficial()} starts, from the message's start.
     */
    public static final int IS_SETTLE_PRICE_OFFICIAL_OFFSET = 115;

    /**
     * Where {@link #settlementPrice()} starts, from the message's start.
     */
    public static final int SETTLEMENT_PRICE_OFFSET = 116;

    /**
     * Where {@link #hasPreviousDaySettlementPrice()} starts, from the message's start.
     */
    public static final int HAS_PREVIOUS_DAY_SETTLEMENT_PRICE_OFFSET = 124;

    /**
     * Where {@link #previousDaySettlementPrice()} starts, from the message's start.
     */
    public static final int PREVIOUS_DAY_SETTLEMENT_PRICE_OFFSET = 125;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketSnapshotMessage() {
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
     * Market Type
     *
     * @return the value
     */
    public short marketType() {
        return Codec.getShortBE(buffer, offset + MARKET_TYPE_OFFSET);
    }

    /**
     * See Appendix A on the trading status codes
     *
     * @return the value, or null when the protocol declares none for {@link #tradingStatusRaw()}
     */
    public TradingStatus tradingStatus() {
        return TradingStatus.get(tradingStatusRaw());
    }

    /**
     * See Appendix A on the trading status codes
     *
     * @return the value as it was sent
     */
    public char tradingStatusRaw() {
        return (char) (buffer.getByte(offset + TRADING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Electronic trade volume only, excluding block and other volumes.
     *
     * @return the value
     */
    public int volume() {
        return Codec.getIntBE(buffer, offset + VOLUME_OFFSET);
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
     * Open Interest
     *
     * @return the value
     */
    public int openInterest() {
        return Codec.getIntBE(buffer, offset + OPEN_INTEREST_OFFSET);
    }

    /**
     * DealPriceDenominator for the market should be applied to get the real price.
     *
     * @return the value
     */
    public long openingPrice() {
        return Codec.getLongBE(buffer, offset + OPENING_PRICE_OFFSET);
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

    /**
     * Number of book entries in the market. It is the number of order messages followed for full order depth snapshot channel. In case of price level snapshot, it is the number of price level messages that followed for the market.
     *
     * @return the value
     */
    public int numOfBookEntries() {
        return Codec.getIntBE(buffer, offset + NUM_OF_BOOK_ENTRIES_OFFSET);
    }

    /**
     * DealPriceDenominator for the market should be applied to get the real price.
     *
     * @return the value
     */
    public long lastTradePrice() {
        return Codec.getLongBE(buffer, offset + LAST_TRADE_PRICE_OFFSET);
    }

    /**
     * Last Trade Quantity
     *
     * @return the value
     */
    public int lastTradeQuantity() {
        return Codec.getIntBE(buffer, offset + LAST_TRADE_QUANTITY_OFFSET);
    }

    /**
     * time of last trade
     *
     * @return the value
     */
    public long lastTradeDateTime() {
        return Codec.getLongBE(buffer, offset + LAST_TRADE_DATE_TIME_OFFSET);
    }

    /**
     * Settlement price time
     *
     * @return the value
     */
    public long settlePriceDateTime() {
        return Codec.getLongBE(buffer, offset + SETTLE_PRICE_DATE_TIME_OFFSET);
    }

    /**
     * This should be used for synchronization with live update messages. Please see the main tech spec for details on how it can be done.
     *
     * @return the value
     */
    public int lastMessageSequenceId() {
        return Codec.getIntBE(buffer, offset + LAST_MESSAGE_SEQUENCE_ID_OFFSET);
    }

    /**
     * The date Open Interest is effective for
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long openInterestDate() {
        return Codec.getClock(buffer, offset + OPEN_INTEREST_DATE_OFFSET, 10, "yyyy-oo-dd");
    }

    /**
     * Indicate if the SettlementPrice is official, ‘Y’ or ‘N’.
     *
     * @return the value, or null when the protocol declares none for {@link #isSettlePriceOfficialRaw()}
     */
    public IsSettlePriceOfficial isSettlePriceOfficial() {
        return IsSettlePriceOfficial.get(isSettlePriceOfficialRaw());
    }

    /**
     * Indicate if the SettlementPrice is official, ‘Y’ or ‘N’.
     *
     * @return the value as it was sent
     */
    public char isSettlePriceOfficialRaw() {
        return (char) (buffer.getByte(offset + IS_SETTLE_PRICE_OFFICIAL_OFFSET) & 0xFF);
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
     * Indicate if the PreviousSettlementDayPrice is populated, ‘Y’ or ‘N’.
     *
     * @return the value, or null when the protocol declares none for {@link #hasPreviousDaySettlementPriceRaw()}
     */
    public HasPreviousDaySettlementPrice hasPreviousDaySettlementPrice() {
        return HasPreviousDaySettlementPrice.get(hasPreviousDaySettlementPriceRaw());
    }

    /**
     * Indicate if the PreviousSettlementDayPrice is populated, ‘Y’ or ‘N’.
     *
     * @return the value as it was sent
     */
    public char hasPreviousDaySettlementPriceRaw() {
        return (char) (buffer.getByte(offset + HAS_PREVIOUS_DAY_SETTLEMENT_PRICE_OFFSET) & 0xFF);
    }

    /**
     * SettlePriceDenominator for the market should be applied to get the real previous day settlement price.
     *
     * @return the value
     */
    public long previousDaySettlementPrice() {
        return Codec.getLongBE(buffer, offset + PREVIOUS_DAY_SETTLEMENT_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketId=").append(marketId());
        builder.append(", marketType=").append(marketType());
        TradingStatus tradingStatus = tradingStatus();
        if (tradingStatus == null) {
            builder.append(", tradingStatus=").append(tradingStatusRaw());
        }
        else {
            builder.append(", tradingStatus=").append(tradingStatus.name());
        }
        builder.append(", volume=").append(volume());
        builder.append(", blockVolume=").append(blockVolume());
        builder.append(", efsVolume=").append(efsVolume());
        builder.append(", efpVolume=").append(efpVolume());
        builder.append(", openInterest=").append(openInterest());
        builder.append(", openingPrice=").append(openingPrice());
        builder.append(", settlementPriceWithDealPricePrecision=").append(settlementPriceWithDealPricePrecision());
        builder.append(", high=").append(high());
        builder.append(", low=").append(low());
        builder.append(", vwap=").append(vwap());
        builder.append(", numOfBookEntries=").append(numOfBookEntries());
        builder.append(", lastTradePrice=").append(lastTradePrice());
        builder.append(", lastTradeQuantity=").append(lastTradeQuantity());
        builder.append(", lastTradeDateTime=").append(lastTradeDateTime());
        builder.append(", settlePriceDateTime=").append(settlePriceDateTime());
        builder.append(", lastMessageSequenceId=").append(lastMessageSequenceId());
        builder.append(", openInterestDate=");
        Codec.appendText(builder, buffer, offset + OPEN_INTEREST_DATE_OFFSET, 10);
        IsSettlePriceOfficial isSettlePriceOfficial = isSettlePriceOfficial();
        if (isSettlePriceOfficial == null) {
            builder.append(", isSettlePriceOfficial=").append(isSettlePriceOfficialRaw());
        }
        else {
            builder.append(", isSettlePriceOfficial=").append(isSettlePriceOfficial.name());
        }
        builder.append(", settlementPrice=").append(settlementPrice());
        HasPreviousDaySettlementPrice hasPreviousDaySettlementPrice = hasPreviousDaySettlementPrice();
        if (hasPreviousDaySettlementPrice == null) {
            builder.append(", hasPreviousDaySettlementPrice=").append(hasPreviousDaySettlementPriceRaw());
        }
        else {
            builder.append(", hasPreviousDaySettlementPrice=").append(hasPreviousDaySettlementPrice.name());
        }
        builder.append(", previousDaySettlementPrice=").append(previousDaySettlementPrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
