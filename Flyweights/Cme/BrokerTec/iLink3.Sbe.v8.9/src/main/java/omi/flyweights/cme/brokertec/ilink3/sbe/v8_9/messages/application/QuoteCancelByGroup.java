package omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.CxlLinkedSessions;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.ManualOrderIndicator;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.QuoteEntryControl;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups.QuoteCancelByGroupEntriesGroupEntry;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups.QuoteCancelByGroupEntriesGroupList;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.DecodeException;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Flyweight;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Message;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.TextView;

/**
 * Represents the QuoteCancelByGroup message from the iLink3 protocol.
 *
 * <p>
 * QuoteCancelByGroup
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteCancelByGroup extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Cancel By Group";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 55;

    /**
     * Where {@link #partyDetailsListReqId()} starts, from the message's start.
     */
    public static final int PARTY_DETAILS_LIST_REQ_ID_OFFSET = 0;

    /**
     * Where {@link #sendingTimeEpoch()} starts, from the message's start.
     */
    public static final int SENDING_TIME_EPOCH_OFFSET = 8;

    /**
     * Where {@link #manualOrderIndicator()} starts, from the message's start.
     */
    public static final int MANUAL_ORDER_INDICATOR_OFFSET = 16;

    /**
     * Where {@link #seqNum()} starts, from the message's start.
     */
    public static final int SEQ_NUM_OFFSET = 17;

    /**
     * Where {@link #senderId()} starts, from the message's start.
     */
    public static final int SENDER_ID_OFFSET = 21;

    /**
     * Where {@link #location()} starts, from the message's start.
     */
    public static final int LOCATION_OFFSET = 41;

    /**
     * Where {@link #quoteId()} starts, from the message's start.
     */
    public static final int QUOTE_ID_OFFSET = 46;

    /**
     * Where {@link #cxlLinkedSessions()} starts, from the message's start.
     */
    public static final int CXL_LINKED_SESSIONS_OFFSET = 50;

    /**
     * Where {@link #quoteEntryControl()} starts, from the message's start.
     */
    public static final int QUOTE_ENTRY_CONTROL_OFFSET = 51;

    /**
     * Where {@link #quoteCancelByGroupEntriesGroupsBlockLength()} starts, from the message's start.
     */
    public static final int QUOTE_CANCEL_BY_GROUP_ENTRIES_GROUPS_BLOCK_LENGTH_OFFSET = 52;

    /**
     * Where {@link #quoteCancelByGroupEntriesGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int QUOTE_CANCEL_BY_GROUP_ENTRIES_GROUPS_NUM_IN_GROUP_OFFSET = 54;

    /**
     * Where {@link #quoteCancelByGroupEntriesGroup()} starts, from the message's start.
     */
    public static final int QUOTE_CANCEL_BY_GROUP_ENTRIES_GROUP_OFFSET = 55;

    private final TextView senderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView locationView = new TextView(5, (byte) '\u0000', false, true);

    private final QuoteCancelByGroupEntriesGroupList quoteCancelByGroupEntriesGroupList = new QuoteCancelByGroupEntriesGroupList();

    private int quoteCancelByGroupEntriesGroupStart;

    private int quoteCancelByGroupEntriesGroupCount;

    private int quoteCancelByGroupEntriesGroupStride;

    private int quoteCancelByGroupEntriesGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteCancelByGroup() {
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

        at = QUOTE_CANCEL_BY_GROUP_ENTRIES_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = quoteCancelByGroupEntriesGroupsNumInGroup();
        stride = quoteCancelByGroupEntriesGroupsBlockLength();
        if (stride < QuoteCancelByGroupEntriesGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Quote Cancel By Group states its Quote Cancel By Group Entries Group entries are " + stride + " bytes, fewer than the " + QuoteCancelByGroupEntriesGroupEntry.BYTE_LENGTH + " this library reads");
        }
        quoteCancelByGroupEntriesGroupStart = (int) at;
        quoteCancelByGroupEntriesGroupCount = (int) count;
        quoteCancelByGroupEntriesGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        quoteCancelByGroupEntriesGroupEnd = (int) at;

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
     * Indicates if the order was initially received manually (as opposed to electronically)
     *
     * @return the value, or null when the protocol declares none for {@link #manualOrderIndicatorRaw()}
     */
    public ManualOrderIndicator manualOrderIndicator() {
        return ManualOrderIndicator.get(manualOrderIndicatorRaw());
    }

    /**
     * Indicates if the order was initially received manually (as opposed to electronically)
     *
     * @return the value as it was sent
     */
    public short manualOrderIndicatorRaw() {
        return (short) (buffer.getByte(offset + MANUAL_ORDER_INDICATOR_OFFSET) & 0xFF);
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
     * Operator ID. Should be unique per Firm ID. Assigned value used to identify specific message originator. Represents last individual or team in charge of the system which modifies the order before submission to the Globex platform, or if not modified from initiator (party role=118), last individual or team in charge of the system, which submit the order to the Globex platform
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView senderId() {
        return senderIdView.wrap(buffer, offset + SENDER_ID_OFFSET);
    }

    /**
     * Text describing sender's location (i.e. geopraphic location and/or desk)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView location() {
        return locationView.wrap(buffer, offset + LOCATION_OFFSET);
    }

    /**
     * Text describing sender's location (i.e. geopraphic location and/or desk)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long locationRaw() {
        return Codec.getUnsigned5BE(buffer, offset + LOCATION_OFFSET);
    }

    /**
     * Unique identifier for mass quote populated by the client system
     *
     * @return the value
     */
    public long quoteId() {
        return Codec.getIntLE(buffer, offset + QUOTE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Value is echoed back from inbound customer request
     *
     * @return the value, or null when the protocol declares none for {@link #cxlLinkedSessionsRaw()}
     */
    public CxlLinkedSessions cxlLinkedSessions() {
        return CxlLinkedSessions.get(cxlLinkedSessionsRaw());
    }

    /**
     * Value is echoed back from inbound customer request
     *
     * @return the value as it was sent
     */
    public short cxlLinkedSessionsRaw() {
        return (short) (buffer.getByte(offset + CXL_LINKED_SESSIONS_OFFSET) & 0xFF);
    }

    /**
     * Optional field that allows market makers to block new entries or unblock previously set block. Value is echoed back from inbound customer request
     *
     * @return the value, or null when the protocol declares none for {@link #quoteEntryControlRaw()}
     */
    public QuoteEntryControl quoteEntryControl() {
        return QuoteEntryControl.get(quoteEntryControlRaw());
    }

    /**
     * Optional field that allows market makers to block new entries or unblock previously set block. Value is echoed back from inbound customer request
     *
     * @return the value as it was sent
     */
    public short quoteEntryControlRaw() {
        return (short) (buffer.getByte(offset + QUOTE_ENTRY_CONTROL_OFFSET) & 0xFF);
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int quoteCancelByGroupEntriesGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + QUOTE_CANCEL_BY_GROUP_ENTRIES_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short quoteCancelByGroupEntriesGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + QUOTE_CANCEL_BY_GROUP_ENTRIES_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * The number of Security Groups
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #quoteCancelByGroupEntriesGroupsNumInGroup()} counts
     */
    public QuoteCancelByGroupEntriesGroupList quoteCancelByGroupEntriesGroup() {
        return quoteCancelByGroupEntriesGroupList.wrap(buffer, offset + quoteCancelByGroupEntriesGroupStart, quoteCancelByGroupEntriesGroupCount, quoteCancelByGroupEntriesGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("partyDetailsListReqId=").append(Long.toUnsignedString(partyDetailsListReqId()));
        builder.append(", sendingTimeEpoch=").append(sendingTimeEpoch());
        ManualOrderIndicator manualOrderIndicator = manualOrderIndicator();
        if (manualOrderIndicator == null) {
            builder.append(", manualOrderIndicator=").append(manualOrderIndicatorRaw());
        }
        else {
            builder.append(", manualOrderIndicator=").append(manualOrderIndicator.name());
        }
        builder.append(", seqNum=").append(seqNum());
        builder.append(", senderId=").append(senderId());
        builder.append(", location=").append(location());
        builder.append(", quoteId=").append(quoteId());
        CxlLinkedSessions cxlLinkedSessions = cxlLinkedSessions();
        if (cxlLinkedSessions == null) {
            builder.append(", cxlLinkedSessions=").append(cxlLinkedSessionsRaw());
        }
        else {
            builder.append(", cxlLinkedSessions=").append(cxlLinkedSessions.name());
        }
        QuoteEntryControl quoteEntryControl = quoteEntryControl();
        if (quoteEntryControl == null) {
            builder.append(", quoteEntryControl=").append(quoteEntryControlRaw());
        }
        else {
            builder.append(", quoteEntryControl=").append(quoteEntryControl.name());
        }
        builder.append(", quoteCancelByGroupEntriesGroupsBlockLength=").append(quoteCancelByGroupEntriesGroupsBlockLength());
        builder.append(", quoteCancelByGroupEntriesGroupsNumInGroup=").append(quoteCancelByGroupEntriesGroupsNumInGroup());
        builder.append(", quoteCancelByGroupEntriesGroup=[");
        QuoteCancelByGroupEntriesGroupList entries = quoteCancelByGroupEntriesGroup();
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
