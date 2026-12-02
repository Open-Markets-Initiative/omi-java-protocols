package omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.messages.application;

import omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.enums.AccountType;
import omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.enums.OrderVerb;
import omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.enums.TimeInForce;
import omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.types.Codec;
import omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.types.Flyweight;
import omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.types.Message;

/**
 * Represents the EnterOrderMessage message from the OrderEntry protocol.
 *
 * <p>
 * Enter order message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EnterOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Enter Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 42;

    /**
     * Where {@link #orderToken()} starts, from the message's start.
     */
    public static final int ORDER_TOKEN_OFFSET = 0;

    /**
     * Where {@link #accountType()} starts, from the message's start.
     */
    public static final int ACCOUNT_TYPE_OFFSET = 4;

    /**
     * Where {@link #accountId()} starts, from the message's start.
     */
    public static final int ACCOUNT_ID_OFFSET = 5;

    /**
     * Where {@link #orderVerb()} starts, from the message's start.
     */
    public static final int ORDER_VERB_OFFSET = 9;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 10;

    /**
     * Where {@link #orderbook()} starts, from the message's start.
     */
    public static final int ORDERBOOK_OFFSET = 18;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 22;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 26;

    /**
     * Where {@link #clientId()} starts, from the message's start.
     */
    public static final int CLIENT_ID_OFFSET = 30;

    /**
     * Where {@link #minimumQuantity()} starts, from the message's start.
     */
    public static final int MINIMUM_QUANTITY_OFFSET = 34;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EnterOrderMessage() {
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
     * Token must be unique for each Ouch user per trading cycle
     *
     * @return the value
     */
    public long orderToken() {
        return Codec.getIntBE(buffer, offset + ORDER_TOKEN_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Account type
     *
     * @return the value, or null when the protocol declares none for {@link #accountTypeRaw()}
     */
    public AccountType accountType() {
        return AccountType.get(accountTypeRaw());
    }

    /**
     * Account type
     *
     * @return the value as it was sent
     */
    public char accountTypeRaw() {
        return (char) (buffer.getByte(offset + ACCOUNT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Assigned by the participant and forwarded to the clearing and settlement venues
     *
     * @return the value
     */
    public long accountId() {
        return Codec.getIntBE(buffer, offset + ACCOUNT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Side of the order
     *
     * @return the value, or null when the protocol declares none for {@link #orderVerbRaw()}
     */
    public OrderVerb orderVerb() {
        return OrderVerb.get(orderVerbRaw());
    }

    /**
     * Side of the order
     *
     * @return the value as it was sent
     */
    public char orderVerbRaw() {
        return (char) (buffer.getByte(offset + ORDER_VERB_OFFSET) & 0xFF);
    }

    /**
     * Total number of shares
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongBE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * Unique orderbook identifier
     *
     * @return the value
     */
    public long orderbook() {
        return Codec.getIntBE(buffer, offset + ORDERBOOK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The price of this order, 0x7FFFFFFF for a market order
     *
     * @return the value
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
     * The client identifier for this order, returned via the Accepted or Replaced messages
     *
     * @return the value
     */
    public long clientId() {
        return Codec.getIntBE(buffer, offset + CLIENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Minimum number of shares to execute for an immediate order
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long minimumQuantity() {
        return Codec.getLongBE(buffer, offset + MINIMUM_QUANTITY_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderToken=").append(orderToken());
        AccountType accountType = accountType();
        if (accountType == null) {
            builder.append(", accountType=").append(accountTypeRaw());
        }
        else {
            builder.append(", accountType=").append(accountType.name());
        }
        builder.append(", accountId=").append(accountId());
        OrderVerb orderVerb = orderVerb();
        if (orderVerb == null) {
            builder.append(", orderVerb=").append(orderVerbRaw());
        }
        else {
            builder.append(", orderVerb=").append(orderVerb.name());
        }
        builder.append(", quantity=").append(Long.toUnsignedString(quantity()));
        builder.append(", orderbook=").append(orderbook());
        builder.append(", price=").append(price());
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        builder.append(", clientId=").append(clientId());
        builder.append(", minimumQuantity=").append(Long.toUnsignedString(minimumQuantity()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
