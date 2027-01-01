package omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_2.groups;

import omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_2.enums.AskPriceFractionIndicator;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_2.enums.AskPriceSign;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_2.enums.BidPriceFractionIndicator;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_2.enums.LevelOfMarketDepth;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_2.types.Codec;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_2.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Complex Market Depth Level.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class ComplexMarketDepthLevelEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 31;

    /**
     * Where {@link #levelOfMarketDepth()} starts, from the entry's start.
     */
    public static final int LEVEL_OF_MARKET_DEPTH_OFFSET = 0;

    /**
     * Where {@link #bidPriceSign()} starts, from the entry's start.
     */
    public static final int BID_PRICE_SIGN_OFFSET = 1;

    /**
     * Where {@link #bidPriceQuoteNumeric()} starts, from the entry's start.
     */
    public static final int BID_PRICE_QUOTE_NUMERIC_OFFSET = 2;

    /**
     * Where {@link #bidPriceFractionIndicator()} starts, from the entry's start.
     */
    public static final int BID_PRICE_FRACTION_INDICATOR_OFFSET = 8;

    /**
     * Where {@link #bidSize()} starts, from the entry's start.
     */
    public static final int BID_SIZE_OFFSET = 9;

    /**
     * The codes the last character of {@link #bidSize()} may be, each raising the digits before it by a power of ten.
     */
    public static final String BID_SIZE_CODES = "CDEFGHIJ";

    /**
     * The power of ten each of BID_SIZE_CODES raises the digits before it by.
     */
    private static final long[] BID_SIZE_SCALES = {100L, 1000L, 10000L, 100000L, 1000000L, 10000000L, 100000000L, 1000000000L};

    /**
     * Where {@link #numberOfBidOrders()} starts, from the entry's start.
     */
    public static final int NUMBER_OF_BID_ORDERS_OFFSET = 14;

    /**
     * The codes the last character of {@link #numberOfBidOrders()} may be, each raising the digits before it by a power of ten.
     */
    public static final String NUMBER_OF_BID_ORDERS_CODES = "CDEFGHIJ";

    /**
     * The power of ten each of NUMBER_OF_BID_ORDERS_CODES raises the digits before it by.
     */
    private static final long[] NUMBER_OF_BID_ORDERS_SCALES = {100L, 1000L, 10000L, 100000L, 1000000L, 10000000L, 100000000L, 1000000000L};

    /**
     * Where {@link #askPriceSign()} starts, from the entry's start.
     */
    public static final int ASK_PRICE_SIGN_OFFSET = 16;

    /**
     * Where {@link #askPriceQuoteNumeric()} starts, from the entry's start.
     */
    public static final int ASK_PRICE_QUOTE_NUMERIC_OFFSET = 17;

    /**
     * Where {@link #askPriceFractionIndicator()} starts, from the entry's start.
     */
    public static final int ASK_PRICE_FRACTION_INDICATOR_OFFSET = 23;

    /**
     * Where {@link #askSize()} starts, from the entry's start.
     */
    public static final int ASK_SIZE_OFFSET = 24;

    /**
     * The codes the last character of {@link #askSize()} may be, each raising the digits before it by a power of ten.
     */
    public static final String ASK_SIZE_CODES = "CDEFGHIJ";

    /**
     * The power of ten each of ASK_SIZE_CODES raises the digits before it by.
     */
    private static final long[] ASK_SIZE_SCALES = {100L, 1000L, 10000L, 100000L, 1000000L, 10000000L, 100000000L, 1000000000L};

    /**
     * Where {@link #numberOfAskOrders()} starts, from the entry's start.
     */
    public static final int NUMBER_OF_ASK_ORDERS_OFFSET = 29;

    /**
     * The codes the last character of {@link #numberOfAskOrders()} may be, each raising the digits before it by a power of ten.
     */
    public static final String NUMBER_OF_ASK_ORDERS_CODES = "CDEFGHIJ";

    /**
     * The power of ten each of NUMBER_OF_ASK_ORDERS_CODES raises the digits before it by.
     */
    private static final long[] NUMBER_OF_ASK_ORDERS_SCALES = {100L, 1000L, 10000L, 100000L, 1000000L, 10000000L, 100000000L, 1000000000L};

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public ComplexMarketDepthLevelEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * Level of market depth
     *
     * @return the value, or null when the protocol declares none for {@link #levelOfMarketDepthRaw()}
     */
    public LevelOfMarketDepth levelOfMarketDepth() {
        return LevelOfMarketDepth.get(levelOfMarketDepthRaw());
    }

    /**
     * Level of market depth
     *
     * @return the value as it was sent
     */
    public char levelOfMarketDepthRaw() {
        return (char) (buffer.getByte(offset + LEVEL_OF_MARKET_DEPTH_OFFSET) & 0xFF);
    }

    /**
     * For Bid Price field
     *
     * @return the character
     */
    public char bidPriceSign() {
        return (char) (buffer.getByte(offset + BID_PRICE_SIGN_OFFSET) & 0xFF);
    }

    /**
     * Bid price for the option series
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidPriceQuoteNumeric() {
        return Codec.getDigits(buffer, offset + BID_PRICE_QUOTE_NUMERIC_OFFSET, 6);
    }

    /**
     * Defines number of decimal places or fraction positions
     *
     * @return the value, or null when the protocol declares none for {@link #bidPriceFractionIndicatorRaw()}
     */
    public BidPriceFractionIndicator bidPriceFractionIndicator() {
        return BidPriceFractionIndicator.get(bidPriceFractionIndicatorRaw());
    }

    /**
     * Defines number of decimal places or fraction positions
     *
     * @return the value as it was sent
     */
    public char bidPriceFractionIndicatorRaw() {
        return (char) (buffer.getByte(offset + BID_PRICE_FRACTION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Number of option contracts represented by the Bid Price
     *
     * @return the number the characters spell, raised by the power of ten a code ending them states, or -1 when they are blank, not digits, or end in no code
     */
    public long bidSize() {
        return Codec.getIndicated(buffer, offset + BID_SIZE_OFFSET, 5, BID_SIZE_CODES, BID_SIZE_SCALES);
    }

    /**
     * Number of bid orders, present at a given moment, in the order book
     *
     * @return the number the characters spell, raised by the power of ten a code ending them states, or -1 when they are blank, not digits, or end in no code
     */
    public long numberOfBidOrders() {
        return Codec.getIndicated(buffer, offset + NUMBER_OF_BID_ORDERS_OFFSET, 2, NUMBER_OF_BID_ORDERS_CODES, NUMBER_OF_BID_ORDERS_SCALES);
    }

    /**
     * For Ask Price field
     *
     * @return the value, or null when the protocol declares none for {@link #askPriceSignRaw()}
     */
    public AskPriceSign askPriceSign() {
        return AskPriceSign.get(askPriceSignRaw());
    }

    /**
     * For Ask Price field
     *
     * @return the value as it was sent
     */
    public char askPriceSignRaw() {
        return (char) (buffer.getByte(offset + ASK_PRICE_SIGN_OFFSET) & 0xFF);
    }

    /**
     * Ask price for the option series
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askPriceQuoteNumeric() {
        return Codec.getDigits(buffer, offset + ASK_PRICE_QUOTE_NUMERIC_OFFSET, 6);
    }

    /**
     * Defines number of decimal places or fraction positions.
     *
     * @return the value, or null when the protocol declares none for {@link #askPriceFractionIndicatorRaw()}
     */
    public AskPriceFractionIndicator askPriceFractionIndicator() {
        return AskPriceFractionIndicator.get(askPriceFractionIndicatorRaw());
    }

    /**
     * Defines number of decimal places or fraction positions.
     *
     * @return the value as it was sent
     */
    public char askPriceFractionIndicatorRaw() {
        return (char) (buffer.getByte(offset + ASK_PRICE_FRACTION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Number of option contracts represented by the Ask Price
     *
     * @return the number the characters spell, raised by the power of ten a code ending them states, or -1 when they are blank, not digits, or end in no code
     */
    public long askSize() {
        return Codec.getIndicated(buffer, offset + ASK_SIZE_OFFSET, 5, ASK_SIZE_CODES, ASK_SIZE_SCALES);
    }

    /**
     * Number of Ask Orders, present at a given moment, in the order book
     *
     * @return the number the characters spell, raised by the power of ten a code ending them states, or -1 when they are blank, not digits, or end in no code
     */
    public long numberOfAskOrders() {
        return Codec.getIndicated(buffer, offset + NUMBER_OF_ASK_ORDERS_OFFSET, 2, NUMBER_OF_ASK_ORDERS_CODES, NUMBER_OF_ASK_ORDERS_SCALES);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        LevelOfMarketDepth levelOfMarketDepth = levelOfMarketDepth();
        if (levelOfMarketDepth == null) {
            builder.append("levelOfMarketDepth=").append(levelOfMarketDepthRaw());
        }
        else {
            builder.append("levelOfMarketDepth=").append(levelOfMarketDepth.name());
        }
        builder.append(", bidPriceSign=").append(bidPriceSign());
        builder.append(", bidPriceQuoteNumeric=");
        Codec.appendText(builder, buffer, offset + BID_PRICE_QUOTE_NUMERIC_OFFSET, 6);
        BidPriceFractionIndicator bidPriceFractionIndicator = bidPriceFractionIndicator();
        if (bidPriceFractionIndicator == null) {
            builder.append(", bidPriceFractionIndicator=").append(bidPriceFractionIndicatorRaw());
        }
        else {
            builder.append(", bidPriceFractionIndicator=").append(bidPriceFractionIndicator.name());
        }
        builder.append(", bidSize=");
        Codec.appendText(builder, buffer, offset + BID_SIZE_OFFSET, 5);
        builder.append(", numberOfBidOrders=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_BID_ORDERS_OFFSET, 2);
        AskPriceSign askPriceSign = askPriceSign();
        if (askPriceSign == null) {
            builder.append(", askPriceSign=").append(askPriceSignRaw());
        }
        else {
            builder.append(", askPriceSign=").append(askPriceSign.name());
        }
        builder.append(", askPriceQuoteNumeric=");
        Codec.appendText(builder, buffer, offset + ASK_PRICE_QUOTE_NUMERIC_OFFSET, 6);
        AskPriceFractionIndicator askPriceFractionIndicator = askPriceFractionIndicator();
        if (askPriceFractionIndicator == null) {
            builder.append(", askPriceFractionIndicator=").append(askPriceFractionIndicatorRaw());
        }
        else {
            builder.append(", askPriceFractionIndicator=").append(askPriceFractionIndicator.name());
        }
        builder.append(", askSize=");
        Codec.appendText(builder, buffer, offset + ASK_SIZE_OFFSET, 5);
        builder.append(", numberOfAskOrders=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_ASK_ORDERS_OFFSET, 2);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
