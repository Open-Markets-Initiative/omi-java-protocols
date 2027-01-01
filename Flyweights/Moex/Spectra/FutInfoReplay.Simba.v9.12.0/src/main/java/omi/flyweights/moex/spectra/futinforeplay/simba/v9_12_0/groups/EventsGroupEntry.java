package omi.flyweights.moex.spectra.futinforeplay.simba.v9_12_0.groups;

import omi.flyweights.moex.spectra.futinforeplay.simba.v9_12_0.types.Codec;
import omi.flyweights.moex.spectra.futinforeplay.simba.v9_12_0.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Events Group.
 *
 * <p>
 * NoEvents
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class EventsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #eventType()} starts, from the entry's start.
     */
    public static final int EVENT_TYPE_OFFSET = 0;

    /**
     * Where {@link #eventDate()} starts, from the entry's start.
     */
    public static final int EVENT_DATE_OFFSET = 4;

    /**
     * Where {@link #eventTime()} starts, from the entry's start.
     */
    public static final int EVENT_TIME_OFFSET = 8;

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
     * @return the value
     */
    public int eventType() {
        return Codec.getIntLE(buffer, offset + EVENT_TYPE_OFFSET);
    }

    /**
     * Date of event
     *
     * @return the value
     */
    public long eventDate() {
        return Codec.getIntLE(buffer, offset + EVENT_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Time of event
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
        builder.append("eventType=").append(eventType());
        builder.append(", eventDate=").append(eventDate());
        builder.append(", eventTime=").append(Long.toUnsignedString(eventTime()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
