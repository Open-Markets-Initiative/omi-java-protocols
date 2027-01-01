package omi.flyweights.asx.asxsecurities.trade.ouch.v3_6.messages.application;

import omi.flyweights.asx.asxsecurities.trade.ouch.v3_6.enums.CapacityOfParticipant;
import omi.flyweights.asx.asxsecurities.trade.ouch.v3_6.enums.DirectedWholesale;
import omi.flyweights.asx.asxsecurities.trade.ouch.v3_6.enums.OrderState;
import omi.flyweights.asx.asxsecurities.trade.ouch.v3_6.enums.OuchOrderType;
import omi.flyweights.asx.asxsecurities.trade.ouch.v3_6.enums.Side;
import omi.flyweights.asx.asxsecurities.trade.ouch.v3_6.enums.TimeInForce;
import omi.flyweights.asx.asxsecurities.trade.ouch.v3_6.types.Codec;
import omi.flyweights.asx.asxsecurities.trade.ouch.v3_6.types.Flyweight;
import omi.flyweights.asx.asxsecurities.trade.ouch.v3_6.types.Message;
import omi.flyweights.asx.asxsecurities.trade.ouch.v3_6.types.TextView;

/**
 * Represents the OrderReplacedMessage message from the Trade protocol.
 *
 * <p>
 * The Order Replaced message acknowledges the receipt and acceptance of a valid Replace Order message.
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
    public static final int BYTE_LENGTH = 187;

    /**
     * Where {@link #timestampNanoseconds()} starts, from the message's start.
     */
    public static final int TIMESTAMP_NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #replacementOrderToken()} starts, from the message's start.
     */
    public static final int REPLACEMENT_ORDER_TOKEN_OFFSET = 8;

    /**
     * Where {@link #previousOrderToken()} starts, from the message's start.
     */
    public static final int PREVIOUS_ORDER_TOKEN_OFFSET = 22;

    /**
     * Where {@link #orderBookId()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_ID_OFFSET = 36;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 40;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 41;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 49;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 57;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 2;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 61;

    /**
     * Where {@link #openClose()} starts, from the message's start.
     */
    public static final int OPEN_CLOSE_OFFSET = 62;

    /**
     * Where {@link #clientAccount()} starts, from the message's start.
     */
    public static final int CLIENT_ACCOUNT_OFFSET = 63;

    /**
     * Where {@link #orderState()} starts, from the message's start.
     */
    public static final int ORDER_STATE_OFFSET = 73;

    /**
     * Where {@link #customerInfo()} starts, from the message's start.
     */
    public static final int CUSTOMER_INFO_OFFSET = 74;

    /**
     * Where {@link #exchangeInfo()} starts, from the message's start.
     */
    public static final int EXCHANGE_INFO_OFFSET = 89;

    /**
     * Where {@link #clearingParticipant()} starts, from the message's start.
     */
    public static final int CLEARING_PARTICIPANT_OFFSET = 121;

    /**
     * Where {@link #crossingKey()} starts, from the message's start.
     */
    public static final int CROSSING_KEY_OFFSET = 122;

    /**
     * Where {@link #capacityOfParticipant()} starts, from the message's start.
     */
    public static final int CAPACITY_OF_PARTICIPANT_OFFSET = 126;

    /**
     * Where {@link #directedWholesale()} starts, from the message's start.
     */
    public static final int DIRECTED_WHOLESALE_OFFSET = 127;

    /**
     * Where {@link #executionVenue()} starts, from the message's start.
     */
    public static final int EXECUTION_VENUE_OFFSET = 128;

    /**
     * Where {@link #intermediaryId()} starts, from the message's start.
     */
    public static final int INTERMEDIARY_ID_OFFSET = 132;

    /**
     * Where {@link #orderOrigin()} starts, from the message's start.
     */
    public static final int ORDER_ORIGIN_OFFSET = 142;

    /**
     * Where {@link #filler()} starts, from the message's start.
     */
    public static final int FILLER_OFFSET = 162;

    /**
     * Where {@link #ouchOrderType()} starts, from the message's start.
     */
    public static final int OUCH_ORDER_TYPE_OFFSET = 170;

    /**
     * Where {@link #shortSellQuantity()} starts, from the message's start.
     */
    public static final int SHORT_SELL_QUANTITY_OFFSET = 171;

    /**
     * Where {@link #minimumAcceptableQuantity()} starts, from the message's start.
     */
    public static final int MINIMUM_ACCEPTABLE_QUANTITY_OFFSET = 179;

    private final TextView replacementOrderTokenView = new TextView(14, (byte) ' ', false, true);

    private final TextView previousOrderTokenView = new TextView(14, (byte) ' ', false, true);

    private final TextView clientAccountView = new TextView(10, (byte) ' ', false, true);

    private final TextView customerInfoView = new TextView(15, (byte) ' ', false, true);

    private final TextView exchangeInfoView = new TextView(32, (byte) ' ', false, true);

    private final TextView executionVenueView = new TextView(4, (byte) ' ', false, true);

    private final TextView intermediaryIdView = new TextView(10, (byte) ' ', false, true);

    private final TextView orderOriginView = new TextView(20, (byte) ' ', false, true);

    private final TextView fillerView = new TextView(8, (byte) ' ', false, true);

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
     * UNIX time (number of nanoseconds since 1970-01-01 00:00:00 UTC).
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestampNanoseconds() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_NANOSECONDS_OFFSET);
    }

    /**
     * The original order token used when the order was entered, or the replacement order token from any prior amendments.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView replacementOrderToken() {
        return replacementOrderTokenView.wrap(buffer, offset + REPLACEMENT_ORDER_TOKEN_OFFSET);
    }

    /**
     * The original order token used when the order was entered, not from any prior amendments.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView previousOrderToken() {
        return previousOrderTokenView.wrap(buffer, offset + PREVIOUS_ORDER_TOKEN_OFFSET);
    }

    /**
     * Order book identifier (i.e. the instrument identifier).
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The type of order being entered.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * The type of order being entered.
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * The order identifier assigned to the order by ASX Trade.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongBE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Order quantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongBE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * Price of the order (signed integer)
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public int price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * The time validity of the order.
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * The time validity of the order.
     *
     * @return the value as it was sent
     */
    public short timeInForceRaw() {
        return (short) (buffer.getByte(offset + TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * Not used by ASX. Set to zero.
     *
     * @return the value
     */
    public short openClose() {
        return (short) (buffer.getByte(offset + OPEN_CLOSE_OFFSET) & 0xFF);
    }

    /**
     * Client – a free text field typically used by the customer to indicate the ultimate client making the order.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientAccount() {
        return clientAccountView.wrap(buffer, offset + CLIENT_ACCOUNT_OFFSET);
    }

    /**
     * Current state of the order.
     *
     * @return the value, or null when the protocol declares none for {@link #orderStateRaw()}
     */
    public OrderState orderState() {
        return OrderState.get(orderStateRaw());
    }

    /**
     * Current state of the order.
     *
     * @return the value as it was sent
     */
    public short orderStateRaw() {
        return (short) (buffer.getByte(offset + ORDER_STATE_OFFSET) & 0xFF);
    }

    /**
     * Customer information – a free text field typically used by the customer to indicate the own order identifier.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView customerInfo() {
        return customerInfoView.wrap(buffer, offset + CUSTOMER_INFO_OFFSET);
    }

    /**
     * A free text field used at the customer’s discretion.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView exchangeInfo() {
        return exchangeInfoView.wrap(buffer, offset + EXCHANGE_INFO_OFFSET);
    }

    /**
     * Clearing participant identifier.
     *
     * @return the character
     */
    public char clearingParticipant() {
        return (char) (buffer.getByte(offset + CLEARING_PARTICIPANT_OFFSET) & 0xFF);
    }

    /**
     * Crossing key for Unintentional Crossing Prevention. When two orders from the same customer with the same crossing key trade out, the resulting trade is treated like a booked transaction and not published to the market as a trade. 0 (zero) means no Unintentional Crossing Prevention for this order.
     *
     * @return the value
     */
    public long crossingKey() {
        return Codec.getIntBE(buffer, offset + CROSSING_KEY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Capacity of the participant.
     *
     * @return the value, or null when the protocol declares none for {@link #capacityOfParticipantRaw()}
     */
    public CapacityOfParticipant capacityOfParticipant() {
        return CapacityOfParticipant.get(capacityOfParticipantRaw());
    }

    /**
     * Capacity of the participant.
     *
     * @return the value as it was sent
     */
    public char capacityOfParticipantRaw() {
        return (char) (buffer.getByte(offset + CAPACITY_OF_PARTICIPANT_OFFSET) & 0xFF);
    }

    /**
     * Directed wholesale indicator for agency orders and transactions.
     *
     * @return the value, or null when the protocol declares none for {@link #directedWholesaleRaw()}
     */
    public DirectedWholesale directedWholesale() {
        return DirectedWholesale.get(directedWholesaleRaw());
    }

    /**
     * Directed wholesale indicator for agency orders and transactions.
     *
     * @return the value as it was sent
     */
    public char directedWholesaleRaw() {
        return (char) (buffer.getByte(offset + DIRECTED_WHOLESALE_OFFSET) & 0xFF);
    }

    /**
     * Execution venue.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView executionVenue() {
        return executionVenueView.wrap(buffer, offset + EXECUTION_VENUE_OFFSET);
    }

    /**
     * Execution venue.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long executionVenueRaw() {
        return (Codec.getIntBE(buffer, offset + EXECUTION_VENUE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Intermediary identifier for agency orders and transactions.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView intermediaryId() {
        return intermediaryIdView.wrap(buffer, offset + INTERMEDIARY_ID_OFFSET);
    }

    /**
     * Origin or order information for agency orders and transactions.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderOrigin() {
        return orderOriginView.wrap(buffer, offset + ORDER_ORIGIN_OFFSET);
    }

    /**
     * Ignore, not currently used.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView filler() {
        return fillerView.wrap(buffer, offset + FILLER_OFFSET);
    }

    /**
     * Ignore, not currently used.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long fillerRaw() {
        return Codec.getLongBE(buffer, offset + FILLER_OFFSET);
    }

    /**
     * OUCH order type
     *
     * @return the value, or null when the protocol declares none for {@link #ouchOrderTypeRaw()}
     */
    public OuchOrderType ouchOrderType() {
        return OuchOrderType.get(ouchOrderTypeRaw());
    }

    /**
     * OUCH order type
     *
     * @return the value as it was sent
     */
    public char ouchOrderTypeRaw() {
        return (char) (buffer.getByte(offset + OUCH_ORDER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * For short sell orders, the portion of the quantity that is short.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long shortSellQuantity() {
        return Codec.getLongBE(buffer, offset + SHORT_SELL_QUANTITY_OFFSET);
    }

    /**
     * MAQ of Centre Point Block order, Any Price Block order or Limit Sweep order when executing in Centre Point. Specifies the minimum quantity that must be traded in each execution cycle.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long minimumAcceptableQuantity() {
        return Codec.getLongBE(buffer, offset + MINIMUM_ACCEPTABLE_QUANTITY_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestampNanoseconds=").append(timestampNanoseconds());
        builder.append(", replacementOrderToken=").append(replacementOrderToken());
        builder.append(", previousOrderToken=").append(previousOrderToken());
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
        builder.append(", openClose=").append(openClose());
        builder.append(", clientAccount=").append(clientAccount());
        OrderState orderState = orderState();
        if (orderState == null) {
            builder.append(", orderState=").append(orderStateRaw());
        }
        else {
            builder.append(", orderState=").append(orderState.name());
        }
        builder.append(", customerInfo=").append(customerInfo());
        builder.append(", exchangeInfo=").append(exchangeInfo());
        builder.append(", clearingParticipant=").append(clearingParticipant());
        builder.append(", crossingKey=").append(crossingKey());
        CapacityOfParticipant capacityOfParticipant = capacityOfParticipant();
        if (capacityOfParticipant == null) {
            builder.append(", capacityOfParticipant=").append(capacityOfParticipantRaw());
        }
        else {
            builder.append(", capacityOfParticipant=").append(capacityOfParticipant.name());
        }
        DirectedWholesale directedWholesale = directedWholesale();
        if (directedWholesale == null) {
            builder.append(", directedWholesale=").append(directedWholesaleRaw());
        }
        else {
            builder.append(", directedWholesale=").append(directedWholesale.name());
        }
        builder.append(", executionVenue=").append(executionVenue());
        builder.append(", intermediaryId=").append(intermediaryId());
        builder.append(", orderOrigin=").append(orderOrigin());
        builder.append(", filler=").append(filler());
        OuchOrderType ouchOrderType = ouchOrderType();
        if (ouchOrderType == null) {
            builder.append(", ouchOrderType=").append(ouchOrderTypeRaw());
        }
        else {
            builder.append(", ouchOrderType=").append(ouchOrderType.name());
        }
        builder.append(", shortSellQuantity=").append(Long.toUnsignedString(shortSellQuantity()));
        builder.append(", minimumAcceptableQuantity=").append(Long.toUnsignedString(minimumAcceptableQuantity()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
