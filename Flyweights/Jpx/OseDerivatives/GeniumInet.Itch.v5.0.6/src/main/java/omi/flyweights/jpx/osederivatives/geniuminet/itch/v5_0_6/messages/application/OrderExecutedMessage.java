package omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.messages.application;

import omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.enums.Side;
import omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.types.Codec;
import omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.types.Flyweight;
import omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.types.Message;
import omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.types.TextView;

/**
 * Represents the OrderExecutedMessage message from the GeniumInet protocol.
 *
 * <p>
 * Sent whenever an order on the book is executed in whole or in part.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderExecutedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Executed Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 51;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #orderBookId()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_ID_OFFSET = 12;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 16;

    /**
     * Where {@link #executedQuantity()} starts, from the message's start.
     */
    public static final int EXECUTED_QUANTITY_OFFSET = 17;

    /**
     * Where {@link #matchId()} starts, from the message's start.
     */
    public static final int MATCH_ID_OFFSET = 25;

    /**
     * Where {@link #comboGroupId()} starts, from the message's start.
     */
    public static final int COMBO_GROUP_ID_OFFSET = 33;

    /**
     * Where {@link #participantIdOwner()} starts, from the message's start.
     */
    public static final int PARTICIPANT_ID_OWNER_OFFSET = 37;

    /**
     * Where {@link #participantIdCounterparty()} starts, from the message's start.
     */
    public static final int PARTICIPANT_ID_COUNTERPARTY_OFFSET = 44;

    private final TextView participantIdOwnerView = new TextView(7, (byte) ' ', false, true);

    private final TextView participantIdCounterpartyView = new TextView(7, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderExecutedMessage() {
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
     * Nanoseconds portion
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifier assigned to the new order
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongBE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Primary identifier of an order book
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * B=Buy, S=Sell
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * B=Buy, S=Sell
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * The quantity being executed
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long executedQuantity() {
        return Codec.getLongBE(buffer, offset + EXECUTED_QUANTITY_OFFSET);
    }

    /**
     * Assigned by the system to each match executed
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long matchId() {
        return Codec.getLongBE(buffer, offset + MATCH_ID_OFFSET);
    }

    /**
     * Used to group combination executions
     *
     * @return the value
     */
    public long comboGroupId() {
        return Codec.getIntBE(buffer, offset + COMBO_GROUP_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Owner ID (blank for anonymous markets)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView participantIdOwner() {
        return participantIdOwnerView.wrap(buffer, offset + PARTICIPANT_ID_OWNER_OFFSET);
    }

    /**
     * Owner ID (blank for anonymous markets)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long participantIdOwnerRaw() {
        return Codec.getUnsigned7BE(buffer, offset + PARTICIPANT_ID_OWNER_OFFSET);
    }

    /**
     * Counterparty ID (blank for anonymous markets)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView participantIdCounterparty() {
        return participantIdCounterpartyView.wrap(buffer, offset + PARTICIPANT_ID_COUNTERPARTY_OFFSET);
    }

    /**
     * Counterparty ID (blank for anonymous markets)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long participantIdCounterpartyRaw() {
        return Codec.getUnsigned7BE(buffer, offset + PARTICIPANT_ID_COUNTERPARTY_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", orderBookId=").append(orderBookId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", executedQuantity=").append(Long.toUnsignedString(executedQuantity()));
        builder.append(", matchId=").append(Long.toUnsignedString(matchId()));
        builder.append(", comboGroupId=").append(comboGroupId());
        builder.append(", participantIdOwner=").append(participantIdOwner());
        builder.append(", participantIdCounterparty=").append(participantIdCounterparty());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
