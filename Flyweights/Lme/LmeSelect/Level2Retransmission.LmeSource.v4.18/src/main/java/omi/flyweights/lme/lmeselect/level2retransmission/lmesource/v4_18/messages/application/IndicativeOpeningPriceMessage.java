package omi.flyweights.lme.lmeselect.level2retransmission.lmesource.v4_18.messages.application;

import omi.flyweights.lme.lmeselect.level2retransmission.lmesource.v4_18.types.Codec;
import omi.flyweights.lme.lmeselect.level2retransmission.lmesource.v4_18.types.Flyweight;
import omi.flyweights.lme.lmeselect.level2retransmission.lmesource.v4_18.types.Message;
import omi.flyweights.lme.lmeselect.level2retransmission.lmesource.v4_18.types.TextView;

/**
 * Represents the IndicativeOpeningPriceMessage message from the Level2Retransmission protocol.
 *
 * <p>
 * Carries the price at which a tradable instrument would open, computed by the uncrossing algorithm during Pre-Open. If there are no crossed prices no IOP is calculated or disseminated; where the book is not crossed but has both a bid and an offer, a mid price is calculated and published instead. At the transition from Pre-Open to Open an IOP message is published for every tradable instrument with both prices null and the volume zero, to indicate the prices are no longer valid.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IndicativeOpeningPriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Indicative Opening Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 40;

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
     * Where {@link #indicativeOpeningPrice()} starts, from the message's start.
     */
    public static final int INDICATIVE_OPENING_PRICE_OFFSET = 18;

    /**
     * The decimal places of {@link #indicativeOpeningPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int INDICATIVE_OPENING_PRICE_DECIMALS = 6;

    /**
     * Where {@link #indicativeOpeningVolume()} starts, from the message's start.
     */
    public static final int INDICATIVE_OPENING_VOLUME_OFFSET = 26;

    /**
     * Where {@link #indicativeOpeningMidPrice()} starts, from the message's start.
     */
    public static final int INDICATIVE_OPENING_MID_PRICE_OFFSET = 30;

    /**
     * The decimal places of {@link #indicativeOpeningMidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int INDICATIVE_OPENING_MID_PRICE_DECIMALS = 6;

    /**
     * Where {@link #fillerString()} starts, from the message's start.
     */
    public static final int FILLER_STRING_OFFSET = 38;

    private final TextView tradingVenueView = new TextView(2, (byte) ' ', false, true);

    private final TextView fillerStringView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IndicativeOpeningPriceMessage() {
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
     * Time of event.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timeOfEvent() {
        return Codec.getLongLE(buffer, offset + TIME_OF_EVENT_OFFSET);
    }

    /**
     * Tradable Instrument ID.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradableInstrumentId() {
        return Codec.getLongLE(buffer, offset + TRADABLE_INSTRUMENT_ID_OFFSET);
    }

    /**
     * Indicative Opening Price, in implicit six decimal place format. Defaults to null.
     *
     * @return the raw integer, the value times ten to the power of INDICATIVE_OPENING_PRICE_DECIMALS
     */
    public long indicativeOpeningPrice() {
        return Codec.getLongLE(buffer, offset + INDICATIVE_OPENING_PRICE_OFFSET);
    }

    /**
     * Indicative Opening Volume. Defaults to zero.
     *
     * @return the value
     */
    public long indicativeOpeningVolume() {
        return Codec.getIntLE(buffer, offset + INDICATIVE_OPENING_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicative Opening Mid Price, in implicit six decimal place format. Defaults to null.
     *
     * @return the raw integer, the value times ten to the power of INDICATIVE_OPENING_MID_PRICE_DECIMALS
     */
    public long indicativeOpeningMidPrice() {
        return Codec.getLongLE(buffer, offset + INDICATIVE_OPENING_MID_PRICE_OFFSET);
    }

    /**
     * Filler.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView fillerString() {
        return fillerStringView.wrap(buffer, offset + FILLER_STRING_OFFSET);
    }

    /**
     * Filler.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long fillerStringRaw() {
        return (Codec.getShortBE(buffer, offset + FILLER_STRING_OFFSET) & 0xFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tradingVenue=").append(tradingVenue());
        builder.append(", timeOfEvent=").append(timeOfEvent());
        builder.append(", tradableInstrumentId=").append(Long.toUnsignedString(tradableInstrumentId()));
        builder.append(", indicativeOpeningPrice=").append(indicativeOpeningPrice());
        builder.append(", indicativeOpeningVolume=").append(indicativeOpeningVolume());
        builder.append(", indicativeOpeningMidPrice=").append(indicativeOpeningMidPrice());
        builder.append(", fillerString=").append(fillerString());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
