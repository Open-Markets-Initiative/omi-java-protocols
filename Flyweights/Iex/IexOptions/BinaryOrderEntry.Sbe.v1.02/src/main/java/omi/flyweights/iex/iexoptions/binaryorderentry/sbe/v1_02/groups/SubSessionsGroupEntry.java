package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.groups;

import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums.Joined;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums.SubsessionType;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.Codec;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Sub Sessions Group.
 *
 * <p>
 * SubSessions
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class SubSessionsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 14;

    /**
     * Where {@link #subsessionType()} starts, from the entry's start.
     */
    public static final int SUBSESSION_TYPE_OFFSET = 0;

    /**
     * Where {@link #subsessionId()} starts, from the entry's start.
     */
    public static final int SUBSESSION_ID_OFFSET = 1;

    /**
     * Where {@link #joined()} starts, from the entry's start.
     */
    public static final int JOINED_OFFSET = 9;

    /**
     * Where {@link #nextSeqNo()} starts, from the entry's start.
     */
    public static final int NEXT_SEQ_NO_OFFSET = 10;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public SubSessionsGroupEntry() {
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
     * subsessionType
     *
     * @return the value, or null when the protocol declares none for {@link #subsessionTypeRaw()}
     */
    public SubsessionType subsessionType() {
        return SubsessionType.get(subsessionTypeRaw());
    }

    /**
     * subsessionType
     *
     * @return the value as it was sent
     */
    public byte subsessionTypeRaw() {
        return buffer.getByte(offset + SUBSESSION_TYPE_OFFSET);
    }

    /**
     * subsessionId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long subsessionId() {
        return Codec.getLongLE(buffer, offset + SUBSESSION_ID_OFFSET);
    }

    /**
     * joined
     *
     * @return the value, or null when the protocol declares none for {@link #joinedRaw()}
     */
    public Joined joined() {
        return Joined.get(joinedRaw());
    }

    /**
     * joined
     *
     * @return the value as it was sent
     */
    public short joinedRaw() {
        return (short) (buffer.getByte(offset + JOINED_OFFSET) & 0xFF);
    }

    /**
     * nextSeqNo
     *
     * @return the value
     */
    public long nextSeqNo() {
        return Codec.getIntLE(buffer, offset + NEXT_SEQ_NO_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        SubsessionType subsessionType = subsessionType();
        if (subsessionType == null) {
            builder.append("subsessionType=").append(subsessionTypeRaw());
        }
        else {
            builder.append("subsessionType=").append(subsessionType.name());
        }
        builder.append(", subsessionId=").append(Long.toUnsignedString(subsessionId()));
        Joined joined = joined();
        if (joined == null) {
            builder.append(", joined=").append(joinedRaw());
        }
        else {
            builder.append(", joined=").append(joined.name());
        }
        builder.append(", nextSeqNo=").append(nextSeqNo());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
