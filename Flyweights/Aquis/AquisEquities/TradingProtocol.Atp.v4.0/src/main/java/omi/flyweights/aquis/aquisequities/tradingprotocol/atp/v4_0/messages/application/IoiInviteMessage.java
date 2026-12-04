package omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_0.messages.application;

import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_0.types.Codec;
import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_0.types.Flyweight;
import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_0.types.Message;

/**
 * Represents the IoiInviteMessage message from the TradingProtocol protocol.
 *
 * <p>
 * Message from Aquis to the member indicating a firm up invite. The invite will expire 300ms after the value in the timestamp field.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IoiInviteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Ioi Invite Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 36;

    /**
     * Where {@link #orderRef()} starts, from the message's start.
     */
    public static final int ORDER_REF_OFFSET = 0;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 4;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 5;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 12;

    /**
     * Where {@link #minQty()} starts, from the message's start.
     */
    public static final int MIN_QTY_OFFSET = 16;

    /**
     * Where {@link #inviteTimestamp()} starts, from the message's start.
     */
    public static final int INVITE_TIMESTAMP_OFFSET = 20;

    /**
     * Where {@link #userTag()} starts, from the message's start.
     */
    public static final int USER_TAG_OFFSET = 28;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IoiInviteMessage() {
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
     * Order reference number
     *
     * @return the value
     */
    public long orderRef() {
        return Codec.getIntLE(buffer, offset + ORDER_REF_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price of the order or trade
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Number of shares
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntLE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Minimum quantity (shares) of an order to be executed
     *
     * @return the value
     */
    public long minQty() {
        return Codec.getIntLE(buffer, offset + MIN_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Time the IOI Invite was sent
     *
     * @return nanoseconds since the Unix epoch
     */
    public long inviteTimestamp() {
        return Codec.getLongLE(buffer, offset + INVITE_TIMESTAMP_OFFSET);
    }

    /**
     * Free form tag assigned by trading Member
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long userTag() {
        return Codec.getLongLE(buffer, offset + USER_TAG_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderRef=").append(orderRef());
        builder.append(", price=").append(Long.toUnsignedString(price()));
        builder.append(", quantity=").append(quantity());
        builder.append(", minQty=").append(minQty());
        builder.append(", inviteTimestamp=").append(inviteTimestamp());
        builder.append(", userTag=").append(Long.toUnsignedString(userTag()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
