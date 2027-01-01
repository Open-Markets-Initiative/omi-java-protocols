package omi.flyweights.siac.cts.output.cta.v2_12_b.groups;

import omi.flyweights.siac.cts.output.cta.v2_12_b.enums.ParticipantId;
import omi.flyweights.siac.cts.output.cta.v2_12_b.types.Codec;
import omi.flyweights.siac.cts.output.cta.v2_12_b.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Participant.
 *
 * <p>
 * Active Participants
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class ParticipantEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #participantId()} starts, from the entry's start.
     */
    public static final int PARTICIPANT_ID_OFFSET = 0;

    /**
     * Where {@link #fractionalTradeTotalVolume()} starts, from the entry's start.
     */
    public static final int FRACTIONAL_TRADE_TOTAL_VOLUME_OFFSET = 1;

    /**
     * The decimal places of {@link #fractionalTradeTotalVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int FRACTIONAL_TRADE_TOTAL_VOLUME_DECIMALS = 6;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public ParticipantEntry() {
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
     * Identifies the Participant or Processor that initiated the message
     *
     * @return the value, or null when the protocol declares none for {@link #participantIdRaw()}
     */
    public ParticipantId participantId() {
        return ParticipantId.get(participantIdRaw());
    }

    /**
     * Identifies the Participant or Processor that initiated the message
     *
     * @return the value as it was sent
     */
    public char participantIdRaw() {
        return (char) (buffer.getByte(offset + PARTICIPANT_ID_OFFSET) & 0xFF);
    }

    /**
     * Contains the total number of shares traded for each Participant. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of FRACTIONAL_TRADE_TOTAL_VOLUME_DECIMALS
     */
    public long fractionalTradeTotalVolume() {
        return Codec.getLongBE(buffer, offset + FRACTIONAL_TRADE_TOTAL_VOLUME_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        ParticipantId participantId = participantId();
        if (participantId == null) {
            builder.append("participantId=").append(participantIdRaw());
        }
        else {
            builder.append("participantId=").append(participantId.name());
        }
        builder.append(", fractionalTradeTotalVolume=").append(Long.toUnsignedString(fractionalTradeTotalVolume()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
