package omi.flyweights.lseg.lse24.level2incrementalreplay.gtp.v1_0.messages.application;

import omi.flyweights.lseg.lse24.level2incrementalreplay.gtp.v1_0.enums.SourceVenue;
import omi.flyweights.lseg.lse24.level2incrementalreplay.gtp.v1_0.types.Codec;
import omi.flyweights.lseg.lse24.level2incrementalreplay.gtp.v1_0.types.Flyweight;
import omi.flyweights.lseg.lse24.level2incrementalreplay.gtp.v1_0.types.Message;

/**
 * Represents the StatisticsMessage message from the Level2IncrementalReplay protocol.
 *
 * <p>
 * Contains a set of statistics that are updated frequently, usually as a result of executions.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StatisticsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Statistics Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 74;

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
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 18;

    /**
     * The decimal places of {@link #volume()}: its raw integer is the value times ten to this power.
     */
    public static final int VOLUME_DECIMALS = 4;

    /**
     * Where {@link #volumeOnBookOnly()} starts, from the message's start.
     */
    public static final int VOLUME_ON_BOOK_ONLY_OFFSET = 26;

    /**
     * The decimal places of {@link #volumeOnBookOnly()}: its raw integer is the value times ten to this power.
     */
    public static final int VOLUME_ON_BOOK_ONLY_DECIMALS = 4;

    /**
     * Where {@link #vwap()} starts, from the message's start.
     */
    public static final int VWAP_OFFSET = 34;

    /**
     * The decimal places of {@link #vwap()}: its raw integer is the value times ten to this power.
     */
    public static final int VWAP_DECIMALS = 4;

    /**
     * Where {@link #vwapOnBookOnly()} starts, from the message's start.
     */
    public static final int VWAP_ON_BOOK_ONLY_OFFSET = 42;

    /**
     * The decimal places of {@link #vwapOnBookOnly()}: its raw integer is the value times ten to this power.
     */
    public static final int VWAP_ON_BOOK_ONLY_DECIMALS = 4;

    /**
     * Where {@link #numberOfTrades()} starts, from the message's start.
     */
    public static final int NUMBER_OF_TRADES_OFFSET = 50;

    /**
     * Where {@link #numberOfTradesOnBookOnly()} starts, from the message's start.
     */
    public static final int NUMBER_OF_TRADES_ON_BOOK_ONLY_OFFSET = 54;

    /**
     * Where {@link #turnover()} starts, from the message's start.
     */
    public static final int TURNOVER_OFFSET = 58;

    /**
     * The decimal places of {@link #turnover()}: its raw integer is the value times ten to this power.
     */
    public static final int TURNOVER_DECIMALS = 4;

    /**
     * Where {@link #turnoverOnBookOnly()} starts, from the message's start.
     */
    public static final int TURNOVER_ON_BOOK_ONLY_OFFSET = 66;

    /**
     * The decimal places of {@link #turnoverOnBookOnly()}: its raw integer is the value times ten to this power.
     */
    public static final int TURNOVER_ON_BOOK_ONLY_DECIMALS = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StatisticsMessage() {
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
     * GTP Instrument identifier.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long instrument() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_OFFSET);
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
     * Cumulative volume of all trades for the trading day.
     *
     * @return the raw integer, the value times ten to the power of VOLUME_DECIMALS
     */
    public long volume() {
        return Codec.getLongLE(buffer, offset + VOLUME_OFFSET);
    }

    /**
     * Cumulative volume for the trading day excluding off-book trades.
     *
     * @return the raw integer, the value times ten to the power of VOLUME_ON_BOOK_ONLY_DECIMALS
     */
    public long volumeOnBookOnly() {
        return Codec.getLongLE(buffer, offset + VOLUME_ON_BOOK_ONLY_OFFSET);
    }

    /**
     * Volume weighted average price for the day for all trades.
     *
     * @return the raw integer, the value times ten to the power of VWAP_DECIMALS
     */
    public long vwap() {
        return Codec.getSignMagnitudeLE(buffer, offset + VWAP_OFFSET, 8);
    }

    /**
     * Volume weighted average price for the day excluding off-book trades.
     *
     * @return the raw integer, the value times ten to the power of VWAP_ON_BOOK_ONLY_DECIMALS
     */
    public long vwapOnBookOnly() {
        return Codec.getSignMagnitudeLE(buffer, offset + VWAP_ON_BOOK_ONLY_OFFSET, 8);
    }

    /**
     * Count of all trades for the day.
     *
     * @return the value
     */
    public long numberOfTrades() {
        return Codec.getIntLE(buffer, offset + NUMBER_OF_TRADES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Count of trades for the day excluding off-book trades.
     *
     * @return the value
     */
    public long numberOfTradesOnBookOnly() {
        return Codec.getIntLE(buffer, offset + NUMBER_OF_TRADES_ON_BOOK_ONLY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Turnover of all trades for the day.
     *
     * @return the raw integer, the value times ten to the power of TURNOVER_DECIMALS
     */
    public long turnover() {
        return Codec.getSignMagnitudeLE(buffer, offset + TURNOVER_OFFSET, 8);
    }

    /**
     * Turnover for the day excluding off-book trades.
     *
     * @return the raw integer, the value times ten to the power of TURNOVER_ON_BOOK_ONLY_DECIMALS
     */
    public long turnoverOnBookOnly() {
        return Codec.getSignMagnitudeLE(buffer, offset + TURNOVER_ON_BOOK_ONLY_OFFSET, 8);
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
        builder.append(", volume=").append(Long.toUnsignedString(volume()));
        builder.append(", volumeOnBookOnly=").append(Long.toUnsignedString(volumeOnBookOnly()));
        builder.append(", vwap=").append(vwap());
        builder.append(", vwapOnBookOnly=").append(vwapOnBookOnly());
        builder.append(", numberOfTrades=").append(numberOfTrades());
        builder.append(", numberOfTradesOnBookOnly=").append(numberOfTradesOnBookOnly());
        builder.append(", turnover=").append(turnover());
        builder.append(", turnoverOnBookOnly=").append(turnoverOnBookOnly());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
