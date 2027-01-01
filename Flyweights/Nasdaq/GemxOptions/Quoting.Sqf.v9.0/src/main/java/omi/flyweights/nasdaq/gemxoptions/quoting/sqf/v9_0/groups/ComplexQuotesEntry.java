package omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.groups;

import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.enums.ReentryIndicator;
import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.enums.StockLegShortSale;
import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.types.Codec;
import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Complex Quotes.
 *
 * <p>
 * Quotes of a Complex Quote Block
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class ComplexQuotesEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 34;

    /**
     * Where {@link #quoteId()} starts, from the entry's start.
     */
    public static final int QUOTE_ID_OFFSET = 0;

    /**
     * Where {@link #instrumentId()} starts, from the entry's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 8;

    /**
     * Where {@link #bidPrice()} starts, from the entry's start.
     */
    public static final int BID_PRICE_OFFSET = 12;

    /**
     * The decimal places of {@link #bidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_DECIMALS = 4;

    /**
     * Where {@link #bidSize()} starts, from the entry's start.
     */
    public static final int BID_SIZE_OFFSET = 16;

    /**
     * Where {@link #askPrice()} starts, from the entry's start.
     */
    public static final int ASK_PRICE_OFFSET = 20;

    /**
     * The decimal places of {@link #askPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PRICE_DECIMALS = 4;

    /**
     * Where {@link #askSize()} starts, from the entry's start.
     */
    public static final int ASK_SIZE_OFFSET = 24;

    /**
     * Where {@link #reentryIndicator()} starts, from the entry's start.
     */
    public static final int REENTRY_INDICATOR_OFFSET = 28;

    /**
     * Where {@link #stockLegShortSale()} starts, from the entry's start.
     */
    public static final int STOCK_LEG_SHORT_SALE_OFFSET = 29;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public ComplexQuotesEntry() {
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
     * Firm defined quote identifier reported on clearing executions. Overrides the message identifier on clearing executions. Binary data type.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quoteId() {
        return Codec.getLongBE(buffer, offset + QUOTE_ID_OFFSET);
    }

    /**
     * Simple Instrument ID
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Bid price
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_DECIMALS
     */
    public int bidPrice() {
        return Codec.getIntBE(buffer, offset + BID_PRICE_OFFSET);
    }

    /**
     * Bid size
     *
     * @return the value
     */
    public long bidSize() {
        return Codec.getIntBE(buffer, offset + BID_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Ask price
     *
     * @return the raw integer, the value times ten to the power of ASK_PRICE_DECIMALS
     */
    public int askPrice() {
        return Codec.getIntBE(buffer, offset + ASK_PRICE_OFFSET);
    }

    /**
     * Ask size
     *
     * @return the value
     */
    public long askSize() {
        return Codec.getIntBE(buffer, offset + ASK_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * N=Normal, R=Re-entry
     *
     * @return the value, or null when the protocol declares none for {@link #reentryIndicatorRaw()}
     */
    public ReentryIndicator reentryIndicator() {
        return ReentryIndicator.get(reentryIndicatorRaw());
    }

    /**
     * N=Normal, R=Re-entry
     *
     * @return the value as it was sent
     */
    public char reentryIndicatorRaw() {
        return (char) (buffer.getByte(offset + REENTRY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * N=Not Applicable, H=Sell Short, E=Sell Short Exempt. If this is a quote for a stock combo StockLegShortSale may be set to H or E. In all other cases value N should be used
     *
     * @return the value, or null when the protocol declares none for {@link #stockLegShortSaleRaw()}
     */
    public StockLegShortSale stockLegShortSale() {
        return StockLegShortSale.get(stockLegShortSaleRaw());
    }

    /**
     * N=Not Applicable, H=Sell Short, E=Sell Short Exempt. If this is a quote for a stock combo StockLegShortSale may be set to H or E. In all other cases value N should be used
     *
     * @return the value as it was sent
     */
    public char stockLegShortSaleRaw() {
        return (char) (buffer.getByte(offset + STOCK_LEG_SHORT_SALE_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("quoteId=").append(Long.toUnsignedString(quoteId()));
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", bidPrice=").append(bidPrice());
        builder.append(", bidSize=").append(bidSize());
        builder.append(", askPrice=").append(askPrice());
        builder.append(", askSize=").append(askSize());
        ReentryIndicator reentryIndicator = reentryIndicator();
        if (reentryIndicator == null) {
            builder.append(", reentryIndicator=").append(reentryIndicatorRaw());
        }
        else {
            builder.append(", reentryIndicator=").append(reentryIndicator.name());
        }
        StockLegShortSale stockLegShortSale = stockLegShortSale();
        if (stockLegShortSale == null) {
            builder.append(", stockLegShortSale=").append(stockLegShortSaleRaw());
        }
        else {
            builder.append(", stockLegShortSale=").append(stockLegShortSale.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
