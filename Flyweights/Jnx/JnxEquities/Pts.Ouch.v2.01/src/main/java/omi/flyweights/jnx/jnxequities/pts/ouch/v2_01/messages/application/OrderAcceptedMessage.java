package omi.flyweights.jnx.jnxequities.pts.ouch.v2_01.messages.application;

import omi.flyweights.jnx.jnxequities.pts.ouch.v2_01.enums.BuySellIndicator;
import omi.flyweights.jnx.jnxequities.pts.ouch.v2_01.enums.Capacity;
import omi.flyweights.jnx.jnxequities.pts.ouch.v2_01.enums.CashMarginType;
import omi.flyweights.jnx.jnxequities.pts.ouch.v2_01.enums.Display;
import omi.flyweights.jnx.jnxequities.pts.ouch.v2_01.enums.OrderClassification;
import omi.flyweights.jnx.jnxequities.pts.ouch.v2_01.enums.OrderState;
import omi.flyweights.jnx.jnxequities.pts.ouch.v2_01.enums.TimeInForce;
import omi.flyweights.jnx.jnxequities.pts.ouch.v2_01.types.Codec;
import omi.flyweights.jnx.jnxequities.pts.ouch.v2_01.types.Flyweight;
import omi.flyweights.jnx.jnxequities.pts.ouch.v2_01.types.Message;
import omi.flyweights.jnx.jnxequities.pts.ouch.v2_01.types.TextView;

/**
 * Represents the OrderAcceptedMessage message from the Pts protocol.
 *
 * <p>
 * An Order Accepted Message acknowledges the receipt and acceptance of a valid Enter Order Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderAcceptedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Accepted Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 64;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #orderToken()} starts, from the message's start.
     */
    public static final int ORDER_TOKEN_OFFSET = 8;

    /**
     * Where {@link #clientReference()} starts, from the message's start.
     */
    public static final int CLIENT_REFERENCE_OFFSET = 12;

    /**
     * Where {@link #buySellIndicator()} starts, from the message's start.
     */
    public static final int BUY_SELL_INDICATOR_OFFSET = 22;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 23;

    /**
     * Where {@link #orderbookId()} starts, from the message's start.
     */
    public static final int ORDERBOOK_ID_OFFSET = 27;

    /**
     * Where {@link #group()} starts, from the message's start.
     */
    public static final int GROUP_OFFSET = 31;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 35;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 1;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 39;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 43;

    /**
     * Where {@link #display()} starts, from the message's start.
     */
    public static final int DISPLAY_OFFSET = 47;

    /**
     * Where {@link #capacity()} starts, from the message's start.
     */
    public static final int CAPACITY_OFFSET = 48;

    /**
     * Where {@link #orderNumber()} starts, from the message's start.
     */
    public static final int ORDER_NUMBER_OFFSET = 49;

    /**
     * Where {@link #minimumQuantity()} starts, from the message's start.
     */
    public static final int MINIMUM_QUANTITY_OFFSET = 57;

    /**
     * Where {@link #orderState()} starts, from the message's start.
     */
    public static final int ORDER_STATE_OFFSET = 61;

    /**
     * Where {@link #orderClassification()} starts, from the message's start.
     */
    public static final int ORDER_CLASSIFICATION_OFFSET = 62;

    /**
     * Where {@link #cashMarginType()} starts, from the message's start.
     */
    public static final int CASH_MARGIN_TYPE_OFFSET = 63;

    private final TextView clientReferenceView = new TextView(10, (byte) ' ', false, true);

    private final TextView orderbookIdView = new TextView(4, (byte) ' ', false, true);

    private final TextView groupView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderAcceptedMessage() {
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
     * Number of nanoseconds past midnight of the current calendar date
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Must be unique per Ouch account within a trading day and increase on each subsequent transaction
     *
     * @return the value
     */
    public long orderToken() {
        return Codec.getIntBE(buffer, offset + ORDER_TOKEN_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Assigned by client Not validated
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientReference() {
        return clientReferenceView.wrap(buffer, offset + CLIENT_REFERENCE_OFFSET);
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
     * Securities Identification Code Committee (SICC) code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderbookId() {
        return orderbookIdView.wrap(buffer, offset + ORDERBOOK_ID_OFFSET);
    }

    /**
     * Securities Identification Code Committee (SICC) code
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
     * Order book group identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView group() {
        return groupView.wrap(buffer, offset + GROUP_OFFSET);
    }

    /**
     * Order book group identifier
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
     * Order price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * How long the order remains in effect
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * How long the order remains in effect
     *
     * @return the value as it was sent
     */
    public long timeInForceRaw() {
        return Codec.getIntBE(buffer, offset + TIME_IN_FORCE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order entry firm identifier
     *
     * @return the value
     */
    public long firmId() {
        return Codec.getIntBE(buffer, offset + FIRM_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order handling instruction
     *
     * @return the value, or null when the protocol declares none for {@link #displayRaw()}
     */
    public Display display() {
        return Display.get(displayRaw());
    }

    /**
     * Order handling instruction
     *
     * @return the value as it was sent
     */
    public char displayRaw() {
        return (char) (buffer.getByte(offset + DISPLAY_OFFSET) & 0xFF);
    }

    /**
     * Capacity of firm placing order
     *
     * @return the value, or null when the protocol declares none for {@link #capacityRaw()}
     */
    public Capacity capacity() {
        return Capacity.get(capacityRaw());
    }

    /**
     * Capacity of firm placing order
     *
     * @return the value as it was sent
     */
    public char capacityRaw() {
        return (char) (buffer.getByte(offset + CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Order reference number unique within trading day
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderNumber() {
        return Codec.getLongBE(buffer, offset + ORDER_NUMBER_OFFSET);
    }

    /**
     * Minimum acceptable quantity to execute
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
     * High-frequency trading order classification
     *
     * @return the value, or null when the protocol declares none for {@link #orderClassificationRaw()}
     */
    public OrderClassification orderClassification() {
        return OrderClassification.get(orderClassificationRaw());
    }

    /**
     * High-frequency trading order classification
     *
     * @return the value as it was sent
     */
    public char orderClassificationRaw() {
        return (char) (buffer.getByte(offset + ORDER_CLASSIFICATION_OFFSET) & 0xFF);
    }

    /**
     * Cash margin type of order
     *
     * @return the value, or null when the protocol declares none for {@link #cashMarginTypeRaw()}
     */
    public CashMarginType cashMarginType() {
        return CashMarginType.get(cashMarginTypeRaw());
    }

    /**
     * Cash margin type of order
     *
     * @return the value as it was sent
     */
    public char cashMarginTypeRaw() {
        return (char) (buffer.getByte(offset + CASH_MARGIN_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", orderToken=").append(orderToken());
        builder.append(", clientReference=").append(clientReference());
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
        builder.append(", firmId=").append(firmId());
        Display display = display();
        if (display == null) {
            builder.append(", display=").append(displayRaw());
        }
        else {
            builder.append(", display=").append(display.name());
        }
        Capacity capacity = capacity();
        if (capacity == null) {
            builder.append(", capacity=").append(capacityRaw());
        }
        else {
            builder.append(", capacity=").append(capacity.name());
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
        OrderClassification orderClassification = orderClassification();
        if (orderClassification == null) {
            builder.append(", orderClassification=").append(orderClassificationRaw());
        }
        else {
            builder.append(", orderClassification=").append(orderClassification.name());
        }
        CashMarginType cashMarginType = cashMarginType();
        if (cashMarginType == null) {
            builder.append(", cashMarginType=").append(cashMarginTypeRaw());
        }
        else {
            builder.append(", cashMarginType=").append(cashMarginType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
