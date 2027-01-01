package omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_34.messages.application;

import omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_34.types.Codec;
import omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_34.types.Flyweight;
import omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_34.types.Message;
import omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_34.types.TextView;

/**
 * Represents the TradeMessageUnknownSymbol message from the TcpDepthOfBook protocol.
 *
 * <p>
 * Cboe European Trade Reporting Facility only. Trades reported to Cboe on a symbol not currently known, identified by ISIN and currency.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeMessageUnknownSymbol extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Message Unknown Symbol";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 93;

    /**
     * Where {@link #sharesExtended()} starts, from the message's start.
     */
    public static final int SHARES_EXTENDED_OFFSET = 0;

    /**
     * Where {@link #symbolExtended()} starts, from the message's start.
     */
    public static final int SYMBOL_EXTENDED_OFFSET = 12;

    /**
     * Where {@link #priceLong()} starts, from the message's start.
     */
    public static final int PRICE_LONG_OFFSET = 24;

    /**
     * The decimal places of {@link #priceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_LONG_DECIMALS = 6;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 43;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 55;

    /**
     * Where {@link #tradeTime()} starts, from the message's start.
     */
    public static final int TRADE_TIME_OFFSET = 63;

    /**
     * Where {@link #executionVenue()} starts, from the message's start.
     */
    public static final int EXECUTION_VENUE_OFFSET = 71;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 75;

    /**
     * Where {@link #cboeTradeFlags()} starts, from the message's start.
     */
    public static final int CBOE_TRADE_FLAGS_OFFSET = 78;

    /**
     * Where {@link #extendedTradeFlags()} starts, from the message's start.
     */
    public static final int EXTENDED_TRADE_FLAGS_OFFSET = 79;

    private final TextView symbolExtendedView = new TextView(12, (byte) ' ', false, true);

    private final TextView tradeIdView = new TextView(12, (byte) '0', true, false);

    private final TextView executionVenueView = new TextView(4, (byte) ' ', false, true);

    private final TextView currencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView extendedTradeFlagsView = new TextView(14, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeMessageUnknownSymbol() {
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
     * Number of shares executed.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long sharesExtended() {
        return Codec.getDigits(buffer, offset + SHARES_EXTENDED_OFFSET, 12);
    }

    /**
     * Symbol in ISIN.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolExtended() {
        return symbolExtendedView.wrap(buffer, offset + SYMBOL_EXTENDED_OFFSET);
    }

    /**
     * Order price (long format).
     *
     * @return the raw integer, the value times ten to the power of PRICE_LONG_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long priceLong() {
        return Codec.getTextDecimal(buffer, offset + PRICE_LONG_OFFSET, 19, 6, false);
    }

    /**
     * Cboe generated identifier, unique for at least 7 calendar days.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeId() {
        return tradeIdView.wrap(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * Date the trade occurred, YYYYMMDD.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long tradeDate() {
        return Codec.getClock(buffer, offset + TRADE_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Milliseconds since midnight London time on Trade Date.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long tradeTime() {
        return Codec.getDigits(buffer, offset + TRADE_TIME_OFFSET, 8);
    }

    /**
     * MIC of the venue on which the trade executed (LISX/LISZ/XWAP/VWAP/SINT/XOFF...).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView executionVenue() {
        return executionVenueView.wrap(buffer, offset + EXECUTION_VENUE_OFFSET);
    }

    /**
     * MIC of the venue on which the trade executed (LISX/LISZ/XWAP/VWAP/SINT/XOFF...).
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long executionVenueRaw() {
        return (Codec.getIntBE(buffer, offset + EXECUTION_VENUE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Traded currency.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency() {
        return currencyView.wrap(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Traded currency.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Cboe trade timing / regulated entity flags.
     *
     * @return the character
     */
    public char cboeTradeFlags() {
        return (char) (buffer.getByte(offset + CBOE_TRADE_FLAGS_OFFSET) & 0xFF);
    }

    /**
     * Type flags based on the MMT standard.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView extendedTradeFlags() {
        return extendedTradeFlagsView.wrap(buffer, offset + EXTENDED_TRADE_FLAGS_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sharesExtended=");
        Codec.appendText(builder, buffer, offset + SHARES_EXTENDED_OFFSET, 12);
        builder.append(", symbolExtended=").append(symbolExtended());
        builder.append(", priceLong=");
        Codec.appendText(builder, buffer, offset + PRICE_LONG_OFFSET, 19);
        builder.append(", tradeId=").append(tradeId());
        builder.append(", tradeDate=");
        Codec.appendText(builder, buffer, offset + TRADE_DATE_OFFSET, 8);
        builder.append(", tradeTime=");
        Codec.appendText(builder, buffer, offset + TRADE_TIME_OFFSET, 8);
        builder.append(", executionVenue=").append(executionVenue());
        builder.append(", currency=").append(currency());
        builder.append(", cboeTradeFlags=").append(cboeTradeFlags());
        builder.append(", extendedTradeFlags=").append(extendedTradeFlags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
