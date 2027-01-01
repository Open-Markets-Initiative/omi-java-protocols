package omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.messages.application;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.enums.LastFragment;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.enums.LiquidityFlag;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.enums.ManualOrderIndicator;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.enums.MassActionOrdTyp;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.enums.MassActionResponse;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.enums.MassActionScope;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.enums.MassCancelRequestType;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.enums.MassCancelTif;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.enums.PossRetransFlag;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.enums.SideOptional;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.enums.SplitMsg;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.groups.AffectedOrdersGroupEntry;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.groups.AffectedOrdersGroupList;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.types.DecodeException;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.types.Flyweight;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.types.Message;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.types.TextView;

/**
 * Represents the OrderMassActionReport message from the iLink3 protocol.
 *
 * <p>
 * An Order Mass Action Report is used to acknowledge an Order Mass Action Request.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderMassActionReport extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Mass Action Report";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 133;

    /**
     * Where {@link #seqNum()} starts, from the message's start.
     */
    public static final int SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #uuid()} starts, from the message's start.
     */
    public static final int UUID_OFFSET = 4;

    /**
     * Where {@link #senderId()} starts, from the message's start.
     */
    public static final int SENDER_ID_OFFSET = 12;

    /**
     * Where {@link #partyDetailsListReqId()} starts, from the message's start.
     */
    public static final int PARTY_DETAILS_LIST_REQ_ID_OFFSET = 32;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 40;

    /**
     * Where {@link #sendingTimeEpoch()} starts, from the message's start.
     */
    public static final int SENDING_TIME_EPOCH_OFFSET = 48;

    /**
     * Where {@link #orderRequestId()} starts, from the message's start.
     */
    public static final int ORDER_REQUEST_ID_OFFSET = 56;

    /**
     * Where {@link #massActionReportId()} starts, from the message's start.
     */
    public static final int MASS_ACTION_REPORT_ID_OFFSET = 64;

    /**
     * Where {@link #securityGroup()} starts, from the message's start.
     */
    public static final int SECURITY_GROUP_OFFSET = 72;

    /**
     * Where {@link #location()} starts, from the message's start.
     */
    public static final int LOCATION_OFFSET = 78;

    /**
     * Where {@link #securityIdOptional()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OPTIONAL_OFFSET = 83;

    /**
     * Where {@link #delayDuration()} starts, from the message's start.
     */
    public static final int DELAY_DURATION_OFFSET = 87;

    /**
     * Where {@link #massActionResponse()} starts, from the message's start.
     */
    public static final int MASS_ACTION_RESPONSE_OFFSET = 89;

    /**
     * Where {@link #manualOrderIndicator()} starts, from the message's start.
     */
    public static final int MANUAL_ORDER_INDICATOR_OFFSET = 90;

    /**
     * Where {@link #massActionScope()} starts, from the message's start.
     */
    public static final int MASS_ACTION_SCOPE_OFFSET = 91;

    /**
     * Where {@link #totalAffectedOrders()} starts, from the message's start.
     */
    public static final int TOTAL_AFFECTED_ORDERS_OFFSET = 92;

    /**
     * Where {@link #lastFragment()} starts, from the message's start.
     */
    public static final int LAST_FRAGMENT_OFFSET = 96;

    /**
     * Where {@link #massActionRejectReason()} starts, from the message's start.
     */
    public static final int MASS_ACTION_REJECT_REASON_OFFSET = 97;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 98;

    /**
     * Where {@link #massCancelRequestType()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_REQUEST_TYPE_OFFSET = 99;

    /**
     * Where {@link #sideOptional()} starts, from the message's start.
     */
    public static final int SIDE_OPTIONAL_OFFSET = 100;

    /**
     * Where {@link #massActionOrdTyp()} starts, from the message's start.
     */
    public static final int MASS_ACTION_ORD_TYP_OFFSET = 101;

    /**
     * Where {@link #massCancelTif()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_TIF_OFFSET = 102;

    /**
     * Where {@link #splitMsg()} starts, from the message's start.
     */
    public static final int SPLIT_MSG_OFFSET = 103;

    /**
     * Where {@link #liquidityFlag()} starts, from the message's start.
     */
    public static final int LIQUIDITY_FLAG_OFFSET = 104;

    /**
     * Where {@link #possRetransFlag()} starts, from the message's start.
     */
    public static final int POSS_RETRANS_FLAG_OFFSET = 105;

    /**
     * Where {@link #delayToTime()} starts, from the message's start.
     */
    public static final int DELAY_TO_TIME_OFFSET = 106;

    /**
     * Where {@link #origOrderUser()} starts, from the message's start.
     */
    public static final int ORIG_ORDER_USER_OFFSET = 114;

    /**
     * Where {@link #cancelText()} starts, from the message's start.
     */
    public static final int CANCEL_TEXT_OFFSET = 122;

    /**
     * Where {@link #affectedOrdersGroupsBlockLength()} starts, from the message's start.
     */
    public static final int AFFECTED_ORDERS_GROUPS_BLOCK_LENGTH_OFFSET = 130;

    /**
     * Where {@link #affectedOrdersGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int AFFECTED_ORDERS_GROUPS_NUM_IN_GROUP_OFFSET = 132;

    /**
     * Where {@link #affectedOrdersGroup()} starts, from the message's start.
     */
    public static final int AFFECTED_ORDERS_GROUP_OFFSET = 133;

    private final TextView senderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView securityGroupView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView locationView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView origOrderUserView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView cancelTextView = new TextView(8, (byte) '\u0000', false, true);

    private final AffectedOrdersGroupList affectedOrdersGroupList = new AffectedOrdersGroupList();

    private int affectedOrdersGroupStart;

    private int affectedOrdersGroupCount;

    private int affectedOrdersGroupStride;

    private int affectedOrdersGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderMassActionReport() {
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

        at = AFFECTED_ORDERS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = affectedOrdersGroupsNumInGroup();
        stride = affectedOrdersGroupsBlockLength();
        if (stride < AffectedOrdersGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Order Mass Action Report states its Affected Orders Group entries are " + stride + " bytes, fewer than the " + AffectedOrdersGroupEntry.BYTE_LENGTH + " this library reads");
        }
        affectedOrdersGroupStart = (int) at;
        affectedOrdersGroupCount = (int) count;
        affectedOrdersGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        affectedOrdersGroupEnd = (int) at;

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
     * Time the transaction represented by this ExecutionReport (35=8) occurred. Expressed as nanoseconds since epoch time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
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
     * Use OrderRequestID to identify a request to enter, modify or delete an order and echo the value on the ExecutionReport representing the response
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderRequestId() {
        return Codec.getLongLE(buffer, offset + ORDER_REQUEST_ID_OFFSET);
    }

    /**
     * Unique ID of Order Mass Action Report as assigned by CME. If fragmented then all messages must have the same value.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long massActionReportId() {
        return Codec.getLongLE(buffer, offset + MASS_ACTION_REPORT_ID_OFFSET);
    }

    /**
     * Specifies the Product Group for which working orders should be cancelled. Conditionally required if MassActionScope="Product Group" (Tag1374=10). Will be ignored if present for any other criteria specified in MassActionScope besides Product Group
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityGroup() {
        return securityGroupView.wrap(buffer, offset + SECURITY_GROUP_OFFSET);
    }

    /**
     * Specifies the Product Group for which working orders should be cancelled. Conditionally required if MassActionScope="Product Group" (Tag1374=10). Will be ignored if present for any other criteria specified in MassActionScope besides Product Group
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityGroupRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SECURITY_GROUP_OFFSET);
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
     * Conditionally required if MassActionScope="Instrument" (Tag 1374=1). Will be ignored if present for any other criteria specified in MassActionScope besides Instrument
     *
     * @return the value
     */
    public int securityIdOptional() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_OPTIONAL_OFFSET);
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
     * Specifies the action taken by CME when it received the Order Mass Action Request.
     *
     * @return the value, or null when the protocol declares none for {@link #massActionResponseRaw()}
     */
    public MassActionResponse massActionResponse() {
        return MassActionResponse.get(massActionResponseRaw());
    }

    /**
     * Specifies the action taken by CME when it received the Order Mass Action Request.
     *
     * @return the value as it was sent
     */
    public short massActionResponseRaw() {
        return (short) (buffer.getByte(offset + MASS_ACTION_RESPONSE_OFFSET) & 0xFF);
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
     * Specifies the scope of the action
     *
     * @return the value, or null when the protocol declares none for {@link #massActionScopeRaw()}
     */
    public MassActionScope massActionScope() {
        return MassActionScope.get(massActionScopeRaw());
    }

    /**
     * Specifies the scope of the action
     *
     * @return the value as it was sent
     */
    public short massActionScopeRaw() {
        return (short) (buffer.getByte(offset + MASS_ACTION_SCOPE_OFFSET) & 0xFF);
    }

    /**
     * Total number of orders affected by the Order Mass Action Request. Will be returned as zero for rejects or if request is accepted but no orders could be cancelled. If fragmented then this is the sum of NoAffectedOrders across all messages with the same MassActionReportID. Otherwise will have same value as NoAffectedOrders when one or more orders is cancelled.
     *
     * @return the value
     */
    public long totalAffectedOrders() {
        return Codec.getIntLE(buffer, offset + TOTAL_AFFECTED_ORDERS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates whether the message is the last message in a sequence of messages to support fragmentation
     *
     * @return the value, or null when the protocol declares none for {@link #lastFragmentRaw()}
     */
    public LastFragment lastFragment() {
        return LastFragment.get(lastFragmentRaw());
    }

    /**
     * Indicates whether the message is the last message in a sequence of messages to support fragmentation
     *
     * @return the value as it was sent
     */
    public short lastFragmentRaw() {
        return (short) (buffer.getByte(offset + LAST_FRAGMENT_OFFSET) & 0xFF);
    }

    /**
     * Reason Order Mass Action Request was rejected. Required if Mass Action Response=0.
     *
     * @return the value
     */
    public short massActionRejectReason() {
        return (short) (buffer.getByte(offset + MASS_ACTION_REJECT_REASON_OFFSET) & 0xFF);
    }

    /**
     * Specifies the market segment (physical match engine partition) for which working orders should be cancelled. Conditionally Required if MassActionScope="Market Segment" (Tag 1374=9). Will be ignored if present for any other criteria specified in MassActionScope besides Market Segment
     *
     * @return the value
     */
    public short marketSegmentId() {
        return (short) (buffer.getByte(offset + MARKET_SEGMENT_ID_OFFSET) & 0xFF);
    }

    /**
     * If present — specifies the scope of the OrderMassActionRequest within the context of Session and Firm. If absent then all orders belonging to Session and Firm combination will be cancelled for specified MassActionScope
     *
     * @return the value, or null when the protocol declares none for {@link #massCancelRequestTypeRaw()}
     */
    public MassCancelRequestType massCancelRequestType() {
        return MassCancelRequestType.get(massCancelRequestTypeRaw());
    }

    /**
     * If present — specifies the scope of the OrderMassActionRequest within the context of Session and Firm. If absent then all orders belonging to Session and Firm combination will be cancelled for specified MassActionScope
     *
     * @return the value as it was sent
     */
    public short massCancelRequestTypeRaw() {
        return (short) (buffer.getByte(offset + MASS_CANCEL_REQUEST_TYPE_OFFSET) & 0xFF);
    }

    /**
     * If provided then only orders belonging to one side will be cancelled. If absent then orders belonging to both sides will be cancelled
     *
     * @return the value, or null when the protocol declares none for {@link #sideOptionalRaw()}
     */
    public SideOptional sideOptional() {
        return SideOptional.get(sideOptionalRaw());
    }

    /**
     * If provided then only orders belonging to one side will be cancelled. If absent then orders belonging to both sides will be cancelled
     *
     * @return the value as it was sent
     */
    public short sideOptionalRaw() {
        return (short) (buffer.getByte(offset + SIDE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * If provided then only orders of this type will be cancelled. If absent then all order types will be cancelled
     *
     * @return the value, or null when the protocol declares none for {@link #massActionOrdTypRaw()}
     */
    public MassActionOrdTyp massActionOrdTyp() {
        return MassActionOrdTyp.get(massActionOrdTypRaw());
    }

    /**
     * If provided then only orders of this type will be cancelled. If absent then all order types will be cancelled
     *
     * @return the value as it was sent
     */
    public char massActionOrdTypRaw() {
        return (char) (buffer.getByte(offset + MASS_ACTION_ORD_TYP_OFFSET) & 0xFF);
    }

    /**
     * If provided then only orders with this qualifier will be cancelled. If absent then all Day &amp; GT orders will be cancelled
     *
     * @return the value, or null when the protocol declares none for {@link #massCancelTifRaw()}
     */
    public MassCancelTif massCancelTif() {
        return MassCancelTif.get(massCancelTifRaw());
    }

    /**
     * If provided then only orders with this qualifier will be cancelled. If absent then all Day &amp; GT orders will be cancelled
     *
     * @return the value as it was sent
     */
    public short massCancelTifRaw() {
        return (short) (buffer.getByte(offset + MASS_CANCEL_TIF_OFFSET) & 0xFF);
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
     * Represents the sender comp which initiated the cancellation of orders or quotes for the original sender comp
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cancelText() {
        return cancelTextView.wrap(buffer, offset + CANCEL_TEXT_OFFSET);
    }

    /**
     * Represents the sender comp which initiated the cancellation of orders or quotes for the original sender comp
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long cancelTextRaw() {
        return Codec.getLongBE(buffer, offset + CANCEL_TEXT_OFFSET);
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int affectedOrdersGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + AFFECTED_ORDERS_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short affectedOrdersGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + AFFECTED_ORDERS_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * Total number of order identifiers affected by the OrderMass Action Request. Only used if orders could actually be cancelled otherwise will be set to zero. Must be followed by OrigCIOrdID
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #affectedOrdersGroupsNumInGroup()} counts
     */
    public AffectedOrdersGroupList affectedOrdersGroup() {
        return affectedOrdersGroupList.wrap(buffer, offset + affectedOrdersGroupStart, affectedOrdersGroupCount, affectedOrdersGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("seqNum=").append(seqNum());
        builder.append(", uuid=").append(Long.toUnsignedString(uuid()));
        builder.append(", senderId=").append(senderId());
        builder.append(", partyDetailsListReqId=").append(Long.toUnsignedString(partyDetailsListReqId()));
        builder.append(", transactTime=").append(transactTime());
        builder.append(", sendingTimeEpoch=").append(sendingTimeEpoch());
        builder.append(", orderRequestId=").append(Long.toUnsignedString(orderRequestId()));
        builder.append(", massActionReportId=").append(Long.toUnsignedString(massActionReportId()));
        builder.append(", securityGroup=").append(securityGroup());
        builder.append(", location=").append(location());
        builder.append(", securityIdOptional=").append(securityIdOptional());
        builder.append(", delayDuration=").append(delayDuration());
        MassActionResponse massActionResponse = massActionResponse();
        if (massActionResponse == null) {
            builder.append(", massActionResponse=").append(massActionResponseRaw());
        }
        else {
            builder.append(", massActionResponse=").append(massActionResponse.name());
        }
        ManualOrderIndicator manualOrderIndicator = manualOrderIndicator();
        if (manualOrderIndicator == null) {
            builder.append(", manualOrderIndicator=").append(manualOrderIndicatorRaw());
        }
        else {
            builder.append(", manualOrderIndicator=").append(manualOrderIndicator.name());
        }
        MassActionScope massActionScope = massActionScope();
        if (massActionScope == null) {
            builder.append(", massActionScope=").append(massActionScopeRaw());
        }
        else {
            builder.append(", massActionScope=").append(massActionScope.name());
        }
        builder.append(", totalAffectedOrders=").append(totalAffectedOrders());
        LastFragment lastFragment = lastFragment();
        if (lastFragment == null) {
            builder.append(", lastFragment=").append(lastFragmentRaw());
        }
        else {
            builder.append(", lastFragment=").append(lastFragment.name());
        }
        builder.append(", massActionRejectReason=").append(massActionRejectReason());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        MassCancelRequestType massCancelRequestType = massCancelRequestType();
        if (massCancelRequestType == null) {
            builder.append(", massCancelRequestType=").append(massCancelRequestTypeRaw());
        }
        else {
            builder.append(", massCancelRequestType=").append(massCancelRequestType.name());
        }
        SideOptional sideOptional = sideOptional();
        if (sideOptional == null) {
            builder.append(", sideOptional=").append(sideOptionalRaw());
        }
        else {
            builder.append(", sideOptional=").append(sideOptional.name());
        }
        MassActionOrdTyp massActionOrdTyp = massActionOrdTyp();
        if (massActionOrdTyp == null) {
            builder.append(", massActionOrdTyp=").append(massActionOrdTypRaw());
        }
        else {
            builder.append(", massActionOrdTyp=").append(massActionOrdTyp.name());
        }
        MassCancelTif massCancelTif = massCancelTif();
        if (massCancelTif == null) {
            builder.append(", massCancelTif=").append(massCancelTifRaw());
        }
        else {
            builder.append(", massCancelTif=").append(massCancelTif.name());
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
        PossRetransFlag possRetransFlag = possRetransFlag();
        if (possRetransFlag == null) {
            builder.append(", possRetransFlag=").append(possRetransFlagRaw());
        }
        else {
            builder.append(", possRetransFlag=").append(possRetransFlag.name());
        }
        builder.append(", delayToTime=").append(Long.toUnsignedString(delayToTime()));
        builder.append(", origOrderUser=").append(origOrderUser());
        builder.append(", cancelText=").append(cancelText());
        builder.append(", affectedOrdersGroupsBlockLength=").append(affectedOrdersGroupsBlockLength());
        builder.append(", affectedOrdersGroupsNumInGroup=").append(affectedOrdersGroupsNumInGroup());
        builder.append(", affectedOrdersGroup=[");
        AffectedOrdersGroupList entries = affectedOrdersGroup();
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
