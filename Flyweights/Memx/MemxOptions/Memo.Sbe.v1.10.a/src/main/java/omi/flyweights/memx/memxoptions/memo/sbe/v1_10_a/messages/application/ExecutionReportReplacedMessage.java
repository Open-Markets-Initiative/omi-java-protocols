package omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.messages.application;

import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums.OrdStatus;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums.OrdType;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums.Side;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.Codec;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.Flyweight;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.Message;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.TextView;

/**
 * Represents the ExecutionReportReplacedMessage message from the Memo protocol.
 *
 * <p>
 * ExecutionReport_ReplacedMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExecutionReportReplacedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Execution Report Replaced Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 105;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #clordid()} starts, from the message's start.
     */
    public static final int CLORDID_OFFSET = 8;

    /**
     * Where {@link #listSeqNo()} starts, from the message's start.
     */
    public static final int LIST_SEQ_NO_OFFSET = 28;

    /**
     * Where {@link #origclordid()} starts, from the message's start.
     */
    public static final int ORIGCLORDID_OFFSET = 29;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 49;

    /**
     * Where {@link #ordStatus()} starts, from the message's start.
     */
    public static final int ORD_STATUS_OFFSET = 57;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 58;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 66;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 67;

    /**
     * Where {@link #ordType()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OFFSET = 71;

    /**
     * Where {@link #priceOptional()} starts, from the message's start.
     */
    public static final int PRICE_OPTIONAL_OFFSET = 72;

    /**
     * The decimal places of {@link #priceOptional()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_OPTIONAL_DECIMALS = 8;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 80;

    /**
     * Where {@link #cumQty()} starts, from the message's start.
     */
    public static final int CUM_QTY_OFFSET = 84;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 88;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 96;

    /**
     * Where {@link #origListSeqNo()} starts, from the message's start.
     */
    public static final int ORIG_LIST_SEQ_NO_OFFSET = 104;

    private final TextView clordidView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView origclordidView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView securityIdView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExecutionReportReplacedMessage() {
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
     * OrderID as assigned by the exchange.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongBE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Unique identifier of the order as assigned by the client.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clordid() {
        return clordidView.wrap(buffer, offset + CLORDID_OFFSET);
    }

    /**
     * Unique identifier for a single Quote within the collection. Note the ListSeqNo must be continuous starting with a value of 1 for the quote group.
     *
     * @return the value
     */
    public short listSeqNo() {
        return (short) (buffer.getByte(offset + LIST_SEQ_NO_OFFSET) & 0xFF);
    }

    /**
     * ClOrdID (11) of the previous order MEMO for Options - SBE - v1.10 COPYRIGHT MEMX LLC 2025. ALL RIGHTS RESERVED. 45 Field Offset Length Type Tag Ref Num Req'd Description (NOT the initial order of the day).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView origclordid() {
        return origclordidView.wrap(buffer, offset + ORIGCLORDID_OFFSET);
    }

    /**
     * Identifier of execution message as assigned by the exchange. The ExecID can be correlated with the Memoir OrderID value.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long execId() {
        return Codec.getLongBE(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * The status of the order.
     *
     * @return the value, or null when the protocol declares none for {@link #ordStatusRaw()}
     */
    public OrdStatus ordStatus() {
        return OrdStatus.get(ordStatusRaw());
    }

    /**
     * The status of the order.
     *
     * @return the value as it was sent
     */
    public char ordStatusRaw() {
        return (char) (buffer.getByte(offset + ORD_STATUS_OFFSET) & 0xFF);
    }

    /**
     * The OptionsSecurityID of the tradable options product for the quote. The Underlier for all quotes in the repeating group must match the Underlier of the first quote in the repeating group.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityId() {
        return securityIdView.wrap(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Side of the quote.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of the quote.
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Quantity ordered. This represents the number of options contracts.
     *
     * @return the value
     */
    public long orderQty() {
        return Codec.getIntBE(buffer, offset + ORDER_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Type of the order.
     *
     * @return the value, or null when the protocol declares none for {@link #ordTypeRaw()}
     */
    public OrdType ordType() {
        return OrdType.get(ordTypeRaw());
    }

    /**
     * Type of the order.
     *
     * @return the value as it was sent
     */
    public char ordTypeRaw() {
        return (char) (buffer.getByte(offset + ORD_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Price of the quote. Price per unit of quantity. MEMO for Options - SBE - v1.10 COPYRIGHT MEMX LLC 2025. ALL RIGHTS RESERVED. 13 3.3.5 Long One Sided Quote Group The One Sided Quote repeating group allows for up to 20 one sided quotes in messages. This group is used within the LongOneSidedBulkQuote message. All quotes in a Long One Sided Quote repeating group must be for the same Underlier. The OptionsSecurityID of the first quote in the repeating group identifies the Underlier that is used to validate all of the following quotes in the repeating group. This group is always preceded by RepeatingGroupDimensions field that denotes the length of this group and the number of them expected in the message. Field Offset Length Type Tag Ref Num Req'd Description
     *
     * @return the raw integer, the value times ten to the power of PRICE_OPTIONAL_DECIMALS
     */
    public long priceOptional() {
        return Codec.getLongBE(buffer, offset + PRICE_OPTIONAL_OFFSET);
    }

    /**
     * Quantity open for further execution.
     *
     * @return the value
     */
    public long leavesQty() {
        return Codec.getIntBE(buffer, offset + LEAVES_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total quantity (e.g. number of contracts) filled.
     *
     * @return the value
     */
    public long cumQty() {
        return Codec.getIntBE(buffer, offset + CUM_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Time of message transmission always expressed in UTC (Universal Time Coordinated, also known as GMT)
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongBE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * The time at which the transaction occurred. UTC timestamp since epoch with nanosecond precision.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongBE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Original list sequence number MEMO for Options - SBE - v1.10 COPYRIGHT MEMX LLC 2025. ALL RIGHTS RESERVED. 62 When the client has requested ExecutionRequest_Canceled messages as a result of a mass cancel request the cancels will be reported back to customers as Unsolicited cancel i.e. the ClOrdIDandOrigClOrdIDfields will contain the canceled order identifier. 5.2.1.8 ExecutionReport_PendingReplace The ExecutionReport_PendingReplace message is a response to OrderCancelReplaceRequest request indicating the request has been received by the exchange and is in the process of being handled. Field Offset Length Type Tag Ref Num Req'd Description SBE Header 0 7 SBE Header N/A Y SBE Header with templateID = 18
     *
     * @return the value
     */
    public short origListSeqNo() {
        return (short) (buffer.getByte(offset + ORIG_LIST_SEQ_NO_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", clordid=").append(clordid());
        builder.append(", listSeqNo=").append(listSeqNo());
        builder.append(", origclordid=").append(origclordid());
        builder.append(", execId=").append(Long.toUnsignedString(execId()));
        OrdStatus ordStatus = ordStatus();
        if (ordStatus == null) {
            builder.append(", ordStatus=").append(ordStatusRaw());
        }
        else {
            builder.append(", ordStatus=").append(ordStatus.name());
        }
        builder.append(", securityId=").append(securityId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", orderQty=").append(orderQty());
        OrdType ordType = ordType();
        if (ordType == null) {
            builder.append(", ordType=").append(ordTypeRaw());
        }
        else {
            builder.append(", ordType=").append(ordType.name());
        }
        builder.append(", priceOptional=").append(Long.toUnsignedString(priceOptional()));
        builder.append(", leavesQty=").append(leavesQty());
        builder.append(", cumQty=").append(cumQty());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", origListSeqNo=").append(origListSeqNo());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
