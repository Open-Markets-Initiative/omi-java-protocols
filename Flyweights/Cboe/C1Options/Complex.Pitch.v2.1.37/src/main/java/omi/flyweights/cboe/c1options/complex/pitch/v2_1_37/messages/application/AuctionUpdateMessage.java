package omi.flyweights.cboe.c1options.complex.pitch.v2_1_37.messages.application;

import omi.flyweights.cboe.c1options.complex.pitch.v2_1_37.enums.AuctionOpeningType;
import omi.flyweights.cboe.c1options.complex.pitch.v2_1_37.types.Codec;
import omi.flyweights.cboe.c1options.complex.pitch.v2_1_37.types.Flyweight;
import omi.flyweights.cboe.c1options.complex.pitch.v2_1_37.types.Message;
import omi.flyweights.cboe.c1options.complex.pitch.v2_1_37.types.TextView;

/**
 * Represents the AuctionUpdateMessage message from the Complex protocol.
 *
 * <p>
 * Options Auction Update messages are used to disseminate price and size information during the Opening and Re-Opening (halt) process for complex instruments.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AuctionUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Auction Update Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 62;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #complexInstrumentId()} starts, from the message's start.
     */
    public static final int COMPLEX_INSTRUMENT_ID_OFFSET = 4;

    /**
     * Where {@link #auctionOpeningType()} starts, from the message's start.
     */
    public static final int AUCTION_OPENING_TYPE_OFFSET = 12;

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

    private final TextView complexInstrumentIdView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AuctionUpdateMessage() {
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
     * Complex Instrument Id right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView complexInstrumentId() {
        return complexInstrumentIdView.wrap(buffer, offset + COMPLEX_INSTRUMENT_ID_OFFSET);
    }

    /**
     * Complex Instrument Id right padded with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long complexInstrumentIdRaw() {
        return Codec.getLongBE(buffer, offset + COMPLEX_INSTRUMENT_ID_OFFSET);
    }

    /**
     * Auction Opening Type
     *
     * @return the value, or null when the protocol declares none for {@link #auctionOpeningTypeRaw()}
     */
    public AuctionOpeningType auctionOpeningType() {
        return AuctionOpeningType.get(auctionOpeningTypeRaw());
    }

    /**
     * Auction Opening Type
     *
     * @return the value as it was sent
     */
    public char auctionOpeningTypeRaw() {
        return (char) (buffer.getByte(offset + AUCTION_OPENING_TYPE_OFFSET) & 0xFF);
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
        builder.append(", complexInstrumentId=").append(complexInstrumentId());
        AuctionOpeningType auctionOpeningType = auctionOpeningType();
        if (auctionOpeningType == null) {
            builder.append(", auctionOpeningType=").append(auctionOpeningTypeRaw());
        }
        else {
            builder.append(", auctionOpeningType=").append(auctionOpeningType.name());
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
