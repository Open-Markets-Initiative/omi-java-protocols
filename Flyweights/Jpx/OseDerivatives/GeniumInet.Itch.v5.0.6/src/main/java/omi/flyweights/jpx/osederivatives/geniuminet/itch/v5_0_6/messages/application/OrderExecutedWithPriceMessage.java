package omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.messages.application;

import omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.enums.OccurredAtCross;
import omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.enums.Printable;
import omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.enums.Side;
import omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.types.Codec;
import omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.types.Flyweight;
import omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.types.Message;
import omi.flyweights.jpx.osederivatives.geniuminet.itch.v5_0_6.types.TextView;

/**
 * Represents the OrderExecutedWithPriceMessage message from the GeniumInet protocol.
 *
 * <p>
 * Sent when an order is executed at a price different than the initial display price.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderExecutedWithPriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Executed With Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 57;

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
     * Where {@link #ownerParticipantId()} starts, from the message's start.
     */
    public static final int OWNER_PARTICIPANT_ID_OFFSET = 37;

    /**
     * Where {@link #counterpartyParticipantId()} starts, from the message's start.
     */
    public static final int COUNTERPARTY_PARTICIPANT_ID_OFFSET = 44;

    /**
     * Where {@link #tradePrice()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_OFFSET = 51;

    /**
     * Where {@link #occurredAtCross()} starts, from the message's start.
     */
    public static final int OCCURRED_AT_CROSS_OFFSET = 55;

    /**
     * Where {@link #printable()} starts, from the message's start.
     */
    public static final int PRINTABLE_OFFSET = 56;

    private final TextView ownerParticipantIdView = new TextView(7, (byte) ' ', false, true);

    private final TextView counterpartyParticipantIdView = new TextView(7, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderExecutedWithPriceMessage() {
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
    public TextView ownerParticipantId() {
        return ownerParticipantIdView.wrap(buffer, offset + OWNER_PARTICIPANT_ID_OFFSET);
    }

    /**
     * Owner ID (blank for anonymous markets)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long ownerParticipantIdRaw() {
        return Codec.getUnsigned7BE(buffer, offset + OWNER_PARTICIPANT_ID_OFFSET);
    }

    /**
     * Counterparty ID (blank for anonymous markets)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView counterpartyParticipantId() {
        return counterpartyParticipantIdView.wrap(buffer, offset + COUNTERPARTY_PARTICIPANT_ID_OFFSET);
    }

    /**
     * Counterparty ID (blank for anonymous markets)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long counterpartyParticipantIdRaw() {
        return Codec.getUnsigned7BE(buffer, offset + COUNTERPARTY_PARTICIPANT_ID_OFFSET);
    }

    /**
     * Execution price
     *
     * @return the value
     */
    public int tradePrice() {
        return Codec.getIntBE(buffer, offset + TRADE_PRICE_OFFSET);
    }

    /**
     * Y=Yes, N=No
     *
     * @return the value, or null when the protocol declares none for {@link #occurredAtCrossRaw()}
     */
    public OccurredAtCross occurredAtCross() {
        return OccurredAtCross.get(occurredAtCrossRaw());
    }

    /**
     * Y=Yes, N=No
     *
     * @return the value as it was sent
     */
    public char occurredAtCrossRaw() {
        return (char) (buffer.getByte(offset + OCCURRED_AT_CROSS_OFFSET) & 0xFF);
    }

    /**
     * Y=Printable, N=Non-printable
     *
     * @return the value, or null when the protocol declares none for {@link #printableRaw()}
     */
    public Printable printable() {
        return Printable.get(printableRaw());
    }

    /**
     * Y=Printable, N=Non-printable
     *
     * @return the value as it was sent
     */
    public char printableRaw() {
        return (char) (buffer.getByte(offset + PRINTABLE_OFFSET) & 0xFF);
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
        builder.append(", ownerParticipantId=").append(ownerParticipantId());
        builder.append(", counterpartyParticipantId=").append(counterpartyParticipantId());
        builder.append(", tradePrice=").append(tradePrice());
        OccurredAtCross occurredAtCross = occurredAtCross();
        if (occurredAtCross == null) {
            builder.append(", occurredAtCross=").append(occurredAtCrossRaw());
        }
        else {
            builder.append(", occurredAtCross=").append(occurredAtCross.name());
        }
        Printable printable = printable();
        if (printable == null) {
            builder.append(", printable=").append(printableRaw());
        }
        else {
            builder.append(", printable=").append(printable.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
