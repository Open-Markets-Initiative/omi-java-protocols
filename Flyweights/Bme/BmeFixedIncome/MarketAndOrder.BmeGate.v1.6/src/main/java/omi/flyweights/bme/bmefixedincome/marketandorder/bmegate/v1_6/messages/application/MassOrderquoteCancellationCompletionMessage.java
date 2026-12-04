package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application;

import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.CancellationType;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.OrderOrQuoteCancel;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Codec;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Flyweight;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Message;

/**
 * Represents the MassOrderquoteCancellationCompletionMessage message from the MarketAndOrder protocol.
 *
 * <p>
 * Message reporting the completion of a valid mass order cancellation request. More than one message may be sent for a single RequestID
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassOrderquoteCancellationCompletionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Orderquote Cancellation Completion Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 19;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #transactionDateAndTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_DATE_AND_TIME_OFFSET = 4;

    /**
     * Where {@link #tradingUnit()} starts, from the message's start.
     */
    public static final int TRADING_UNIT_OFFSET = 12;

    /**
     * Where {@link #cancellationType()} starts, from the message's start.
     */
    public static final int CANCELLATION_TYPE_OFFSET = 13;

    /**
     * Where {@link #orderOrQuoteCancel()} starts, from the message's start.
     */
    public static final int ORDER_OR_QUOTE_CANCEL_OFFSET = 14;

    /**
     * Where {@link #requestId()} starts, from the message's start.
     */
    public static final int REQUEST_ID_OFFSET = 15;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassOrderquoteCancellationCompletionMessage() {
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
     * Transaction Date and Time in nanoseconds since 1-jan-1970 UTC
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionDateAndTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_DATE_AND_TIME_OFFSET);
    }

    /**
     * Trading unit ID in the central systems
     *
     * @return the value
     */
    public short tradingUnit() {
        return (short) (buffer.getByte(offset + TRADING_UNIT_OFFSET) & 0xFF);
    }

    /**
     * Cancellation mode
     *
     * @return the value, or null when the protocol declares none for {@link #cancellationTypeRaw()}
     */
    public CancellationType cancellationType() {
        return CancellationType.get(cancellationTypeRaw());
    }

    /**
     * Cancellation mode
     *
     * @return the value as it was sent
     */
    public char cancellationTypeRaw() {
        return (char) (buffer.getByte(offset + CANCELLATION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Cancellation of orders and/or quotes indicator
     *
     * @return the value, or null when the protocol declares none for {@link #orderOrQuoteCancelRaw()}
     */
    public OrderOrQuoteCancel orderOrQuoteCancel() {
        return OrderOrQuoteCancel.get(orderOrQuoteCancelRaw());
    }

    /**
     * Cancellation of orders and/or quotes indicator
     *
     * @return the value as it was sent
     */
    public char orderOrQuoteCancelRaw() {
        return (char) (buffer.getByte(offset + ORDER_OR_QUOTE_CANCEL_OFFSET) & 0xFF);
    }

    /**
     * Request ID (for application feedback)
     *
     * @return the value
     */
    public long requestId() {
        return Codec.getIntLE(buffer, offset + REQUEST_ID_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequenceNumber=").append(sequenceNumber());
        builder.append(", transactionDateAndTime=").append(transactionDateAndTime());
        builder.append(", tradingUnit=").append(tradingUnit());
        CancellationType cancellationType = cancellationType();
        if (cancellationType == null) {
            builder.append(", cancellationType=").append(cancellationTypeRaw());
        }
        else {
            builder.append(", cancellationType=").append(cancellationType.name());
        }
        OrderOrQuoteCancel orderOrQuoteCancel = orderOrQuoteCancel();
        if (orderOrQuoteCancel == null) {
            builder.append(", orderOrQuoteCancel=").append(orderOrQuoteCancelRaw());
        }
        else {
            builder.append(", orderOrQuoteCancel=").append(orderOrQuoteCancel.name());
        }
        builder.append(", requestId=").append(requestId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
