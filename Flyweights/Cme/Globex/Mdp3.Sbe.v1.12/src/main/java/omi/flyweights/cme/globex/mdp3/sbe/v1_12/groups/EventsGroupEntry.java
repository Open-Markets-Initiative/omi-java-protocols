package omi.flyweights.cme.globex.mdp3.sbe.v1_12.groups;

import omi.flyweights.cme.globex.mdp3.sbe.v1_12.enums.EventType;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.types.Codec;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Events Group.
 *
 * <p>
 * Number of repeating EventType entries
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class EventsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #eventType()} starts, from the entry's start.
     */
    public static final int EVENT_TYPE_OFFSET = 0;

    /**
     * Where {@link #eventTime()} starts, from the entry's start.
     */
    public static final int EVENT_TIME_OFFSET = 1;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public EventsGroupEntry() {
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
     * Code to represent the type of event
     *
     * @return the value, or null when the protocol declares none for {@link #eventTypeRaw()}
     */
    public EventType eventType() {
        return EventType.get(eventTypeRaw());
    }

    /**
     * Code to represent the type of event
     *
     * @return the value as it was sent
     */
    public short eventTypeRaw() {
        return (short) (buffer.getByte(offset + EVENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Date and Time of instument Activation or Expiration event sent as number of nanoseconds since Unix epoch
     *
     * @return nanoseconds since the Unix epoch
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
        EventType eventType = eventType();
        if (eventType == null) {
            builder.append("eventType=").append(eventTypeRaw());
        }
        else {
            builder.append("eventType=").append(eventType.name());
        }
        builder.append(", eventTime=").append(eventTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
