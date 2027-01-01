package omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_31.messages.application;

import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_31.enums.OrderRestatementReason;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_31.types.Codec;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_31.types.Flyweight;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_31.types.Message;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_31.types.TextView;

/**
 * Represents the FloorOrderRepresentedMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Orders routed to the trading floor will be represented before being traded in open outcry
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FloorOrderRepresentedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Floor Order Represented Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 50;

    /**
     * Where {@link #inFlight()} starts, from the message's start.
     */
    public static final int IN_FLIGHT_OFFSET = 0;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 2;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 10;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 30;

    /**
     * Where {@link #clearingFirm()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_OFFSET = 38;

    /**
     * Where {@link #routingFirmId()} starts, from the message's start.
     */
    public static final int ROUTING_FIRM_ID_OFFSET = 42;

    /**
     * Where {@link #floorTraderAcronym()} starts, from the message's start.
     */
    public static final int FLOOR_TRADER_ACRONYM_OFFSET = 46;

    /**
     * Where {@link #orderRestatementReason()} starts, from the message's start.
     */
    public static final int ORDER_RESTATEMENT_REASON_OFFSET = 49;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView routingFirmIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView floorTraderAcronymView = new TextView(3, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FloorOrderRepresentedMessage() {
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
     * Total number of messages "in-flight" from the port
     *
     * @return the value
     */
    public int inFlight() {
        return Codec.getShortLE(buffer, offset + IN_FLIGHT_OFFSET) & 0xFFFF;
    }

    /**
     * The exchange timestamp of the transaction
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * ID chosen by the client
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Order identifier supplied by Cboe
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * EFID that will clear the trade
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingFirm() {
        return clearingFirmView.wrap(buffer, offset + CLEARING_FIRM_OFFSET);
    }

    /**
     * EFID that will clear the trade
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingFirmRaw() {
        return (Codec.getIntBE(buffer, offset + CLEARING_FIRM_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Used to optionally convey the routing firm of the order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView routingFirmId() {
        return routingFirmIdView.wrap(buffer, offset + ROUTING_FIRM_ID_OFFSET);
    }

    /**
     * Used to optionally convey the routing firm of the order
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long routingFirmIdRaw() {
        return (Codec.getIntBE(buffer, offset + ROUTING_FIRM_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Floor Acronym of member submitting trade
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView floorTraderAcronym() {
        return floorTraderAcronymView.wrap(buffer, offset + FLOOR_TRADER_ACRONYM_OFFSET);
    }

    /**
     * Floor Acronym of member submitting trade
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long floorTraderAcronymRaw() {
        return Codec.getUnsigned3BE(buffer, offset + FLOOR_TRADER_ACRONYM_OFFSET);
    }

    /**
     * The reason for this Order Restated message
     *
     * @return the value, or null when the protocol declares none for {@link #orderRestatementReasonRaw()}
     */
    public OrderRestatementReason orderRestatementReason() {
        return OrderRestatementReason.get(orderRestatementReasonRaw());
    }

    /**
     * The reason for this Order Restated message
     *
     * @return the value as it was sent
     */
    public char orderRestatementReasonRaw() {
        return (char) (buffer.getByte(offset + ORDER_RESTATEMENT_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("inFlight=").append(inFlight());
        builder.append(", transactionTime=").append(transactionTime());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", clearingFirm=").append(clearingFirm());
        builder.append(", routingFirmId=").append(routingFirmId());
        builder.append(", floorTraderAcronym=").append(floorTraderAcronym());
        OrderRestatementReason orderRestatementReason = orderRestatementReason();
        if (orderRestatementReason == null) {
            builder.append(", orderRestatementReason=").append(orderRestatementReasonRaw());
        }
        else {
            builder.append(", orderRestatementReason=").append(orderRestatementReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
