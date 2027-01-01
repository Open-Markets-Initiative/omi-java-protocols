package omi.flyweights.lseg.turquoise.recovery.gtp.v26_3.messages.application;

import omi.flyweights.lseg.turquoise.recovery.gtp.v26_3.enums.SourceVenue;
import omi.flyweights.lseg.turquoise.recovery.gtp.v26_3.types.Codec;
import omi.flyweights.lseg.turquoise.recovery.gtp.v26_3.types.Flyweight;
import omi.flyweights.lseg.turquoise.recovery.gtp.v26_3.types.Message;
import omi.flyweights.lseg.turquoise.recovery.gtp.v26_3.types.TextView;

/**
 * Represents the MifidIiOrderBookUpdateMessage message from the Recovery protocol.
 *
 * <p>
 * Aggregated order book price level update published on the MiFID II Pre Trade service
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MifidIiOrderBookUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mifid Ii Order Book Update Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 175;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #instrument()} starts, from the message's start.
     */
    public static final int INSTRUMENT_OFFSET = 8;

    /**
     * Where {@link #sourceVenue()} starts, from the message's start.
     */
    public static final int SOURCE_VENUE_OFFSET = 16;

    /**
     * Where {@link #levelIdentifier()} starts, from the message's start.
     */
    public static final int LEVEL_IDENTIFIER_OFFSET = 18;

    /**
     * Where {@link #updateDateAndTime()} starts, from the message's start.
     */
    public static final int UPDATE_DATE_AND_TIME_OFFSET = 19;

    /**
     * Where {@link #instrumentIdentificationCode()} starts, from the message's start.
     */
    public static final int INSTRUMENT_IDENTIFICATION_CODE_OFFSET = 49;

    /**
     * Where {@link #orderBookSide()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_SIDE_OFFSET = 61;

    /**
     * Where {@link #priceMiFidDecimal()} starts, from the message's start.
     */
    public static final int PRICE_MI_FID_DECIMAL_OFFSET = 65;

    /**
     * Where {@link #priceCurrency()} starts, from the message's start.
     */
    public static final int PRICE_CURRENCY_OFFSET = 85;

    /**
     * Where {@link #priceNotation()} starts, from the message's start.
     */
    public static final int PRICE_NOTATION_OFFSET = 88;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 92;

    /**
     * Where {@link #aggregatedNoOfOrdersAndQuotes()} starts, from the message's start.
     */
    public static final int AGGREGATED_NO_OF_ORDERS_AND_QUOTES_OFFSET = 112;

    /**
     * Where {@link #venue()} starts, from the message's start.
     */
    public static final int VENUE_OFFSET = 132;

    /**
     * Where {@link #tradingSystem()} starts, from the message's start.
     */
    public static final int TRADING_SYSTEM_OFFSET = 136;

    /**
     * Where {@link #tradingSystemPhase()} starts, from the message's start.
     */
    public static final int TRADING_SYSTEM_PHASE_OFFSET = 140;

    /**
     * Where {@link #publicationDateAndTime()} starts, from the message's start.
     */
    public static final int PUBLICATION_DATE_AND_TIME_OFFSET = 144;

    /**
     * Where {@link #orderBookUpdate()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_UPDATE_OFFSET = 174;

    private final TextView instrumentIdentificationCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView orderBookSideView = new TextView(4, (byte) ' ', false, true);

    private final TextView priceMiFidDecimalView = new TextView(20, (byte) ' ', false, true);

    private final TextView priceCurrencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView priceNotationView = new TextView(4, (byte) ' ', false, true);

    private final TextView quantityView = new TextView(20, (byte) ' ', false, true);

    private final TextView aggregatedNoOfOrdersAndQuotesView = new TextView(20, (byte) ' ', false, true);

    private final TextView venueView = new TextView(4, (byte) ' ', false, true);

    private final TextView tradingSystemView = new TextView(4, (byte) ' ', false, true);

    private final TextView tradingSystemPhaseView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MifidIiOrderBookUpdateMessage() {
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
     * Time the message was generated.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * GTP Instrument identifier if Request Level is 0. Blank if not.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long instrument() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_OFFSET);
    }

    /**
     * Mandatory field if Request Level = 1. Not considered for other Request Levels.
     *
     * @return the value, or null when the protocol declares none for {@link #sourceVenueRaw()}
     */
    public SourceVenue sourceVenue() {
        return SourceVenue.get(sourceVenueRaw());
    }

    /**
     * Mandatory field if Request Level = 1. Not considered for other Request Levels.
     *
     * @return the value as it was sent
     */
    public int sourceVenueRaw() {
        return Codec.getShortLE(buffer, offset + SOURCE_VENUE_OFFSET) & 0xFFFF;
    }

    /**
     * For continuous trading, position of the price point in the order book. For periodic auction, this will be set to the default value.
     *
     * @return the value
     */
    public short levelIdentifier() {
        return (short) (buffer.getByte(offset + LEVEL_IDENTIFIER_OFFSET) & 0xFF);
    }

    /**
     * For continuous trading, the date and time when the aggregated bid or offer price or volume was calculated following the receipt of an order for execution, cancellation, or modification into the trading system. For periodic auction, the date and time at which the price would best satisfy the trading algorithm.
     *
     * @return nanoseconds since 1970-01-01T00:00, the date and time read as though at UTC, or {@link Codec#NOT_SPELLED} when the characters are not a valid date and time or one outside the years 1677 to 2262 a long of nanoseconds reaches
     */
    public long updateDateAndTime() {
        return Codec.getClock(buffer, offset + UPDATE_DATE_AND_TIME_OFFSET, 30, "yyyy-oo-ddThh:ii:ss.fffffffffZ");
    }

    /**
     * Instrument identification number (ISIN code).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentIdentificationCode() {
        return instrumentIdentificationCodeView.wrap(buffer, offset + INSTRUMENT_IDENTIFICATION_CODE_OFFSET);
    }

    /**
     * For continuous trading, the side corresponding to the price level in the order book. For periodic auction trading system, this will be set to the default value.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderBookSide() {
        return orderBookSideView.wrap(buffer, offset + ORDER_BOOK_SIDE_OFFSET);
    }

    /**
     * For continuous trading, the side corresponding to the price level in the order book. For periodic auction trading system, this will be set to the default value.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long orderBookSideRaw() {
        return (Codec.getIntBE(buffer, offset + ORDER_BOOK_SIDE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * For continuous trading, a price of orders aggregated at a given price level. For periodic auctions, the price at which the auction trading system would best satisfy its trading algorithm. Will be set to 0 (zero) when the order book is cleared or the indicative auction price is reset.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView priceMiFidDecimal() {
        return priceMiFidDecimalView.wrap(buffer, offset + PRICE_MI_FID_DECIMAL_OFFSET);
    }

    /**
     * Major currency unit in which the price is expressed
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView priceCurrency() {
        return priceCurrencyView.wrap(buffer, offset + PRICE_CURRENCY_OFFSET);
    }

    /**
     * Major currency unit in which the price is expressed
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long priceCurrencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + PRICE_CURRENCY_OFFSET);
    }

    /**
     * Price Notation
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView priceNotation() {
        return priceNotationView.wrap(buffer, offset + PRICE_NOTATION_OFFSET);
    }

    /**
     * Price Notation
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long priceNotationRaw() {
        return (Codec.getIntBE(buffer, offset + PRICE_NOTATION_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * For continuous trading, number of units of the financial instruments aggregated on the price level. For periodic auction, the aggregated quantity attached to the price that would best satisfy the trading algorithm. Will be set to 0 (zero) when the order book is cleared or the indicative auction price is reset.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quantity() {
        return quantityView.wrap(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * For continuous trading, the number of orders aggregated at a given price level. For periodic auction and empty side during continuous trading, this will be set to 0 (zero)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView aggregatedNoOfOrdersAndQuotes() {
        return aggregatedNoOfOrdersAndQuotesView.wrap(buffer, offset + AGGREGATED_NO_OF_ORDERS_AND_QUOTES_OFFSET);
    }

    /**
     * Identification of the trading venue through the system of which orders are advertised. In accordance with ISO 10383 segment MIC or, where the segment MIC does not exist, the operating MIC
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView venue() {
        return venueView.wrap(buffer, offset + VENUE_OFFSET);
    }

    /**
     * Identification of the trading venue through the system of which orders are advertised. In accordance with ISO 10383 segment MIC or, where the segment MIC does not exist, the operating MIC
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long venueRaw() {
        return (Codec.getIntBE(buffer, offset + VENUE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Type of trading system where the transaction was executed.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingSystem() {
        return tradingSystemView.wrap(buffer, offset + TRADING_SYSTEM_OFFSET);
    }

    /**
     * Type of trading system where the transaction was executed.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradingSystemRaw() {
        return (Codec.getIntBE(buffer, offset + TRADING_SYSTEM_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Type of trading system phase where the order is advertised
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingSystemPhase() {
        return tradingSystemPhaseView.wrap(buffer, offset + TRADING_SYSTEM_PHASE_OFFSET);
    }

    /**
     * Type of trading system phase where the order is advertised
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tradingSystemPhaseRaw() {
        return (Codec.getIntBE(buffer, offset + TRADING_SYSTEM_PHASE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Date and time when the transaction was published.
     *
     * @return nanoseconds since 1970-01-01T00:00, the date and time read as though at UTC, or {@link Codec#NOT_SPELLED} when the characters are not a valid date and time or one outside the years 1677 to 2262 a long of nanoseconds reaches
     */
    public long publicationDateAndTime() {
        return Codec.getClock(buffer, offset + PUBLICATION_DATE_AND_TIME_OFFSET, 30, "yyyy-oo-ddThh:ii:ss.fffffffffZ");
    }

    /**
     * Position of the price level within the order book
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte orderBookUpdate() {
        return buffer.getByte(offset + ORDER_BOOK_UPDATE_OFFSET);
    }

    /**
     * Set if the current price level is the last level in the top five price points
     *
     * @return bit 0 of {@link #orderBookUpdate()}
     */
    public boolean orderBookUpdateLastPriceLevel() {
        return (orderBookUpdate() & 1L) != 0L;
    }

    /**
     * Unused
     *
     * @return bits 1 through 7 of {@link #orderBookUpdate()}
     */
    public int orderBookUpdateUnused() {
        return (int) ((orderBookUpdate() >>> 1) & 0x7FL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", instrument=").append(Long.toUnsignedString(instrument()));
        SourceVenue sourceVenue = sourceVenue();
        if (sourceVenue == null) {
            builder.append(", sourceVenue=").append(sourceVenueRaw());
        }
        else {
            builder.append(", sourceVenue=").append(sourceVenue.name());
        }
        builder.append(", levelIdentifier=").append(levelIdentifier());
        builder.append(", updateDateAndTime=");
        Codec.appendText(builder, buffer, offset + UPDATE_DATE_AND_TIME_OFFSET, 30);
        builder.append(", instrumentIdentificationCode=").append(instrumentIdentificationCode());
        builder.append(", orderBookSide=").append(orderBookSide());
        builder.append(", priceMiFidDecimal=").append(priceMiFidDecimal());
        builder.append(", priceCurrency=").append(priceCurrency());
        builder.append(", priceNotation=").append(priceNotation());
        builder.append(", quantity=").append(quantity());
        builder.append(", aggregatedNoOfOrdersAndQuotes=").append(aggregatedNoOfOrdersAndQuotes());
        builder.append(", venue=").append(venue());
        builder.append(", tradingSystem=").append(tradingSystem());
        builder.append(", tradingSystemPhase=").append(tradingSystemPhase());
        builder.append(", publicationDateAndTime=");
        Codec.appendText(builder, buffer, offset + PUBLICATION_DATE_AND_TIME_OFFSET, 30);
        builder.append(", orderBookUpdate=").append(orderBookUpdate());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
