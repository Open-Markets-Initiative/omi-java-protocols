package omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_x.messages.application;

import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_x.enums.AggressingSide;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_x.types.Codec;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_x.types.Flyweight;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_x.types.Message;

/**
 * Represents the ExecutionSummaryMessage message from the TotalView protocol.
 *
 * <p>
 * Summary information disseminated before the individual trades
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExecutionSummaryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Execution Summary Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 37;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 8;

    /**
     * Where {@link #orderBook()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_OFFSET = 10;

    /**
     * Where {@link #aggressingSide()} starts, from the message's start.
     */
    public static final int AGGRESSING_SIDE_OFFSET = 14;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 15;

    /**
     * Where {@link #hiddenQuantity()} starts, from the message's start.
     */
    public static final int HIDDEN_QUANTITY_OFFSET = 19;

    /**
     * Where {@link #stpCancelQuantity()} starts, from the message's start.
     */
    public static final int STP_CANCEL_QUANTITY_OFFSET = 23;

    /**
     * Where {@link #farPrice()} starts, from the message's start.
     */
    public static final int FAR_PRICE_OFFSET = 27;

    /**
     * The decimal places of {@link #farPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int FAR_PRICE_DECIMALS = 4;

    /**
     * Where {@link #addQuantity()} starts, from the message's start.
     */
    public static final int ADD_QUANTITY_OFFSET = 31;

    /**
     * Where {@link #numberOfLitExecutions()} starts, from the message's start.
     */
    public static final int NUMBER_OF_LIT_EXECUTIONS_OFFSET = 35;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExecutionSummaryMessage() {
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
     * Nanoseconds since midnight
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Nasdaq Nordic internal tracking number
     *
     * @return the value
     */
    public int trackingNumber() {
        return Codec.getShortBE(buffer, offset + TRACKING_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Order book id
     *
     * @return the value
     */
    public long orderBook() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Side of the incoming aggressive order
     *
     * @return the value, or null when the protocol declares none for {@link #aggressingSideRaw()}
     */
    public AggressingSide aggressingSide() {
        return AggressingSide.get(aggressingSideRaw());
    }

    /**
     * Side of the incoming aggressive order
     *
     * @return the value as it was sent
     */
    public char aggressingSideRaw() {
        return (char) (buffer.getByte(offset + AGGRESSING_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Total number of shares in the order
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntBE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total hidden quantity matched
     *
     * @return the value
     */
    public long hiddenQuantity() {
        return Codec.getIntBE(buffer, offset + HIDDEN_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Quantity deleted due to self trade prevention
     *
     * @return the value
     */
    public long stpCancelQuantity() {
        return Codec.getIntBE(buffer, offset + STP_CANCEL_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Highest or lowest price of the match
     *
     * @return the raw integer, the value times ten to the power of FAR_PRICE_DECIMALS
     */
    public long farPrice() {
        return Codec.getIntBE(buffer, offset + FAR_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Lit volume of the aggressive order added to the book
     *
     * @return the value
     */
    public long addQuantity() {
        return Codec.getIntBE(buffer, offset + ADD_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total number of partial lit executions
     *
     * @return the value
     */
    public int numberOfLitExecutions() {
        return Codec.getShortBE(buffer, offset + NUMBER_OF_LIT_EXECUTIONS_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", trackingNumber=").append(trackingNumber());
        builder.append(", orderBook=").append(orderBook());
        AggressingSide aggressingSide = aggressingSide();
        if (aggressingSide == null) {
            builder.append(", aggressingSide=").append(aggressingSideRaw());
        }
        else {
            builder.append(", aggressingSide=").append(aggressingSide.name());
        }
        builder.append(", quantity=").append(quantity());
        builder.append(", hiddenQuantity=").append(hiddenQuantity());
        builder.append(", stpCancelQuantity=").append(stpCancelQuantity());
        builder.append(", farPrice=").append(farPrice());
        builder.append(", addQuantity=").append(addQuantity());
        builder.append(", numberOfLitExecutions=").append(numberOfLitExecutions());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
