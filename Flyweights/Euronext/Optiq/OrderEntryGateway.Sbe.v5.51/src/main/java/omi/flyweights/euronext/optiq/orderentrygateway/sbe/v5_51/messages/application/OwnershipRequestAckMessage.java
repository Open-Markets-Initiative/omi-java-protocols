package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_51.messages.application;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_51.enums.OrderCategory;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_51.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_51.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_51.types.Message;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_51.types.TextView;

/**
 * Represents the OwnershipRequestAckMessage message from the OrderEntryGateway protocol.
 *
 * <p>
 * OwnershipRequestAckMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OwnershipRequestAckMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Ownership Request Ack Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 43;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 4;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 12;

    /**
     * Where {@link #orderIdOptional()} starts, from the message's start.
     */
    public static final int ORDER_ID_OPTIONAL_OFFSET = 20;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 28;

    /**
     * Where {@link #logicalAccessIdOptional()} starts, from the message's start.
     */
    public static final int LOGICAL_ACCESS_ID_OPTIONAL_OFFSET = 32;

    /**
     * Where {@link #oePartitionIdOptional()} starts, from the message's start.
     */
    public static final int OE_PARTITION_ID_OPTIONAL_OFFSET = 36;

    /**
     * Where {@link #totalAffectedOrders()} starts, from the message's start.
     */
    public static final int TOTAL_AFFECTED_ORDERS_OFFSET = 38;

    /**
     * Where {@link #orderCategory()} starts, from the message's start.
     */
    public static final int ORDER_CATEGORY_OFFSET = 42;

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OwnershipRequestAckMessage() {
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
     * msgSeqNum
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * firmID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmId() {
        return firmIdView.wrap(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * firmID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long firmIdRaw() {
        return Codec.getLongBE(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * clientOrderID
     *
     * @return the value
     */
    public long clientOrderId() {
        return Codec.getLongLE(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * orderID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderIdOptional() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OPTIONAL_OFFSET);
    }

    /**
     * symbolIndex
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * logicalAccessID
     *
     * @return the value
     */
    public long logicalAccessIdOptional() {
        return Codec.getIntLE(buffer, offset + LOGICAL_ACCESS_ID_OPTIONAL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * oEPartitionID
     *
     * @return the value
     */
    public int oePartitionIdOptional() {
        return Codec.getShortLE(buffer, offset + OE_PARTITION_ID_OPTIONAL_OFFSET) & 0xFFFF;
    }

    /**
     * totalAffectedOrders
     *
     * @return the value
     */
    public int totalAffectedOrders() {
        return Codec.getIntLE(buffer, offset + TOTAL_AFFECTED_ORDERS_OFFSET);
    }

    /**
     * orderCategory
     *
     * @return the value, or null when the protocol declares none for {@link #orderCategoryRaw()}
     */
    public OrderCategory orderCategory() {
        return OrderCategory.get(orderCategoryRaw());
    }

    /**
     * orderCategory
     *
     * @return the value as it was sent
     */
    public short orderCategoryRaw() {
        return (short) (buffer.getByte(offset + ORDER_CATEGORY_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("msgSeqNum=").append(msgSeqNum());
        builder.append(", firmId=").append(firmId());
        builder.append(", clientOrderId=").append(clientOrderId());
        builder.append(", orderIdOptional=").append(Long.toUnsignedString(orderIdOptional()));
        builder.append(", symbolIndex=").append(symbolIndex());
        builder.append(", logicalAccessIdOptional=").append(logicalAccessIdOptional());
        builder.append(", oePartitionIdOptional=").append(oePartitionIdOptional());
        builder.append(", totalAffectedOrders=").append(totalAffectedOrders());
        OrderCategory orderCategory = orderCategory();
        if (orderCategory == null) {
            builder.append(", orderCategory=").append(orderCategoryRaw());
        }
        else {
            builder.append(", orderCategory=").append(orderCategory.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
