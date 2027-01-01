package omi.flyweights.cme.globex.streamlined.sbe.v5_8.groups;

import omi.flyweights.cme.globex.streamlined.sbe.v5_8.enums.EventTypeIndices;
import omi.flyweights.cme.globex.streamlined.sbe.v5_8.types.Codec;
import omi.flyweights.cme.globex.streamlined.sbe.v5_8.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Indices Events Group.
 *
 * <p>
 * Number of repeating EventType entries.
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class IndicesEventsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #eventTypeIndices()} starts, from the entry's start.
     */
    public static final int EVENT_TYPE_INDICES_OFFSET = 0;

    /**
     * Where {@link #eventTime()} starts, from the entry's start.
     */
    public static final int EVENT_TIME_OFFSET = 1;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public IndicesEventsGroupEntry() {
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
     * Code to represent the type of event.
     *
     * @return the value, or null when the protocol declares none for {@link #eventTypeIndicesRaw()}
     */
    public EventTypeIndices eventTypeIndices() {
        return EventTypeIndices.get(eventTypeIndicesRaw());
    }

    /**
     * Code to represent the type of event.
     *
     * @return the value as it was sent
     */
    public short eventTypeIndicesRaw() {
        return (short) (buffer.getByte(offset + EVENT_TYPE_INDICES_OFFSET) & 0xFF);
    }

    /**
     * Time of event. This is number of days since unix epoch
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long eventTime() {
        return Codec.getLongLE(buffer, offset + EVENT_TIME_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        EventTypeIndices eventTypeIndices = eventTypeIndices();
        if (eventTypeIndices == null) {
            builder.append("eventTypeIndices=").append(eventTypeIndicesRaw());
        }
        else {
            builder.append("eventTypeIndices=").append(eventTypeIndices.name());
        }
        builder.append(", eventTime=").append(Long.toUnsignedString(eventTime()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
