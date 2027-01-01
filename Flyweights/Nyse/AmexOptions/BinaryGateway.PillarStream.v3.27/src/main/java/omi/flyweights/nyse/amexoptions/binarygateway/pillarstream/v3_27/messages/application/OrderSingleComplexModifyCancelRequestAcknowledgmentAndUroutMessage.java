package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.messages.application;

import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.enums.AckType;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.enums.BulkAction;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.enums.CancelScope;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.enums.LocateReqdU;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.enums.ReasonCode;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.enums.SideU;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.Codec;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.Flyweight;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.Message;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.TextView;

/**
 * Represents the OrderSingleComplexModifyCancelRequestAcknowledgmentAndUroutMessage message from the BinaryGateway protocol.
 *
 * <p>
 * Order Single/Complex Modify/Cancel Request Acknowledgment and UROUT Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderSingleComplexModifyCancelRequestAcknowledgmentAndUroutMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Single Complex Modify Cancel Request Acknowledgment And Urout Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 108;

    /**
     * Where {@link #transactTimeTimestamp()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 8;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 12;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 16;

    /**
     * Where {@link #refClOrdId()} starts, from the message's start.
     */
    public static final int REF_CL_ORD_ID_OFFSET = 24;

    /**
     * Where {@link #origClOrdId()} starts, from the message's start.
     */
    public static final int ORIG_CL_ORD_ID_OFFSET = 32;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 40;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 48;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 52;

    /**
     * Where {@link #sideU()} starts, from the message's start.
     */
    public static final int SIDE_U_OFFSET = 56;

    /**
     * Where {@link #locateReqdU()} starts, from the message's start.
     */
    public static final int LOCATE_REQD_U_OFFSET = 57;

    /**
     * Where {@link #reasonCode()} starts, from the message's start.
     */
    public static final int REASON_CODE_OFFSET = 58;

    /**
     * Where {@link #ackType()} starts, from the message's start.
     */
    public static final int ACK_TYPE_OFFSET = 60;

    /**
     * Where {@link #bitfieldFlowIndicator()} starts, from the message's start.
     */
    public static final int BITFIELD_FLOW_INDICATOR_OFFSET = 61;

    /**
     * Where {@link #userData()} starts, from the message's start.
     */
    public static final int USER_DATA_OFFSET = 62;

    /**
     * Where {@link #groupId()} starts, from the message's start.
     */
    public static final int GROUP_ID_OFFSET = 72;

    /**
     * Where {@link #marketMaker()} starts, from the message's start.
     */
    public static final int MARKET_MAKER_OFFSET = 76;

    /**
     * Where {@link #targetCancelUsername()} starts, from the message's start.
     */
    public static final int TARGET_CANCEL_USERNAME_OFFSET = 86;

    /**
     * Where {@link #targetCancelMpid()} starts, from the message's start.
     */
    public static final int TARGET_CANCEL_MPID_OFFSET = 102;

    /**
     * Where {@link #bulkAction()} starts, from the message's start.
     */
    public static final int BULK_ACTION_OFFSET = 106;

    /**
     * Where {@link #cancelScope()} starts, from the message's start.
     */
    public static final int CANCEL_SCOPE_OFFSET = 107;

    private final TextView mpidView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView userDataView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView marketMakerView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView targetCancelUsernameView = new TextView(16, (byte) ' ', false, true);

    private final TextView targetCancelMpidView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderSingleComplexModifyCancelRequestAcknowledgmentAndUroutMessage() {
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
     * Exchange application time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTimeTimestamp() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_TIMESTAMP_OFFSET);
    }

    /**
     * Identifier of the security; both sides of a cross must match
     *
     * @return the value
     */
    public long symbolId() {
        return Codec.getIntLE(buffer, offset + SYMBOL_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Firm identifier; must match original order on cancel/replace
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpid() {
        return mpidView.wrap(buffer, offset + MPID_OFFSET);
    }

    /**
     * Firm identifier; must match original order on cancel/replace
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mpidRaw() {
        return (Codec.getIntBE(buffer, offset + MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Exchange-assigned identifier of the most recent order
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Client-assigned identifier referencing the incoming modify, cancel, or bulk cancel request
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long refClOrdId() {
        return Codec.getLongLE(buffer, offset + REF_CL_ORD_ID_OFFSET);
    }

    /**
     * Original client order ID for cancel/replace; zero for new orders
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long origClOrdId() {
        return Codec.getLongLE(buffer, offset + ORIG_CL_ORD_ID_OFFSET);
    }

    /**
     * Order price; net limit price for complex orders
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Total order quantity
     *
     * @return the value
     */
    public long orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Remaining quantity open on the order
     *
     * @return the value
     */
    public long leavesQty() {
        return Codec.getIntLE(buffer, offset + LEAVES_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Optional side change; zero indicates no change
     *
     * @return the value, or null when the protocol declares none for {@link #sideURaw()}
     */
    public SideU sideU() {
        return SideU.get(sideURaw());
    }

    /**
     * Optional side change; zero indicates no change
     *
     * @return the value as it was sent
     */
    public short sideURaw() {
        return (short) (buffer.getByte(offset + SIDE_U_OFFSET) & 0xFF);
    }

    /**
     * Locate requirement indicator
     *
     * @return the value, or null when the protocol declares none for {@link #locateReqdURaw()}
     */
    public LocateReqdU locateReqdU() {
        return LocateReqdU.get(locateReqdURaw());
    }

    /**
     * Locate requirement indicator
     *
     * @return the value as it was sent
     */
    public short locateReqdURaw() {
        return (short) (buffer.getByte(offset + LOCATE_REQD_U_OFFSET) & 0xFF);
    }

    /**
     * Matching engine reason code qualifying the event
     *
     * @return the value, or null when the protocol declares none for {@link #reasonCodeRaw()}
     */
    public ReasonCode reasonCode() {
        return ReasonCode.get(reasonCodeRaw());
    }

    /**
     * Matching engine reason code qualifying the event
     *
     * @return the value as it was sent
     */
    public int reasonCodeRaw() {
        return Codec.getShortLE(buffer, offset + REASON_CODE_OFFSET) & 0xFFFF;
    }

    /**
     * Acknowledgement event type
     *
     * @return the value, or null when the protocol declares none for {@link #ackTypeRaw()}
     */
    public AckType ackType() {
        return AckType.get(ackTypeRaw());
    }

    /**
     * Acknowledgement event type
     *
     * @return the value as it was sent
     */
    public short ackTypeRaw() {
        return (short) (buffer.getByte(offset + ACK_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether the inbound message was throttled
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte bitfieldFlowIndicator() {
        return buffer.getByte(offset + BITFIELD_FLOW_INDICATOR_OFFSET);
    }

    /**
     * Indicates if inbound message was throttled
     *
     * @return bit 0 of {@link #bitfieldFlowIndicator()}
     */
    public boolean bitfieldFlowIndicatorThrottled() {
        return (bitfieldFlowIndicator() & 1L) != 0L;
    }

    /**
     * Reserved for future use
     *
     * @return bits 1 through 7 of {@link #bitfieldFlowIndicator()}
     */
    public int bitfieldFlowIndicatorUnused() {
        return (int) ((bitfieldFlowIndicator() >>> 1) & 0x7FL);
    }

    /**
     * Customer-defined free text with restricted ASCII characters
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView userData() {
        return userDataView.wrap(buffer, offset + USER_DATA_OFFSET);
    }

    /**
     * User-defined takedown group applied to all quotes in the message
     *
     * @return the value
     */
    public long groupId() {
        return Codec.getIntLE(buffer, offset + GROUP_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Market maker identifier required for market maker capacity
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketMaker() {
        return marketMakerView.wrap(buffer, offset + MARKET_MAKER_OFFSET);
    }

    /**
     * Optional username to scope cancellations to a specific session
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView targetCancelUsername() {
        return targetCancelUsernameView.wrap(buffer, offset + TARGET_CANCEL_USERNAME_OFFSET);
    }

    /**
     * Optional MPID to scope cancellations to a specific firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView targetCancelMpid() {
        return targetCancelMpidView.wrap(buffer, offset + TARGET_CANCEL_MPID_OFFSET);
    }

    /**
     * Optional MPID to scope cancellations to a specific firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long targetCancelMpidRaw() {
        return (Codec.getIntBE(buffer, offset + TARGET_CANCEL_MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Specifies cancel, block and cancel, or unblock action
     *
     * @return the value, or null when the protocol declares none for {@link #bulkActionRaw()}
     */
    public BulkAction bulkAction() {
        return BulkAction.get(bulkActionRaw());
    }

    /**
     * Specifies cancel, block and cancel, or unblock action
     *
     * @return the value as it was sent
     */
    public short bulkActionRaw() {
        return (short) (buffer.getByte(offset + BULK_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Specifies whether orders, quotes, or both are affected
     *
     * @return the value, or null when the protocol declares none for {@link #cancelScopeRaw()}
     */
    public CancelScope cancelScope() {
        return CancelScope.get(cancelScopeRaw());
    }

    /**
     * Specifies whether orders, quotes, or both are affected
     *
     * @return the value as it was sent
     */
    public short cancelScopeRaw() {
        return (short) (buffer.getByte(offset + CANCEL_SCOPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTimeTimestamp=").append(transactTimeTimestamp());
        builder.append(", symbolId=").append(symbolId());
        builder.append(", mpid=").append(mpid());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", refClOrdId=").append(Long.toUnsignedString(refClOrdId()));
        builder.append(", origClOrdId=").append(Long.toUnsignedString(origClOrdId()));
        builder.append(", price=").append(price());
        builder.append(", orderQty=").append(orderQty());
        builder.append(", leavesQty=").append(leavesQty());
        SideU sideU = sideU();
        if (sideU == null) {
            builder.append(", sideU=").append(sideURaw());
        }
        else {
            builder.append(", sideU=").append(sideU.name());
        }
        LocateReqdU locateReqdU = locateReqdU();
        if (locateReqdU == null) {
            builder.append(", locateReqdU=").append(locateReqdURaw());
        }
        else {
            builder.append(", locateReqdU=").append(locateReqdU.name());
        }
        ReasonCode reasonCode = reasonCode();
        if (reasonCode == null) {
            builder.append(", reasonCode=").append(reasonCodeRaw());
        }
        else {
            builder.append(", reasonCode=").append(reasonCode.name());
        }
        AckType ackType = ackType();
        if (ackType == null) {
            builder.append(", ackType=").append(ackTypeRaw());
        }
        else {
            builder.append(", ackType=").append(ackType.name());
        }
        builder.append(", bitfieldFlowIndicator=").append(bitfieldFlowIndicator());
        builder.append(", userData=").append(userData());
        builder.append(", groupId=").append(groupId());
        builder.append(", marketMaker=").append(marketMaker());
        builder.append(", targetCancelUsername=").append(targetCancelUsername());
        builder.append(", targetCancelMpid=").append(targetCancelMpid());
        BulkAction bulkAction = bulkAction();
        if (bulkAction == null) {
            builder.append(", bulkAction=").append(bulkActionRaw());
        }
        else {
            builder.append(", bulkAction=").append(bulkAction.name());
        }
        CancelScope cancelScope = cancelScope();
        if (cancelScope == null) {
            builder.append(", cancelScope=").append(cancelScopeRaw());
        }
        else {
            builder.append(", cancelScope=").append(cancelScope.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
