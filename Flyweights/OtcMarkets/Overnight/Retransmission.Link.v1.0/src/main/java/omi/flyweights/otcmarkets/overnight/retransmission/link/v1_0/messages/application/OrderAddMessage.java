package omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.messages.application;

import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.enums.SideIndicator;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.enums.Unsolicited;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.types.Codec;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.types.Flyweight;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.types.Message;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.types.TextView;

/**
 * Represents the OrderAddMessage message from the Retransmission protocol.
 *
 * <p>
 * Appears in the TCP spin response payload during DOB replay. Indicates a new order added to the book.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderAddMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Add Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 52;

    /**
     * Where {@link #time()} starts, from the message's start.
     */
    public static final int TIME_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #sideIndicator()} starts, from the message's start.
     */
    public static final int SIDE_INDICATOR_OFFSET = 18;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 19;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 23;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 37;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 45;

    /**
     * Where {@link #unsolicited()} starts, from the message's start.
     */
    public static final int UNSOLICITED_OFFSET = 49;

    /**
     * Where {@link #orderFlags()} starts, from the message's start.
     */
    public static final int ORDER_FLAGS_OFFSET = 50;

    private final TextView orderIdView = new TextView(14, (byte) ' ', false, true);

    private final TextView symbolView = new TextView(14, (byte) ' ', false, true);

    private final TextView firmIdView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderAddMessage() {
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
     * Milliseconds from midnight.
     *
     * @return the value
     */
    public long time() {
        return Codec.getIntBE(buffer, offset + TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Day-specific identifier assigned to this order. The Order ID consists of 14 alphanumeric characters; use the first 12 characters and convert them from base-36 to a 64-bit integer.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderId() {
        return orderIdView.wrap(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * "B" = Buy Order, "S" = Sell Order.
     *
     * @return the value, or null when the protocol declares none for {@link #sideIndicatorRaw()}
     */
    public SideIndicator sideIndicator() {
        return SideIndicator.get(sideIndicatorRaw());
    }

    /**
     * "B" = Buy Order, "S" = Sell Order.
     *
     * @return the value as it was sent
     */
    public char sideIndicatorRaw() {
        return (char) (buffer.getByte(offset + SIDE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Number of shares being added to the book.
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntBE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Ticker symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * The limit order price. The long value represents the price scaled by 1,000,000 (6 decimal places).
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Firm's MPID.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmId() {
        return firmIdView.wrap(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * Firm's MPID.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long firmIdRaw() {
        return (Codec.getIntBE(buffer, offset + FIRM_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * "Y" = Unsolicited, "N" = Not Unsolicited.
     *
     * @return the value, or null when the protocol declares none for {@link #unsolicitedRaw()}
     */
    public Unsolicited unsolicited() {
        return Unsolicited.get(unsolicitedRaw());
    }

    /**
     * "Y" = Unsolicited, "N" = Not Unsolicited.
     *
     * @return the value as it was sent
     */
    public char unsolicitedRaw() {
        return (char) (buffer.getByte(offset + UNSOLICITED_OFFSET) & 0xFF);
    }

    /**
     * TBD.
     *
     * @return the value
     */
    public int orderFlags() {
        return Codec.getShortBE(buffer, offset + ORDER_FLAGS_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("time=").append(time());
        builder.append(", orderId=").append(orderId());
        SideIndicator sideIndicator = sideIndicator();
        if (sideIndicator == null) {
            builder.append(", sideIndicator=").append(sideIndicatorRaw());
        }
        else {
            builder.append(", sideIndicator=").append(sideIndicator.name());
        }
        builder.append(", quantity=").append(quantity());
        builder.append(", symbol=").append(symbol());
        builder.append(", price=").append(Long.toUnsignedString(price()));
        builder.append(", firmId=").append(firmId());
        Unsolicited unsolicited = unsolicited();
        if (unsolicited == null) {
            builder.append(", unsolicited=").append(unsolicitedRaw());
        }
        else {
            builder.append(", unsolicited=").append(unsolicited.name());
        }
        builder.append(", orderFlags=").append(orderFlags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
