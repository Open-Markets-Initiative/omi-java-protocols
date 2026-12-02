package omi.flyweights.aquis.aquisequities.realtime.amd.v4_2.messages.application;

import omi.flyweights.aquis.aquisequities.realtime.amd.v4_2.types.Codec;
import omi.flyweights.aquis.aquisequities.realtime.amd.v4_2.types.Flyweight;
import omi.flyweights.aquis.aquisequities.realtime.amd.v4_2.types.Message;

/**
 * Represents the OrderModifyMessage message from the RealTime protocol.
 *
 * <p>
 * The Order Modify message is published when a visible order is modified by the client (change of price and/or quantity).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderModifyMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Modify Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 35;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #remainingQuantity()} starts, from the message's start.
     */
    public static final int REMAINING_QUANTITY_OFFSET = 2;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 6;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 5;

    /**
     * Where {@link #orderRef()} starts, from the message's start.
     */
    public static final int ORDER_REF_OFFSET = 14;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 18;

    /**
     * Where {@link #mdFlags()} starts, from the message's start.
     */
    public static final int MD_FLAGS_OFFSET = 26;

    /**
     * Where {@link #pubTimestamp()} starts, from the message's start.
     */
    public static final int PUB_TIMESTAMP_OFFSET = 27;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderModifyMessage() {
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
     * Numeric identifier of the relevant security
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getShortLE(buffer, offset + SECURITY_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Number of shares remaining in the book
     *
     * @return the value
     */
    public long remainingQuantity() {
        return Codec.getIntLE(buffer, offset + REMAINING_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The price of the order
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Unique order reference number for the day
     *
     * @return the value
     */
    public long orderRef() {
        return Codec.getIntLE(buffer, offset + ORDER_REF_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Timestamp of this market data event
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Market data flags
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte mdFlags() {
        return buffer.getByte(offset + MD_FLAGS_OFFSET);
    }

    /**
     * Flag to indicate whether there is unrestricted liquidity available at the top of the book. For order messages: Refers to the side indicated in the order. For trade messages: Refers to the passive side of the trade.
     *
     * @return bit 0 of {@link #mdFlags()}
     */
    public boolean mdFlagsUnrestrictedLiquidity() {
        return (mdFlags() & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 1 through 7 of {@link #mdFlags()}
     */
    public int mdFlagsUnused() {
        return (int) ((mdFlags() >>> 1) & 0x7FL);
    }

    /**
     * Timestamp that the market data event was published
     *
     * @return nanoseconds since the Unix epoch
     */
    public long pubTimestamp() {
        return Codec.getLongLE(buffer, offset + PUB_TIMESTAMP_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityId=").append(securityId());
        builder.append(", remainingQuantity=").append(remainingQuantity());
        builder.append(", price=").append(Long.toUnsignedString(price()));
        builder.append(", orderRef=").append(orderRef());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", mdFlags=").append(mdFlags());
        builder.append(", pubTimestamp=").append(pubTimestamp());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
