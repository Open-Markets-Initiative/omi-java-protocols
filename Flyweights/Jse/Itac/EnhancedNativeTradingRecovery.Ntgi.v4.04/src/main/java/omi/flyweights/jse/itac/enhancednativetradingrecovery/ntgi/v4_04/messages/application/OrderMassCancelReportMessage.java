package omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.messages.application;

import omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.enums.MassCancelStatus;
import omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.enums.OrderBook;
import omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.types.Codec;
import omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.types.Flyweight;
import omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.types.Message;
import omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.types.TextView;

/**
 * Represents the OrderMassCancelReportMessage message from the EnhancedNativeTradingRecovery protocol.
 *
 * <p>
 * Indicates the outcome of an order mass cancel request.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderMassCancelReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Mass Cancel Report Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 39;

    /**
     * Where {@link #partitionId()} starts, from the message's start.
     */
    public static final int PARTITION_ID_OFFSET = 0;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 1;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 5;

    /**
     * Where {@link #massCancelStatus()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_STATUS_OFFSET = 25;

    /**
     * Where {@link #rejectCode()} starts, from the message's start.
     */
    public static final int REJECT_CODE_OFFSET = 26;

    /**
     * Where {@link #transactTimeSeconds()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_SECONDS_OFFSET = 30;

    /**
     * Where {@link #transactTimeNanoseconds()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_NANOSECONDS_OFFSET = 34;

    /**
     * Where {@link #orderBook()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_OFFSET = 38;

    private final TextView clientOrderIdView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderMassCancelReportMessage() {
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
     * Identity of the matching partition the request relates to
     *
     * @return the value
     */
    public short partitionId() {
        return (short) (buffer.getByte(offset + PARTITION_ID_OFFSET) & 0xFF);
    }

    /**
     * Sequence number immediately after that of the last message received from the partition
     *
     * @return the value
     */
    public int sequenceNumber() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_NUMBER_OFFSET);
    }

    /**
     * Client specified identifier of the rejected message if it is available
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientOrderId() {
        return clientOrderIdView.wrap(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * Outcome of the mass cancel request
     *
     * @return the value, or null when the protocol declares none for {@link #massCancelStatusRaw()}
     */
    public MassCancelStatus massCancelStatus() {
        return MassCancelStatus.get(massCancelStatusRaw());
    }

    /**
     * Outcome of the mass cancel request
     *
     * @return the value as it was sent
     */
    public short massCancelStatusRaw() {
        return (short) (buffer.getByte(offset + MASS_CANCEL_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Will be zero or three if login is accepted
     *
     * @return the value
     */
    public int rejectCode() {
        return Codec.getIntLE(buffer, offset + REJECT_CODE_OFFSET);
    }

    /**
     * Seconds elapsed since midnight UTC of 1 January 1970, the first four bytes of Transact Time
     *
     * @return the value
     */
    public long transactTimeSeconds() {
        return Codec.getIntLE(buffer, offset + TRANSACT_TIME_SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nanoseconds elapsed since the second, the last four bytes of Transact Time. The document names them microseconds and states accuracy up to nanoseconds, the last three digits being zero
     *
     * @return the value
     */
    public long transactTimeNanoseconds() {
        return Codec.getIntLE(buffer, offset + TRANSACT_TIME_NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order book the order belongs to
     *
     * @return the value, or null when the protocol declares none for {@link #orderBookRaw()}
     */
    public OrderBook orderBook() {
        return OrderBook.get(orderBookRaw());
    }

    /**
     * Order book the order belongs to
     *
     * @return the value as it was sent
     */
    public short orderBookRaw() {
        return (short) (buffer.getByte(offset + ORDER_BOOK_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("partitionId=").append(partitionId());
        builder.append(", sequenceNumber=").append(sequenceNumber());
        builder.append(", clientOrderId=").append(clientOrderId());
        MassCancelStatus massCancelStatus = massCancelStatus();
        if (massCancelStatus == null) {
            builder.append(", massCancelStatus=").append(massCancelStatusRaw());
        }
        else {
            builder.append(", massCancelStatus=").append(massCancelStatus.name());
        }
        builder.append(", rejectCode=").append(rejectCode());
        builder.append(", transactTimeSeconds=").append(transactTimeSeconds());
        builder.append(", transactTimeNanoseconds=").append(transactTimeNanoseconds());
        OrderBook orderBook = orderBook();
        if (orderBook == null) {
            builder.append(", orderBook=").append(orderBookRaw());
        }
        else {
            builder.append(", orderBook=").append(orderBook.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
