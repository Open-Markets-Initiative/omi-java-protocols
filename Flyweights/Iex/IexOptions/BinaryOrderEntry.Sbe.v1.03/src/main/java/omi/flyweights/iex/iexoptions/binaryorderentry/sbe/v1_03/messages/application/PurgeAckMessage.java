package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.messages.application;

import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.AckStylePurgeRequestAckStyle;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.BulkAction;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.ThrottleIndicator;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.groups.CustomGroupIdsGroupEntry;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.groups.CustomGroupIdsGroupList;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Codec;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.DecodeException;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Flyweight;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Message;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.TextView;

/**
 * Represents the PurgeAckMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * PurgeAckMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PurgeAckMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Purge Ack Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 33;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #underlyingIdOptional()} starts, from the message's start.
     */
    public static final int UNDERLYING_ID_OPTIONAL_OFFSET = 8;

    /**
     * Where {@link #marketParticipantId()} starts, from the message's start.
     */
    public static final int MARKET_PARTICIPANT_ID_OFFSET = 12;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 16;

    /**
     * Where {@link #ackStylePurgeRequestAckStyle()} starts, from the message's start.
     */
    public static final int ACK_STYLE_PURGE_REQUEST_ACK_STYLE_OFFSET = 24;

    /**
     * Where {@link #bulkAction()} starts, from the message's start.
     */
    public static final int BULK_ACTION_OFFSET = 25;

    /**
     * Where {@link #cancelCount()} starts, from the message's start.
     */
    public static final int CANCEL_COUNT_OFFSET = 26;

    /**
     * Where {@link #throttleIndicator()} starts, from the message's start.
     */
    public static final int THROTTLE_INDICATOR_OFFSET = 30;

    /**
     * Where {@link #customGroupIdsGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int CUSTOM_GROUP_IDS_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 31;

    /**
     * Where {@link #customGroupIdsGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int CUSTOM_GROUP_IDS_GROUPS_NUM_IN_GROUP_OFFSET = 32;

    /**
     * Where {@link #customGroupIdsGroup()} starts, from the message's start.
     */
    public static final int CUSTOM_GROUP_IDS_GROUP_OFFSET = 33;

    private final TextView marketParticipantIdView = new TextView(4, (byte) '\u0000', false, true);

    private final CustomGroupIdsGroupList customGroupIdsGroupList = new CustomGroupIdsGroupList();

    private int customGroupIdsGroupStart;

    private int customGroupIdsGroupCount;

    private int customGroupIdsGroupStride;

    private int customGroupIdsGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PurgeAckMessage() {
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

        at = CUSTOM_GROUP_IDS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = customGroupIdsGroupsNumInGroup();
        stride = customGroupIdsGroupsBlockLengthShort();
        if (stride < CustomGroupIdsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Purge Ack Message states its Custom Group Ids Group entries are " + stride + " bytes, fewer than the " + CustomGroupIdsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        customGroupIdsGroupStart = (int) at;
        customGroupIdsGroupCount = (int) count;
        customGroupIdsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        customGroupIdsGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * transactTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * underlyingId
     *
     * @return the value
     */
    public long underlyingIdOptional() {
        return Codec.getIntLE(buffer, offset + UNDERLYING_ID_OPTIONAL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * marketParticipantId
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketParticipantId() {
        return marketParticipantIdView.wrap(buffer, offset + MARKET_PARTICIPANT_ID_OFFSET);
    }

    /**
     * marketParticipantId
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketParticipantIdRaw() {
        return (Codec.getIntBE(buffer, offset + MARKET_PARTICIPANT_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * clOrdId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * ackStyle
     *
     * @return the value, or null when the protocol declares none for {@link #ackStylePurgeRequestAckStyleRaw()}
     */
    public AckStylePurgeRequestAckStyle ackStylePurgeRequestAckStyle() {
        return AckStylePurgeRequestAckStyle.get(ackStylePurgeRequestAckStyleRaw());
    }

    /**
     * ackStyle
     *
     * @return the value as it was sent
     */
    public short ackStylePurgeRequestAckStyleRaw() {
        return (short) (buffer.getByte(offset + ACK_STYLE_PURGE_REQUEST_ACK_STYLE_OFFSET) & 0xFF);
    }

    /**
     * bulkAction
     *
     * @return the value, or null when the protocol declares none for {@link #bulkActionRaw()}
     */
    public BulkAction bulkAction() {
        return BulkAction.get(bulkActionRaw());
    }

    /**
     * bulkAction
     *
     * @return the value as it was sent
     */
    public short bulkActionRaw() {
        return (short) (buffer.getByte(offset + BULK_ACTION_OFFSET) & 0xFF);
    }

    /**
     * cancelCount
     *
     * @return the value
     */
    public long cancelCount() {
        return Codec.getIntLE(buffer, offset + CANCEL_COUNT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * throttleIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #throttleIndicatorRaw()}
     */
    public ThrottleIndicator throttleIndicator() {
        return ThrottleIndicator.get(throttleIndicatorRaw());
    }

    /**
     * throttleIndicator
     *
     * @return the value as it was sent
     */
    public byte throttleIndicatorRaw() {
        return buffer.getByte(offset + THROTTLE_INDICATOR_OFFSET);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short customGroupIdsGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + CUSTOM_GROUP_IDS_GROUPS_BLOCK_LENGTH_SHORT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short customGroupIdsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + CUSTOM_GROUP_IDS_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * customGroupIds
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #customGroupIdsGroupsNumInGroup()} counts
     */
    public CustomGroupIdsGroupList customGroupIdsGroup() {
        return customGroupIdsGroupList.wrap(buffer, offset + customGroupIdsGroupStart, customGroupIdsGroupCount, customGroupIdsGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", underlyingIdOptional=").append(underlyingIdOptional());
        builder.append(", marketParticipantId=").append(marketParticipantId());
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        AckStylePurgeRequestAckStyle ackStylePurgeRequestAckStyle = ackStylePurgeRequestAckStyle();
        if (ackStylePurgeRequestAckStyle == null) {
            builder.append(", ackStylePurgeRequestAckStyle=").append(ackStylePurgeRequestAckStyleRaw());
        }
        else {
            builder.append(", ackStylePurgeRequestAckStyle=").append(ackStylePurgeRequestAckStyle.name());
        }
        BulkAction bulkAction = bulkAction();
        if (bulkAction == null) {
            builder.append(", bulkAction=").append(bulkActionRaw());
        }
        else {
            builder.append(", bulkAction=").append(bulkAction.name());
        }
        builder.append(", cancelCount=").append(cancelCount());
        ThrottleIndicator throttleIndicator = throttleIndicator();
        if (throttleIndicator == null) {
            builder.append(", throttleIndicator=").append(throttleIndicatorRaw());
        }
        else {
            builder.append(", throttleIndicator=").append(throttleIndicator.name());
        }
        builder.append(", customGroupIdsGroupsBlockLengthShort=").append(customGroupIdsGroupsBlockLengthShort());
        builder.append(", customGroupIdsGroupsNumInGroup=").append(customGroupIdsGroupsNumInGroup());
        builder.append(", customGroupIdsGroup=[");
        CustomGroupIdsGroupList entries = customGroupIdsGroup();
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
