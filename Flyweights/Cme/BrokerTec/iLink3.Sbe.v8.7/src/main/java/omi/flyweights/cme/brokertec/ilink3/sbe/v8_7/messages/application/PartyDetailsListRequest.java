package omi.flyweights.cme.brokertec.ilink3.sbe.v8_7.messages.application;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_7.groups.PartyIdsGroupEntry;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_7.groups.PartyIdsGroupList;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_7.groups.RequestingPartyIdsGroupEntry;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_7.groups.RequestingPartyIdsGroupList;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_7.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_7.types.DecodeException;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_7.types.Flyweight;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_7.types.Message;

/**
 * Represents the PartyDetailsListRequest message from the iLink3 protocol.
 *
 * <p>
 * The Party Details List Request message is used to request all of the Party Details Definition information such as clearing instructions, order source, self-match parameters, etc. for a particular Firm ID. Only one Party Details List Request is allowed at a time.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PartyDetailsListRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Party Details List Request";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 26;

    /**
     * Where {@link #partyDetailsListReqId()} starts, from the message's start.
     */
    public static final int PARTY_DETAILS_LIST_REQ_ID_OFFSET = 0;

    /**
     * Where {@link #sendingTimeEpoch()} starts, from the message's start.
     */
    public static final int SENDING_TIME_EPOCH_OFFSET = 8;

    /**
     * Where {@link #seqNum()} starts, from the message's start.
     */
    public static final int SEQ_NUM_OFFSET = 16;

    /**
     * Where {@link #requestingPartyIdsGroupsBlockLength()} starts, from the message's start.
     */
    public static final int REQUESTING_PARTY_IDS_GROUPS_BLOCK_LENGTH_OFFSET = 20;

    /**
     * Where {@link #requestingPartyIdsGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int REQUESTING_PARTY_IDS_GROUPS_NUM_IN_GROUP_OFFSET = 22;

    /**
     * Where {@link #requestingPartyIdsGroup()} starts, from the message's start.
     */
    public static final int REQUESTING_PARTY_IDS_GROUP_OFFSET = 23;

    private final RequestingPartyIdsGroupList requestingPartyIdsGroupList = new RequestingPartyIdsGroupList();

    private final PartyIdsGroupList partyIdsGroupList = new PartyIdsGroupList();

    private int requestingPartyIdsGroupStart;

    private int requestingPartyIdsGroupCount;

    private int requestingPartyIdsGroupStride;

    private int requestingPartyIdsGroupEnd;

    private int partyIdsGroupStart;

    private int partyIdsGroupCount;

    private int partyIdsGroupStride;

    private int partyIdsGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PartyDetailsListRequest() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = REQUESTING_PARTY_IDS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = requestingPartyIdsGroupsNumInGroup();
        stride = requestingPartyIdsGroupsBlockLength();
        if (stride < RequestingPartyIdsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Party Details List Request states its Requesting Party Ids Group entries are " + stride + " bytes, fewer than the " + RequestingPartyIdsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        requestingPartyIdsGroupStart = (int) at;
        requestingPartyIdsGroupCount = (int) count;
        requestingPartyIdsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        requestingPartyIdsGroupEnd = (int) at;

        at = requestingPartyIdsGroupEnd + 3;
        if (end - offset < at) {
            return (int) at;
        }
        count = partyIdsGroupsNumInGroup();
        stride = partyIdsGroupsBlockLength();
        if (stride < PartyIdsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Party Details List Request states its Party Ids Group entries are " + stride + " bytes, fewer than the " + PartyIdsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        partyIdsGroupStart = (int) at;
        partyIdsGroupCount = (int) count;
        partyIdsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        partyIdsGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Refers to the ID of the related PartyDetailsDefinitionRequest message which will logically be tied to this message
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long partyDetailsListReqId() {
        return Codec.getLongLE(buffer, offset + PARTY_DETAILS_LIST_REQ_ID_OFFSET);
    }

    /**
     * Time when the message is sent. 64-bit integer expressing the number of nano seconds since midnight January 1, 1970.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTimeEpoch() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_EPOCH_OFFSET);
    }

    /**
     * Sequence number as assigned to message
     *
     * @return the value
     */
    public long seqNum() {
        return Codec.getIntLE(buffer, offset + SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int requestingPartyIdsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + REQUESTING_PARTY_IDS_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short requestingPartyIdsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + REQUESTING_PARTY_IDS_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int partyIdsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfPartyIdsGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfPartyIdsGroupsBlockLength() {
        return requestingPartyIdsGroupEnd;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short partyIdsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfPartyIdsGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfPartyIdsGroupsNumInGroup() {
        return requestingPartyIdsGroupEnd + 2;
    }

    /**
     * Number of requesting party identifiers. Will be zero if specific PartyDetailsDefinitionID's are being requested. Will be populated only if all PartyDetailsDefinitions are being requested for a specific Firm
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #requestingPartyIdsGroupsNumInGroup()} counts
     */
    public RequestingPartyIdsGroupList requestingPartyIdsGroup() {
        return requestingPartyIdsGroupList.wrap(buffer, offset + requestingPartyIdsGroupStart, requestingPartyIdsGroupCount, requestingPartyIdsGroupStride);
    }

    /**
     * Number of PartyID (448), PartyIDSource (447), and PartyRole (452) entries. Applicable only if specific PartyDetailsDefinitions are being requested otherwise set to 0
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #partyIdsGroupsNumInGroup()} counts
     */
    public PartyIdsGroupList partyIdsGroup() {
        return partyIdsGroupList.wrap(buffer, offset + partyIdsGroupStart, partyIdsGroupCount, partyIdsGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("partyDetailsListReqId=").append(Long.toUnsignedString(partyDetailsListReqId()));
        builder.append(", sendingTimeEpoch=").append(sendingTimeEpoch());
        builder.append(", seqNum=").append(seqNum());
        builder.append(", requestingPartyIdsGroupsBlockLength=").append(requestingPartyIdsGroupsBlockLength());
        builder.append(", requestingPartyIdsGroupsNumInGroup=").append(requestingPartyIdsGroupsNumInGroup());
        builder.append(", partyIdsGroupsBlockLength=").append(partyIdsGroupsBlockLength());
        builder.append(", partyIdsGroupsNumInGroup=").append(partyIdsGroupsNumInGroup());
        builder.append(", requestingPartyIdsGroup=[");
        RequestingPartyIdsGroupList entries = requestingPartyIdsGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", partyIdsGroup=[");
        PartyIdsGroupList entries1 = partyIdsGroup();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
