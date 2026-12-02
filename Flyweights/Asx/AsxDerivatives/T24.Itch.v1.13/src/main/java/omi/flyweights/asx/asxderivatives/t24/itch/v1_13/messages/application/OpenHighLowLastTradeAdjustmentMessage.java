package omi.flyweights.asx.asxderivatives.t24.itch.v1_13.messages.application;

import omi.flyweights.asx.asxderivatives.t24.itch.v1_13.types.Codec;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_13.types.Flyweight;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_13.types.Message;

/**
 * Represents the OpenHighLowLastTradeAdjustmentMessage message from the T24 protocol.
 *
 * <p>
 * ASX Trade24 disseminates market trade price adjustments where the exchange operator modifies the open, high, low, last, last volume, total traded volume or total number of trades (usually due to a trade cancellation) or the product resets the open, high, low, last, last volume when it moves to the next session within the trade date. Each price is re-distributed with the Market Updates bitwise flags indicating which fields have been adjusted. This message is also issued during a snapshot download to enable the requestor to generate an up-to-date market image without having to regenerate from previous trades and market trade adjustment messages.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OpenHighLowLastTradeAdjustmentMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Open High Low Last Trade Adjustment Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 39;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 4;

    /**
     * Where {@link #contractNumber()} starts, from the message's start.
     */
    public static final int CONTRACT_NUMBER_OFFSET = 6;

    /**
     * Where {@link #openingTrade()} starts, from the message's start.
     */
    public static final int OPENING_TRADE_OFFSET = 10;

    /**
     * The decimal places of {@link #openingTrade()}: its raw integer is the value times ten to this power.
     */
    public static final int OPENING_TRADE_DECIMALS = 2;

    /**
     * Where {@link #highestTrade()} starts, from the message's start.
     */
    public static final int HIGHEST_TRADE_OFFSET = 14;

    /**
     * The decimal places of {@link #highestTrade()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGHEST_TRADE_DECIMALS = 2;

    /**
     * Where {@link #lowestTrade()} starts, from the message's start.
     */
    public static final int LOWEST_TRADE_OFFSET = 18;

    /**
     * The decimal places of {@link #lowestTrade()}: its raw integer is the value times ten to this power.
     */
    public static final int LOWEST_TRADE_DECIMALS = 2;

    /**
     * Where {@link #lastTrade()} starts, from the message's start.
     */
    public static final int LAST_TRADE_OFFSET = 22;

    /**
     * The decimal places of {@link #lastTrade()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_TRADE_DECIMALS = 2;

    /**
     * Where {@link #lastVolume()} starts, from the message's start.
     */
    public static final int LAST_VOLUME_OFFSET = 26;

    /**
     * Where {@link #totalTradedVolume()} starts, from the message's start.
     */
    public static final int TOTAL_TRADED_VOLUME_OFFSET = 30;

    /**
     * Where {@link #totalTrades()} starts, from the message's start.
     */
    public static final int TOTAL_TRADES_OFFSET = 34;

    /**
     * Where {@link #marketUpdates()} starts, from the message's start.
     */
    public static final int MARKET_UPDATES_OFFSET = 38;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OpenHighLowLastTradeAdjustmentMessage() {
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
     * Nanoseconds portion of the timestamp.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade Date of event as applicable, if Event Code is “P” or “R”, applies to all active trade dates.
     *
     * @return the value
     */
    public int tradeDate() {
        return Codec.getShortBE(buffer, offset + TRADE_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Contract Number Field Element Identifier
     *
     * @return the value
     */
    public long contractNumber() {
        return Codec.getIntBE(buffer, offset + CONTRACT_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Opening Traded Price.
     *
     * @return the raw integer, the value times ten to the power of OPENING_TRADE_DECIMALS
     */
    public int openingTrade() {
        return Codec.getIntBE(buffer, offset + OPENING_TRADE_OFFSET);
    }

    /**
     * Highest Traded Price.
     *
     * @return the raw integer, the value times ten to the power of HIGHEST_TRADE_DECIMALS
     */
    public int highestTrade() {
        return Codec.getIntBE(buffer, offset + HIGHEST_TRADE_OFFSET);
    }

    /**
     * Lowest Traded Price.
     *
     * @return the raw integer, the value times ten to the power of LOWEST_TRADE_DECIMALS
     */
    public int lowestTrade() {
        return Codec.getIntBE(buffer, offset + LOWEST_TRADE_OFFSET);
    }

    /**
     * Last Traded Price.
     *
     * @return the raw integer, the value times ten to the power of LAST_TRADE_DECIMALS
     */
    public int lastTrade() {
        return Codec.getIntBE(buffer, offset + LAST_TRADE_OFFSET);
    }

    /**
     * Last Traded Volume.
     *
     * @return the value
     */
    public long lastVolume() {
        return Codec.getIntBE(buffer, offset + LAST_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total Traded Volume.
     *
     * @return the value
     */
    public long totalTradedVolume() {
        return Codec.getIntBE(buffer, offset + TOTAL_TRADED_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total Number of Trades.
     *
     * @return the value
     */
    public long totalTrades() {
        return Codec.getIntBE(buffer, offset + TOTAL_TRADES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Bitwise flags indicating which fields have been adjusted
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte marketUpdates() {
        return buffer.getByte(offset + MARKET_UPDATES_OFFSET);
    }

    /**
     * Has Opening Trade Price Changed
     *
     * @return bit 0 of {@link #marketUpdates()}
     */
    public boolean marketUpdatesOpeningTradePrice() {
        return (marketUpdates() & 1L) != 0L;
    }

    /**
     * Has Highest Traded Price Changed
     *
     * @return bit 1 of {@link #marketUpdates()}
     */
    public boolean marketUpdatesHighestTradedPrice() {
        return ((marketUpdates() >>> 1) & 1L) != 0L;
    }

    /**
     * Has Lowest Traded Price Changed
     *
     * @return bit 2 of {@link #marketUpdates()}
     */
    public boolean marketUpdatesLowestTradedPrice() {
        return ((marketUpdates() >>> 2) & 1L) != 0L;
    }

    /**
     * Has Total Traded Volume and Total Trades Changed
     *
     * @return bit 3 of {@link #marketUpdates()}
     */
    public boolean marketUpdatesTotalTradedVolumeAndTotalTrades() {
        return ((marketUpdates() >>> 3) & 1L) != 0L;
    }

    /**
     * Has Last Traded Price Changed
     *
     * @return bit 4 of {@link #marketUpdates()}
     */
    public boolean marketUpdatesLastTradedPrice() {
        return ((marketUpdates() >>> 4) & 1L) != 0L;
    }

    /**
     * Last Traded Volume
     *
     * @return bit 5 of {@link #marketUpdates()}
     */
    public boolean marketUpdatesLastTradedVolume() {
        return ((marketUpdates() >>> 5) & 1L) != 0L;
    }

    /**
     * All Fields
     *
     * @return bits 6 through 7 of {@link #marketUpdates()}
     */
    public int marketUpdatesAllFields() {
        return (int) ((marketUpdates() >>> 6) & 0x3L);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", tradeDate=").append(tradeDate());
        builder.append(", contractNumber=").append(contractNumber());
        builder.append(", openingTrade=").append(openingTrade());
        builder.append(", highestTrade=").append(highestTrade());
        builder.append(", lowestTrade=").append(lowestTrade());
        builder.append(", lastTrade=").append(lastTrade());
        builder.append(", lastVolume=").append(lastVolume());
        builder.append(", totalTradedVolume=").append(totalTradedVolume());
        builder.append(", totalTrades=").append(totalTrades());
        builder.append(", marketUpdates=").append(marketUpdates());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
