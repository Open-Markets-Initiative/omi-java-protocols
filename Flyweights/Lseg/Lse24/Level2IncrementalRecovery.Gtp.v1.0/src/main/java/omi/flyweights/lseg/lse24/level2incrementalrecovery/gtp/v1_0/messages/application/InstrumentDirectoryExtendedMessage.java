package omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v1_0.messages.application;

import omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v1_0.enums.ClearingType;
import omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v1_0.enums.SecurityType;
import omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v1_0.enums.SourceVenue;
import omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v1_0.types.Codec;
import omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v1_0.types.Flyweight;
import omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v1_0.types.Message;
import omi.flyweights.lseg.lse24.level2incrementalrecovery.gtp.v1_0.types.TextView;

/**
 * Represents the InstrumentDirectoryExtendedMessage message from the Level2IncrementalRecovery protocol.
 *
 * <p>
 * Used to disseminate reference data information of equity instruments.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InstrumentDirectoryExtendedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Instrument Directory Extended Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 310;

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
     * Where {@link #sedol()} starts, from the message's start.
     */
    public static final int SEDOL_OFFSET = 28;

    /**
     * Where {@link #allowedBookTypes()} starts, from the message's start.
     */
    public static final int ALLOWED_BOOK_TYPES_OFFSET = 36;

    /**
     * Where {@link #sourceVenue()} starts, from the message's start.
     */
    public static final int SOURCE_VENUE_OFFSET = 37;

    /**
     * Where {@link #venueInstrumentId()} starts, from the message's start.
     */
    public static final int VENUE_INSTRUMENT_ID_OFFSET = 39;

    /**
     * Where {@link #segment()} starts, from the message's start.
     */
    public static final int SEGMENT_OFFSET = 50;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 56;

    /**
     * Where {@link #tickId()} starts, from the message's start.
     */
    public static final int TICK_ID_OFFSET = 59;

    /**
     * Where {@link #previousDaysClosingPrice()} starts, from the message's start.
     */
    public static final int PREVIOUS_DAYS_CLOSING_PRICE_OFFSET = 61;

    /**
     * The decimal places of {@link #previousDaysClosingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PREVIOUS_DAYS_CLOSING_PRICE_DECIMALS = 8;

    /**
     * Where {@link #dynamicCircuitBreakerTolerances()} starts, from the message's start.
     */
    public static final int DYNAMIC_CIRCUIT_BREAKER_TOLERANCES_OFFSET = 77;

    /**
     * The decimal places of {@link #dynamicCircuitBreakerTolerances()}: its raw integer is the value times ten to this power.
     */
    public static final int DYNAMIC_CIRCUIT_BREAKER_TOLERANCES_DECIMALS = 8;

    /**
     * Where {@link #staticCircuitBreakerTolerances()} starts, from the message's start.
     */
    public static final int STATIC_CIRCUIT_BREAKER_TOLERANCES_OFFSET = 85;

    /**
     * The decimal places of {@link #staticCircuitBreakerTolerances()}: its raw integer is the value times ten to this power.
     */
    public static final int STATIC_CIRCUIT_BREAKER_TOLERANCES_DECIMALS = 8;

    /**
     * Where {@link #expirationDate()} starts, from the message's start.
     */
    public static final int EXPIRATION_DATE_OFFSET = 95;

    /**
     * Where {@link #listingStartDate()} starts, from the message's start.
     */
    public static final int LISTING_START_DATE_OFFSET = 103;

    /**
     * Where {@link #listingEndDate()} starts, from the message's start.
     */
    public static final int LISTING_END_DATE_OFFSET = 111;

    /**
     * Where {@link #minimumLotMinimumExecutionSize()} starts, from the message's start.
     */
    public static final int MINIMUM_LOT_MINIMUM_EXECUTION_SIZE_OFFSET = 119;

    /**
     * The decimal places of {@link #minimumLotMinimumExecutionSize()}: its raw integer is the value times ten to this power.
     */
    public static final int MINIMUM_LOT_MINIMUM_EXECUTION_SIZE_DECIMALS = 8;

    /**
     * Where {@link #lastPriceInPrecedingSession()} starts, from the message's start.
     */
    public static final int LAST_PRICE_IN_PRECEDING_SESSION_OFFSET = 127;

    /**
     * The decimal places of {@link #lastPriceInPrecedingSession()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PRICE_IN_PRECEDING_SESSION_DECIMALS = 8;

    /**
     * Where {@link #lastPriceInPrecedingSessionDate()} starts, from the message's start.
     */
    public static final int LAST_PRICE_IN_PRECEDING_SESSION_DATE_OFFSET = 135;

    /**
     * Where {@link #exMarkerCode()} starts, from the message's start.
     */
    public static final int EX_MARKER_CODE_OFFSET = 160;

    /**
     * Where {@link #securityType()} starts, from the message's start.
     */
    public static final int SECURITY_TYPE_OFFSET = 162;

    /**
     * Where {@link #countryOfRegister()} starts, from the message's start.
     */
    public static final int COUNTRY_OF_REGISTER_OFFSET = 163;

    /**
     * Where {@link #exchangeMarketSize()} starts, from the message's start.
     */
    public static final int EXCHANGE_MARKET_SIZE_OFFSET = 166;

    /**
     * Where {@link #minimumPeakSizeMultiplier()} starts, from the message's start.
     */
    public static final int MINIMUM_PEAK_SIZE_MULTIPLIER_OFFSET = 174;

    /**
     * The decimal places of {@link #minimumPeakSizeMultiplier()}: its raw integer is the value times ten to this power.
     */
    public static final int MINIMUM_PEAK_SIZE_MULTIPLIER_DECIMALS = 8;

    /**
     * Where {@link #securityMaximumSpread()} starts, from the message's start.
     */
    public static final int SECURITY_MAXIMUM_SPREAD_OFFSET = 182;

    /**
     * The decimal places of {@link #securityMaximumSpread()}: its raw integer is the value times ten to this power.
     */
    public static final int SECURITY_MAXIMUM_SPREAD_DECIMALS = 8;

    /**
     * Where {@link #clearingType()} starts, from the message's start.
     */
    public static final int CLEARING_TYPE_OFFSET = 190;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 191;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #securityExchange()} starts, from the message's start.
     */
    public static final int SECURITY_EXCHANGE_OFFSET = 199;

    /**
     * Where {@link #partitionId()} starts, from the message's start.
     */
    public static final int PARTITION_ID_OFFSET = 239;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 262;

    /**
     * Where {@link #description()} starts, from the message's start.
     */
    public static final int DESCRIPTION_OFFSET = 270;

    private final TextView isinView = new TextView(12, (byte) ' ', false, true);

    private final TextView sedolView = new TextView(8, (byte) ' ', false, true);

    private final TextView venueInstrumentIdView = new TextView(11, (byte) ' ', false, true);

    private final TextView segmentView = new TextView(6, (byte) ' ', false, true);

    private final TextView currencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView tickIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView exMarkerCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView countryOfRegisterView = new TextView(3, (byte) ' ', false, true);

    private final TextView securityExchangeView = new TextView(11, (byte) ' ', false, true);

    private final TextView symbolView = new TextView(8, (byte) ' ', false, true);

    private final TextView descriptionView = new TextView(40, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InstrumentDirectoryExtendedMessage() {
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
     * ISIN code of the instrument.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isin() {
        return isinView.wrap(buffer, offset + ISIN_OFFSET);
    }

    /**
     * SEDOL code of the instrument.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sedol() {
        return sedolView.wrap(buffer, offset + SEDOL_OFFSET);
    }

    /**
     * SEDOL code of the instrument.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long sedolRaw() {
        return Codec.getLongBE(buffer, offset + SEDOL_OFFSET);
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
     * Reserved
     *
     * @return bit 0 of {@link #allowedBookTypes()}
     */
    public boolean allowedBookTypesUnused1() {
        return (allowedBookTypes() & 1L) != 0L;
    }

    /**
     * Firm Quote Book
     *
     * @return bit 1 of {@link #allowedBookTypes()}
     */
    public boolean allowedBookTypesIndicativeNonExecutableQuoteBook() {
        return ((allowedBookTypes() >>> 1) & 1L) != 0L;
    }

    /**
     * Off-book
     *
     * @return bit 2 of {@link #allowedBookTypes()}
     */
    public boolean allowedBookTypesOffBook() {
        return ((allowedBookTypes() >>> 2) & 1L) != 0L;
    }

    /**
     * Electronic Order Book
     *
     * @return bit 3 of {@link #allowedBookTypes()}
     */
    public boolean allowedBookTypesElectronicOrderBook() {
        return ((allowedBookTypes() >>> 3) & 1L) != 0L;
    }

    /**
     * Private RFQ
     *
     * @return bit 4 of {@link #allowedBookTypes()}
     */
    public boolean allowedBookTypesPrivateRfq() {
        return ((allowedBookTypes() >>> 4) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 5 through 7 of {@link #allowedBookTypes()}
     */
    public int allowedBookTypesUnused3() {
        return (int) ((allowedBookTypes() >>> 5) & 0x7L);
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
     * Segment the instrument is assigned to.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView segment() {
        return segmentView.wrap(buffer, offset + SEGMENT_OFFSET);
    }

    /**
     * Segment the instrument is assigned to.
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
     * Currency code as per ISO 4217.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency() {
        return currencyView.wrap(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Currency code as per ISO 4217.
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
     * The tick structure applicable for the instrument.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tickId() {
        return tickIdView.wrap(buffer, offset + TICK_ID_OFFSET);
    }

    /**
     * The tick structure applicable for the instrument.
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
     * Closing price reported for the previous trading day.
     *
     * @return the raw integer, the value times ten to the power of PREVIOUS_DAYS_CLOSING_PRICE_DECIMALS
     */
    public long previousDaysClosingPrice() {
        return Codec.getSignMagnitudeLE(buffer, offset + PREVIOUS_DAYS_CLOSING_PRICE_OFFSET, 8);
    }

    /**
     * Dynamic Circuit Breaker Tolerance (%) of the instrument.
     *
     * @return the raw integer, the value times ten to the power of DYNAMIC_CIRCUIT_BREAKER_TOLERANCES_DECIMALS
     */
    public long dynamicCircuitBreakerTolerances() {
        return Codec.getSignMagnitudeLE(buffer, offset + DYNAMIC_CIRCUIT_BREAKER_TOLERANCES_OFFSET, 8);
    }

    /**
     * Static Circuit Breaker Tolerance (%) of the instrument.
     *
     * @return the raw integer, the value times ten to the power of STATIC_CIRCUIT_BREAKER_TOLERANCES_DECIMALS
     */
    public long staticCircuitBreakerTolerances() {
        return Codec.getSignMagnitudeLE(buffer, offset + STATIC_CIRCUIT_BREAKER_TOLERANCES_OFFSET, 8);
    }

    /**
     * Expiration date of the instrument.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long expirationDate() {
        return Codec.getClock(buffer, offset + EXPIRATION_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Listing start date of the instrument.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long listingStartDate() {
        return Codec.getClock(buffer, offset + LISTING_START_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Listing end date of the instrument.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long listingEndDate() {
        return Codec.getClock(buffer, offset + LISTING_END_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Indicates the minimum quantity/nominal value tradable on the market for a security.
     *
     * @return the raw integer, the value times ten to the power of MINIMUM_LOT_MINIMUM_EXECUTION_SIZE_DECIMALS
     */
    public long minimumLotMinimumExecutionSize() {
        return Codec.getLongLE(buffer, offset + MINIMUM_LOT_MINIMUM_EXECUTION_SIZE_OFFSET);
    }

    /**
     * Last execution price in a session prior to the current trading day.
     *
     * @return the raw integer, the value times ten to the power of LAST_PRICE_IN_PRECEDING_SESSION_DECIMALS
     */
    public long lastPriceInPrecedingSession() {
        return Codec.getSignMagnitudeLE(buffer, offset + LAST_PRICE_IN_PRECEDING_SESSION_OFFSET, 8);
    }

    /**
     * Last execution date in a session prior to current trading day.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long lastPriceInPrecedingSessionDate() {
        return Codec.getClock(buffer, offset + LAST_PRICE_IN_PRECEDING_SESSION_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * The value of an Ex-Marker pertaining to a tradable instrument.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView exMarkerCode() {
        return exMarkerCodeView.wrap(buffer, offset + EX_MARKER_CODE_OFFSET);
    }

    /**
     * The value of an Ex-Marker pertaining to a tradable instrument.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long exMarkerCodeRaw() {
        return (Codec.getShortBE(buffer, offset + EX_MARKER_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * Type of security.
     *
     * @return the value, or null when the protocol declares none for {@link #securityTypeRaw()}
     */
    public SecurityType securityType() {
        return SecurityType.get(securityTypeRaw());
    }

    /**
     * Type of security.
     *
     * @return the value as it was sent
     */
    public short securityTypeRaw() {
        return (short) (buffer.getByte(offset + SECURITY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Country of Register.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView countryOfRegister() {
        return countryOfRegisterView.wrap(buffer, offset + COUNTRY_OF_REGISTER_OFFSET);
    }

    /**
     * Country of Register.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long countryOfRegisterRaw() {
        return Codec.getUnsigned3BE(buffer, offset + COUNTRY_OF_REGISTER_OFFSET);
    }

    /**
     * The Exchange Market Size (EMS) is set to show the minimum size a market maker must quote in an individual security for all executable and non executable quotes.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long exchangeMarketSize() {
        return Codec.getLongLE(buffer, offset + EXCHANGE_MARKET_SIZE_OFFSET);
    }

    /**
     * Used to specify the minimum size of an iceberg peak for an instrument in conjunction with EMS.
     *
     * @return the raw integer, the value times ten to the power of MINIMUM_PEAK_SIZE_MULTIPLIER_DECIMALS
     */
    public long minimumPeakSizeMultiplier() {
        return Codec.getLongLE(buffer, offset + MINIMUM_PEAK_SIZE_MULTIPLIER_OFFSET);
    }

    /**
     * This field informs Participants of the maximum spread allowable for an instrument when submitting quote messages, calculated as a percentage of mid-price.
     *
     * @return the raw integer, the value times ten to the power of SECURITY_MAXIMUM_SPREAD_DECIMALS
     */
    public long securityMaximumSpread() {
        return Codec.getSignMagnitudeLE(buffer, offset + SECURITY_MAXIMUM_SPREAD_OFFSET, 8);
    }

    /**
     * Indicates the settlement mode of the security.
     *
     * @return the value, or null when the protocol declares none for {@link #clearingTypeRaw()}
     */
    public ClearingType clearingType() {
        return ClearingType.get(clearingTypeRaw());
    }

    /**
     * Indicates the settlement mode of the security.
     *
     * @return the value as it was sent
     */
    public short clearingTypeRaw() {
        return (short) (buffer.getByte(offset + CLEARING_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Strike Price (exercise price for warrants).
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getSignMagnitudeLE(buffer, offset + STRIKE_PRICE_OFFSET, 8);
    }

    /**
     * Not Applicable to LSE.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityExchange() {
        return securityExchangeView.wrap(buffer, offset + SECURITY_EXCHANGE_OFFSET);
    }

    /**
     * Trading System's partition in which the instrument is traded.
     *
     * @return the character
     */
    public char partitionId() {
        return (char) (buffer.getByte(offset + PARTITION_ID_OFFSET) & 0xFF);
    }

    /**
     * Symbol of the instrument.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Symbol of the instrument.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getLongBE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Description of the instrument.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView description() {
        return descriptionView.wrap(buffer, offset + DESCRIPTION_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", instrument=").append(Long.toUnsignedString(instrument()));
        builder.append(", isin=").append(isin());
        builder.append(", sedol=").append(sedol());
        builder.append(", allowedBookTypes=").append(allowedBookTypes());
        SourceVenue sourceVenue = sourceVenue();
        if (sourceVenue == null) {
            builder.append(", sourceVenue=").append(sourceVenueRaw());
        }
        else {
            builder.append(", sourceVenue=").append(sourceVenue.name());
        }
        builder.append(", venueInstrumentId=").append(venueInstrumentId());
        builder.append(", segment=").append(segment());
        builder.append(", currency=").append(currency());
        builder.append(", tickId=").append(tickId());
        builder.append(", previousDaysClosingPrice=").append(previousDaysClosingPrice());
        builder.append(", dynamicCircuitBreakerTolerances=").append(dynamicCircuitBreakerTolerances());
        builder.append(", staticCircuitBreakerTolerances=").append(staticCircuitBreakerTolerances());
        builder.append(", expirationDate=");
        Codec.appendText(builder, buffer, offset + EXPIRATION_DATE_OFFSET, 8);
        builder.append(", listingStartDate=");
        Codec.appendText(builder, buffer, offset + LISTING_START_DATE_OFFSET, 8);
        builder.append(", listingEndDate=");
        Codec.appendText(builder, buffer, offset + LISTING_END_DATE_OFFSET, 8);
        builder.append(", minimumLotMinimumExecutionSize=").append(Long.toUnsignedString(minimumLotMinimumExecutionSize()));
        builder.append(", lastPriceInPrecedingSession=").append(lastPriceInPrecedingSession());
        builder.append(", lastPriceInPrecedingSessionDate=");
        Codec.appendText(builder, buffer, offset + LAST_PRICE_IN_PRECEDING_SESSION_DATE_OFFSET, 8);
        builder.append(", exMarkerCode=").append(exMarkerCode());
        SecurityType securityType = securityType();
        if (securityType == null) {
            builder.append(", securityType=").append(securityTypeRaw());
        }
        else {
            builder.append(", securityType=").append(securityType.name());
        }
        builder.append(", countryOfRegister=").append(countryOfRegister());
        builder.append(", exchangeMarketSize=").append(Long.toUnsignedString(exchangeMarketSize()));
        builder.append(", minimumPeakSizeMultiplier=").append(Long.toUnsignedString(minimumPeakSizeMultiplier()));
        builder.append(", securityMaximumSpread=").append(securityMaximumSpread());
        ClearingType clearingType = clearingType();
        if (clearingType == null) {
            builder.append(", clearingType=").append(clearingTypeRaw());
        }
        else {
            builder.append(", clearingType=").append(clearingType.name());
        }
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", securityExchange=").append(securityExchange());
        builder.append(", partitionId=").append(partitionId());
        builder.append(", symbol=").append(symbol());
        builder.append(", description=").append(description());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
