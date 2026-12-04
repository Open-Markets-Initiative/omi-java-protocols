package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application;

import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.ExecType;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.ExecType2;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.OrdRejReason;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.OrdRejReason2;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.OrdStatus;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.OrdStatus2;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Codec;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Flyweight;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Message;

/**
 * Represents the QuoteStatusMessage message from the MarketAndOrder protocol.
 *
 * <p>
 * Sent by the server to inform about the status of a Quote
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 108;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #securityCode()} starts, from the message's start.
     */
    public static final int SECURITY_CODE_OFFSET = 4;

    /**
     * Where {@link #transactionDateAndTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_DATE_AND_TIME_OFFSET = 8;

    /**
     * Where {@link #secondaryOrderId()} starts, from the message's start.
     */
    public static final int SECONDARY_ORDER_ID_OFFSET = 16;

    /**
     * Where {@link #secondaryOrderId2()} starts, from the message's start.
     */
    public static final int SECONDARY_ORDER_ID_2_OFFSET = 20;

    /**
     * Where {@link #priority()} starts, from the message's start.
     */
    public static final int PRIORITY_OFFSET = 24;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 28;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #displayQty()} starts, from the message's start.
     */
    public static final int DISPLAY_QTY_OFFSET = 36;

    /**
     * Where {@link #altPrice()} starts, from the message's start.
     */
    public static final int ALT_PRICE_OFFSET = 40;

    /**
     * The decimal places of {@link #altPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ALT_PRICE_DECIMALS = 6;

    /**
     * Where {@link #priority2()} starts, from the message's start.
     */
    public static final int PRIORITY_2_OFFSET = 48;

    /**
     * Where {@link #price2()} starts, from the message's start.
     */
    public static final int PRICE_2_OFFSET = 52;

    /**
     * The decimal places of {@link #price2()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_2_DECIMALS = 6;

    /**
     * Where {@link #displayQty2()} starts, from the message's start.
     */
    public static final int DISPLAY_QTY_2_OFFSET = 60;

    /**
     * Where {@link #altPrice2()} starts, from the message's start.
     */
    public static final int ALT_PRICE_2_OFFSET = 64;

    /**
     * The decimal places of {@link #altPrice2()}: its raw integer is the value times ten to this power.
     */
    public static final int ALT_PRICE_2_DECIMALS = 6;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 72;

    /**
     * Where {@link #secondaryExecId()} starts, from the message's start.
     */
    public static final int SECONDARY_EXEC_ID_OFFSET = 76;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 80;

    /**
     * Where {@link #ordStatus()} starts, from the message's start.
     */
    public static final int ORD_STATUS_OFFSET = 84;

    /**
     * Where {@link #ordRejReason()} starts, from the message's start.
     */
    public static final int ORD_REJ_REASON_OFFSET = 85;

    /**
     * Where {@link #execType()} starts, from the message's start.
     */
    public static final int EXEC_TYPE_OFFSET = 86;

    /**
     * Where {@link #orderId2()} starts, from the message's start.
     */
    public static final int ORDER_ID_2_OFFSET = 87;

    /**
     * Where {@link #secondaryExecId2()} starts, from the message's start.
     */
    public static final int SECONDARY_EXEC_ID_2_OFFSET = 91;

    /**
     * Where {@link #orderQty2()} starts, from the message's start.
     */
    public static final int ORDER_QTY_2_OFFSET = 95;

    /**
     * Where {@link #ordStatus2()} starts, from the message's start.
     */
    public static final int ORD_STATUS_2_OFFSET = 99;

    /**
     * Where {@link #ordRejReason2()} starts, from the message's start.
     */
    public static final int ORD_REJ_REASON_2_OFFSET = 100;

    /**
     * Where {@link #execType2()} starts, from the message's start.
     */
    public static final int EXEC_TYPE_2_OFFSET = 101;

    /**
     * Where {@link #requestId()} starts, from the message's start.
     */
    public static final int REQUEST_ID_OFFSET = 102;

    /**
     * Where {@link #clientDataId()} starts, from the message's start.
     */
    public static final int CLIENT_DATA_ID_OFFSET = 106;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteStatusMessage() {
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
     * Message sequence number
     *
     * @return the value
     */
    public long sequenceNumber() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Instrument (or Book) code
     *
     * @return the value
     */
    public long securityCode() {
        return Codec.getIntLE(buffer, offset + SECURITY_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Transaction Date and Time in nanoseconds since 1-jan-1970 UTC
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionDateAndTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_DATE_AND_TIME_OFFSET);
    }

    /**
     * System Order Number
     *
     * @return the value
     */
    public long secondaryOrderId() {
        return Codec.getIntLE(buffer, offset + SECONDARY_ORDER_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * System Order Number
     *
     * @return the value
     */
    public long secondaryOrderId2() {
        return Codec.getIntLE(buffer, offset + SECONDARY_ORDER_ID_2_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Priority
     *
     * @return the value
     */
    public long priority() {
        return Codec.getIntLE(buffer, offset + PRIORITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Limit price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Visible pending volume
     *
     * @return the value
     */
    public long displayQty() {
        return Codec.getIntLE(buffer, offset + DISPLAY_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Yield or percent of par
     *
     * @return the raw integer, the value times ten to the power of ALT_PRICE_DECIMALS
     */
    public long altPrice() {
        return Codec.getLongLE(buffer, offset + ALT_PRICE_OFFSET);
    }

    /**
     * Priority
     *
     * @return the value
     */
    public long priority2() {
        return Codec.getIntLE(buffer, offset + PRIORITY_2_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Limit price
     *
     * @return the raw integer, the value times ten to the power of PRICE_2_DECIMALS
     */
    public long price2() {
        return Codec.getLongLE(buffer, offset + PRICE_2_OFFSET);
    }

    /**
     * Visible pending volume
     *
     * @return the value
     */
    public long displayQty2() {
        return Codec.getIntLE(buffer, offset + DISPLAY_QTY_2_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Yield or percent of par
     *
     * @return the raw integer, the value times ten to the power of ALT_PRICE_2_DECIMALS
     */
    public long altPrice2() {
        return Codec.getLongLE(buffer, offset + ALT_PRICE_2_OFFSET);
    }

    /**
     * Application Order ID (unique at security level)
     *
     * @return the value
     */
    public long orderId() {
        return Codec.getIntLE(buffer, offset + ORDER_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * History number
     *
     * @return the value
     */
    public long secondaryExecId() {
        return Codec.getIntLE(buffer, offset + SECONDARY_EXEC_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total order volume
     *
     * @return the value
     */
    public long orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order Status
     *
     * @return the value, or null when the protocol declares none for {@link #ordStatusRaw()}
     */
    public OrdStatus ordStatus() {
        return OrdStatus.get(ordStatusRaw());
    }

    /**
     * Order Status
     *
     * @return the value as it was sent
     */
    public char ordStatusRaw() {
        return (char) (buffer.getByte(offset + ORD_STATUS_OFFSET) & 0xFF);
    }

    /**
     * When OrdStatus = 4/8 it contains the reason for Cancellation/Reject. When OrdStatus # 4/8 it may contain additional information on the status of the order
     *
     * @return the value, or null when the protocol declares none for {@link #ordRejReasonRaw()}
     */
    public OrdRejReason ordRejReason() {
        return OrdRejReason.get(ordRejReasonRaw());
    }

    /**
     * When OrdStatus = 4/8 it contains the reason for Cancellation/Reject. When OrdStatus # 4/8 it may contain additional information on the status of the order
     *
     * @return the value as it was sent
     */
    public char ordRejReasonRaw() {
        return (char) (buffer.getByte(offset + ORD_REJ_REASON_OFFSET) & 0xFF);
    }

    /**
     * Confirmation type
     *
     * @return the value, or null when the protocol declares none for {@link #execTypeRaw()}
     */
    public ExecType execType() {
        return ExecType.get(execTypeRaw());
    }

    /**
     * Confirmation type
     *
     * @return the value as it was sent
     */
    public char execTypeRaw() {
        return (char) (buffer.getByte(offset + EXEC_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Application Order ID (unique at security level)
     *
     * @return the value
     */
    public long orderId2() {
        return Codec.getIntLE(buffer, offset + ORDER_ID_2_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * History number
     *
     * @return the value
     */
    public long secondaryExecId2() {
        return Codec.getIntLE(buffer, offset + SECONDARY_EXEC_ID_2_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total order volume
     *
     * @return the value
     */
    public long orderQty2() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_2_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order Status
     *
     * @return the value, or null when the protocol declares none for {@link #ordStatus2Raw()}
     */
    public OrdStatus2 ordStatus2() {
        return OrdStatus2.get(ordStatus2Raw());
    }

    /**
     * Order Status
     *
     * @return the value as it was sent
     */
    public char ordStatus2Raw() {
        return (char) (buffer.getByte(offset + ORD_STATUS_2_OFFSET) & 0xFF);
    }

    /**
     * When OrdStatus = 4/8 it contains the reason for Cancellation/Reject. When OrdStatus # 4/8 it may contain additional information on the status of the order
     *
     * @return the value, or null when the protocol declares none for {@link #ordRejReason2Raw()}
     */
    public OrdRejReason2 ordRejReason2() {
        return OrdRejReason2.get(ordRejReason2Raw());
    }

    /**
     * When OrdStatus = 4/8 it contains the reason for Cancellation/Reject. When OrdStatus # 4/8 it may contain additional information on the status of the order
     *
     * @return the value as it was sent
     */
    public char ordRejReason2Raw() {
        return (char) (buffer.getByte(offset + ORD_REJ_REASON_2_OFFSET) & 0xFF);
    }

    /**
     * Confirmation type
     *
     * @return the value, or null when the protocol declares none for {@link #execType2Raw()}
     */
    public ExecType2 execType2() {
        return ExecType2.get(execType2Raw());
    }

    /**
     * Confirmation type
     *
     * @return the value as it was sent
     */
    public char execType2Raw() {
        return (char) (buffer.getByte(offset + EXEC_TYPE_2_OFFSET) & 0xFF);
    }

    /**
     * Request ID (for application feedback)
     *
     * @return the value
     */
    public long requestId() {
        return Codec.getIntLE(buffer, offset + REQUEST_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Client Data ID (to be used as a shortcode in orders and quotes). Valid values: 1-65535 (in response messages, 0 means no ClientDataID used)
     *
     * @return the value
     */
    public int clientDataId() {
        return Codec.getShortLE(buffer, offset + CLIENT_DATA_ID_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequenceNumber=").append(sequenceNumber());
        builder.append(", securityCode=").append(securityCode());
        builder.append(", transactionDateAndTime=").append(transactionDateAndTime());
        builder.append(", secondaryOrderId=").append(secondaryOrderId());
        builder.append(", secondaryOrderId2=").append(secondaryOrderId2());
        builder.append(", priority=").append(priority());
        builder.append(", price=").append(price());
        builder.append(", displayQty=").append(displayQty());
        builder.append(", altPrice=").append(altPrice());
        builder.append(", priority2=").append(priority2());
        builder.append(", price2=").append(price2());
        builder.append(", displayQty2=").append(displayQty2());
        builder.append(", altPrice2=").append(altPrice2());
        builder.append(", orderId=").append(orderId());
        builder.append(", secondaryExecId=").append(secondaryExecId());
        builder.append(", orderQty=").append(orderQty());
        OrdStatus ordStatus = ordStatus();
        if (ordStatus == null) {
            builder.append(", ordStatus=").append(ordStatusRaw());
        }
        else {
            builder.append(", ordStatus=").append(ordStatus.name());
        }
        OrdRejReason ordRejReason = ordRejReason();
        if (ordRejReason == null) {
            builder.append(", ordRejReason=").append(ordRejReasonRaw());
        }
        else {
            builder.append(", ordRejReason=").append(ordRejReason.name());
        }
        ExecType execType = execType();
        if (execType == null) {
            builder.append(", execType=").append(execTypeRaw());
        }
        else {
            builder.append(", execType=").append(execType.name());
        }
        builder.append(", orderId2=").append(orderId2());
        builder.append(", secondaryExecId2=").append(secondaryExecId2());
        builder.append(", orderQty2=").append(orderQty2());
        OrdStatus2 ordStatus2 = ordStatus2();
        if (ordStatus2 == null) {
            builder.append(", ordStatus2=").append(ordStatus2Raw());
        }
        else {
            builder.append(", ordStatus2=").append(ordStatus2.name());
        }
        OrdRejReason2 ordRejReason2 = ordRejReason2();
        if (ordRejReason2 == null) {
            builder.append(", ordRejReason2=").append(ordRejReason2Raw());
        }
        else {
            builder.append(", ordRejReason2=").append(ordRejReason2.name());
        }
        ExecType2 execType2 = execType2();
        if (execType2 == null) {
            builder.append(", execType2=").append(execType2Raw());
        }
        else {
            builder.append(", execType2=").append(execType2.name());
        }
        builder.append(", requestId=").append(requestId());
        builder.append(", clientDataId=").append(clientDataId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
