package omi.flyweights.lme.lmeselect.level2retransmission.lmesource.v4_18.messages.application;

import omi.flyweights.lme.lmeselect.level2retransmission.lmesource.v4_18.groups.EntriesEntry;
import omi.flyweights.lme.lmeselect.level2retransmission.lmesource.v4_18.groups.EntriesList;
import omi.flyweights.lme.lmeselect.level2retransmission.lmesource.v4_18.types.Codec;
import omi.flyweights.lme.lmeselect.level2retransmission.lmesource.v4_18.types.Flyweight;
import omi.flyweights.lme.lmeselect.level2retransmission.lmesource.v4_18.types.Message;
import omi.flyweights.lme.lmeselect.level2retransmission.lmesource.v4_18.types.TextView;

/**
 * Represents the AggregateOrderBookMessage message from the Level2Retransmission protocol.
 *
 * <p>
 * Sent whenever there is an order book change within the top fifteen price levels. The TimeOfEvent is the latest incoming event timestamp that resulted in any price level being updated or removed; for orders submitted during Pre-Open and reloaded GTC and GTD orders it reflects the uncrossing event time at market open.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AggregateOrderBookMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Aggregate Order Book Message";

    /**
     * The least length of the message in bytes, with no Entries entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 19;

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
     * Where {@link #noEntries()} starts, from the message's start.
     */
    public static final int NO_ENTRIES_OFFSET = 18;

    /**
     * Where {@link #entries()} starts, from the message's start.
     */
    public static final int ENTRIES_OFFSET = 19;

    private final TextView tradingVenueView = new TextView(2, (byte) ' ', false, true);

    private final EntriesList entriesList = new EntriesList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AggregateOrderBookMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Entries entries as {@link #noEntries()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = ENTRIES_OFFSET + (long) noEntries() * EntriesEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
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
     * Number of book entries within the message.
     *
     * @return the value
     */
    public short noEntries() {
        return (short) (buffer.getByte(offset + NO_ENTRIES_OFFSET) & 0xFF);
    }

    /**
     * One aggregate order book entry, giving the aggregated state of one price level on one side
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noEntries()} counts
     */
    public EntriesList entries() {
        return entriesList.wrap(buffer, offset + ENTRIES_OFFSET, (int) noEntries());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tradingVenue=").append(tradingVenue());
        builder.append(", timeOfEvent=").append(timeOfEvent());
        builder.append(", tradableInstrumentId=").append(Long.toUnsignedString(tradableInstrumentId()));
        builder.append(", noEntries=").append(noEntries());
        builder.append(", entries=[");
        EntriesList entries = entries();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
