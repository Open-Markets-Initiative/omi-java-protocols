package omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2025.messages.application;

import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2025.enums.BuySellIndicator;
import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2025.types.Codec;
import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2025.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2025.types.Message;
import omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2025.types.TextView;

/**
 * Represents the OrderModifiedMessage message from the Orders protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderModifiedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Modified Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 27;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #orderToken()} starts, from the message's start.
     */
    public static final int ORDER_TOKEN_OFFSET = 8;

    /**
     * Where {@link #buySellIndicator()} starts, from the message's start.
     */
    public static final int BUY_SELL_INDICATOR_OFFSET = 22;

    /**
     * Where {@link #shares()} starts, from the message's start.
     */
    public static final int SHARES_OFFSET = 23;

    private final TextView orderTokenView = new TextView(14, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderModifiedMessage() {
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
     * Timestamp – reflected as the number of nanoseconds past midnight.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * As described above in Data Types. You can put any information you like. Token must be day- unique for each OUCH account.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderToken() {
        return orderTokenView.wrap(buffer, offset + ORDER_TOKEN_OFFSET);
    }

    /**
     * Buy Sell Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #buySellIndicatorRaw()}
     */
    public BuySellIndicator buySellIndicator() {
        return BuySellIndicator.get(buySellIndicatorRaw());
    }

    /**
     * Buy Sell Indicator
     *
     * @return the value as it was sent
     */
    public char buySellIndicatorRaw() {
        return (char) (buffer.getByte(offset + BUY_SELL_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Total number of shares. Must be greater than zero and less than 1,000,000
     *
     * @return the value
     */
    public long shares() {
        return Codec.getIntBE(buffer, offset + SHARES_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", orderToken=").append(orderToken());
        BuySellIndicator buySellIndicator = buySellIndicator();
        if (buySellIndicator == null) {
            builder.append(", buySellIndicator=").append(buySellIndicatorRaw());
        }
        else {
            builder.append(", buySellIndicator=").append(buySellIndicator.name());
        }
        builder.append(", shares=").append(shares());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
