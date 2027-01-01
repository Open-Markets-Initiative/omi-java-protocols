package omi.flyweights.odx.odxequities.pts.ouch.v2_0.messages.application;

import omi.flyweights.odx.odxequities.pts.ouch.v2_0.enums.BuySellIndicator;
import omi.flyweights.odx.odxequities.pts.ouch.v2_0.enums.Display;
import omi.flyweights.odx.odxequities.pts.ouch.v2_0.enums.OrderState;
import omi.flyweights.odx.odxequities.pts.ouch.v2_0.enums.TimeInForce;
import omi.flyweights.odx.odxequities.pts.ouch.v2_0.types.Codec;
import omi.flyweights.odx.odxequities.pts.ouch.v2_0.types.Flyweight;
import omi.flyweights.odx.odxequities.pts.ouch.v2_0.types.Message;
import omi.flyweights.odx.odxequities.pts.ouch.v2_0.types.TextView;

/**
 * Represents the OrderReplacedMessage message from the Pts protocol.
 *
 * <p>
 * An Order Replaced Message acknowledges the receipt and acceptance of a valid Replace Order Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderReplacedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Replaced Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 51;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #replacementOrderToken()} starts, from the message's start.
     */
    public static final int REPLACEMENT_ORDER_TOKEN_OFFSET = 8;

    /**
     * Where {@link #buySellIndicator()} starts, from the message's start.
     */
    public static final int BUY_SELL_INDICATOR_OFFSET = 12;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 13;

    /**
     * Where {@link #orderbookId()} starts, from the message's start.
     */
    public static final int ORDERBOOK_ID_OFFSET = 17;

    /**
     * Where {@link #group()} starts, from the message's start.
     */
    public static final int GROUP_OFFSET = 21;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 25;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 1;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 29;

    /**
     * Where {@link #display()} starts, from the message's start.
     */
    public static final int DISPLAY_OFFSET = 33;

    /**
     * Where {@link #orderNumber()} starts, from the message's start.
     */
    public static final int ORDER_NUMBER_OFFSET = 34;

    /**
     * Where {@link #minimumQuantity()} starts, from the message's start.
     */
    public static final int MINIMUM_QUANTITY_OFFSET = 42;

    /**
     * Where {@link #orderState()} starts, from the message's start.
     */
    public static final int ORDER_STATE_OFFSET = 46;

    /**
     * Where {@link #previousOrderToken()} starts, from the message's start.
     */
    public static final int PREVIOUS_ORDER_TOKEN_OFFSET = 47;

    private final TextView orderbookIdView = new TextView(4, (byte) ' ', false, true);

    private final TextView groupView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderReplacedMessage() {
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
     * Number of nanoseconds past midnight
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Must be unique per Ouch account within a trading day and increasing
     *
     * @return the value
     */
    public long replacementOrderToken() {
        return Codec.getIntBE(buffer, offset + REPLACEMENT_ORDER_TOKEN_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Side of order
     *
     * @return the value, or null when the protocol declares none for {@link #buySellIndicatorRaw()}
     */
    public BuySellIndicator buySellIndicator() {
        return BuySellIndicator.get(buySellIndicatorRaw());
    }

    /**
     * Side of order
     *
     * @return the value as it was sent
     */
    public char buySellIndicatorRaw() {
        return (char) (buffer.getByte(offset + BUY_SELL_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Number of shares
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntBE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * 4 digit Quick code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderbookId() {
        return orderbookIdView.wrap(buffer, offset + ORDERBOOK_ID_OFFSET);
    }

    /**
     * 4 digit Quick code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long orderbookIdRaw() {
        return (Codec.getIntBE(buffer, offset + ORDERBOOK_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Orderbook group identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView group() {
        return groupView.wrap(buffer, offset + GROUP_OFFSET);
    }

    /**
     * Orderbook group identifier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long groupRaw() {
        return (Codec.getIntBE(buffer, offset + GROUP_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Price of the order
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Specifies how long the order remains in effect
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * Specifies how long the order remains in effect
     *
     * @return the value as it was sent
     */
    public long timeInForceRaw() {
        return Codec.getIntBE(buffer, offset + TIME_IN_FORCE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Instructions for order handling
     *
     * @return the value, or null when the protocol declares none for {@link #displayRaw()}
     */
    public Display display() {
        return Display.get(displayRaw());
    }

    /**
     * Instructions for order handling
     *
     * @return the value as it was sent
     */
    public char displayRaw() {
        return (char) (buffer.getByte(offset + DISPLAY_OFFSET) & 0xFF);
    }

    /**
     * Day unique reference number of the order
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderNumber() {
        return Codec.getLongBE(buffer, offset + ORDER_NUMBER_OFFSET);
    }

    /**
     * Specifies the minimum acceptable quantity to execute
     *
     * @return the value
     */
    public long minimumQuantity() {
        return Codec.getIntBE(buffer, offset + MINIMUM_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order state upon acceptance
     *
     * @return the value, or null when the protocol declares none for {@link #orderStateRaw()}
     */
    public OrderState orderState() {
        return OrderState.get(orderStateRaw());
    }

    /**
     * Order state upon acceptance
     *
     * @return the value as it was sent
     */
    public char orderStateRaw() {
        return (char) (buffer.getByte(offset + ORDER_STATE_OFFSET) & 0xFF);
    }

    /**
     * Order token of the replaced order
     *
     * @return the value
     */
    public long previousOrderToken() {
        return Codec.getIntBE(buffer, offset + PREVIOUS_ORDER_TOKEN_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", replacementOrderToken=").append(replacementOrderToken());
        BuySellIndicator buySellIndicator = buySellIndicator();
        if (buySellIndicator == null) {
            builder.append(", buySellIndicator=").append(buySellIndicatorRaw());
        }
        else {
            builder.append(", buySellIndicator=").append(buySellIndicator.name());
        }
        builder.append(", quantity=").append(quantity());
        builder.append(", orderbookId=").append(orderbookId());
        builder.append(", group=").append(group());
        builder.append(", price=").append(price());
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        Display display = display();
        if (display == null) {
            builder.append(", display=").append(displayRaw());
        }
        else {
            builder.append(", display=").append(display.name());
        }
        builder.append(", orderNumber=").append(Long.toUnsignedString(orderNumber()));
        builder.append(", minimumQuantity=").append(minimumQuantity());
        OrderState orderState = orderState();
        if (orderState == null) {
            builder.append(", orderState=").append(orderStateRaw());
        }
        else {
            builder.append(", orderState=").append(orderState.name());
        }
        builder.append(", previousOrderToken=").append(previousOrderToken());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
