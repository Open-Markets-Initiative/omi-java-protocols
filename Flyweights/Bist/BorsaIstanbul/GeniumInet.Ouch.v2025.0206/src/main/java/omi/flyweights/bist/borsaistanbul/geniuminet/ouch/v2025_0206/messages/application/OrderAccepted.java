package omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.messages.application;

import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.enums.ClientCategory;
import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.enums.OffHours;
import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.enums.OpenClose;
import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.enums.OrderState;
import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.enums.Side;
import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.enums.SmpLevel;
import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.enums.SmpMethod;
import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.enums.TimeInForce;
import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.types.Codec;
import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.types.Flyweight;
import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.types.Message;
import omi.flyweights.bist.borsaistanbul.geniuminet.ouch.v2025_0206.types.TextView;

/**
 * Represents the OrderAccepted message from the GeniumInet protocol.
 *
 * <p>
 * Acknowledges the receipt and acceptance of a valid Enter Order message. The data fields from the Enter Order message are echoed back, though accepted values may differ from entered values for some fields. Accepted messages are guaranteed to come before any Executed or Canceled messages for an order.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderAccepted extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Accepted";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 136;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderToken()} starts, from the message's start.
     */
    public static final int ORDER_TOKEN_OFFSET = 8;

    /**
     * Where {@link #orderBookId()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_ID_OFFSET = 22;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 26;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 27;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 35;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 43;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 47;

    /**
     * Where {@link #openClose()} starts, from the message's start.
     */
    public static final int OPEN_CLOSE_OFFSET = 48;

    /**
     * Where {@link #clientAccount()} starts, from the message's start.
     */
    public static final int CLIENT_ACCOUNT_OFFSET = 49;

    /**
     * Where {@link #orderState()} starts, from the message's start.
     */
    public static final int ORDER_STATE_OFFSET = 65;

    /**
     * Where {@link #customerInfo()} starts, from the message's start.
     */
    public static final int CUSTOMER_INFO_OFFSET = 66;

    /**
     * Where {@link #exchangeInfoAlpha()} starts, from the message's start.
     */
    public static final int EXCHANGE_INFO_ALPHA_OFFSET = 81;

    /**
     * Where {@link #preTradeQuantity()} starts, from the message's start.
     */
    public static final int PRE_TRADE_QUANTITY_OFFSET = 113;

    /**
     * Where {@link #displayQuantity()} starts, from the message's start.
     */
    public static final int DISPLAY_QUANTITY_OFFSET = 121;

    /**
     * Where {@link #clientCategory()} starts, from the message's start.
     */
    public static final int CLIENT_CATEGORY_OFFSET = 129;

    /**
     * Where {@link #offHours()} starts, from the message's start.
     */
    public static final int OFF_HOURS_OFFSET = 130;

    /**
     * Where {@link #smpLevel()} starts, from the message's start.
     */
    public static final int SMP_LEVEL_OFFSET = 131;

    /**
     * Where {@link #smpMethod()} starts, from the message's start.
     */
    public static final int SMP_METHOD_OFFSET = 132;

    /**
     * Where {@link #smpId()} starts, from the message's start.
     */
    public static final int SMP_ID_OFFSET = 133;

    private final TextView orderTokenView = new TextView(14, (byte) ' ', false, true);

    private final TextView clientAccountView = new TextView(16, (byte) ' ', false, true);

    private final TextView customerInfoView = new TextView(15, (byte) ' ', false, true);

    private final TextView exchangeInfoAlphaView = new TextView(32, (byte) ' ', false, true);

    private final TextView smpIdView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderAccepted() {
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
     * UNIX time (number of nanoseconds since 1970-01-01 00:00:00 UTC)
     *
     * @return nanoseconds since the Unix epoch
     */
    public long nanoseconds() {
        return Codec.getLongBE(buffer, offset + NANOSECONDS_OFFSET);
    }

    /**
     * Client-generated order identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderToken() {
        return orderTokenView.wrap(buffer, offset + ORDER_TOKEN_OFFSET);
    }

    /**
     * Order book identifier
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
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
     * The identifier assigned to the order by the system
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongBE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Order quantity. Must be a multiple of the Round Lot Size for the order book
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongBE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * Signed integer price. Number of decimals and allowed tick steps are given by the Order book Directory message in ITCH
     *
     * @return the value
     */
    public int price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Time in force
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * Time in force
     *
     * @return the value as it was sent
     */
    public short timeInForceRaw() {
        return (short) (buffer.getByte(offset + TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * Position update for the account
     *
     * @return the value, or null when the protocol declares none for {@link #openCloseRaw()}
     */
    public OpenClose openClose() {
        return OpenClose.get(openCloseRaw());
    }

    /**
     * Position update for the account
     *
     * @return the value as it was sent
     */
    public short openCloseRaw() {
        return (short) (buffer.getByte(offset + OPEN_CLOSE_OFFSET) & 0xFF);
    }

    /**
     * Pass-thru field. Mandatory for Fund orders (Agency/Fund Code). Account Info should use this field for the derivatives market
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientAccount() {
        return clientAccountView.wrap(buffer, offset + CLIENT_ACCOUNT_OFFSET);
    }

    /**
     * Order state
     *
     * @return the value, or null when the protocol declares none for {@link #orderStateRaw()}
     */
    public OrderState orderState() {
        return OrderState.get(orderStateRaw());
    }

    /**
     * Order state
     *
     * @return the value as it was sent
     */
    public short orderStateRaw() {
        return (short) (buffer.getByte(offset + ORDER_STATE_OFFSET) & 0xFF);
    }

    /**
     * Pass-thru client reference field. Non-printable ASCII characters should not exist in this field
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView customerInfo() {
        return customerInfoView.wrap(buffer, offset + CUSTOMER_INFO_OFFSET);
    }

    /**
     * Client account number. Only the first 16 bytes are used. Account Info should use this field for the equity market
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView exchangeInfoAlpha() {
        return exchangeInfoAlphaView.wrap(buffer, offset + EXCHANGE_INFO_ALPHA_OFFSET);
    }

    /**
     * Pre-trade quantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long preTradeQuantity() {
        return Codec.getLongBE(buffer, offset + PRE_TRADE_QUANTITY_OFFSET);
    }

    /**
     * Display quantity if reserved order, otherwise set to zero (0)
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long displayQuantity() {
        return Codec.getLongBE(buffer, offset + DISPLAY_QUANTITY_OFFSET);
    }

    /**
     * Type of client. Not used by the derivatives market
     *
     * @return the value, or null when the protocol declares none for {@link #clientCategoryRaw()}
     */
    public ClientCategory clientCategory() {
        return ClientCategory.get(clientCategoryRaw());
    }

    /**
     * Type of client. Not used by the derivatives market
     *
     * @return the value as it was sent
     */
    public short clientCategoryRaw() {
        return (short) (buffer.getByte(offset + CLIENT_CATEGORY_OFFSET) & 0xFF);
    }

    /**
     * Off-hours indicator. Used by the derivatives market
     *
     * @return the value, or null when the protocol declares none for {@link #offHoursRaw()}
     */
    public OffHours offHours() {
        return OffHours.get(offHoursRaw());
    }

    /**
     * Off-hours indicator. Used by the derivatives market
     *
     * @return the value as it was sent
     */
    public short offHoursRaw() {
        return (short) (buffer.getByte(offset + OFF_HOURS_OFFSET) & 0xFF);
    }

    /**
     * Indicates the scope of self-match prevention
     *
     * @return the value, or null when the protocol declares none for {@link #smpLevelRaw()}
     */
    public SmpLevel smpLevel() {
        return SmpLevel.get(smpLevelRaw());
    }

    /**
     * Indicates the scope of self-match prevention
     *
     * @return the value as it was sent
     */
    public short smpLevelRaw() {
        return (short) (buffer.getByte(offset + SMP_LEVEL_OFFSET) & 0xFF);
    }

    /**
     * Indicates the action that should be undertaken by the trading system in case of a potential self-match
     *
     * @return the value, or null when the protocol declares none for {@link #smpMethodRaw()}
     */
    public SmpMethod smpMethod() {
        return SmpMethod.get(smpMethodRaw());
    }

    /**
     * Indicates the action that should be undertaken by the trading system in case of a potential self-match
     *
     * @return the value as it was sent
     */
    public short smpMethodRaw() {
        return (short) (buffer.getByte(offset + SMP_METHOD_OFFSET) & 0xFF);
    }

    /**
     * Defines that the order is eligible for self-match prevention. For SMP Level 1, assigned by member; for SMP Level 2, assigned by the exchange
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView smpId() {
        return smpIdView.wrap(buffer, offset + SMP_ID_OFFSET);
    }

    /**
     * Defines that the order is eligible for self-match prevention. For SMP Level 1, assigned by member; for SMP Level 2, assigned by the exchange
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long smpIdRaw() {
        return Codec.getUnsigned3BE(buffer, offset + SMP_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", orderToken=").append(orderToken());
        builder.append(", orderBookId=").append(orderBookId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", quantity=").append(Long.toUnsignedString(quantity()));
        builder.append(", price=").append(price());
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        OpenClose openClose = openClose();
        if (openClose == null) {
            builder.append(", openClose=").append(openCloseRaw());
        }
        else {
            builder.append(", openClose=").append(openClose.name());
        }
        builder.append(", clientAccount=").append(clientAccount());
        OrderState orderState = orderState();
        if (orderState == null) {
            builder.append(", orderState=").append(orderStateRaw());
        }
        else {
            builder.append(", orderState=").append(orderState.name());
        }
        builder.append(", customerInfo=").append(customerInfo());
        builder.append(", exchangeInfoAlpha=").append(exchangeInfoAlpha());
        builder.append(", preTradeQuantity=").append(Long.toUnsignedString(preTradeQuantity()));
        builder.append(", displayQuantity=").append(Long.toUnsignedString(displayQuantity()));
        ClientCategory clientCategory = clientCategory();
        if (clientCategory == null) {
            builder.append(", clientCategory=").append(clientCategoryRaw());
        }
        else {
            builder.append(", clientCategory=").append(clientCategory.name());
        }
        OffHours offHours = offHours();
        if (offHours == null) {
            builder.append(", offHours=").append(offHoursRaw());
        }
        else {
            builder.append(", offHours=").append(offHours.name());
        }
        SmpLevel smpLevel = smpLevel();
        if (smpLevel == null) {
            builder.append(", smpLevel=").append(smpLevelRaw());
        }
        else {
            builder.append(", smpLevel=").append(smpLevel.name());
        }
        SmpMethod smpMethod = smpMethod();
        if (smpMethod == null) {
            builder.append(", smpMethod=").append(smpMethodRaw());
        }
        else {
            builder.append(", smpMethod=").append(smpMethod.name());
        }
        builder.append(", smpId=").append(smpId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
