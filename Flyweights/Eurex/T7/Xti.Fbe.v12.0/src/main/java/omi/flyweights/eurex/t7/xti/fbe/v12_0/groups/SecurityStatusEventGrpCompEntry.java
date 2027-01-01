package omi.flyweights.eurex.t7.xti.fbe.v12_0.groups;

import omi.flyweights.eurex.t7.xti.fbe.v12_0.enums.EventType;
import omi.flyweights.eurex.t7.xti.fbe.v12_0.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v12_0.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Security Status Event Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class SecurityStatusEventGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #eventPx()} starts, from the entry's start.
     */
    public static final int EVENT_PX_OFFSET = 0;

    /**
     * The decimal places of {@link #eventPx()}: its raw integer is the value times ten to this power.
     */
    public static final int EVENT_PX_DECIMALS = 8;

    /**
     * Where {@link #eventDate()} starts, from the entry's start.
     */
    public static final int EVENT_DATE_OFFSET = 8;

    /**
     * Where {@link #eventType()} starts, from the entry's start.
     */
    public static final int EVENT_TYPE_OFFSET = 12;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public SecurityStatusEventGrpCompEntry() {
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
     * Event Px
     *
     * @return the raw integer, the value times ten to the power of EVENT_PX_DECIMALS
     */
    public long eventPx() {
        return Codec.getLongLE(buffer, offset + EVENT_PX_OFFSET);
    }

    /**
     * Event Date
     *
     * @return the value
     */
    public long eventDate() {
        return Codec.getIntLE(buffer, offset + EVENT_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Event Type
     *
     * @return the value, or null when the protocol declares none for {@link #eventTypeRaw()}
     */
    public EventType eventType() {
        return EventType.get(eventTypeRaw());
    }

    /**
     * Event Type
     *
     * @return the value as it was sent
     */
    public short eventTypeRaw() {
        return (short) (buffer.getByte(offset + EVENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("eventPx=").append(eventPx());
        builder.append(", eventDate=").append(eventDate());
        EventType eventType = eventType();
        if (eventType == null) {
            builder.append(", eventType=").append(eventTypeRaw());
        }
        else {
            builder.append(", eventType=").append(eventType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
