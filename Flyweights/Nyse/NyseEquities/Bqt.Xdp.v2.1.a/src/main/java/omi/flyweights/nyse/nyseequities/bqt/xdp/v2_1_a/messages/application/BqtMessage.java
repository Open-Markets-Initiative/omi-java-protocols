package omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.messages.application;

import omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.enums.AskQuoteCondition;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.enums.BidQuoteCondition;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.enums.MarketIdOfBestAsk;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.enums.MarketIdOfBestBid;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.types.Codec;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.types.Flyweight;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.types.Message;

/**
 * Represents the BqtMessage message from the Bqt protocol.
 *
 * <p>
 * This message is sent when an event causes a change in one or both sides of the BBO.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BqtMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Bqt Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 31;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 0;

    /**
     * Where {@link #symbolSeqNumber()} starts, from the message's start.
     */
    public static final int SYMBOL_SEQ_NUMBER_OFFSET = 4;

    /**
     * Where {@link #askPrice()} starts, from the message's start.
     */
    public static final int ASK_PRICE_OFFSET = 8;

    /**
     * Where {@link #askVolume()} starts, from the message's start.
     */
    public static final int ASK_VOLUME_OFFSET = 12;

    /**
     * Where {@link #bidPrice()} starts, from the message's start.
     */
    public static final int BID_PRICE_OFFSET = 16;

    /**
     * Where {@link #bidVolume()} starts, from the message's start.
     */
    public static final int BID_VOLUME_OFFSET = 20;

    /**
     * Where {@link #askQuoteCondition()} starts, from the message's start.
     */
    public static final int ASK_QUOTE_CONDITION_OFFSET = 24;

    /**
     * Where {@link #bidQuoteCondition()} starts, from the message's start.
     */
    public static final int BID_QUOTE_CONDITION_OFFSET = 25;

    /**
     * Where {@link #retailPricingIndicator()} starts, from the message's start.
     */
    public static final int RETAIL_PRICING_INDICATOR_OFFSET = 26;

    /**
     * Where {@link #marketIdOfBestAsk()} starts, from the message's start.
     */
    public static final int MARKET_ID_OF_BEST_ASK_OFFSET = 27;

    /**
     * Where {@link #marketIdOfBestBid()} starts, from the message's start.
     */
    public static final int MARKET_ID_OF_BEST_BID_OFFSET = 29;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BqtMessage() {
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
     * The unique ID of this symbol for all products within this market. This ID cannot be used to cross reference a security between markets.
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique ID of this message in the sequence of messages published for this specific symbol.
     *
     * @return the value
     */
    public long symbolSeqNumber() {
        return Codec.getIntLE(buffer, offset + SYMBOL_SEQ_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Ask price. Use the Price scale from the symbol mapping index.
     *
     * @return the value
     */
    public long askPrice() {
        return Codec.getIntLE(buffer, offset + ASK_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Ask size
     *
     * @return the value
     */
    public long askVolume() {
        return Codec.getIntLE(buffer, offset + ASK_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Bid price. Use the Price scale from the symbol mapping index.
     *
     * @return the value
     */
    public long bidPrice() {
        return Codec.getIntLE(buffer, offset + BID_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Bid size
     *
     * @return the value
     */
    public long bidVolume() {
        return Codec.getIntLE(buffer, offset + BID_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Ask Quote Condition
     *
     * @return the value, or null when the protocol declares none for {@link #askQuoteConditionRaw()}
     */
    public AskQuoteCondition askQuoteCondition() {
        return AskQuoteCondition.get(askQuoteConditionRaw());
    }

    /**
     * Ask Quote Condition
     *
     * @return the value as it was sent
     */
    public char askQuoteConditionRaw() {
        return (char) (buffer.getByte(offset + ASK_QUOTE_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Bid Quote Condition
     *
     * @return the value, or null when the protocol declares none for {@link #bidQuoteConditionRaw()}
     */
    public BidQuoteCondition bidQuoteCondition() {
        return BidQuoteCondition.get(bidQuoteConditionRaw());
    }

    /**
     * Bid Quote Condition
     *
     * @return the value as it was sent
     */
    public char bidQuoteConditionRaw() {
        return (char) (buffer.getByte(offset + BID_QUOTE_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Retail Pricing Indicator
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte retailPricingIndicator() {
        return buffer.getByte(offset + RETAIL_PRICING_INDICATOR_OFFSET);
    }

    /**
     * Retail Interest on the Bid side
     *
     * @return bit 0 of {@link #retailPricingIndicator()}
     */
    public boolean retailPricingIndicatorRetailInterestOnTheBidSide() {
        return (retailPricingIndicator() & 1L) != 0L;
    }

    /**
     * Retail Interest on the Ask side
     *
     * @return bit 1 of {@link #retailPricingIndicator()}
     */
    public boolean retailPricingIndicatorRetailInterestOnTheAskSide() {
        return ((retailPricingIndicator() >>> 1) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 2 through 7 of {@link #retailPricingIndicator()}
     */
    public int retailPricingIndicatorReserved() {
        return (int) ((retailPricingIndicator() >>> 2) & 0x3FL);
    }

    /**
     * The ID of the Originating Market of best ask
     *
     * @return the value, or null when the protocol declares none for {@link #marketIdOfBestAskRaw()}
     */
    public MarketIdOfBestAsk marketIdOfBestAsk() {
        return MarketIdOfBestAsk.get(marketIdOfBestAskRaw());
    }

    /**
     * The ID of the Originating Market of best ask
     *
     * @return the value as it was sent
     */
    public int marketIdOfBestAskRaw() {
        return Codec.getShortLE(buffer, offset + MARKET_ID_OF_BEST_ASK_OFFSET) & 0xFFFF;
    }

    /**
     * The ID of the Originating Market of best bid
     *
     * @return the value, or null when the protocol declares none for {@link #marketIdOfBestBidRaw()}
     */
    public MarketIdOfBestBid marketIdOfBestBid() {
        return MarketIdOfBestBid.get(marketIdOfBestBidRaw());
    }

    /**
     * The ID of the Originating Market of best bid
     *
     * @return the value as it was sent
     */
    public int marketIdOfBestBidRaw() {
        return Codec.getShortLE(buffer, offset + MARKET_ID_OF_BEST_BID_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolIndex=").append(symbolIndex());
        builder.append(", symbolSeqNumber=").append(symbolSeqNumber());
        builder.append(", askPrice=").append(askPrice());
        builder.append(", askVolume=").append(askVolume());
        builder.append(", bidPrice=").append(bidPrice());
        builder.append(", bidVolume=").append(bidVolume());
        AskQuoteCondition askQuoteCondition = askQuoteCondition();
        if (askQuoteCondition == null) {
            builder.append(", askQuoteCondition=").append(askQuoteConditionRaw());
        }
        else {
            builder.append(", askQuoteCondition=").append(askQuoteCondition.name());
        }
        BidQuoteCondition bidQuoteCondition = bidQuoteCondition();
        if (bidQuoteCondition == null) {
            builder.append(", bidQuoteCondition=").append(bidQuoteConditionRaw());
        }
        else {
            builder.append(", bidQuoteCondition=").append(bidQuoteCondition.name());
        }
        builder.append(", retailPricingIndicator=").append(retailPricingIndicator());
        MarketIdOfBestAsk marketIdOfBestAsk = marketIdOfBestAsk();
        if (marketIdOfBestAsk == null) {
            builder.append(", marketIdOfBestAsk=").append(marketIdOfBestAskRaw());
        }
        else {
            builder.append(", marketIdOfBestAsk=").append(marketIdOfBestAsk.name());
        }
        MarketIdOfBestBid marketIdOfBestBid = marketIdOfBestBid();
        if (marketIdOfBestBid == null) {
            builder.append(", marketIdOfBestBid=").append(marketIdOfBestBidRaw());
        }
        else {
            builder.append(", marketIdOfBestBid=").append(marketIdOfBestBid.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
