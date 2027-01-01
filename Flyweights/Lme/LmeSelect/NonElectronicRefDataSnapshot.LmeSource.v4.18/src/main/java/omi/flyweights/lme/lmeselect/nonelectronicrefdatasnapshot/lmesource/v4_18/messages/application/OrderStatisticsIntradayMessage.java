package omi.flyweights.lme.lmeselect.nonelectronicrefdatasnapshot.lmesource.v4_18.messages.application;

import omi.flyweights.lme.lmeselect.nonelectronicrefdatasnapshot.lmesource.v4_18.types.Codec;
import omi.flyweights.lme.lmeselect.nonelectronicrefdatasnapshot.lmesource.v4_18.types.Flyweight;
import omi.flyweights.lme.lmeselect.nonelectronicrefdatasnapshot.lmesource.v4_18.types.Message;
import omi.flyweights.lme.lmeselect.nonelectronicrefdatasnapshot.lmesource.v4_18.types.TextView;

/**
 * Represents the OrderStatisticsIntradayMessage message from the NonElectronicRefDataSnapshot protocol.
 *
 * <p>
 * Generated at the end of each Ring trading session for instruments that have traded. Two messages are published, one for each high price and low price. If no price has been received the field is set to null.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderStatisticsIntradayMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Statistics Intraday Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 36;

    /**
     * Where {@link #timeOfEvent()} starts, from the message's start.
     */
    public static final int TIME_OF_EVENT_OFFSET = 0;

    /**
     * Where {@link #tradableInstrumentId()} starts, from the message's start.
     */
    public static final int TRADABLE_INSTRUMENT_ID_OFFSET = 8;

    /**
     * Where {@link #tradingVenue()} starts, from the message's start.
     */
    public static final int TRADING_VENUE_OFFSET = 16;

    /**
     * Where {@link #ringSession()} starts, from the message's start.
     */
    public static final int RING_SESSION_OFFSET = 18;

    /**
     * Where {@link #orderHigh()} starts, from the message's start.
     */
    public static final int ORDER_HIGH_OFFSET = 20;

    /**
     * The decimal places of {@link #orderHigh()}: its raw integer is the value times ten to this power.
     */
    public static final int ORDER_HIGH_DECIMALS = 6;

    /**
     * Where {@link #orderLow()} starts, from the message's start.
     */
    public static final int ORDER_LOW_OFFSET = 28;

    /**
     * The decimal places of {@link #orderLow()}: its raw integer is the value times ten to this power.
     */
    public static final int ORDER_LOW_DECIMALS = 6;

    private final TextView tradingVenueView = new TextView(2, (byte) ' ', false, true);

    private final TextView ringSessionView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderStatisticsIntradayMessage() {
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
     * The time at which the transaction occurred.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timeOfEvent() {
        return Codec.getLongLE(buffer, offset + TIME_OF_EVENT_OFFSET);
    }

    /**
     * Tradable instrument ID.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradableInstrumentId() {
        return Codec.getLongLE(buffer, offset + TRADABLE_INSTRUMENT_ID_OFFSET);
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
     * This identifies the ring trading session.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ringSession() {
        return ringSessionView.wrap(buffer, offset + RING_SESSION_OFFSET);
    }

    /**
     * This identifies the ring trading session.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long ringSessionRaw() {
        return (Codec.getShortBE(buffer, offset + RING_SESSION_OFFSET) & 0xFFFFL);
    }

    /**
     * Highest 3M bid price for the current Ring session, in implicit six decimal place format.
     *
     * @return the raw integer, the value times ten to the power of ORDER_HIGH_DECIMALS
     */
    public long orderHigh() {
        return Codec.getLongLE(buffer, offset + ORDER_HIGH_OFFSET);
    }

    /**
     * Lowest 3M ask price for the current Ring session, in implicit six decimal place format.
     *
     * @return the raw integer, the value times ten to the power of ORDER_LOW_DECIMALS
     */
    public long orderLow() {
        return Codec.getLongLE(buffer, offset + ORDER_LOW_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOfEvent=").append(timeOfEvent());
        builder.append(", tradableInstrumentId=").append(Long.toUnsignedString(tradableInstrumentId()));
        builder.append(", tradingVenue=").append(tradingVenue());
        builder.append(", ringSession=").append(ringSession());
        builder.append(", orderHigh=").append(orderHigh());
        builder.append(", orderLow=").append(orderLow());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
