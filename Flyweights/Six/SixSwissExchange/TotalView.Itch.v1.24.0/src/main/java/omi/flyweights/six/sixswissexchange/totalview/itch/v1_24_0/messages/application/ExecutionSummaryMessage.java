package omi.flyweights.six.sixswissexchange.totalview.itch.v1_24_0.messages.application;

import omi.flyweights.six.sixswissexchange.totalview.itch.v1_24_0.enums.AggressorSide;
import omi.flyweights.six.sixswissexchange.totalview.itch.v1_24_0.enums.FarSide;
import omi.flyweights.six.sixswissexchange.totalview.itch.v1_24_0.types.Codec;
import omi.flyweights.six.sixswissexchange.totalview.itch.v1_24_0.types.Flyweight;
import omi.flyweights.six.sixswissexchange.totalview.itch.v1_24_0.types.Message;

/**
 * Represents the ExecutionSummaryMessage message from the TotalView protocol.
 *
 * <p>
 * Sent prior to the individual order execution and trade messages for an incoming order that executes in the CLOB or QDM order book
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
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #orderbook()} starts, from the message's start.
     */
    public static final int ORDERBOOK_OFFSET = 4;

    /**
     * Where {@link #aggressorSide()} starts, from the message's start.
     */
    public static final int AGGRESSOR_SIDE_OFFSET = 8;

    /**
     * Where {@link #totalMpobQuantity()} starts, from the message's start.
     */
    public static final int TOTAL_MPOB_QUANTITY_OFFSET = 9;

    /**
     * Where {@link #totalEbboBookQuantity()} starts, from the message's start.
     */
    public static final int TOTAL_EBBO_BOOK_QUANTITY_OFFSET = 13;

    /**
     * Where {@link #totalClobqdmQuantity()} starts, from the message's start.
     */
    public static final int TOTAL_CLOBQDM_QUANTITY_OFFSET = 17;

    /**
     * Where {@link #restingHiddenQuantity()} starts, from the message's start.
     */
    public static final int RESTING_HIDDEN_QUANTITY_OFFSET = 21;

    /**
     * Where {@link #restingCancelledQuantity()} starts, from the message's start.
     */
    public static final int RESTING_CANCELLED_QUANTITY_OFFSET = 25;

    /**
     * Where {@link #farSide()} starts, from the message's start.
     */
    public static final int FAR_SIDE_OFFSET = 29;

    /**
     * Where {@link #farPrice()} starts, from the message's start.
     */
    public static final int FAR_PRICE_OFFSET = 30;

    /**
     * Where {@link #farQuantityRemaining()} starts, from the message's start.
     */
    public static final int FAR_QUANTITY_REMAINING_OFFSET = 34;

    /**
     * Where {@link #numberOfExecutions()} starts, from the message's start.
     */
    public static final int NUMBER_OF_EXECUTIONS_OFFSET = 38;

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
     * Nanoseconds since last Time Stamp Seconds Message
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifies whether the event applies to a single Orderbook within the Group; 0 if the event applies at Group level
     *
     * @return the value
     */
    public long orderbook() {
        return Codec.getIntBE(buffer, offset + ORDERBOOK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates if aggressor was a buyer or a seller
     *
     * @return the value, or null when the protocol declares none for {@link #aggressorSideRaw()}
     */
    public AggressorSide aggressorSide() {
        return AggressorSide.get(aggressorSideRaw());
    }

    /**
     * Indicates if aggressor was a buyer or a seller
     *
     * @return the value as it was sent
     */
    public char aggressorSideRaw() {
        return (char) (buffer.getByte(offset + AGGRESSOR_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Sum of resting MPOB quantity executed in the matching cycle
     *
     * @return the value
     */
    public long totalMpobQuantity() {
        return Codec.getIntBE(buffer, offset + TOTAL_MPOB_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sum of resting EBBO book quantity executed in the matching cycle
     *
     * @return the value
     */
    public long totalEbboBookQuantity() {
        return Codec.getIntBE(buffer, offset + TOTAL_EBBO_BOOK_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sum of resting CLOB/QDM quantity executed in the matching cycle including resting hidden quantity
     *
     * @return the value
     */
    public long totalClobqdmQuantity() {
        return Codec.getIntBE(buffer, offset + TOTAL_CLOBQDM_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sum of quantity executed in CLOB/QDM which was hidden
     *
     * @return the value
     */
    public long restingHiddenQuantity() {
        return Codec.getIntBE(buffer, offset + RESTING_HIDDEN_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sum of resting displayed CLOB/QDM quantity cancelled due to the matching cycle
     *
     * @return the value
     */
    public long restingCancelledQuantity() {
        return Codec.getIntBE(buffer, offset + RESTING_CANCELLED_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the side of the CLOB/QDM orderbook for Far Price and Far Quantity Remaining
     *
     * @return the value, or null when the protocol declares none for {@link #farSideRaw()}
     */
    public FarSide farSide() {
        return FarSide.get(farSideRaw());
    }

    /**
     * Indicates the side of the CLOB/QDM orderbook for Far Price and Far Quantity Remaining
     *
     * @return the value as it was sent
     */
    public char farSideRaw() {
        return (char) (buffer.getByte(offset + FAR_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Worst price executed in the matching cycle in CLOB/QDM
     *
     * @return the value
     */
    public long farPrice() {
        return Codec.getIntBE(buffer, offset + FAR_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The CLOB/QDM quantity remaining at Far Price
     *
     * @return the value
     */
    public long farQuantityRemaining() {
        return Codec.getIntBE(buffer, offset + FAR_QUANTITY_REMAINING_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total number of (partial) executions in CLOB/QDM, MPOB and EBBO book summarized in the message (1 or more)
     *
     * @return the value
     */
    public int numberOfExecutions() {
        return Codec.getShortBE(buffer, offset + NUMBER_OF_EXECUTIONS_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", orderbook=").append(orderbook());
        AggressorSide aggressorSide = aggressorSide();
        if (aggressorSide == null) {
            builder.append(", aggressorSide=").append(aggressorSideRaw());
        }
        else {
            builder.append(", aggressorSide=").append(aggressorSide.name());
        }
        builder.append(", totalMpobQuantity=").append(totalMpobQuantity());
        builder.append(", totalEbboBookQuantity=").append(totalEbboBookQuantity());
        builder.append(", totalClobqdmQuantity=").append(totalClobqdmQuantity());
        builder.append(", restingHiddenQuantity=").append(restingHiddenQuantity());
        builder.append(", restingCancelledQuantity=").append(restingCancelledQuantity());
        FarSide farSide = farSide();
        if (farSide == null) {
            builder.append(", farSide=").append(farSideRaw());
        }
        else {
            builder.append(", farSide=").append(farSide.name());
        }
        builder.append(", farPrice=").append(farPrice());
        builder.append(", farQuantityRemaining=").append(farQuantityRemaining());
        builder.append(", numberOfExecutions=").append(numberOfExecutions());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
