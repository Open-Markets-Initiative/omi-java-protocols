package omi.flyweights.pse.pseequities.totalview.itch.v2_3.messages.application;

import omi.flyweights.pse.pseequities.totalview.itch.v2_3.enums.Printable;
import omi.flyweights.pse.pseequities.totalview.itch.v2_3.types.Codec;
import omi.flyweights.pse.pseequities.totalview.itch.v2_3.types.Flyweight;
import omi.flyweights.pse.pseequities.totalview.itch.v2_3.types.Message;
import omi.flyweights.pse.pseequities.totalview.itch.v2_3.types.TextView;

/**
 * Represents the OrderExecutedWithPriceAndBrokerIdMessage message from the TotalView protocol.
 *
 * <p>
 * Order Executed with Price (and Broker ID) Message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderExecutedWithPriceAndBrokerIdMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Executed With Price And Broker Id Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 41;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #orderNumber()} starts, from the message's start.
     */
    public static final int ORDER_NUMBER_OFFSET = 4;

    /**
     * Where {@link #executedQuantity()} starts, from the message's start.
     */
    public static final int EXECUTED_QUANTITY_OFFSET = 12;

    /**
     * Where {@link #matchNumber()} starts, from the message's start.
     */
    public static final int MATCH_NUMBER_OFFSET = 20;

    /**
     * Where {@link #printable()} starts, from the message's start.
     */
    public static final int PRINTABLE_OFFSET = 28;

    /**
     * Where {@link #orderExecutionPrice()} starts, from the message's start.
     */
    public static final int ORDER_EXECUTION_PRICE_OFFSET = 29;

    /**
     * Where {@link #passiveBrokerId()} starts, from the message's start.
     */
    public static final int PASSIVE_BROKER_ID_OFFSET = 33;

    /**
     * Where {@link #activeBrokerId()} starts, from the message's start.
     */
    public static final int ACTIVE_BROKER_ID_OFFSET = 37;

    private final TextView passiveBrokerIdView = new TextView(4, (byte) ' ', false, true);

    private final TextView activeBrokerIdView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderExecutedWithPriceAndBrokerIdMessage() {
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
     * Nanoseconds since last Time Stamp seconds message.
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The day unique reference number assigned to the new order.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderNumber() {
        return Codec.getLongBE(buffer, offset + ORDER_NUMBER_OFFSET);
    }

    /**
     * The number of shares executed.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long executedQuantity() {
        return Codec.getLongBE(buffer, offset + EXECUTED_QUANTITY_OFFSET);
    }

    /**
     * The day unique match identifier.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long matchNumber() {
        return Codec.getLongBE(buffer, offset + MATCH_NUMBER_OFFSET);
    }

    /**
     * Indicates if the execution should be reflected in volume calculations.
     *
     * @return the value, or null when the protocol declares none for {@link #printableRaw()}
     */
    public Printable printable() {
        return Printable.get(printableRaw());
    }

    /**
     * Indicates if the execution should be reflected in volume calculations.
     *
     * @return the value as it was sent
     */
    public char printableRaw() {
        return (char) (buffer.getByte(offset + PRINTABLE_OFFSET) & 0xFF);
    }

    /**
     * The price at which the execution occurred.
     *
     * @return the value
     */
    public long orderExecutionPrice() {
        return Codec.getIntBE(buffer, offset + ORDER_EXECUTION_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Broker identifier of the passive order.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView passiveBrokerId() {
        return passiveBrokerIdView.wrap(buffer, offset + PASSIVE_BROKER_ID_OFFSET);
    }

    /**
     * Broker identifier of the passive order.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long passiveBrokerIdRaw() {
        return (Codec.getIntBE(buffer, offset + PASSIVE_BROKER_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Broker identifier of the active order.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView activeBrokerId() {
        return activeBrokerIdView.wrap(buffer, offset + ACTIVE_BROKER_ID_OFFSET);
    }

    /**
     * Broker identifier of the active order.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long activeBrokerIdRaw() {
        return (Codec.getIntBE(buffer, offset + ACTIVE_BROKER_ID_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", orderNumber=").append(Long.toUnsignedString(orderNumber()));
        builder.append(", executedQuantity=").append(Long.toUnsignedString(executedQuantity()));
        builder.append(", matchNumber=").append(Long.toUnsignedString(matchNumber()));
        Printable printable = printable();
        if (printable == null) {
            builder.append(", printable=").append(printableRaw());
        }
        else {
            builder.append(", printable=").append(printable.name());
        }
        builder.append(", orderExecutionPrice=").append(orderExecutionPrice());
        builder.append(", passiveBrokerId=").append(passiveBrokerId());
        builder.append(", activeBrokerId=").append(activeBrokerId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
