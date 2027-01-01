package omi.flyweights.eurex.t7.edci.fbe.v15_0.groups;

import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.MatchingEngineStatus;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.types.Codec;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Matching Engine Status Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class MatchingEngineStatusGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #partitionId()} starts, from the entry's start.
     */
    public static final int PARTITION_ID_OFFSET = 0;

    /**
     * Where {@link #matchingEngineStatus()} starts, from the entry's start.
     */
    public static final int MATCHING_ENGINE_STATUS_OFFSET = 2;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public MatchingEngineStatusGrpCompEntry() {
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
     * Partition Id
     *
     * @return the value
     */
    public int partitionId() {
        return Codec.getShortLE(buffer, offset + PARTITION_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Matching Engine Status
     *
     * @return the value, or null when the protocol declares none for {@link #matchingEngineStatusRaw()}
     */
    public MatchingEngineStatus matchingEngineStatus() {
        return MatchingEngineStatus.get(matchingEngineStatusRaw());
    }

    /**
     * Matching Engine Status
     *
     * @return the value as it was sent
     */
    public short matchingEngineStatusRaw() {
        return (short) (buffer.getByte(offset + MATCHING_ENGINE_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("partitionId=").append(partitionId());
        MatchingEngineStatus matchingEngineStatus = matchingEngineStatus();
        if (matchingEngineStatus == null) {
            builder.append(", matchingEngineStatus=").append(matchingEngineStatusRaw());
        }
        else {
            builder.append(", matchingEngineStatus=").append(matchingEngineStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
