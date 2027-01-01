package omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.messages.application;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.enums.LiquidityFlag;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.enums.ManualOrderIndicator;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.enums.QuoteCancelType;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.enums.QuoteEntryOpen;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.groups.QuoteCancelEntriesGroupEntry;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.groups.QuoteCancelEntriesGroupList;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.groups.QuoteCancelSetsGroupEntry;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.groups.QuoteCancelSetsGroupList;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.types.DecodeException;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.types.Flyweight;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.types.Message;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.types.TextView;

/**
 * Represents the QuoteCancel message from the iLink3 protocol.
 *
 * <p>
 * The Quote Cancel message is used by a market maker to cancel all quotes or a partial set of quotes submitted during a specific session which are still tradeable and have not been rejected or expired. Quote Cancel messages are processed upon receipt by CME regardless of whether the corresponding resting quotes are completely or partially filled.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteCancel extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Cancel";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 67;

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
     * Where {@link #quoteCancelType()} starts, from the message's start.
     */
    public static final int QUOTE_CANCEL_TYPE_OFFSET = 50;

    /**
     * Where {@link #liquidityFlag()} starts, from the message's start.
     */
    public static final int LIQUIDITY_FLAG_OFFSET = 51;

    /**
     * Where {@link #origOrderUser()} starts, from the message's start.
     */
    public static final int ORIG_ORDER_USER_OFFSET = 52;

    /**
     * Where {@link #quoteEntryOpen()} starts, from the message's start.
     */
    public static final int QUOTE_ENTRY_OPEN_OFFSET = 60;

    /**
     * Where {@link #quoteCancelEntriesGroupsBlockLength()} starts, from the message's start.
     */
    public static final int QUOTE_CANCEL_ENTRIES_GROUPS_BLOCK_LENGTH_OFFSET = 61;

    /**
     * Where {@link #quoteCancelEntriesGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int QUOTE_CANCEL_ENTRIES_GROUPS_NUM_IN_GROUP_OFFSET = 63;

    /**
     * Where {@link #quoteCancelEntriesGroup()} starts, from the message's start.
     */
    public static final int QUOTE_CANCEL_ENTRIES_GROUP_OFFSET = 64;

    private final TextView senderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView locationView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView origOrderUserView = new TextView(8, (byte) '\u0000', false, true);

    private final QuoteCancelEntriesGroupList quoteCancelEntriesGroupList = new QuoteCancelEntriesGroupList();

    private final QuoteCancelSetsGroupList quoteCancelSetsGroupList = new QuoteCancelSetsGroupList();

    private int quoteCancelEntriesGroupStart;

    private int quoteCancelEntriesGroupCount;

    private int quoteCancelEntriesGroupStride;

    private int quoteCancelEntriesGroupEnd;

    private int quoteCancelSetsGroupStart;

    private int quoteCancelSetsGroupCount;

    private int quoteCancelSetsGroupStride;

    private int quoteCancelSetsGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteCancel() {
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

        at = QUOTE_CANCEL_ENTRIES_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = quoteCancelEntriesGroupsNumInGroup();
        stride = quoteCancelEntriesGroupsBlockLength();
        if (stride < QuoteCancelEntriesGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Quote Cancel states its Quote Cancel Entries Group entries are " + stride + " bytes, fewer than the " + QuoteCancelEntriesGroupEntry.BYTE_LENGTH + " this library reads");
        }
        quoteCancelEntriesGroupStart = (int) at;
        quoteCancelEntriesGroupCount = (int) count;
        quoteCancelEntriesGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        quoteCancelEntriesGroupEnd = (int) at;

        at = quoteCancelEntriesGroupEnd + 3;
        if (end - offset < at) {
            return (int) at;
        }
        count = quoteCancelSetsGroupsNumInGroup();
        stride = quoteCancelSetsGroupsBlockLength();
        if (stride < QuoteCancelSetsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Quote Cancel states its Quote Cancel Sets Group entries are " + stride + " bytes, fewer than the " + QuoteCancelSetsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        quoteCancelSetsGroupStart = (int) at;
        quoteCancelSetsGroupCount = (int) count;
        quoteCancelSetsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        quoteCancelSetsGroupEnd = (int) at;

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
     * Identifies the type of Quote Cancel. A working quote can be cancelled by providing either it's instrument, instrument group or by cancelling all.
     *
     * @return the value, or null when the protocol declares none for {@link #quoteCancelTypeRaw()}
     */
    public QuoteCancelType quoteCancelType() {
        return QuoteCancelType.get(quoteCancelTypeRaw());
    }

    /**
     * Identifies the type of Quote Cancel. A working quote can be cancelled by providing either it's instrument, instrument group or by cancelling all.
     *
     * @return the value as it was sent
     */
    public short quoteCancelTypeRaw() {
        return (short) (buffer.getByte(offset + QUOTE_CANCEL_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Field added to capture if an order was submitted for market making obligation or not. Applicable only for EU BrokerTec and EBS MiFID regulated instruments
     *
     * @return the value, or null when the protocol declares none for {@link #liquidityFlagRaw()}
     */
    public LiquidityFlag liquidityFlag() {
        return LiquidityFlag.get(liquidityFlagRaw());
    }

    /**
     * Field added to capture if an order was submitted for market making obligation or not. Applicable only for EU BrokerTec and EBS MiFID regulated instruments
     *
     * @return the value as it was sent
     */
    public short liquidityFlagRaw() {
        return (short) (buffer.getByte(offset + LIQUIDITY_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Represents the original sender comp for whom orders or quotes are to be cancelled
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView origOrderUser() {
        return origOrderUserView.wrap(buffer, offset + ORIG_ORDER_USER_OFFSET);
    }

    /**
     * Represents the original sender comp for whom orders or quotes are to be cancelled
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long origOrderUserRaw() {
        return Codec.getLongBE(buffer, offset + ORIG_ORDER_USER_OFFSET);
    }

    /**
     * A boolean value indicating if new quotes should be rejected for the sender comp for whom quotes are being cancelled on behalf; also to be used to reset such a block on mass quotes being sent by the blocked sender comp
     *
     * @return the value, or null when the protocol declares none for {@link #quoteEntryOpenRaw()}
     */
    public QuoteEntryOpen quoteEntryOpen() {
        return QuoteEntryOpen.get(quoteEntryOpenRaw());
    }

    /**
     * A boolean value indicating if new quotes should be rejected for the sender comp for whom quotes are being cancelled on behalf; also to be used to reset such a block on mass quotes being sent by the blocked sender comp
     *
     * @return the value as it was sent
     */
    public short quoteEntryOpenRaw() {
        return (short) (buffer.getByte(offset + QUOTE_ENTRY_OPEN_OFFSET) & 0xFF);
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int quoteCancelEntriesGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + QUOTE_CANCEL_ENTRIES_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short quoteCancelEntriesGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + QUOTE_CANCEL_ENTRIES_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int quoteCancelSetsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfQuoteCancelSetsGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfQuoteCancelSetsGroupsBlockLength() {
        return quoteCancelEntriesGroupEnd;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short quoteCancelSetsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfQuoteCancelSetsGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfQuoteCancelSetsGroupsNumInGroup() {
        return quoteCancelEntriesGroupEnd + 2;
    }

    /**
     * The number of quote entries for quote sets, instruments, product group, cancel all; 298=1 (1 to 100); 298=3 (1); 298=4 (1); 298=100 (1 to 15)
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #quoteCancelEntriesGroupsNumInGroup()} counts
     */
    public QuoteCancelEntriesGroupList quoteCancelEntriesGroup() {
        return quoteCancelEntriesGroupList.wrap(buffer, offset + quoteCancelEntriesGroupStart, quoteCancelEntriesGroupCount, quoteCancelEntriesGroupStride);
    }

    /**
     * The number of sets of quotes in the message. Conditionally required if 298=100
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #quoteCancelSetsGroupsNumInGroup()} counts
     */
    public QuoteCancelSetsGroupList quoteCancelSetsGroup() {
        return quoteCancelSetsGroupList.wrap(buffer, offset + quoteCancelSetsGroupStart, quoteCancelSetsGroupCount, quoteCancelSetsGroupStride);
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
        QuoteCancelType quoteCancelType = quoteCancelType();
        if (quoteCancelType == null) {
            builder.append(", quoteCancelType=").append(quoteCancelTypeRaw());
        }
        else {
            builder.append(", quoteCancelType=").append(quoteCancelType.name());
        }
        LiquidityFlag liquidityFlag = liquidityFlag();
        if (liquidityFlag == null) {
            builder.append(", liquidityFlag=").append(liquidityFlagRaw());
        }
        else {
            builder.append(", liquidityFlag=").append(liquidityFlag.name());
        }
        builder.append(", origOrderUser=").append(origOrderUser());
        QuoteEntryOpen quoteEntryOpen = quoteEntryOpen();
        if (quoteEntryOpen == null) {
            builder.append(", quoteEntryOpen=").append(quoteEntryOpenRaw());
        }
        else {
            builder.append(", quoteEntryOpen=").append(quoteEntryOpen.name());
        }
        builder.append(", quoteCancelEntriesGroupsBlockLength=").append(quoteCancelEntriesGroupsBlockLength());
        builder.append(", quoteCancelEntriesGroupsNumInGroup=").append(quoteCancelEntriesGroupsNumInGroup());
        builder.append(", quoteCancelSetsGroupsBlockLength=").append(quoteCancelSetsGroupsBlockLength());
        builder.append(", quoteCancelSetsGroupsNumInGroup=").append(quoteCancelSetsGroupsNumInGroup());
        builder.append(", quoteCancelEntriesGroup=[");
        QuoteCancelEntriesGroupList entries = quoteCancelEntriesGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", quoteCancelSetsGroup=[");
        QuoteCancelSetsGroupList entries1 = quoteCancelSetsGroup();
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
