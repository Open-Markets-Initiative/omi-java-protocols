package omi.flyweights.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application;

import omi.flyweights.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_16.types.Codec;
import omi.flyweights.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_16.types.Flyweight;
import omi.flyweights.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_16.types.Message;
import omi.flyweights.cboe.cxeequities.tcpdepthofbook.asciipitch.v4_16.types.TextView;

/**
 * Represents the OrderCancelMessageLongForm message from the TcpDepthOfBook protocol.
 *
 * <p>
 * Only used on the Cboe European platform. As Order Cancel Message above, but with a longer field for Cancelled Shares.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderCancelMessageLongForm extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Cancel Message Long Form";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 22;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #cancelledSharesLong()} starts, from the message's start.
     */
    public static final int CANCELLED_SHARES_LONG_OFFSET = 12;

    private final TextView orderIdView = new TextView(12, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderCancelMessageLongForm() {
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
     * Day-specific identifier assigned to this order.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderId() {
        return orderIdView.wrap(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Number of shares cancelled.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long cancelledSharesLong() {
        return Codec.getDigits(buffer, offset + CANCELLED_SHARES_LONG_OFFSET, 10);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderId=").append(orderId());
        builder.append(", cancelledSharesLong=");
        Codec.appendText(builder, buffer, offset + CANCELLED_SHARES_LONG_OFFSET, 10);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
