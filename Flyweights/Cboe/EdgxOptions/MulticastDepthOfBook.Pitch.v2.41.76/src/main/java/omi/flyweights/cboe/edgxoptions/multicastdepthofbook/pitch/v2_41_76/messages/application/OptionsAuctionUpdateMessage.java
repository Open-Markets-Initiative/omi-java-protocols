package omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_76.messages.application;

import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_76.enums.AuctionType;
import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_76.enums.OpeningCondition;
import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_76.types.Codec;
import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_76.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_76.types.Message;
import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_76.types.TextView;

/**
 * Represents the OptionsAuctionUpdateMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * Options Only. Options Auction Update messages are used to disseminate price and size information and Composite Market bid and offer prices during Opening and Re-Opening (halt) auctions on the Cboe Options Exchange. Options Auction Update messages are sent every five seconds during an opening period provided that one of the field values has changed. When no values have changed, a message is sent once every 60 seconds. Refer to the Cboe Options Opening Process specification for more information.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OptionsAuctionUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Options Auction Update Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 62;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #expandedSymbol()} starts, from the message's start.
     */
    public static final int EXPANDED_SYMBOL_OFFSET = 4;

    /**
     * Where {@link #auctionType()} starts, from the message's start.
     */
    public static final int AUCTION_TYPE_OFFSET = 12;

    /**
     * Where {@link #referencePrice()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICE_OFFSET = 13;

    /**
     * The decimal places of {@link #referencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int REFERENCE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #buyContracts()} starts, from the message's start.
     */
    public static final int BUY_CONTRACTS_OFFSET = 21;

    /**
     * Where {@link #sellContracts()} starts, from the message's start.
     */
    public static final int SELL_CONTRACTS_OFFSET = 25;

    /**
     * Where {@link #indicativePrice()} starts, from the message's start.
     */
    public static final int INDICATIVE_PRICE_OFFSET = 29;

    /**
     * The decimal places of {@link #indicativePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int INDICATIVE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #auctionOnlyPrice()} starts, from the message's start.
     */
    public static final int AUCTION_ONLY_PRICE_OFFSET = 37;

    /**
     * The decimal places of {@link #auctionOnlyPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int AUCTION_ONLY_PRICE_DECIMALS = 4;

    /**
     * Where {@link #openingCondition()} starts, from the message's start.
     */
    public static final int OPENING_CONDITION_OFFSET = 45;

    /**
     * Where {@link #compositeMarketBidPrice()} starts, from the message's start.
     */
    public static final int COMPOSITE_MARKET_BID_PRICE_OFFSET = 46;

    /**
     * The decimal places of {@link #compositeMarketBidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int COMPOSITE_MARKET_BID_PRICE_DECIMALS = 4;

    /**
     * Where {@link #compositeMarketOfferPrice()} starts, from the message's start.
     */
    public static final int COMPOSITE_MARKET_OFFER_PRICE_OFFSET = 54;

    /**
     * The decimal places of {@link #compositeMarketOfferPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int COMPOSITE_MARKET_OFFER_PRICE_DECIMALS = 4;

    private final TextView expandedSymbolView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OptionsAuctionUpdateMessage() {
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
     * Nanosecond offset from last unit timestamp.
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntLE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Symbol right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView expandedSymbol() {
        return expandedSymbolView.wrap(buffer, offset + EXPANDED_SYMBOL_OFFSET);
    }

    /**
     * Symbol right padded with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long expandedSymbolRaw() {
        return Codec.getLongBE(buffer, offset + EXPANDED_SYMBOL_OFFSET);
    }

    /**
     * G = GTH Opening (C1 Only), O = RTH Opening (C1 Only), H = Halt Re-Opening, V = Volatility Opening.
     *
     * @return the value, or null when the protocol declares none for {@link #auctionTypeRaw()}
     */
    public AuctionType auctionType() {
        return AuctionType.get(auctionTypeRaw());
    }

    /**
     * G = GTH Opening (C1 Only), O = RTH Opening (C1 Only), H = Halt Re-Opening, V = Volatility Opening.
     *
     * @return the value as it was sent
     */
    public char auctionTypeRaw() {
        return (char) (buffer.getByte(offset + AUCTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Collared VMIM price computed on the queuing book only.
     *
     * @return the raw integer, the value times ten to the power of REFERENCE_PRICE_DECIMALS
     */
    public long referencePrice() {
        return Codec.getLongLE(buffer, offset + REFERENCE_PRICE_OFFSET);
    }

    /**
     * Cumulative Buy contracts at the Reference Price and above.
     *
     * @return the value
     */
    public long buyContracts() {
        return Codec.getIntLE(buffer, offset + BUY_CONTRACTS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Cumulative Sell contracts at the Reference Price and below.
     *
     * @return the value
     */
    public long sellContracts() {
        return Codec.getIntLE(buffer, offset + SELL_CONTRACTS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Collared VMIM price computed on the combined queueing book and the continuous book. Equal to Reference Price for options that do not have a GTH trading session.
     *
     * @return the raw integer, the value times ten to the power of INDICATIVE_PRICE_DECIMALS
     */
    public long indicativePrice() {
        return Codec.getLongLE(buffer, offset + INDICATIVE_PRICE_OFFSET);
    }

    /**
     * Uncollared VMIM price computed on the queuing book only.
     *
     * @return the raw integer, the value times ten to the power of AUCTION_ONLY_PRICE_DECIMALS
     */
    public long auctionOnlyPrice() {
        return Codec.getLongLE(buffer, offset + AUCTION_ONLY_PRICE_OFFSET);
    }

    /**
     * O = Would open, Q = Need quote to open, B = Need more buyers (C1 Only), S = Need more sellers (C1 Only), C = Crossed Composite Market.
     *
     * @return the value, or null when the protocol declares none for {@link #openingConditionRaw()}
     */
    public OpeningCondition openingCondition() {
        return OpeningCondition.get(openingConditionRaw());
    }

    /**
     * O = Would open, Q = Need quote to open, B = Need more buyers (C1 Only), S = Need more sellers (C1 Only), C = Crossed Composite Market.
     *
     * @return the value as it was sent
     */
    public char openingConditionRaw() {
        return (char) (buffer.getByte(offset + OPENING_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Bid Price of the prevailing Composite Market.
     *
     * @return the raw integer, the value times ten to the power of COMPOSITE_MARKET_BID_PRICE_DECIMALS
     */
    public long compositeMarketBidPrice() {
        return Codec.getLongLE(buffer, offset + COMPOSITE_MARKET_BID_PRICE_OFFSET);
    }

    /**
     * Offer Price of the prevailing Composite Market.
     *
     * @return the raw integer, the value times ten to the power of COMPOSITE_MARKET_OFFER_PRICE_DECIMALS
     */
    public long compositeMarketOfferPrice() {
        return Codec.getLongLE(buffer, offset + COMPOSITE_MARKET_OFFER_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", expandedSymbol=").append(expandedSymbol());
        AuctionType auctionType = auctionType();
        if (auctionType == null) {
            builder.append(", auctionType=").append(auctionTypeRaw());
        }
        else {
            builder.append(", auctionType=").append(auctionType.name());
        }
        builder.append(", referencePrice=").append(Long.toUnsignedString(referencePrice()));
        builder.append(", buyContracts=").append(buyContracts());
        builder.append(", sellContracts=").append(sellContracts());
        builder.append(", indicativePrice=").append(Long.toUnsignedString(indicativePrice()));
        builder.append(", auctionOnlyPrice=").append(Long.toUnsignedString(auctionOnlyPrice()));
        OpeningCondition openingCondition = openingCondition();
        if (openingCondition == null) {
            builder.append(", openingCondition=").append(openingConditionRaw());
        }
        else {
            builder.append(", openingCondition=").append(openingCondition.name());
        }
        builder.append(", compositeMarketBidPrice=").append(Long.toUnsignedString(compositeMarketBidPrice()));
        builder.append(", compositeMarketOfferPrice=").append(Long.toUnsignedString(compositeMarketOfferPrice()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
