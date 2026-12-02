package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_1.messages.application;

import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_1.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_1.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v2_1.types.Message;

/**
 * Represents the SnapshotFullRefreshHeader30Message message from the BinaryUmdf protocol.
 *
 * <p>
 * SnapshotFullRefresh_Header_30Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SnapshotFullRefreshHeader30Message extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Snapshot Full Refresh Header 30 Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 34;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #lastMsgSeqNumProcessed()} starts, from the message's start.
     */
    public static final int LAST_MSG_SEQ_NUM_PROCESSED_OFFSET = 8;

    /**
     * Where {@link #totNumReports()} starts, from the message's start.
     */
    public static final int TOT_NUM_REPORTS_OFFSET = 12;

    /**
     * Where {@link #totNumBids()} starts, from the message's start.
     */
    public static final int TOT_NUM_BIDS_OFFSET = 16;

    /**
     * Where {@link #totNumOffers()} starts, from the message's start.
     */
    public static final int TOT_NUM_OFFERS_OFFSET = 20;

    /**
     * Where {@link #totNumStats()} starts, from the message's start.
     */
    public static final int TOT_NUM_STATS_OFFSET = 24;

    /**
     * Where {@link #lastRptSeq()} starts, from the message's start.
     */
    public static final int LAST_RPT_SEQ_OFFSET = 28;

    /**
     * Where {@link #lastSequenceVersion()} starts, from the message's start.
     */
    public static final int LAST_SEQUENCE_VERSION_OFFSET = 32;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SnapshotFullRefreshHeader30Message() {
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
     * securityID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * lastMsgSeqNumProcessed
     *
     * @return the value
     */
    public long lastMsgSeqNumProcessed() {
        return Codec.getIntLE(buffer, offset + LAST_MSG_SEQ_NUM_PROCESSED_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * totNumReports
     *
     * @return the value
     */
    public long totNumReports() {
        return Codec.getIntLE(buffer, offset + TOT_NUM_REPORTS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * totNumBids
     *
     * @return the value
     */
    public long totNumBids() {
        return Codec.getIntLE(buffer, offset + TOT_NUM_BIDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * totNumOffers
     *
     * @return the value
     */
    public long totNumOffers() {
        return Codec.getIntLE(buffer, offset + TOT_NUM_OFFERS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * totNumStats
     *
     * @return the value
     */
    public int totNumStats() {
        return Codec.getShortLE(buffer, offset + TOT_NUM_STATS_OFFSET) & 0xFFFF;
    }

    /**
     * lastRptSeq
     *
     * @return the value
     */
    public long lastRptSeq() {
        return Codec.getIntLE(buffer, offset + LAST_RPT_SEQ_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * lastSequenceVersion
     *
     * @return the value
     */
    public int lastSequenceVersion() {
        return Codec.getShortLE(buffer, offset + LAST_SEQUENCE_VERSION_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityId=").append(Long.toUnsignedString(securityId()));
        builder.append(", lastMsgSeqNumProcessed=").append(lastMsgSeqNumProcessed());
        builder.append(", totNumReports=").append(totNumReports());
        builder.append(", totNumBids=").append(totNumBids());
        builder.append(", totNumOffers=").append(totNumOffers());
        builder.append(", totNumStats=").append(totNumStats());
        builder.append(", lastRptSeq=").append(lastRptSeq());
        builder.append(", lastSequenceVersion=").append(lastSequenceVersion());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
