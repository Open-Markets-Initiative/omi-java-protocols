package omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.messages.application;

import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.enums.AllOrNone;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.enums.CustomerFirmIndicator;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.enums.MarketQualifier;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.enums.OpenCloseIndicator;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.enums.OptionType;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.enums.OrderStatus;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.enums.OrderType;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.enums.Side;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.enums.TimeInForce;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.types.Message;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.types.TextView;

/**
 * Represents the SimpleOrderMessage message from the Orders protocol.
 *
 * <p>
 * When a Single Order is received or any change is made to an order, an Order message containing the current order status will be sent.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SimpleOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Simple Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * Where {@link #seconds()} starts, from the message's start.
     */
    public static final int SECONDS_OFFSET = 0;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 4;

    /**
     * Where {@link #optionId()} starts, from the message's start.
     */
    public static final int OPTION_ID_OFFSET = 8;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 12;

    /**
     * Where {@link #expiration()} starts, from the message's start.
     */
    public static final int EXPIRATION_OFFSET = 17;

    /**
     * Where {@link #explicitStrikePrice()} starts, from the message's start.
     */
    public static final int EXPLICIT_STRIKE_PRICE_OFFSET = 19;

    /**
     * The decimal places of {@link #explicitStrikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EXPLICIT_STRIKE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #optionType()} starts, from the message's start.
     */
    public static final int OPTION_TYPE_OFFSET = 23;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 24;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 28;

    /**
     * Where {@link #originalOrderVolume()} starts, from the message's start.
     */
    public static final int ORIGINAL_ORDER_VOLUME_OFFSET = 29;

    /**
     * Where {@link #executableOrderVolume()} starts, from the message's start.
     */
    public static final int EXECUTABLE_ORDER_VOLUME_OFFSET = 33;

    /**
     * Where {@link #orderStatus()} starts, from the message's start.
     */
    public static final int ORDER_STATUS_OFFSET = 37;

    /**
     * Where {@link #orderType()} starts, from the message's start.
     */
    public static final int ORDER_TYPE_OFFSET = 38;

    /**
     * Where {@link #marketQualifier()} starts, from the message's start.
     */
    public static final int MARKET_QUALIFIER_OFFSET = 39;

    /**
     * Where {@link #limitPrice()} starts, from the message's start.
     */
    public static final int LIMIT_PRICE_OFFSET = 40;

    /**
     * The decimal places of {@link #limitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LIMIT_PRICE_DECIMALS = 4;

    /**
     * Where {@link #allOrNone()} starts, from the message's start.
     */
    public static final int ALL_OR_NONE_OFFSET = 44;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 45;

    /**
     * Where {@link #customerFirmIndicator()} starts, from the message's start.
     */
    public static final int CUSTOMER_FIRM_INDICATOR_OFFSET = 46;

    /**
     * Where {@link #openCloseIndicator()} starts, from the message's start.
     */
    public static final int OPEN_CLOSE_INDICATOR_OFFSET = 47;

    private final TextView securitySymbolView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SimpleOrderMessage() {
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
     * Seconds portion of the timestamp
     *
     * @return the value
     */
    public long seconds() {
        return Codec.getIntBE(buffer, offset + SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nanoseconds portion of the timestamp
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * PHLX Option ID assigned daily, valid for the trading day
     *
     * @return the value
     */
    public long optionId() {
        return Codec.getIntBE(buffer, offset + OPTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the option symbol (security symbol) post-symbology rollout. Denotes the root portion of the OPRA symbol pre-symbology rollout
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securitySymbol() {
        return securitySymbolView.wrap(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * Denotes the option symbol (security symbol) post-symbology rollout. Denotes the root portion of the OPRA symbol pre-symbology rollout
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securitySymbolRaw() {
        return Codec.getUnsigned5BE(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * Expiration Year, Month and Day Bitfield
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short expiration() {
        return Codec.getShortBE(buffer, offset + EXPIRATION_OFFSET);
    }

    /**
     * Day bits
     *
     * @return bits 0 through 4 of {@link #expiration()}
     */
    public int expirationDay() {
        return (int) (expiration() & 0x1FL);
    }

    /**
     * Month bits
     *
     * @return bits 5 through 8 of {@link #expiration()}
     */
    public int expirationMonth() {
        return (int) ((expiration() >>> 5) & 0xFL);
    }

    /**
     * Year bits
     *
     * @return bits 9 through 15 of {@link #expiration()}
     */
    public int expirationYear() {
        return (int) ((expiration() >>> 9) & 0x7FL);
    }

    /**
     * Denotes the explicit strike price of the option. Refer to Data Types for field processing notes.
     *
     * @return the raw integer, the value times ten to the power of EXPLICIT_STRIKE_PRICE_DECIMALS
     */
    public long explicitStrikePrice() {
        return Codec.getIntBE(buffer, offset + EXPLICIT_STRIKE_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Option Type
     *
     * @return the value, or null when the protocol declares none for {@link #optionTypeRaw()}
     */
    public OptionType optionType() {
        return OptionType.get(optionTypeRaw());
    }

    /**
     * Option Type
     *
     * @return the value as it was sent
     */
    public char optionTypeRaw() {
        return (char) (buffer.getByte(offset + OPTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * PHLX assigned order id
     *
     * @return the value
     */
    public long orderId() {
        return Codec.getIntBE(buffer, offset + ORDER_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the side of the order
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Indicates the side of the order
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Original Order Volume for this order
     *
     * @return the value
     */
    public long originalOrderVolume() {
        return Codec.getIntBE(buffer, offset + ORIGINAL_ORDER_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Volume available for execution at PHLX.
     *
     * @return the value
     */
    public long executableOrderVolume() {
        return Codec.getIntBE(buffer, offset + EXECUTABLE_ORDER_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the current status of the order
     *
     * @return the value, or null when the protocol declares none for {@link #orderStatusRaw()}
     */
    public OrderStatus orderStatus() {
        return OrderStatus.get(orderStatusRaw());
    }

    /**
     * Indicates the current status of the order
     *
     * @return the value as it was sent
     */
    public char orderStatusRaw() {
        return (char) (buffer.getByte(offset + ORDER_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Indicates the type of order
     *
     * @return the value, or null when the protocol declares none for {@link #orderTypeRaw()}
     */
    public OrderType orderType() {
        return OrderType.get(orderTypeRaw());
    }

    /**
     * Indicates the type of order
     *
     * @return the value as it was sent
     */
    public char orderTypeRaw() {
        return (char) (buffer.getByte(offset + ORDER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Market Qualifier value
     *
     * @return the value, or null when the protocol declares none for {@link #marketQualifierRaw()}
     */
    public MarketQualifier marketQualifier() {
        return MarketQualifier.get(marketQualifierRaw());
    }

    /**
     * Market Qualifier value
     *
     * @return the value as it was sent
     */
    public char marketQualifierRaw() {
        return (char) (buffer.getByte(offset + MARKET_QUALIFIER_OFFSET) & 0xFF);
    }

    /**
     * Limit Price of Limit or Stop Order. Otherwise field is zero.
     *
     * @return the raw integer, the value times ten to the power of LIMIT_PRICE_DECIMALS
     */
    public long limitPrice() {
        return Codec.getIntBE(buffer, offset + LIMIT_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates if order is All or None Order:
     *
     * @return the value, or null when the protocol declares none for {@link #allOrNoneRaw()}
     */
    public AllOrNone allOrNone() {
        return AllOrNone.get(allOrNoneRaw());
    }

    /**
     * Indicates if order is All or None Order:
     *
     * @return the value as it was sent
     */
    public char allOrNoneRaw() {
        return (char) (buffer.getByte(offset + ALL_OR_NONE_OFFSET) & 0xFF);
    }

    /**
     * Indicates duration of the order
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * Indicates duration of the order
     *
     * @return the value as it was sent
     */
    public char timeInForceRaw() {
        return (char) (buffer.getByte(offset + TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether this is a Customer/Firm
     *
     * @return the value, or null when the protocol declares none for {@link #customerFirmIndicatorRaw()}
     */
    public CustomerFirmIndicator customerFirmIndicator() {
        return CustomerFirmIndicator.get(customerFirmIndicatorRaw());
    }

    /**
     * Indicates whether this is a Customer/Firm
     *
     * @return the value as it was sent
     */
    public char customerFirmIndicatorRaw() {
        return (char) (buffer.getByte(offset + CUSTOMER_FIRM_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether this Order opens or closes a position
     *
     * @return the value, or null when the protocol declares none for {@link #openCloseIndicatorRaw()}
     */
    public OpenCloseIndicator openCloseIndicator() {
        return OpenCloseIndicator.get(openCloseIndicatorRaw());
    }

    /**
     * Indicates whether this Order opens or closes a position
     *
     * @return the value as it was sent
     */
    public char openCloseIndicatorRaw() {
        return (char) (buffer.getByte(offset + OPEN_CLOSE_INDICATOR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("seconds=").append(seconds());
        builder.append(", nanoseconds=").append(nanoseconds());
        builder.append(", optionId=").append(optionId());
        builder.append(", securitySymbol=").append(securitySymbol());
        builder.append(", expiration=").append(expiration());
        builder.append(", explicitStrikePrice=").append(explicitStrikePrice());
        OptionType optionType = optionType();
        if (optionType == null) {
            builder.append(", optionType=").append(optionTypeRaw());
        }
        else {
            builder.append(", optionType=").append(optionType.name());
        }
        builder.append(", orderId=").append(orderId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", originalOrderVolume=").append(originalOrderVolume());
        builder.append(", executableOrderVolume=").append(executableOrderVolume());
        OrderStatus orderStatus = orderStatus();
        if (orderStatus == null) {
            builder.append(", orderStatus=").append(orderStatusRaw());
        }
        else {
            builder.append(", orderStatus=").append(orderStatus.name());
        }
        OrderType orderType = orderType();
        if (orderType == null) {
            builder.append(", orderType=").append(orderTypeRaw());
        }
        else {
            builder.append(", orderType=").append(orderType.name());
        }
        MarketQualifier marketQualifier = marketQualifier();
        if (marketQualifier == null) {
            builder.append(", marketQualifier=").append(marketQualifierRaw());
        }
        else {
            builder.append(", marketQualifier=").append(marketQualifier.name());
        }
        builder.append(", limitPrice=").append(limitPrice());
        AllOrNone allOrNone = allOrNone();
        if (allOrNone == null) {
            builder.append(", allOrNone=").append(allOrNoneRaw());
        }
        else {
            builder.append(", allOrNone=").append(allOrNone.name());
        }
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        CustomerFirmIndicator customerFirmIndicator = customerFirmIndicator();
        if (customerFirmIndicator == null) {
            builder.append(", customerFirmIndicator=").append(customerFirmIndicatorRaw());
        }
        else {
            builder.append(", customerFirmIndicator=").append(customerFirmIndicator.name());
        }
        OpenCloseIndicator openCloseIndicator = openCloseIndicator();
        if (openCloseIndicator == null) {
            builder.append(", openCloseIndicator=").append(openCloseIndicatorRaw());
        }
        else {
            builder.append(", openCloseIndicator=").append(openCloseIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
