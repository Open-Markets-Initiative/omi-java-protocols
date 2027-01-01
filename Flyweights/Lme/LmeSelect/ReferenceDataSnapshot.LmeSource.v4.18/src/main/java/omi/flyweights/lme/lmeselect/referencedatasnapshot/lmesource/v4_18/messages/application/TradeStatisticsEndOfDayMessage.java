package omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.messages.application;

import omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.types.Codec;
import omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.types.Flyweight;
import omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.types.Message;
import omi.flyweights.lme.lmeselect.referencedatasnapshot.lmesource.v4_18.types.TextView;

/**
 * Represents the TradeStatisticsEndOfDayMessage message from the ReferenceDataSnapshot protocol.
 *
 * <p>
 * Generated when the market moves to the Post-Trade session for instruments that have traded. LMEsource publishes the LMEselect Opening and Closing Prices, LMEselect Trading High and LMEselect Trading Low for all contracts that have traded during the day. Off book trades resulting from Cross Order execution are not used in the calculation.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeStatisticsEndOfDayMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Statistics End Of Day Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 50;

    /**
     * Where {@link #tradingVenue()} starts, from the message's start.
     */
    public static final int TRADING_VENUE_OFFSET = 0;

    /**
     * Where {@link #timeOfEvent()} starts, from the message's start.
     */
    public static final int TIME_OF_EVENT_OFFSET = 2;

    /**
     * Where {@link #tradableInstrumentId()} starts, from the message's start.
     */
    public static final int TRADABLE_INSTRUMENT_ID_OFFSET = 10;

    /**
     * Where {@link #openPrice()} starts, from the message's start.
     */
    public static final int OPEN_PRICE_OFFSET = 18;

    /**
     * The decimal places of {@link #openPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int OPEN_PRICE_DECIMALS = 6;

    /**
     * Where {@link #tradeHigh()} starts, from the message's start.
     */
    public static final int TRADE_HIGH_OFFSET = 26;

    /**
     * The decimal places of {@link #tradeHigh()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_HIGH_DECIMALS = 6;

    /**
     * Where {@link #tradeLow()} starts, from the message's start.
     */
    public static final int TRADE_LOW_OFFSET = 34;

    /**
     * The decimal places of {@link #tradeLow()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_LOW_DECIMALS = 6;

    /**
     * Where {@link #closingPrice()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_OFFSET = 42;

    /**
     * The decimal places of {@link #closingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CLOSING_PRICE_DECIMALS = 6;

    private final TextView tradingVenueView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeStatisticsEndOfDayMessage() {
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
     * Trading venue.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingVenue() {
        return tradingVenueView.wrap(buffer, offset + TRADING_VENUE_OFFSET);
    }

    /**
     * Trading venue.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradingVenueRaw() {
        return (Codec.getShortBE(buffer, offset + TRADING_VENUE_OFFSET) & 0xFFFFL);
    }

    /**
     * The time LMEselect computed or derived the designated price.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timeOfEvent() {
        return Codec.getLongLE(buffer, offset + TIME_OF_EVENT_OFFSET);
    }

    /**
     * The id of the security for which trades in this tradable instrument are held.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradableInstrumentId() {
        return Codec.getLongLE(buffer, offset + TRADABLE_INSTRUMENT_ID_OFFSET);
    }

    /**
     * Opening trade price for the current day, in implicit six decimal place format.
     *
     * @return the raw integer, the value times ten to the power of OPEN_PRICE_DECIMALS
     */
    public long openPrice() {
        return Codec.getLongLE(buffer, offset + OPEN_PRICE_OFFSET);
    }

    /**
     * Highest trade price for the current day, in implicit six decimal place format.
     *
     * @return the raw integer, the value times ten to the power of TRADE_HIGH_DECIMALS
     */
    public long tradeHigh() {
        return Codec.getLongLE(buffer, offset + TRADE_HIGH_OFFSET);
    }

    /**
     * Lowest trade price for the current day, in implicit six decimal place format.
     *
     * @return the raw integer, the value times ten to the power of TRADE_LOW_DECIMALS
     */
    public long tradeLow() {
        return Codec.getLongLE(buffer, offset + TRADE_LOW_OFFSET);
    }

    /**
     * Closing, final, trade price for the current day, in implicit six decimal place format.
     *
     * @return the raw integer, the value times ten to the power of CLOSING_PRICE_DECIMALS
     */
    public long closingPrice() {
        return Codec.getLongLE(buffer, offset + CLOSING_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tradingVenue=").append(tradingVenue());
        builder.append(", timeOfEvent=").append(timeOfEvent());
        builder.append(", tradableInstrumentId=").append(Long.toUnsignedString(tradableInstrumentId()));
        builder.append(", openPrice=").append(openPrice());
        builder.append(", tradeHigh=").append(tradeHigh());
        builder.append(", tradeLow=").append(tradeLow());
        builder.append(", closingPrice=").append(closingPrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
