package omi.flyweights.jse.itac.basicnativetrading.ntgi.v4_05.messages.application;

import omi.flyweights.jse.itac.basicnativetrading.ntgi.v4_05.enums.BuySideCapacity;
import omi.flyweights.jse.itac.basicnativetrading.ntgi.v4_05.enums.CrossType;
import omi.flyweights.jse.itac.basicnativetrading.ntgi.v4_05.enums.OrderType;
import omi.flyweights.jse.itac.basicnativetrading.ntgi.v4_05.enums.SellSideCapacity;
import omi.flyweights.jse.itac.basicnativetrading.ntgi.v4_05.enums.TimeInForce;
import omi.flyweights.jse.itac.basicnativetrading.ntgi.v4_05.types.Codec;
import omi.flyweights.jse.itac.basicnativetrading.ntgi.v4_05.types.Flyweight;
import omi.flyweights.jse.itac.basicnativetrading.ntgi.v4_05.types.Message;
import omi.flyweights.jse.itac.basicnativetrading.ntgi.v4_05.types.TextView;

/**
 * Represents the NewOrderCrossMessage message from the BasicNativeTrading protocol.
 *
 * <p>
 * Allows the client to submit an internal cross order.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewOrderCrossMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Order Cross Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 135;

    /**
     * Where {@link #crossId()} starts, from the message's start.
     */
    public static final int CROSS_ID_OFFSET = 0;

    /**
     * Where {@link #crossType()} starts, from the message's start.
     */
    public static final int CROSS_TYPE_OFFSET = 20;

    /**
     * Where {@link #buySideClientOrderId()} starts, from the message's start.
     */
    public static final int BUY_SIDE_CLIENT_ORDER_ID_OFFSET = 21;

    /**
     * Where {@link #buySideCapacity()} starts, from the message's start.
     */
    public static final int BUY_SIDE_CAPACITY_OFFSET = 41;

    /**
     * Where {@link #buySideTraderMnemonic()} starts, from the message's start.
     */
    public static final int BUY_SIDE_TRADER_MNEMONIC_OFFSET = 42;

    /**
     * Where {@link #buySideAccount()} starts, from the message's start.
     */
    public static final int BUY_SIDE_ACCOUNT_OFFSET = 59;

    /**
     * Where {@link #sellSideClientOrderId()} starts, from the message's start.
     */
    public static final int SELL_SIDE_CLIENT_ORDER_ID_OFFSET = 69;

    /**
     * Where {@link #sellSideCapacity()} starts, from the message's start.
     */
    public static final int SELL_SIDE_CAPACITY_OFFSET = 89;

    /**
     * Where {@link #sellSideTraderMnemonic()} starts, from the message's start.
     */
    public static final int SELL_SIDE_TRADER_MNEMONIC_OFFSET = 90;

    /**
     * Where {@link #sellSideAccount()} starts, from the message's start.
     */
    public static final int SELL_SIDE_ACCOUNT_OFFSET = 107;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 117;

    /**
     * Where {@link #orderType()} starts, from the message's start.
     */
    public static final int ORDER_TYPE_OFFSET = 121;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 122;

    /**
     * Where {@link #limitPrice()} starts, from the message's start.
     */
    public static final int LIMIT_PRICE_OFFSET = 123;

    /**
     * The decimal places of {@link #limitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LIMIT_PRICE_DECIMALS = 8;

    /**
     * Where {@link #orderQuantity()} starts, from the message's start.
     */
    public static final int ORDER_QUANTITY_OFFSET = 131;

    private final TextView crossIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView buySideClientOrderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView buySideTraderMnemonicView = new TextView(17, (byte) '\u0000', false, true);

    private final TextView buySideAccountView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView sellSideClientOrderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView sellSideTraderMnemonicView = new TextView(17, (byte) '\u0000', false, true);

    private final TextView sellSideAccountView = new TextView(10, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewOrderCrossMessage() {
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
     * Identifier of the Cross Order, unique across the trading day
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView crossId() {
        return crossIdView.wrap(buffer, offset + CROSS_ID_OFFSET);
    }

    /**
     * The type of the Cross Order
     *
     * @return the value, or null when the protocol declares none for {@link #crossTypeRaw()}
     */
    public CrossType crossType() {
        return CrossType.get(crossTypeRaw());
    }

    /**
     * The type of the Cross Order
     *
     * @return the value as it was sent
     */
    public short crossTypeRaw() {
        return (short) (buffer.getByte(offset + CROSS_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Client specified identifier of the buy side
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buySideClientOrderId() {
        return buySideClientOrderIdView.wrap(buffer, offset + BUY_SIDE_CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * Capacity of the buy side
     *
     * @return the value, or null when the protocol declares none for {@link #buySideCapacityRaw()}
     */
    public BuySideCapacity buySideCapacity() {
        return BuySideCapacity.get(buySideCapacityRaw());
    }

    /**
     * Capacity of the buy side
     *
     * @return the value as it was sent
     */
    public short buySideCapacityRaw() {
        return (short) (buffer.getByte(offset + BUY_SIDE_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Concatenated identifier of the Trader Group and the JSE Trader ID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buySideTraderMnemonic() {
        return buySideTraderMnemonicView.wrap(buffer, offset + BUY_SIDE_TRADER_MNEMONIC_OFFSET);
    }

    /**
     * Client Account information of the buy side
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buySideAccount() {
        return buySideAccountView.wrap(buffer, offset + BUY_SIDE_ACCOUNT_OFFSET);
    }

    /**
     * Client specified identifier of the sell side
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sellSideClientOrderId() {
        return sellSideClientOrderIdView.wrap(buffer, offset + SELL_SIDE_CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * Capacity of the sell side
     *
     * @return the value, or null when the protocol declares none for {@link #sellSideCapacityRaw()}
     */
    public SellSideCapacity sellSideCapacity() {
        return SellSideCapacity.get(sellSideCapacityRaw());
    }

    /**
     * Capacity of the sell side
     *
     * @return the value as it was sent
     */
    public short sellSideCapacityRaw() {
        return (short) (buffer.getByte(offset + SELL_SIDE_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Concatenated identifier of the Trader Group and the JSE Trader ID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sellSideTraderMnemonic() {
        return sellSideTraderMnemonicView.wrap(buffer, offset + SELL_SIDE_TRADER_MNEMONIC_OFFSET);
    }

    /**
     * Client Account information of the sell side
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sellSideAccount() {
        return sellSideAccountView.wrap(buffer, offset + SELL_SIDE_ACCOUNT_OFFSET);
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
     * Limit price
     *
     * @return the raw integer, the value times ten to the power of LIMIT_PRICE_DECIMALS
     */
    public long limitPrice() {
        return Codec.getLongLE(buffer, offset + LIMIT_PRICE_OFFSET);
    }

    /**
     * Total order quantity
     *
     * @return the value
     */
    public int orderQuantity() {
        return Codec.getIntLE(buffer, offset + ORDER_QUANTITY_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("crossId=").append(crossId());
        CrossType crossType = crossType();
        if (crossType == null) {
            builder.append(", crossType=").append(crossTypeRaw());
        }
        else {
            builder.append(", crossType=").append(crossType.name());
        }
        builder.append(", buySideClientOrderId=").append(buySideClientOrderId());
        BuySideCapacity buySideCapacity = buySideCapacity();
        if (buySideCapacity == null) {
            builder.append(", buySideCapacity=").append(buySideCapacityRaw());
        }
        else {
            builder.append(", buySideCapacity=").append(buySideCapacity.name());
        }
        builder.append(", buySideTraderMnemonic=").append(buySideTraderMnemonic());
        builder.append(", buySideAccount=").append(buySideAccount());
        builder.append(", sellSideClientOrderId=").append(sellSideClientOrderId());
        SellSideCapacity sellSideCapacity = sellSideCapacity();
        if (sellSideCapacity == null) {
            builder.append(", sellSideCapacity=").append(sellSideCapacityRaw());
        }
        else {
            builder.append(", sellSideCapacity=").append(sellSideCapacity.name());
        }
        builder.append(", sellSideTraderMnemonic=").append(sellSideTraderMnemonic());
        builder.append(", sellSideAccount=").append(sellSideAccount());
        builder.append(", securityId=").append(securityId());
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
        builder.append(", limitPrice=").append(limitPrice());
        builder.append(", orderQuantity=").append(orderQuantity());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
