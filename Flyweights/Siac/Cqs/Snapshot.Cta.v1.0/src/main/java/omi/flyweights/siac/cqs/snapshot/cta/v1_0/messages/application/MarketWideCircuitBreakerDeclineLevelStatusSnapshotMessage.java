package omi.flyweights.siac.cqs.snapshot.cta.v1_0.messages.application;

import omi.flyweights.siac.cqs.snapshot.cta.v1_0.enums.ParticipantId;
import omi.flyweights.siac.cqs.snapshot.cta.v1_0.types.Codec;
import omi.flyweights.siac.cqs.snapshot.cta.v1_0.types.Flyweight;
import omi.flyweights.siac.cqs.snapshot.cta.v1_0.types.Message;

/**
 * Represents the MarketWideCircuitBreakerDeclineLevelStatusSnapshotMessage message from the Snapshot protocol.
 *
 * <p>
 * The Market-Wide Circuit Breaker Decline Level Status Snapshot Message is used to report the calculated Level 1, Level 2 and Level 3 threshold values for the current trading day necessary to trigger a circuit breaker
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketWideCircuitBreakerDeclineLevelStatusSnapshotMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Wide Circuit Breaker Decline Level Status Snapshot Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 26;

    /**
     * Where {@link #participantId()} starts, from the message's start.
     */
    public static final int PARTICIPANT_ID_OFFSET = 0;

    /**
     * Where {@link #mwcbLevel1()} starts, from the message's start.
     */
    public static final int MWCB_LEVEL_1_OFFSET = 1;

    /**
     * The decimal places of {@link #mwcbLevel1()}: its raw integer is the value times ten to this power.
     */
    public static final int MWCB_LEVEL_1_DECIMALS = 6;

    /**
     * Where {@link #mwcbLevel2()} starts, from the message's start.
     */
    public static final int MWCB_LEVEL_2_OFFSET = 9;

    /**
     * The decimal places of {@link #mwcbLevel2()}: its raw integer is the value times ten to this power.
     */
    public static final int MWCB_LEVEL_2_DECIMALS = 6;

    /**
     * Where {@link #mwcbLevel3()} starts, from the message's start.
     */
    public static final int MWCB_LEVEL_3_OFFSET = 17;

    /**
     * The decimal places of {@link #mwcbLevel3()}: its raw integer is the value times ten to this power.
     */
    public static final int MWCB_LEVEL_3_DECIMALS = 6;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketWideCircuitBreakerDeclineLevelStatusSnapshotMessage() {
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
     * Participant or Processor that generated the message
     *
     * @return the value, or null when the protocol declares none for {@link #participantIdRaw()}
     */
    public ParticipantId participantId() {
        return ParticipantId.get(participantIdRaw());
    }

    /**
     * Participant or Processor that generated the message
     *
     * @return the value as it was sent
     */
    public char participantIdRaw() {
        return (char) (buffer.getByte(offset + PARTICIPANT_ID_OFFSET) & 0xFF);
    }

    /**
     * Identifies the daily established drop level value (trigger value) associated with each Decline Level 7%
     *
     * @return the raw integer, the value times ten to the power of MWCB_LEVEL_1_DECIMALS
     */
    public long mwcbLevel1() {
        return Codec.getLongBE(buffer, offset + MWCB_LEVEL_1_OFFSET);
    }

    /**
     * Identifies the daily established drop level value (trigger value) associated with each Decline Level 13%
     *
     * @return the raw integer, the value times ten to the power of MWCB_LEVEL_2_DECIMALS
     */
    public long mwcbLevel2() {
        return Codec.getLongBE(buffer, offset + MWCB_LEVEL_2_OFFSET);
    }

    /**
     * Identifies the daily established drop level value (trigger value) associated with each Decline Level 20%
     *
     * @return the raw integer, the value times ten to the power of MWCB_LEVEL_3_DECIMALS
     */
    public long mwcbLevel3() {
        return Codec.getLongBE(buffer, offset + MWCB_LEVEL_3_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        ParticipantId participantId = participantId();
        if (participantId == null) {
            builder.append("participantId=").append(participantIdRaw());
        }
        else {
            builder.append("participantId=").append(participantId.name());
        }
        builder.append(", mwcbLevel1=").append(mwcbLevel1());
        builder.append(", mwcbLevel2=").append(mwcbLevel2());
        builder.append(", mwcbLevel3=").append(mwcbLevel3());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
