package omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.LiquidityFlag;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.ManualOrderIndicator;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.MmProtectionReset;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.PossRetransFlag;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.QuoteAckStatus;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.QuoteEntryControl;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.QuoteEntryOpen;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.ShortSaleType;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.SplitMsg;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups.QuoteAckEntriesGroupEntry;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups.QuoteAckEntriesGroupList;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.DecodeException;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Flyweight;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Message;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.TextView;

/**
 * Represents the MassQuoteAck message from the iLink3 protocol.
 *
 * <p>
 * The Mass Quote Acknowledgment message is used as the response to a Mass Quote to notify customers of accepted and rejected quotes.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassQuoteAck extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Quote Ack";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 355;

    /**
     * Where {@link #seqNum()} starts, from the message's start.
     */
    public static final int SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #uuid()} starts, from the message's start.
     */
    public static final int UUID_OFFSET = 4;

    /**
     * Where {@link #text()} starts, from the message's start.
     */
    public static final int TEXT_OFFSET = 12;

    /**
     * Where {@link #senderId()} starts, from the message's start.
     */
    public static final int SENDER_ID_OFFSET = 268;

    /**
     * Where {@link #partyDetailsListReqId()} starts, from the message's start.
     */
    public static final int PARTY_DETAILS_LIST_REQ_ID_OFFSET = 288;

    /**
     * Where {@link #requestTime()} starts, from the message's start.
     */
    public static final int REQUEST_TIME_OFFSET = 296;

    /**
     * Where {@link #sendingTimeEpoch()} starts, from the message's start.
     */
    public static final int SENDING_TIME_EPOCH_OFFSET = 304;

    /**
     * Where {@link #quoteReqIdOptional()} starts, from the message's start.
     */
    public static final int QUOTE_REQ_ID_OPTIONAL_OFFSET = 312;

    /**
     * Where {@link #location()} starts, from the message's start.
     */
    public static final int LOCATION_OFFSET = 320;

    /**
     * Where {@link #quoteId()} starts, from the message's start.
     */
    public static final int QUOTE_ID_OFFSET = 325;

    /**
     * Where {@link #quoteRejectReason()} starts, from the message's start.
     */
    public static final int QUOTE_REJECT_REASON_OFFSET = 329;

    /**
     * Where {@link #delayDuration()} starts, from the message's start.
     */
    public static final int DELAY_DURATION_OFFSET = 331;

    /**
     * Where {@link #quoteAckStatus()} starts, from the message's start.
     */
    public static final int QUOTE_ACK_STATUS_OFFSET = 333;

    /**
     * Where {@link #manualOrderIndicator()} starts, from the message's start.
     */
    public static final int MANUAL_ORDER_INDICATOR_OFFSET = 334;

    /**
     * Where {@link #noProcessedEntries()} starts, from the message's start.
     */
    public static final int NO_PROCESSED_ENTRIES_OFFSET = 335;

    /**
     * Where {@link #mmProtectionReset()} starts, from the message's start.
     */
    public static final int MM_PROTECTION_RESET_OFFSET = 336;

    /**
     * Where {@link #splitMsg()} starts, from the message's start.
     */
    public static final int SPLIT_MSG_OFFSET = 337;

    /**
     * Where {@link #liquidityFlag()} starts, from the message's start.
     */
    public static final int LIQUIDITY_FLAG_OFFSET = 338;

    /**
     * Where {@link #shortSaleType()} starts, from the message's start.
     */
    public static final int SHORT_SALE_TYPE_OFFSET = 339;

    /**
     * Where {@link #totNoQuoteEntriesOptional()} starts, from the message's start.
     */
    public static final int TOT_NO_QUOTE_ENTRIES_OPTIONAL_OFFSET = 340;

    /**
     * Where {@link #possRetransFlag()} starts, from the message's start.
     */
    public static final int POSS_RETRANS_FLAG_OFFSET = 341;

    /**
     * Where {@link #delayToTime()} starts, from the message's start.
     */
    public static final int DELAY_TO_TIME_OFFSET = 342;

    /**
     * Where {@link #quoteEntryOpen()} starts, from the message's start.
     */
    public static final int QUOTE_ENTRY_OPEN_OFFSET = 350;

    /**
     * Where {@link #quoteEntryControl()} starts, from the message's start.
     */
    public static final int QUOTE_ENTRY_CONTROL_OFFSET = 351;

    /**
     * Where {@link #quoteAckEntriesGroupsBlockLength()} starts, from the message's start.
     */
    public static final int QUOTE_ACK_ENTRIES_GROUPS_BLOCK_LENGTH_OFFSET = 352;

    /**
     * Where {@link #quoteAckEntriesGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int QUOTE_ACK_ENTRIES_GROUPS_NUM_IN_GROUP_OFFSET = 354;

    /**
     * Where {@link #quoteAckEntriesGroup()} starts, from the message's start.
     */
    public static final int QUOTE_ACK_ENTRIES_GROUP_OFFSET = 355;

    private final TextView textView = new TextView(256, (byte) '\u0000', false, true);

    private final TextView senderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView locationView = new TextView(5, (byte) '\u0000', false, true);

    private final QuoteAckEntriesGroupList quoteAckEntriesGroupList = new QuoteAckEntriesGroupList();

    private int quoteAckEntriesGroupStart;

    private int quoteAckEntriesGroupCount;

    private int quoteAckEntriesGroupStride;

    private int quoteAckEntriesGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassQuoteAck() {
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

        at = QUOTE_ACK_ENTRIES_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = quoteAckEntriesGroupsNumInGroup();
        stride = quoteAckEntriesGroupsBlockLength();
        if (stride < QuoteAckEntriesGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Mass Quote Ack states its Quote Ack Entries Group entries are " + stride + " bytes, fewer than the " + QuoteAckEntriesGroupEntry.BYTE_LENGTH + " this library reads");
        }
        quoteAckEntriesGroupStart = (int) at;
        quoteAckEntriesGroupCount = (int) count;
        quoteAckEntriesGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        quoteAckEntriesGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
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
     * Session Identifier defined as type long (uInt64); recommended to use timestamp as number of microseconds since epoch (Jan 1, 1970)
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long uuid() {
        return Codec.getLongLE(buffer, offset + UUID_OFFSET);
    }

    /**
     * Reject reason details. Will be used only for descriptive rejects
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView text() {
        return textView.wrap(buffer, offset + TEXT_OFFSET);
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
     * Refers to the ID of the related PartyDetailsDefinitionRequest message which will logically be tied to this message
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long partyDetailsListReqId() {
        return Codec.getLongLE(buffer, offset + PARTY_DETAILS_LIST_REQ_ID_OFFSET);
    }

    /**
     * Information carried on a response to convey the time (UTC) when the request was received by the MSGW application. UTC timestamps are sent in number of nanoseconds since the UNIX epoch with microsecond precision
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestTime() {
        return Codec.getLongLE(buffer, offset + REQUEST_TIME_OFFSET);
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
     * Unique identifier for quote request being responded to
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quoteReqIdOptional() {
        return Codec.getLongLE(buffer, offset + QUOTE_REQ_ID_OPTIONAL_OFFSET);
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
     * Contains reason (error code) the corresponding MassQuote message has been rejected. When this tag is returned, all quotes in the corresponding Mass Quote message are rejected.
     *
     * @return the value
     */
    public int quoteRejectReason() {
        return Codec.getShortLE(buffer, offset + QUOTE_REJECT_REASON_OFFSET) & 0xFFFF;
    }

    /**
     * Not being currently used
     *
     * @return the value
     */
    public int delayDuration() {
        return Codec.getShortLE(buffer, offset + DELAY_DURATION_OFFSET) & 0xFFFF;
    }

    /**
     * Identifies the status of the quote acknowledgement.
     *
     * @return the value, or null when the protocol declares none for {@link #quoteAckStatusRaw()}
     */
    public QuoteAckStatus quoteAckStatus() {
        return QuoteAckStatus.get(quoteAckStatusRaw());
    }

    /**
     * Identifies the status of the quote acknowledgement.
     *
     * @return the value as it was sent
     */
    public short quoteAckStatusRaw() {
        return (short) (buffer.getByte(offset + QUOTE_ACK_STATUS_OFFSET) & 0xFF);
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
     * Number of quotes that have been accepted from the corresponding inbound message
     *
     * @return the value
     */
    public short noProcessedEntries() {
        return (short) (buffer.getByte(offset + NO_PROCESSED_ENTRIES_OFFSET) & 0xFF);
    }

    /**
     * When market maker protection is triggered CME will not accept any new quotes from the market maker for that product group until it receives a mass quote message with the MMProtectionReset flag set to true
     *
     * @return the value, or null when the protocol declares none for {@link #mmProtectionResetRaw()}
     */
    public MmProtectionReset mmProtectionReset() {
        return MmProtectionReset.get(mmProtectionResetRaw());
    }

    /**
     * When market maker protection is triggered CME will not accept any new quotes from the market maker for that product group until it receives a mass quote message with the MMProtectionReset flag set to true
     *
     * @return the value as it was sent
     */
    public short mmProtectionResetRaw() {
        return (short) (buffer.getByte(offset + MM_PROTECTION_RESET_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether a message was delayed as a result of being split among multiple packets (0) or if a message was delayed as a result of TCP re-transmission (1) or if a complete message was delayed due to a previously submitted split or out of order message (2). If absent then the message was not delayed and was neither split nor received out of order
     *
     * @return the value, or null when the protocol declares none for {@link #splitMsgRaw()}
     */
    public SplitMsg splitMsg() {
        return SplitMsg.get(splitMsgRaw());
    }

    /**
     * Indicates whether a message was delayed as a result of being split among multiple packets (0) or if a message was delayed as a result of TCP re-transmission (1) or if a complete message was delayed due to a previously submitted split or out of order message (2). If absent then the message was not delayed and was neither split nor received out of order
     *
     * @return the value as it was sent
     */
    public short splitMsgRaw() {
        return (short) (buffer.getByte(offset + SPLIT_MSG_OFFSET) & 0xFF);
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
     * Indicates the type of short sale. Will not be used for Buy orders but Sell orders should have this tag populated for MiFID
     *
     * @return the value, or null when the protocol declares none for {@link #shortSaleTypeRaw()}
     */
    public ShortSaleType shortSaleType() {
        return ShortSaleType.get(shortSaleTypeRaw());
    }

    /**
     * Indicates the type of short sale. Will not be used for Buy orders but Sell orders should have this tag populated for MiFID
     *
     * @return the value as it was sent
     */
    public short shortSaleTypeRaw() {
        return (short) (buffer.getByte(offset + SHORT_SALE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Total number of quotes for the quote set across all messages. Should be the sum of all NoQuoteEntries in each message that has repeating quotes that are part of the same quote set. Required if NoQuoteEntries is greater than 0. Since fragmentation is not supported in practice this will always be equal to the value of NoQuoteEntries.
     *
     * @return the value
     */
    public short totNoQuoteEntriesOptional() {
        return (short) (buffer.getByte(offset + TOT_NO_QUOTE_ENTRIES_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * Flags message as possible retransmission. This will convey whether a message is an original transmission or duplicate in response to RetransmissionRequest. This will become pertinent when original messages get interleaved with Retransmission responses
     *
     * @return the value, or null when the protocol declares none for {@link #possRetransFlagRaw()}
     */
    public PossRetransFlag possRetransFlag() {
        return PossRetransFlag.get(possRetransFlagRaw());
    }

    /**
     * Flags message as possible retransmission. This will convey whether a message is an original transmission or duplicate in response to RetransmissionRequest. This will become pertinent when original messages get interleaved with Retransmission responses
     *
     * @return the value as it was sent
     */
    public short possRetransFlagRaw() {
        return (short) (buffer.getByte(offset + POSS_RETRANS_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the amount of time that a message was delayed as a result of being split (9553=0) or as a result of being out of order due to TCP retransmission (9553=1) or as a result of being queued behind a split message (9553=2). Represented as number of nanoseconds in unix epoch format (since Jan 1, 1970). Subtracting this number from FIFO time will represent original received time of delayed message
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long delayToTime() {
        return Codec.getLongLE(buffer, offset + DELAY_TO_TIME_OFFSET);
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
    public int quoteAckEntriesGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + QUOTE_ACK_ENTRIES_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short quoteAckEntriesGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + QUOTE_ACK_ENTRIES_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * The number of quoute entries for a quote set.
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #quoteAckEntriesGroupsNumInGroup()} counts
     */
    public QuoteAckEntriesGroupList quoteAckEntriesGroup() {
        return quoteAckEntriesGroupList.wrap(buffer, offset + quoteAckEntriesGroupStart, quoteAckEntriesGroupCount, quoteAckEntriesGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("seqNum=").append(seqNum());
        builder.append(", uuid=").append(Long.toUnsignedString(uuid()));
        builder.append(", text=").append(text());
        builder.append(", senderId=").append(senderId());
        builder.append(", partyDetailsListReqId=").append(Long.toUnsignedString(partyDetailsListReqId()));
        builder.append(", requestTime=").append(requestTime());
        builder.append(", sendingTimeEpoch=").append(sendingTimeEpoch());
        builder.append(", quoteReqIdOptional=").append(Long.toUnsignedString(quoteReqIdOptional()));
        builder.append(", location=").append(location());
        builder.append(", quoteId=").append(quoteId());
        builder.append(", quoteRejectReason=").append(quoteRejectReason());
        builder.append(", delayDuration=").append(delayDuration());
        QuoteAckStatus quoteAckStatus = quoteAckStatus();
        if (quoteAckStatus == null) {
            builder.append(", quoteAckStatus=").append(quoteAckStatusRaw());
        }
        else {
            builder.append(", quoteAckStatus=").append(quoteAckStatus.name());
        }
        ManualOrderIndicator manualOrderIndicator = manualOrderIndicator();
        if (manualOrderIndicator == null) {
            builder.append(", manualOrderIndicator=").append(manualOrderIndicatorRaw());
        }
        else {
            builder.append(", manualOrderIndicator=").append(manualOrderIndicator.name());
        }
        builder.append(", noProcessedEntries=").append(noProcessedEntries());
        MmProtectionReset mmProtectionReset = mmProtectionReset();
        if (mmProtectionReset == null) {
            builder.append(", mmProtectionReset=").append(mmProtectionResetRaw());
        }
        else {
            builder.append(", mmProtectionReset=").append(mmProtectionReset.name());
        }
        SplitMsg splitMsg = splitMsg();
        if (splitMsg == null) {
            builder.append(", splitMsg=").append(splitMsgRaw());
        }
        else {
            builder.append(", splitMsg=").append(splitMsg.name());
        }
        LiquidityFlag liquidityFlag = liquidityFlag();
        if (liquidityFlag == null) {
            builder.append(", liquidityFlag=").append(liquidityFlagRaw());
        }
        else {
            builder.append(", liquidityFlag=").append(liquidityFlag.name());
        }
        ShortSaleType shortSaleType = shortSaleType();
        if (shortSaleType == null) {
            builder.append(", shortSaleType=").append(shortSaleTypeRaw());
        }
        else {
            builder.append(", shortSaleType=").append(shortSaleType.name());
        }
        builder.append(", totNoQuoteEntriesOptional=").append(totNoQuoteEntriesOptional());
        PossRetransFlag possRetransFlag = possRetransFlag();
        if (possRetransFlag == null) {
            builder.append(", possRetransFlag=").append(possRetransFlagRaw());
        }
        else {
            builder.append(", possRetransFlag=").append(possRetransFlag.name());
        }
        builder.append(", delayToTime=").append(Long.toUnsignedString(delayToTime()));
        QuoteEntryOpen quoteEntryOpen = quoteEntryOpen();
        if (quoteEntryOpen == null) {
            builder.append(", quoteEntryOpen=").append(quoteEntryOpenRaw());
        }
        else {
            builder.append(", quoteEntryOpen=").append(quoteEntryOpen.name());
        }
        QuoteEntryControl quoteEntryControl = quoteEntryControl();
        if (quoteEntryControl == null) {
            builder.append(", quoteEntryControl=").append(quoteEntryControlRaw());
        }
        else {
            builder.append(", quoteEntryControl=").append(quoteEntryControl.name());
        }
        builder.append(", quoteAckEntriesGroupsBlockLength=").append(quoteAckEntriesGroupsBlockLength());
        builder.append(", quoteAckEntriesGroupsNumInGroup=").append(quoteAckEntriesGroupsNumInGroup());
        builder.append(", quoteAckEntriesGroup=[");
        QuoteAckEntriesGroupList entries = quoteAckEntriesGroup();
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
