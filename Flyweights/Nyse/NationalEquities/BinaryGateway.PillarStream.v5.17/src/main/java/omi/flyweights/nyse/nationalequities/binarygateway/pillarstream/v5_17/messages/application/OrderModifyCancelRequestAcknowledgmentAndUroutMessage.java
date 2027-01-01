package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.messages.application;

import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.AckType;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.LocateReqdU;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.ReasonCode;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.Side;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Codec;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Flyweight;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Message;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.TextView;

/**
 * Represents the OrderModifyCancelRequestAcknowledgmentAndUroutMessage message from the BinaryGateway protocol.
 *
 * <p>
 * Used as a Modify Request Acknowledgement, Cancel Request Acknowledgement, UROUT, and Billable Cancel, distinguished by AckType.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderModifyCancelRequestAcknowledgmentAndUroutMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Modify Cancel Request Acknowledgment And Urout Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 70;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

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
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 56;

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

    private final TextView mpidView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView userDataView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderModifyCancelRequestAcknowledgmentAndUroutMessage() {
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
     * Exchange application time.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Identification number assigned to the security
     *
     * @return the value
     */
    public long symbolId() {
        return Codec.getIntLE(buffer, offset + SYMBOL_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Firm Identifier – MPID.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpid() {
        return mpidView.wrap(buffer, offset + MPID_OFFSET);
    }

    /**
     * Firm Identifier – MPID.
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
     * Unique order identifier assigned by the Exchange.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Refers to the ClOrdID of the incoming Modify, Cancel, or Bulk Cancel Request, or context-specific value for UROUTs.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long refClOrdId() {
        return Codec.getLongLE(buffer, offset + REF_CL_ORD_ID_OFFSET);
    }

    /**
     * Refers to the ClOrdID of a previously entered order.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long origClOrdId() {
        return Codec.getLongLE(buffer, offset + ORIG_CL_ORD_ID_OFFSET);
    }

    /**
     * 0.000001-999999.999999
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * 1 - 999,999,999
     *
     * @return the value
     */
    public long orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Remaining quantity open on the order.
     *
     * @return the value
     */
    public long leavesQty() {
        return Codec.getIntLE(buffer, offset + LEAVES_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * 0 = No LocateReqd or not applicable. Orders with Side of Sell Short, Sell Short Exempt, Cross Short, or Cross Short Exempt must be entered with LocateReqd = 0 or will be rejected.
     *
     * @return the value, or null when the protocol declares none for {@link #locateReqdURaw()}
     */
    public LocateReqdU locateReqdU() {
        return LocateReqdU.get(locateReqdURaw());
    }

    /**
     * 0 = No LocateReqd or not applicable. Orders with Side of Sell Short, Sell Short Exempt, Cross Short, or Cross Short Exempt must be entered with LocateReqd = 0 or will be rejected.
     *
     * @return the value as it was sent
     */
    public short locateReqdURaw() {
        return (short) (buffer.getByte(offset + LOCATE_REQD_U_OFFSET) & 0xFF);
    }

    /**
     * Matching engine reason code qualifying the event that produced the message.
     *
     * @return the value, or null when the protocol declares none for {@link #reasonCodeRaw()}
     */
    public ReasonCode reasonCode() {
        return ReasonCode.get(reasonCodeRaw());
    }

    /**
     * Matching engine reason code qualifying the event that produced the message.
     *
     * @return the value as it was sent
     */
    public int reasonCodeRaw() {
        return Codec.getShortLE(buffer, offset + REASON_CODE_OFFSET) & 0xFFFF;
    }

    /**
     * Acknowledgement type indicating the result or status of the order action.
     *
     * @return the value, or null when the protocol declares none for {@link #ackTypeRaw()}
     */
    public AckType ackType() {
        return AckType.get(ackTypeRaw());
    }

    /**
     * Acknowledgement type indicating the result or status of the order action.
     *
     * @return the value as it was sent
     */
    public short ackTypeRaw() {
        return (short) (buffer.getByte(offset + ACK_TYPE_OFFSET) & 0xFF);
    }

    /**
     * BitfieldFlowIndicator is a data structure defining whether the inbound message was throttled.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte bitfieldFlowIndicator() {
        return buffer.getByte(offset + BITFIELD_FLOW_INDICATOR_OFFSET);
    }

    /**
     * Throttled
     *
     * @return bit 0 of {@link #bitfieldFlowIndicator()}
     */
    public boolean bitfieldFlowIndicatorThrottled() {
        return (bitfieldFlowIndicator() & 1L) != 0L;
    }

    /**
     * Bits reserved for future use
     *
     * @return bits 1 through 7 of {@link #bitfieldFlowIndicator()}
     */
    public int bitfieldFlowIndicatorUnused() {
        return (int) ((bitfieldFlowIndicator() >>> 1) & 0x7FL);
    }

    /**
     * Customer defined up to 8 characters; only printable ASCII characters allowed, excluding comma, semicolon, pipe delimiter, “at” symbol, greater than/less than, ampersand (&amp;) and single/double quotation mark..
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView userData() {
        return userDataView.wrap(buffer, offset + USER_DATA_OFFSET);
    }

    /**
     * Customer defined up to 8 characters; only printable ASCII characters allowed, excluding comma, semicolon, pipe delimiter, “at” symbol, greater than/less than, ampersand (&amp;) and single/double quotation mark..
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long userDataRaw() {
        return Codec.getLongBE(buffer, offset + USER_DATA_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", symbolId=").append(symbolId());
        builder.append(", mpid=").append(mpid());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", refClOrdId=").append(Long.toUnsignedString(refClOrdId()));
        builder.append(", origClOrdId=").append(Long.toUnsignedString(origClOrdId()));
        builder.append(", price=").append(price());
        builder.append(", orderQty=").append(orderQty());
        builder.append(", leavesQty=").append(leavesQty());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
