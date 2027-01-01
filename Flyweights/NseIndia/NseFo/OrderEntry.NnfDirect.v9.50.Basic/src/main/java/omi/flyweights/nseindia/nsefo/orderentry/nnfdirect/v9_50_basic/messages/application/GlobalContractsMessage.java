package omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.messages.application;

import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.Codec;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.Flyweight;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.Message;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.TextView;

/**
 * Represents the GlobalContractsMessage message from the OrderEntry protocol.
 *
 * <p>
 * Carries the values of a global contract
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class GlobalContractsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Global Contracts Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 122;

    /**
     * Where {@link #token()} starts, from the message's start.
     */
    public static final int TOKEN_OFFSET = 0;

    /**
     * Where {@link #nseSymbol()} starts, from the message's start.
     */
    public static final int NSE_SYMBOL_OFFSET = 4;

    /**
     * Where {@link #instrumentName()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NAME_OFFSET = 20;

    /**
     * Where {@link #expDay()} starts, from the message's start.
     */
    public static final int EXP_DAY_OFFSET = 26;

    /**
     * Where {@link #expMonth()} starts, from the message's start.
     */
    public static final int EXP_MONTH_OFFSET = 28;

    /**
     * Where {@link #expYear()} starts, from the message's start.
     */
    public static final int EXP_YEAR_OFFSET = 30;

    /**
     * Where {@link #optionType()} starts, from the message's start.
     */
    public static final int OPTION_TYPE_OFFSET = 32;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 34;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 2;

    /**
     * Where {@link #bidPrice()} starts, from the message's start.
     */
    public static final int BID_PRICE_OFFSET = 38;

    /**
     * The decimal places of {@link #bidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_DECIMALS = 2;

    /**
     * Where {@link #askPrice()} starts, from the message's start.
     */
    public static final int ASK_PRICE_OFFSET = 42;

    /**
     * The decimal places of {@link #askPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PRICE_DECIMALS = 2;

    /**
     * Where {@link #bidSize()} starts, from the message's start.
     */
    public static final int BID_SIZE_OFFSET = 46;

    /**
     * Where {@link #askSize()} starts, from the message's start.
     */
    public static final int ASK_SIZE_OFFSET = 54;

    /**
     * Where {@link #open()} starts, from the message's start.
     */
    public static final int OPEN_OFFSET = 62;

    /**
     * Where {@link #high()} starts, from the message's start.
     */
    public static final int HIGH_OFFSET = 66;

    /**
     * Where {@link #low()} starts, from the message's start.
     */
    public static final int LOW_OFFSET = 70;

    /**
     * Where {@link #last()} starts, from the message's start.
     */
    public static final int LAST_OFFSET = 74;

    /**
     * Where {@link #close()} starts, from the message's start.
     */
    public static final int CLOSE_OFFSET = 78;

    /**
     * Where {@link #prevClose()} starts, from the message's start.
     */
    public static final int PREV_CLOSE_OFFSET = 82;

    /**
     * Where {@link #limitHigh()} starts, from the message's start.
     */
    public static final int LIMIT_HIGH_OFFSET = 86;

    /**
     * The decimal places of {@link #limitHigh()}: its raw integer is the value times ten to this power.
     */
    public static final int LIMIT_HIGH_DECIMALS = 2;

    /**
     * Where {@link #limitLow()} starts, from the message's start.
     */
    public static final int LIMIT_LOW_OFFSET = 90;

    /**
     * The decimal places of {@link #limitLow()}: its raw integer is the value times ten to this power.
     */
    public static final int LIMIT_LOW_DECIMALS = 2;

    /**
     * Where {@link #totalTrades()} starts, from the message's start.
     */
    public static final int TOTAL_TRADES_OFFSET = 94;

    /**
     * Where {@link #openInterestDouble()} starts, from the message's start.
     */
    public static final int OPEN_INTEREST_DOUBLE_OFFSET = 102;

    private final TextView nseSymbolView = new TextView(16, (byte) ' ', false, true);

    private final TextView instrumentNameView = new TextView(6, (byte) ' ', false, true);

    private final TextView optionTypeView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public GlobalContractsMessage() {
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
     * Token number of the contract
     *
     * @return the value
     */
    public int token() {
        return Codec.getIntBE(buffer, offset + TOKEN_OFFSET);
    }

    /**
     * Nse symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView nseSymbol() {
        return nseSymbolView.wrap(buffer, offset + NSE_SYMBOL_OFFSET);
    }

    /**
     * Instrument the contract belongs to
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentName() {
        return instrumentNameView.wrap(buffer, offset + INSTRUMENT_NAME_OFFSET);
    }

    /**
     * Instrument the contract belongs to
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentNameRaw() {
        return Codec.getUnsigned6BE(buffer, offset + INSTRUMENT_NAME_OFFSET);
    }

    /**
     * Day the contract expires
     *
     * @return the value
     */
    public short expDay() {
        return Codec.getShortBE(buffer, offset + EXP_DAY_OFFSET);
    }

    /**
     * Month the contract expires
     *
     * @return the value
     */
    public short expMonth() {
        return Codec.getShortBE(buffer, offset + EXP_MONTH_OFFSET);
    }

    /**
     * Year the contract expires
     *
     * @return the value
     */
    public short expYear() {
        return Codec.getShortBE(buffer, offset + EXP_YEAR_OFFSET);
    }

    /**
     * Whether the option is a call or a put
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView optionType() {
        return optionTypeView.wrap(buffer, offset + OPTION_TYPE_OFFSET);
    }

    /**
     * Whether the option is a call or a put
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long optionTypeRaw() {
        return (Codec.getShortBE(buffer, offset + OPTION_TYPE_OFFSET) & 0xFFFFL);
    }

    /**
     * Strike price of an option contract
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public int strikePrice() {
        return Codec.getIntBE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * Best bid price
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_DECIMALS
     */
    public int bidPrice() {
        return Codec.getIntBE(buffer, offset + BID_PRICE_OFFSET);
    }

    /**
     * Best ask price
     *
     * @return the raw integer, the value times ten to the power of ASK_PRICE_DECIMALS
     */
    public int askPrice() {
        return Codec.getIntBE(buffer, offset + ASK_PRICE_OFFSET);
    }

    /**
     * Quantity at the best bid
     *
     * @return the whole number the double carries, or -1 when {@link #bidSizeRaw()} is no whole number from 0 to 2^53
     */
    public long bidSize() {
        double carried = bidSizeRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Quantity at the best bid
     *
     * @return the double as it was sent
     */
    public double bidSizeRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + BID_SIZE_OFFSET));
    }

    /**
     * Quantity at the best ask
     *
     * @return the whole number the double carries, or -1 when {@link #askSizeRaw()} is no whole number from 0 to 2^53
     */
    public long askSize() {
        double carried = askSizeRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Quantity at the best ask
     *
     * @return the double as it was sent
     */
    public double askSizeRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + ASK_SIZE_OFFSET));
    }

    /**
     * Opening value
     *
     * @return the value
     */
    public int open() {
        return Codec.getIntBE(buffer, offset + OPEN_OFFSET);
    }

    /**
     * Highest index
     *
     * @return the value
     */
    public int high() {
        return Codec.getIntBE(buffer, offset + HIGH_OFFSET);
    }

    /**
     * Lowest index
     *
     * @return the value
     */
    public int low() {
        return Codec.getIntBE(buffer, offset + LOW_OFFSET);
    }

    /**
     * Last value
     *
     * @return the value
     */
    public int last() {
        return Codec.getIntBE(buffer, offset + LAST_OFFSET);
    }

    /**
     * Closing value
     *
     * @return the value
     */
    public int close() {
        return Codec.getIntBE(buffer, offset + CLOSE_OFFSET);
    }

    /**
     * Previous closing value
     *
     * @return the value
     */
    public int prevClose() {
        return Codec.getIntBE(buffer, offset + PREV_CLOSE_OFFSET);
    }

    /**
     * Upper price limit
     *
     * @return the raw integer, the value times ten to the power of LIMIT_HIGH_DECIMALS
     */
    public int limitHigh() {
        return Codec.getIntBE(buffer, offset + LIMIT_HIGH_OFFSET);
    }

    /**
     * Lower price limit
     *
     * @return the raw integer, the value times ten to the power of LIMIT_LOW_DECIMALS
     */
    public int limitLow() {
        return Codec.getIntBE(buffer, offset + LIMIT_LOW_OFFSET);
    }

    /**
     * Total number of trades
     *
     * @return the whole number the double carries, or -1 when {@link #totalTradesRaw()} is no whole number from 0 to 2^53
     */
    public long totalTrades() {
        double carried = totalTradesRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Total number of trades
     *
     * @return the double as it was sent
     */
    public double totalTradesRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + TOTAL_TRADES_OFFSET));
    }

    /**
     * Open interest
     *
     * @return the whole number the double carries, or -1 when {@link #openInterestDoubleRaw()} is no whole number from 0 to 2^53
     */
    public long openInterestDouble() {
        double carried = openInterestDoubleRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Open interest
     *
     * @return the double as it was sent
     */
    public double openInterestDoubleRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + OPEN_INTEREST_DOUBLE_OFFSET));
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("token=").append(token());
        builder.append(", nseSymbol=").append(nseSymbol());
        builder.append(", instrumentName=").append(instrumentName());
        builder.append(", expDay=").append(expDay());
        builder.append(", expMonth=").append(expMonth());
        builder.append(", expYear=").append(expYear());
        builder.append(", optionType=").append(optionType());
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", bidPrice=").append(bidPrice());
        builder.append(", askPrice=").append(askPrice());
        long bidSize = bidSize();
        if (bidSize < 0) {
            builder.append(", bidSize=").append(bidSizeRaw());
        }
        else {
            builder.append(", bidSize=").append(bidSize);
        }
        long askSize = askSize();
        if (askSize < 0) {
            builder.append(", askSize=").append(askSizeRaw());
        }
        else {
            builder.append(", askSize=").append(askSize);
        }
        builder.append(", open=").append(open());
        builder.append(", high=").append(high());
        builder.append(", low=").append(low());
        builder.append(", last=").append(last());
        builder.append(", close=").append(close());
        builder.append(", prevClose=").append(prevClose());
        builder.append(", limitHigh=").append(limitHigh());
        builder.append(", limitLow=").append(limitLow());
        long totalTrades = totalTrades();
        if (totalTrades < 0) {
            builder.append(", totalTrades=").append(totalTradesRaw());
        }
        else {
            builder.append(", totalTrades=").append(totalTrades);
        }
        long openInterestDouble = openInterestDouble();
        if (openInterestDouble < 0) {
            builder.append(", openInterestDouble=").append(openInterestDoubleRaw());
        }
        else {
            builder.append(", openInterestDouble=").append(openInterestDouble);
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
