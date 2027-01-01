package omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application;

import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums.SubscriptionRequestTypeSubscriptionRequestTypeEnum;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.groups.MdEntryTypeGroupEntry;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.groups.MdEntryTypeGroupList;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.groups.RelatedSymGroupEntry;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.groups.RelatedSymGroupList;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Codec;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.DecodeException;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Flyweight;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Message;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.TextView;

/**
 * Represents the MarketDataRequestMessage message from the MarketData protocol.
 *
 * <p>
 * MarketDataRequestMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketDataRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Data Request Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 25;

    /**
     * Where {@link #mdReqId()} starts, from the message's start.
     */
    public static final int MD_REQ_ID_OFFSET = 0;

    /**
     * Where {@link #subscriptionRequestTypeSubscriptionRequestTypeEnum()} starts, from the message's start.
     */
    public static final int SUBSCRIPTION_REQUEST_TYPE_SUBSCRIPTION_REQUEST_TYPE_ENUM_OFFSET = 8;

    /**
     * Where {@link #mdEntryTypeGroupsBlockLength()} starts, from the message's start.
     */
    public static final int MD_ENTRY_TYPE_GROUPS_BLOCK_LENGTH_OFFSET = 9;

    /**
     * Where {@link #mdEntryTypeGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int MD_ENTRY_TYPE_GROUPS_NUM_IN_GROUP_OFFSET = 11;

    /**
     * Where {@link #mdEntryTypeGroupsNumGroups()} starts, from the message's start.
     */
    public static final int MD_ENTRY_TYPE_GROUPS_NUM_GROUPS_OFFSET = 13;

    /**
     * Where {@link #mdEntryTypeGroupsNumVarDataFields()} starts, from the message's start.
     */
    public static final int MD_ENTRY_TYPE_GROUPS_NUM_VAR_DATA_FIELDS_OFFSET = 15;

    /**
     * Where {@link #mdEntryTypeGroup()} starts, from the message's start.
     */
    public static final int MD_ENTRY_TYPE_GROUP_OFFSET = 17;

    private final TextView mdReqIdView = new TextView(8, (byte) '\u0000', false, true);

    private final MdEntryTypeGroupList mdEntryTypeGroupList = new MdEntryTypeGroupList();

    private final RelatedSymGroupList relatedSymGroupList = new RelatedSymGroupList();

    private int mdEntryTypeGroupStart;

    private int mdEntryTypeGroupCount;

    private int mdEntryTypeGroupStride;

    private int mdEntryTypeGroupEnd;

    private int relatedSymGroupStart;

    private int relatedSymGroupCount;

    private int relatedSymGroupStride;

    private int relatedSymGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketDataRequestMessage() {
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

        at = MD_ENTRY_TYPE_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = mdEntryTypeGroupsNumInGroup();
        stride = mdEntryTypeGroupsBlockLength();
        if (stride < MdEntryTypeGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Market Data Request Message states its Md Entry Type Group entries are " + stride + " bytes, fewer than the " + MdEntryTypeGroupEntry.BYTE_LENGTH + " this library reads");
        }
        mdEntryTypeGroupStart = (int) at;
        mdEntryTypeGroupCount = (int) count;
        mdEntryTypeGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        mdEntryTypeGroupEnd = (int) at;

        at = mdEntryTypeGroupEnd + 8;
        if (end - offset < at) {
            return (int) at;
        }
        count = relatedSymGroupsNumInGroup();
        stride = relatedSymGroupsBlockLength();
        if (stride < RelatedSymGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Market Data Request Message states its Related Sym Group entries are " + stride + " bytes, fewer than the " + RelatedSymGroupEntry.BYTE_LENGTH + " this library reads");
        }
        relatedSymGroupStart = (int) at;
        relatedSymGroupCount = (int) count;
        relatedSymGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        relatedSymGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * MDReqID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mdReqId() {
        return mdReqIdView.wrap(buffer, offset + MD_REQ_ID_OFFSET);
    }

    /**
     * MDReqID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mdReqIdRaw() {
        return Codec.getLongBE(buffer, offset + MD_REQ_ID_OFFSET);
    }

    /**
     * SubscriptionRequestType
     *
     * @return the value, or null when the protocol declares none for {@link #subscriptionRequestTypeSubscriptionRequestTypeEnumRaw()}
     */
    public SubscriptionRequestTypeSubscriptionRequestTypeEnum subscriptionRequestTypeSubscriptionRequestTypeEnum() {
        return SubscriptionRequestTypeSubscriptionRequestTypeEnum.get(subscriptionRequestTypeSubscriptionRequestTypeEnumRaw());
    }

    /**
     * SubscriptionRequestType
     *
     * @return the value as it was sent
     */
    public char subscriptionRequestTypeSubscriptionRequestTypeEnumRaw() {
        return (char) (buffer.getByte(offset + SUBSCRIPTION_REQUEST_TYPE_SUBSCRIPTION_REQUEST_TYPE_ENUM_OFFSET) & 0xFF);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int mdEntryTypeGroupsBlockLength() {
        return Codec.getShortBE(buffer, offset + MD_ENTRY_TYPE_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int mdEntryTypeGroupsNumInGroup() {
        return Codec.getShortBE(buffer, offset + MD_ENTRY_TYPE_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFFFF;
    }

    /**
     * numGroups
     *
     * @return the value
     */
    public int mdEntryTypeGroupsNumGroups() {
        return Codec.getShortBE(buffer, offset + MD_ENTRY_TYPE_GROUPS_NUM_GROUPS_OFFSET) & 0xFFFF;
    }

    /**
     * numVarDataFields
     *
     * @return the value
     */
    public int mdEntryTypeGroupsNumVarDataFields() {
        return Codec.getShortBE(buffer, offset + MD_ENTRY_TYPE_GROUPS_NUM_VAR_DATA_FIELDS_OFFSET) & 0xFFFF;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int relatedSymGroupsBlockLength() {
        return Codec.getShortBE(buffer, offset + offsetOfRelatedSymGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfRelatedSymGroupsBlockLength() {
        return mdEntryTypeGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int relatedSymGroupsNumInGroup() {
        return Codec.getShortBE(buffer, offset + offsetOfRelatedSymGroupsNumInGroup()) & 0xFFFF;
    }

    private int offsetOfRelatedSymGroupsNumInGroup() {
        return mdEntryTypeGroupEnd + 2;
    }

    /**
     * numGroups
     *
     * @return the value
     */
    public int relatedSymGroupsNumGroups() {
        return Codec.getShortBE(buffer, offset + offsetOfRelatedSymGroupsNumGroups()) & 0xFFFF;
    }

    private int offsetOfRelatedSymGroupsNumGroups() {
        return mdEntryTypeGroupEnd + 4;
    }

    /**
     * numVarDataFields
     *
     * @return the value
     */
    public int relatedSymGroupsNumVarDataFields() {
        return Codec.getShortBE(buffer, offset + offsetOfRelatedSymGroupsNumVarDataFields()) & 0xFFFF;
    }

    private int offsetOfRelatedSymGroupsNumVarDataFields() {
        return mdEntryTypeGroupEnd + 6;
    }

    /**
     * MDEntryTypeGrp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #mdEntryTypeGroupsNumInGroup()} counts
     */
    public MdEntryTypeGroupList mdEntryTypeGroup() {
        return mdEntryTypeGroupList.wrap(buffer, offset + mdEntryTypeGroupStart, mdEntryTypeGroupCount, mdEntryTypeGroupStride);
    }

    /**
     * RelatedSymGrp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #relatedSymGroupsNumInGroup()} counts
     */
    public RelatedSymGroupList relatedSymGroup() {
        return relatedSymGroupList.wrap(buffer, offset + relatedSymGroupStart, relatedSymGroupCount, relatedSymGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("mdReqId=").append(mdReqId());
        SubscriptionRequestTypeSubscriptionRequestTypeEnum subscriptionRequestTypeSubscriptionRequestTypeEnum = subscriptionRequestTypeSubscriptionRequestTypeEnum();
        if (subscriptionRequestTypeSubscriptionRequestTypeEnum == null) {
            builder.append(", subscriptionRequestTypeSubscriptionRequestTypeEnum=").append(subscriptionRequestTypeSubscriptionRequestTypeEnumRaw());
        }
        else {
            builder.append(", subscriptionRequestTypeSubscriptionRequestTypeEnum=").append(subscriptionRequestTypeSubscriptionRequestTypeEnum.name());
        }
        builder.append(", mdEntryTypeGroupsBlockLength=").append(mdEntryTypeGroupsBlockLength());
        builder.append(", mdEntryTypeGroupsNumInGroup=").append(mdEntryTypeGroupsNumInGroup());
        builder.append(", mdEntryTypeGroupsNumGroups=").append(mdEntryTypeGroupsNumGroups());
        builder.append(", mdEntryTypeGroupsNumVarDataFields=").append(mdEntryTypeGroupsNumVarDataFields());
        builder.append(", relatedSymGroupsBlockLength=").append(relatedSymGroupsBlockLength());
        builder.append(", relatedSymGroupsNumInGroup=").append(relatedSymGroupsNumInGroup());
        builder.append(", relatedSymGroupsNumGroups=").append(relatedSymGroupsNumGroups());
        builder.append(", relatedSymGroupsNumVarDataFields=").append(relatedSymGroupsNumVarDataFields());
        builder.append(", mdEntryTypeGroup=[");
        MdEntryTypeGroupList entries = mdEntryTypeGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", relatedSymGroup=[");
        RelatedSymGroupList entries1 = relatedSymGroup();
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
