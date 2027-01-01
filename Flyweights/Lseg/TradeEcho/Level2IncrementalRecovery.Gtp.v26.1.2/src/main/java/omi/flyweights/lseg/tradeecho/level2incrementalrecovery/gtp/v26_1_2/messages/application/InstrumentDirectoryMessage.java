package omi.flyweights.lseg.tradeecho.level2incrementalrecovery.gtp.v26_1_2.messages.application;

import omi.flyweights.lseg.tradeecho.level2incrementalrecovery.gtp.v26_1_2.enums.SourceVenue;
import omi.flyweights.lseg.tradeecho.level2incrementalrecovery.gtp.v26_1_2.types.Codec;
import omi.flyweights.lseg.tradeecho.level2incrementalrecovery.gtp.v26_1_2.types.Flyweight;
import omi.flyweights.lseg.tradeecho.level2incrementalrecovery.gtp.v26_1_2.types.Message;
import omi.flyweights.lseg.tradeecho.level2incrementalrecovery.gtp.v26_1_2.types.TextView;

/**
 * Represents the InstrumentDirectoryMessage message from the Level2IncrementalRecovery protocol.
 *
 * <p>
 * Used to disseminate a limited set of data for all configured instrument types on the real-time channels
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InstrumentDirectoryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Instrument Directory Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 138;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #instrument()} starts, from the message's start.
     */
    public static final int INSTRUMENT_OFFSET = 8;

    /**
     * Where {@link #isin()} starts, from the message's start.
     */
    public static final int ISIN_OFFSET = 16;

    /**
     * Where {@link #allowedBookTypes()} starts, from the message's start.
     */
    public static final int ALLOWED_BOOK_TYPES_OFFSET = 28;

    /**
     * Where {@link #sourceVenue()} starts, from the message's start.
     */
    public static final int SOURCE_VENUE_OFFSET = 29;

    /**
     * Where {@link #venueInstrumentId()} starts, from the message's start.
     */
    public static final int VENUE_INSTRUMENT_ID_OFFSET = 31;

    /**
     * Where {@link #tickId()} starts, from the message's start.
     */
    public static final int TICK_ID_OFFSET = 42;

    /**
     * Where {@link #priceBandTolerances()} starts, from the message's start.
     */
    public static final int PRICE_BAND_TOLERANCES_OFFSET = 44;

    /**
     * The decimal places of {@link #priceBandTolerances()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_BAND_TOLERANCES_DECIMALS = 8;

    /**
     * Where {@link #dynamicCircuitBreakerTolerances()} starts, from the message's start.
     */
    public static final int DYNAMIC_CIRCUIT_BREAKER_TOLERANCES_OFFSET = 52;

    /**
     * The decimal places of {@link #dynamicCircuitBreakerTolerances()}: its raw integer is the value times ten to this power.
     */
    public static final int DYNAMIC_CIRCUIT_BREAKER_TOLERANCES_DECIMALS = 8;

    /**
     * Where {@link #staticCircuitBreakerTolerances()} starts, from the message's start.
     */
    public static final int STATIC_CIRCUIT_BREAKER_TOLERANCES_OFFSET = 60;

    /**
     * The decimal places of {@link #staticCircuitBreakerTolerances()}: its raw integer is the value times ten to this power.
     */
    public static final int STATIC_CIRCUIT_BREAKER_TOLERANCES_DECIMALS = 8;

    /**
     * Where {@link #segment()} starts, from the message's start.
     */
    public static final int SEGMENT_OFFSET = 68;

    /**
     * Where {@link #securityExchange()} starts, from the message's start.
     */
    public static final int SECURITY_EXCHANGE_OFFSET = 86;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 97;

    /**
     * Where {@link #averageDailyTurnoverAdt()} starts, from the message's start.
     */
    public static final int AVERAGE_DAILY_TURNOVER_ADT_OFFSET = 105;

    /**
     * The decimal places of {@link #averageDailyTurnoverAdt()}: its raw integer is the value times ten to this power.
     */
    public static final int AVERAGE_DAILY_TURNOVER_ADT_DECIMALS = 4;

    private final TextView isinView = new TextView(12, (byte) ' ', false, true);

    private final TextView venueInstrumentIdView = new TextView(11, (byte) ' ', false, true);

    private final TextView tickIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView segmentView = new TextView(6, (byte) ' ', false, true);

    private final TextView securityExchangeView = new TextView(11, (byte) ' ', false, true);

    private final TextView currencyView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InstrumentDirectoryMessage() {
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
     * ISIN Code of an instrument.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isin() {
        return isinView.wrap(buffer, offset + ISIN_OFFSET);
    }

    /**
     * Defines the order-book types that are allowed for the instrument
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte allowedBookTypes() {
        return buffer.getByte(offset + ALLOWED_BOOK_TYPES_OFFSET);
    }

    /**
     * Reserved for future use
     *
     * @return bit 0 of {@link #allowedBookTypes()}
     */
    public boolean allowedBookTypesUnused1() {
        return (allowedBookTypes() & 1L) != 0L;
    }

    /**
     * SI Quote book trading is allowed for the instrument
     *
     * @return bit 1 of {@link #allowedBookTypes()}
     */
    public boolean allowedBookTypesSiQuoteBook() {
        return ((allowedBookTypes() >>> 1) & 1L) != 0L;
    }

    /**
     * Reserved for future use
     *
     * @return bits 2 through 7 of {@link #allowedBookTypes()}
     */
    public int allowedBookTypesUnused6() {
        return (int) ((allowedBookTypes() >>> 2) & 0x3FL);
    }

    /**
     * Venue from which market data is received for the instrument.
     *
     * @return the value, or null when the protocol declares none for {@link #sourceVenueRaw()}
     */
    public SourceVenue sourceVenue() {
        return SourceVenue.get(sourceVenueRaw());
    }

    /**
     * Venue from which market data is received for the instrument.
     *
     * @return the value as it was sent
     */
    public int sourceVenueRaw() {
        return Codec.getShortLE(buffer, offset + SOURCE_VENUE_OFFSET) & 0xFFFF;
    }

    /**
     * Instrument identifier used by the source venue.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView venueInstrumentId() {
        return venueInstrumentIdView.wrap(buffer, offset + VENUE_INSTRUMENT_ID_OFFSET);
    }

    /**
     * Not Applicable to TRADEcho
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tickId() {
        return tickIdView.wrap(buffer, offset + TICK_ID_OFFSET);
    }

    /**
     * Not Applicable to TRADEcho
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tickIdRaw() {
        return (Codec.getShortBE(buffer, offset + TICK_ID_OFFSET) & 0xFFFFL);
    }

    /**
     * Not Applicable to TRADEcho
     *
     * @return the raw integer, the value times ten to the power of PRICE_BAND_TOLERANCES_DECIMALS
     */
    public long priceBandTolerances() {
        return Codec.getSignMagnitudeLE(buffer, offset + PRICE_BAND_TOLERANCES_OFFSET, 8);
    }

    /**
     * Not Applicable to TRADEcho
     *
     * @return the raw integer, the value times ten to the power of DYNAMIC_CIRCUIT_BREAKER_TOLERANCES_DECIMALS
     */
    public long dynamicCircuitBreakerTolerances() {
        return Codec.getSignMagnitudeLE(buffer, offset + DYNAMIC_CIRCUIT_BREAKER_TOLERANCES_OFFSET, 8);
    }

    /**
     * Not Applicable to TRADEcho
     *
     * @return the raw integer, the value times ten to the power of STATIC_CIRCUIT_BREAKER_TOLERANCES_DECIMALS
     */
    public long staticCircuitBreakerTolerances() {
        return Codec.getSignMagnitudeLE(buffer, offset + STATIC_CIRCUIT_BREAKER_TOLERANCES_OFFSET, 8);
    }

    /**
     * Segment the instrument is assigned to. UVIN for the Non-XLON Instrument Universe, otherwise the XLON Instrument Universe segment code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView segment() {
        return segmentView.wrap(buffer, offset + SEGMENT_OFFSET);
    }

    /**
     * Segment the instrument is assigned to. UVIN for the Non-XLON Instrument Universe, otherwise the XLON Instrument Universe segment code.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long segmentRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SEGMENT_OFFSET);
    }

    /**
     * Not Applicable to TRADEcho
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityExchange() {
        return securityExchangeView.wrap(buffer, offset + SECURITY_EXCHANGE_OFFSET);
    }

    /**
     * Currency Code as per ISO 4217. For additional currencies supported refer to the Additional Field Values section of this document.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency() {
        return currencyView.wrap(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Currency Code as per ISO 4217. For additional currencies supported refer to the Additional Field Values section of this document.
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
     * Average Daily Turnover as reported by the Source Venue.
     *
     * @return the raw integer, the value times ten to the power of AVERAGE_DAILY_TURNOVER_ADT_DECIMALS
     */
    public long averageDailyTurnoverAdt() {
        return Codec.getSignMagnitudeLE(buffer, offset + AVERAGE_DAILY_TURNOVER_ADT_OFFSET, 8);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", instrument=").append(Long.toUnsignedString(instrument()));
        builder.append(", isin=").append(isin());
        builder.append(", allowedBookTypes=").append(allowedBookTypes());
        SourceVenue sourceVenue = sourceVenue();
        if (sourceVenue == null) {
            builder.append(", sourceVenue=").append(sourceVenueRaw());
        }
        else {
            builder.append(", sourceVenue=").append(sourceVenue.name());
        }
        builder.append(", venueInstrumentId=").append(venueInstrumentId());
        builder.append(", tickId=").append(tickId());
        builder.append(", priceBandTolerances=").append(priceBandTolerances());
        builder.append(", dynamicCircuitBreakerTolerances=").append(dynamicCircuitBreakerTolerances());
        builder.append(", staticCircuitBreakerTolerances=").append(staticCircuitBreakerTolerances());
        builder.append(", segment=").append(segment());
        builder.append(", securityExchange=").append(securityExchange());
        builder.append(", currency=").append(currency());
        builder.append(", averageDailyTurnoverAdt=").append(averageDailyTurnoverAdt());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
