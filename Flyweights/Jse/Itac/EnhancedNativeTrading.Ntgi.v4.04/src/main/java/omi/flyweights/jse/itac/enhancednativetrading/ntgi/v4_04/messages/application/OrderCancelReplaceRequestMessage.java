package omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.messages.application;

import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.enums.OrderBook;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.enums.OrderType;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.enums.Side;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.enums.TimeInForce;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.types.Codec;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.types.Flyweight;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.types.Message;
import omi.flyweights.jse.itac.enhancednativetrading.ntgi.v4_04.types.TextView;

/**
 * Represents the OrderCancelReplaceRequestMessage message from the EnhancedNativeTrading protocol.
 *
 * <p>
 * Allows the client to modify an Open or Parked order.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderCancelReplaceRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Cancel Replace Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 142;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #originalClientOrderId()} starts, from the message's start.
     */
    public static final int ORIGINAL_CLIENT_ORDER_ID_OFFSET = 20;

    /**
     * Where {@link #orderIdString()} starts, from the message's start.
     */
    public static final int ORDER_ID_STRING_OFFSET = 40;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 52;

    /**
     * Where {@link #traderMnemonic()} starts, from the message's start.
     */
    public static final int TRADER_MNEMONIC_OFFSET = 56;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 73;

    /**
     * Where {@link #orderType()} starts, from the message's start.
     */
    public static final int ORDER_TYPE_OFFSET = 83;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 84;

    /**
     * Where {@link #expireTime()} starts, from the message's start.
     */
    public static final int EXPIRE_TIME_OFFSET = 85;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 102;

    /**
     * Where {@link #orderQuantity()} starts, from the message's start.
     */
    public static final int ORDER_QUANTITY_OFFSET = 103;

    /**
     * Where {@link #displayQuantity()} starts, from the message's start.
     */
    public static final int DISPLAY_QUANTITY_OFFSET = 107;

    /**
     * Where {@link #minimumQuantity()} starts, from the message's start.
     */
    public static final int MINIMUM_QUANTITY_OFFSET = 111;

    /**
     * Where {@link #limitPrice()} starts, from the message's start.
     */
    public static final int LIMIT_PRICE_OFFSET = 115;

    /**
     * The decimal places of {@link #limitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LIMIT_PRICE_DECIMALS = 8;

    /**
     * Where {@link #stopPrice()} starts, from the message's start.
     */
    public static final int STOP_PRICE_OFFSET = 123;

    /**
     * The decimal places of {@link #stopPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STOP_PRICE_DECIMALS = 8;

    /**
     * Where {@link #orderBook()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_OFFSET = 131;

    /**
     * Where {@link #secondaryTradeReportId()} starts, from the message's start.
     */
    public static final int SECONDARY_TRADE_REPORT_ID_OFFSET = 132;

    private final TextView clientOrderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView originalClientOrderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView orderIdStringView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView traderMnemonicView = new TextView(17, (byte) '\u0000', false, true);

    private final TextView accountView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView secondaryTradeReportIdView = new TextView(10, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderCancelReplaceRequestMessage() {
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
     * Client specified identifier of the rejected message if it is available
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientOrderId() {
        return clientOrderIdView.wrap(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * Client specified identifier of the order being amended
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView originalClientOrderId() {
        return originalClientOrderIdView.wrap(buffer, offset + ORIGINAL_CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * Unique identifier of the order assigned by the matching system
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderIdString() {
        return orderIdStringView.wrap(buffer, offset + ORDER_ID_STRING_OFFSET);
    }

    /**
     * Numeric Identifier of the instrument for which the order is submitted
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Concatenated identifier of the Trader Group and the JSE Trader ID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView traderMnemonic() {
        return traderMnemonicView.wrap(buffer, offset + TRADER_MNEMONIC_OFFSET);
    }

    /**
     * Client Account information
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView account() {
        return accountView.wrap(buffer, offset + ACCOUNT_OFFSET);
    }

    /**
     * Type of the order
     *
     * @return the value, or null when the protocol declares none for {@link #orderTypeRaw()}
     */
    public OrderType orderType() {
        return OrderType.get(orderTypeRaw());
    }

    /**
     * Type of the order
     *
     * @return the value as it was sent
     */
    public short orderTypeRaw() {
        return (short) (buffer.getByte(offset + ORDER_TYPE_OFFSET) & 0xFF);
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
    public short timeInForceRaw() {
        return (short) (buffer.getByte(offset + TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * Date and time the order expires on
     *
     * @return nanoseconds since 1970-01-01T00:00, the date and time read as though at UTC, or {@link Codec#NOT_SPELLED} when the characters are not a valid date and time or one outside the years 1677 to 2262 a long of nanoseconds reaches
     */
    public long expireTime() {
        return Codec.getClock(buffer, offset + EXPIRE_TIME_OFFSET, 17, "yyyyoodd-hh:ii:ss");
    }

    /**
     * Side of the order
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of the order
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Total order quantity
     *
     * @return the value
     */
    public int orderQuantity() {
        return Codec.getIntLE(buffer, offset + ORDER_QUANTITY_OFFSET);
    }

    /**
     * Maximum quantity that may be displayed
     *
     * @return the value
     */
    public int displayQuantity() {
        return Codec.getIntLE(buffer, offset + DISPLAY_QUANTITY_OFFSET);
    }

    /**
     * Minimum Execution Size that needs to be specified for a Hidden Limit Order
     *
     * @return the value
     */
    public int minimumQuantity() {
        return Codec.getIntLE(buffer, offset + MINIMUM_QUANTITY_OFFSET);
    }

    /**
     * Limit price
     *
     * @return the raw integer, the value times ten to the power of LIMIT_PRICE_DECIMALS
     */
    public long limitPrice() {
        return Codec.getLongLE(buffer, offset + LIMIT_PRICE_OFFSET);
    }

    /**
     * Stop price or Trigger Price
     *
     * @return the raw integer, the value times ten to the power of STOP_PRICE_DECIMALS
     */
    public long stopPrice() {
        return Codec.getLongLE(buffer, offset + STOP_PRICE_OFFSET);
    }

    /**
     * Order book the order belongs to
     *
     * @return the value, or null when the protocol declares none for {@link #orderBookRaw()}
     */
    public OrderBook orderBook() {
        return OrderBook.get(orderBookRaw());
    }

    /**
     * Order book the order belongs to
     *
     * @return the value as it was sent
     */
    public short orderBookRaw() {
        return (short) (buffer.getByte(offset + ORDER_BOOK_OFFSET) & 0xFF);
    }

    /**
     * Additional order identifier used to submit special instructions to the clearing members
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView secondaryTradeReportId() {
        return secondaryTradeReportIdView.wrap(buffer, offset + SECONDARY_TRADE_REPORT_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clientOrderId=").append(clientOrderId());
        builder.append(", originalClientOrderId=").append(originalClientOrderId());
        builder.append(", orderIdString=").append(orderIdString());
        builder.append(", securityId=").append(securityId());
        builder.append(", traderMnemonic=").append(traderMnemonic());
        builder.append(", account=").append(account());
        OrderType orderType = orderType();
        if (orderType == null) {
            builder.append(", orderType=").append(orderTypeRaw());
        }
        else {
            builder.append(", orderType=").append(orderType.name());
        }
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        builder.append(", expireTime=");
        Codec.appendText(builder, buffer, offset + EXPIRE_TIME_OFFSET, 17);
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", orderQuantity=").append(orderQuantity());
        builder.append(", displayQuantity=").append(displayQuantity());
        builder.append(", minimumQuantity=").append(minimumQuantity());
        builder.append(", limitPrice=").append(limitPrice());
        builder.append(", stopPrice=").append(stopPrice());
        OrderBook orderBook = orderBook();
        if (orderBook == null) {
            builder.append(", orderBook=").append(orderBookRaw());
        }
        else {
            builder.append(", orderBook=").append(orderBook.name());
        }
        builder.append(", secondaryTradeReportId=").append(secondaryTradeReportId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
