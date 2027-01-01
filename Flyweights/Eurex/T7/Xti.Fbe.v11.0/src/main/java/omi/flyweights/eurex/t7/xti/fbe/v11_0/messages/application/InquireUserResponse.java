package omi.flyweights.eurex.t7.xti.fbe.v11_0.messages.application;

import omi.flyweights.eurex.t7.xti.fbe.v11_0.groups.PartyDetailsGrpCompEntry;
import omi.flyweights.eurex.t7.xti.fbe.v11_0.groups.PartyDetailsGrpCompList;
import omi.flyweights.eurex.t7.xti.fbe.v11_0.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v11_0.types.Flyweight;
import omi.flyweights.eurex.t7.xti.fbe.v11_0.types.Message;
import org.agrona.DirectBuffer;
import org.agrona.concurrent.UnsafeBuffer;

/**
 * Represents the InquireUserResponse message from the Xti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InquireUserResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Inquire User Response";

    /**
     * The least length of the message in bytes, with no Party Details Grp Comp entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 50;

    /**
     * Where {@link #requestTime()} starts, from the message's start.
     */
    public static final int REQUEST_TIME_OFFSET = 2;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 10;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 18;

    /**
     * Where {@link #lastEntityProcessed()} starts, from the message's start.
     */
    public static final int LAST_ENTITY_PROCESSED_OFFSET = 26;

    /**
     * Where {@link #noPartyDetails()} starts, from the message's start.
     */
    public static final int NO_PARTY_DETAILS_OFFSET = 42;

    /**
     * Where {@link #partyDetailsGrpComp()} starts, from the message's start.
     */
    public static final int PARTY_DETAILS_GRP_COMP_OFFSET = 50;

    private final UnsafeBuffer lastEntityProcessedView = new UnsafeBuffer(new byte[0]);

    private final PartyDetailsGrpCompList partyDetailsGrpCompList = new PartyDetailsGrpCompList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InquireUserResponse() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Party Details Grp Comp entries as {@link #noPartyDetails()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = PARTY_DETAILS_GRP_COMP_OFFSET + (long) noPartyDetails() * PartyDetailsGrpCompEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Request Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestTime() {
        return Codec.getLongLE(buffer, offset + REQUEST_TIME_OFFSET);
    }

    /**
     * Sending Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * Msg Seq Num
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Last Entity Processed
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the bytes
     */
    public DirectBuffer lastEntityProcessed() {
        lastEntityProcessedView.wrap(buffer, offset + LAST_ENTITY_PROCESSED_OFFSET, 16);
        return lastEntityProcessedView;
    }

    /**
     * No Party Details
     *
     * @return the value
     */
    public int noPartyDetails() {
        return Codec.getShortLE(buffer, offset + NO_PARTY_DETAILS_OFFSET) & 0xFFFF;
    }

    /**
     * Party Details Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noPartyDetails()} counts
     */
    public PartyDetailsGrpCompList partyDetailsGrpComp() {
        return partyDetailsGrpCompList.wrap(buffer, offset + PARTY_DETAILS_GRP_COMP_OFFSET, noPartyDetails());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("requestTime=").append(requestTime());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", lastEntityProcessed=");
        Codec.appendHex(builder, buffer, offset + LAST_ENTITY_PROCESSED_OFFSET, 16);
        builder.append(", noPartyDetails=").append(noPartyDetails());
        builder.append(", partyDetailsGrpComp=[");
        PartyDetailsGrpCompList entries = partyDetailsGrpComp();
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
