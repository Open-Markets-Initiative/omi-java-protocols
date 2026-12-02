package omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.messages.application;

import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums.IsImplied;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums.IsRfq;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums.Side;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.types.Codec;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.types.Flyweight;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.types.Message;

/**
 * Represents the AddOrModifyOrderMessage message from the Mdf protocol.
 *
 * <p>
 * Client should add the order to book if it is not there already. Otherwise, just overwrite the existing order.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AddOrModifyOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Add Or Modify Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 58;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #orderSequenceId()} starts, from the message's start.
     */
    public static final int ORDER_SEQUENCE_ID_OFFSET = 12;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 14;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 15;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 23;

    /**
     * Where {@link #isImplied()} starts, from the message's start.
     */
    public static final int IS_IMPLIED_OFFSET = 27;

    /**
     * Where {@link #isRfq()} starts, from the message's start.
     */
    public static final int IS_RFQ_OFFSET = 28;

    /**
     * Where {@link #orderEntryDateTime()} starts, from the message's start.
     */
    public static final int ORDER_ENTRY_DATE_TIME_OFFSET = 29;

    /**
     * Where {@link #modifyFlags()} starts, from the message's start.
     */
    public static final int MODIFY_FLAGS_OFFSET = 37;

    /**
     * Where {@link #sequenceWithinMillis()} starts, from the message's start.
     */
    public static final int SEQUENCE_WITHIN_MILLIS_OFFSET = 38;

    /**
     * Where {@link #modificationTimestamp()} starts, from the message's start.
     */
    public static final int MODIFICATION_TIMESTAMP_OFFSET = 42;

    /**
     * Where {@link #requestTradingEngineReceivedTimestamp()} starts, from the message's start.
     */
    public static final int REQUEST_TRADING_ENGINE_RECEIVED_TIMESTAMP_OFFSET = 50;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AddOrModifyOrderMessage() {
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
     * Market Id
     *
     * @return the value
     */
    public int marketId() {
        return Codec.getIntBE(buffer, offset + MARKET_ID_OFFSET);
    }

    /**
     * Unique per market
     *
     * @return the value
     */
    public long orderId() {
        return Codec.getLongBE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Sequence ID of the order. When an order is modified, this will be incremented while OrderID remains the same. It is for legacy reason and can be ignored.
     *
     * @return the value
     */
    public short orderSequenceId() {
        return Codec.getShortBE(buffer, offset + ORDER_SEQUENCE_ID_OFFSET);
    }

    /**
     * Order side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Order side
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * DealPriceDenominator for the market should be applied to get the real price.
     *
     * @return the value
     */
    public long price() {
        return Codec.getLongBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Quantity
     *
     * @return the value
     */
    public int quantity() {
        return Codec.getIntBE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * Indicate if this is an implied order or not
     *
     * @return the value, or null when the protocol declares none for {@link #isImpliedRaw()}
     */
    public IsImplied isImplied() {
        return IsImplied.get(isImpliedRaw());
    }

    /**
     * Indicate if this is an implied order or not
     *
     * @return the value as it was sent
     */
    public char isImpliedRaw() {
        return (char) (buffer.getByte(offset + IS_IMPLIED_OFFSET) & 0xFF);
    }

    /**
     * Indicate whether it is just an RFQ or not. Client should filter the order if it doesn’t care about RFQ.
     *
     * @return the value, or null when the protocol declares none for {@link #isRfqRaw()}
     */
    public IsRfq isRfq() {
        return IsRfq.get(isRfqRaw());
    }

    /**
     * Indicate whether it is just an RFQ or not. Client should filter the order if it doesn’t care about RFQ.
     *
     * @return the value as it was sent
     */
    public char isRfqRaw() {
        return (char) (buffer.getByte(offset + IS_RFQ_OFFSET) & 0xFF);
    }

    /**
     * Order entry date time
     *
     * @return the value
     */
    public long orderEntryDateTime() {
        return Codec.getLongBE(buffer, offset + ORDER_ENTRY_DATE_TIME_OFFSET);
    }

    /**
     * Add modify order flags
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte modifyFlags() {
        return buffer.getByte(offset + MODIFY_FLAGS_OFFSET);
    }

    /**
     * Modify existing order
     *
     * @return bit 0 of {@link #modifyFlags()}
     */
    public boolean modifyFlagsIsModifyOrder() {
        return (modifyFlags() & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 1 through 7 of {@link #modifyFlags()}
     */
    public int modifyFlagsUnused() {
        return (int) ((modifyFlags() >>> 1) & 0x7FL);
    }

    /**
     * Can be used in conjunction with TransactDateTime field for sequence of deals within same milliseconds time.
     *
     * @return the value
     */
    public int sequenceWithinMillis() {
        return Codec.getIntBE(buffer, offset + SEQUENCE_WITHIN_MILLIS_OFFSET);
    }

    /**
     * This field can be used to get the order modification time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long modificationTimestamp() {
        return Codec.getLongBE(buffer, offset + MODIFICATION_TIMESTAMP_OFFSET);
    }

    /**
     * time the trading engine received the request that triggers this message
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestTradingEngineReceivedTimestamp() {
        return Codec.getLongBE(buffer, offset + REQUEST_TRADING_ENGINE_RECEIVED_TIMESTAMP_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketId=").append(marketId());
        builder.append(", orderId=").append(orderId());
        builder.append(", orderSequenceId=").append(orderSequenceId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", price=").append(price());
        builder.append(", quantity=").append(quantity());
        IsImplied isImplied = isImplied();
        if (isImplied == null) {
            builder.append(", isImplied=").append(isImpliedRaw());
        }
        else {
            builder.append(", isImplied=").append(isImplied.name());
        }
        IsRfq isRfq = isRfq();
        if (isRfq == null) {
            builder.append(", isRfq=").append(isRfqRaw());
        }
        else {
            builder.append(", isRfq=").append(isRfq.name());
        }
        builder.append(", orderEntryDateTime=").append(orderEntryDateTime());
        builder.append(", modifyFlags=").append(modifyFlags());
        builder.append(", sequenceWithinMillis=").append(sequenceWithinMillis());
        builder.append(", modificationTimestamp=").append(modificationTimestamp());
        builder.append(", requestTradingEngineReceivedTimestamp=").append(requestTradingEngineReceivedTimestamp());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
