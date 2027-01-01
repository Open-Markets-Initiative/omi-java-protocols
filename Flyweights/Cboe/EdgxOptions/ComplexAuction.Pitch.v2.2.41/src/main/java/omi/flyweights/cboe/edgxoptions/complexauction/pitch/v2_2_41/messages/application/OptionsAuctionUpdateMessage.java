package omi.flyweights.cboe.edgxoptions.complexauction.pitch.v2_2_41.messages.application;

import omi.flyweights.cboe.edgxoptions.complexauction.pitch.v2_2_41.enums.OptionsAuctionUpdateAuctionType;
import omi.flyweights.cboe.edgxoptions.complexauction.pitch.v2_2_41.types.Codec;
import omi.flyweights.cboe.edgxoptions.complexauction.pitch.v2_2_41.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.complexauction.pitch.v2_2_41.types.Message;
import omi.flyweights.cboe.edgxoptions.complexauction.pitch.v2_2_41.types.TextView;

/**
 * Represents the OptionsAuctionUpdateMessage message from the ComplexAuction protocol.
 *
 * <p>
 * Options Auction Update messages are used to disseminate price and size information during the Opening and Re-Opening (halt) process for complex instruments. The Options Auction Update messages are sent every five seconds during an opening period. Refer to the Cboe Options Complex Book Process specification for more information.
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
     * Where {@link #complexInstrumentIdLong()} starts, from the message's start.
     */
    public static final int COMPLEX_INSTRUMENT_ID_LONG_OFFSET = 4;

    /**
     * Where {@link #optionsAuctionUpdateAuctionType()} starts, from the message's start.
     */
    public static final int OPTIONS_AUCTION_UPDATE_AUCTION_TYPE_OFFSET = 12;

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

    private final TextView complexInstrumentIdLongView = new TextView(8, (byte) ' ', false, true);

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
     * Complex Instrument right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView complexInstrumentIdLong() {
        return complexInstrumentIdLongView.wrap(buffer, offset + COMPLEX_INSTRUMENT_ID_LONG_OFFSET);
    }

    /**
     * Complex Instrument right padded with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long complexInstrumentIdLongRaw() {
        return Codec.getLongBE(buffer, offset + COMPLEX_INSTRUMENT_ID_LONG_OFFSET);
    }

    /**
     * G = GTH Opening (C1 Only), O = RTH Opening (C1 Only), H = Halt Re-Opening.
     *
     * @return the value, or null when the protocol declares none for {@link #optionsAuctionUpdateAuctionTypeRaw()}
     */
    public OptionsAuctionUpdateAuctionType optionsAuctionUpdateAuctionType() {
        return OptionsAuctionUpdateAuctionType.get(optionsAuctionUpdateAuctionTypeRaw());
    }

    /**
     * G = GTH Opening (C1 Only), O = RTH Opening (C1 Only), H = Halt Re-Opening.
     *
     * @return the value as it was sent
     */
    public char optionsAuctionUpdateAuctionTypeRaw() {
        return (char) (buffer.getByte(offset + OPTIONS_AUCTION_UPDATE_AUCTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Not used for complex series. Will contain zero value.
     *
     * @return the raw integer, the value times ten to the power of REFERENCE_PRICE_DECIMALS
     */
    public long referencePrice() {
        return Codec.getLongLE(buffer, offset + REFERENCE_PRICE_OFFSET);
    }

    /**
     * Cumulative Buy interest at the Indicative Price.
     *
     * @return the value
     */
    public long buyContracts() {
        return Codec.getIntLE(buffer, offset + BUY_CONTRACTS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Cumulative Sell interest at the Indicative Price.
     *
     * @return the value
     */
    public long sellContracts() {
        return Codec.getIntLE(buffer, offset + SELL_CONTRACTS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * SNBBO Collared Volume Maximizing Imbalance Minimizing Price computed on combined Auction-Only and Continuous Book (if any).
     *
     * @return the raw integer, the value times ten to the power of INDICATIVE_PRICE_DECIMALS
     */
    public long indicativePrice() {
        return Codec.getLongLE(buffer, offset + INDICATIVE_PRICE_OFFSET);
    }

    /**
     * Not used for complex series. Will contain zero value.
     *
     * @return the raw integer, the value times ten to the power of AUCTION_ONLY_PRICE_DECIMALS
     */
    public long auctionOnlyPrice() {
        return Codec.getLongLE(buffer, offset + AUCTION_ONLY_PRICE_OFFSET);
    }

    /**
     * Not used for Complex series. Will contain zero value.
     *
     * @return the character
     */
    public char openingCondition() {
        return (char) (buffer.getByte(offset + OPENING_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Not used for Complex series. Will contain zero value.
     *
     * @return the raw integer, the value times ten to the power of COMPOSITE_MARKET_BID_PRICE_DECIMALS
     */
    public long compositeMarketBidPrice() {
        return Codec.getLongLE(buffer, offset + COMPOSITE_MARKET_BID_PRICE_OFFSET);
    }

    /**
     * Not used for complex series. Will contain zero value.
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
        builder.append(", complexInstrumentIdLong=").append(complexInstrumentIdLong());
        OptionsAuctionUpdateAuctionType optionsAuctionUpdateAuctionType = optionsAuctionUpdateAuctionType();
        if (optionsAuctionUpdateAuctionType == null) {
            builder.append(", optionsAuctionUpdateAuctionType=").append(optionsAuctionUpdateAuctionTypeRaw());
        }
        else {
            builder.append(", optionsAuctionUpdateAuctionType=").append(optionsAuctionUpdateAuctionType.name());
        }
        builder.append(", referencePrice=").append(Long.toUnsignedString(referencePrice()));
        builder.append(", buyContracts=").append(buyContracts());
        builder.append(", sellContracts=").append(sellContracts());
        builder.append(", indicativePrice=").append(indicativePrice());
        builder.append(", auctionOnlyPrice=").append(auctionOnlyPrice());
        builder.append(", openingCondition=").append(openingCondition());
        builder.append(", compositeMarketBidPrice=").append(compositeMarketBidPrice());
        builder.append(", compositeMarketOfferPrice=").append(compositeMarketOfferPrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
