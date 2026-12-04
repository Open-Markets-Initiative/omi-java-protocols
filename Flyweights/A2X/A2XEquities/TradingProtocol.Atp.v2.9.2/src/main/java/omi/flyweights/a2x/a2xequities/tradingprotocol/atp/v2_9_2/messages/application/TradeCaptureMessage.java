package omi.flyweights.a2x.a2xequities.tradingprotocol.atp.v2_9_2.messages.application;

import omi.flyweights.a2x.a2xequities.tradingprotocol.atp.v2_9_2.enums.BuyOrderCapacity;
import omi.flyweights.a2x.a2xequities.tradingprotocol.atp.v2_9_2.enums.SellOrderCapacity;
import omi.flyweights.a2x.a2xequities.tradingprotocol.atp.v2_9_2.enums.TradeCaptureType;
import omi.flyweights.a2x.a2xequities.tradingprotocol.atp.v2_9_2.types.Codec;
import omi.flyweights.a2x.a2xequities.tradingprotocol.atp.v2_9_2.types.Flyweight;
import omi.flyweights.a2x.a2xequities.tradingprotocol.atp.v2_9_2.types.Message;

/**
 * Represents the TradeCaptureMessage message from the TradingProtocol protocol.
 *
 * <p>
 * A2X uses a Trade Capture Report message for the purpose of allowing members to submit Large in Scale (LS), Negotiated Benchmark Cross (NBC) and Matched Principal (MP) trades to the exchange.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeCaptureMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Capture Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 0;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 4;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 5;

    /**
     * Where {@link #securityIdLong()} starts, from the message's start.
     */
    public static final int SECURITY_ID_LONG_OFFSET = 12;

    /**
     * Where {@link #tradeCaptureType()} starts, from the message's start.
     */
    public static final int TRADE_CAPTURE_TYPE_OFFSET = 16;

    /**
     * Where {@link #userTag()} starts, from the message's start.
     */
    public static final int USER_TAG_OFFSET = 18;

    /**
     * Where {@link #buyAccount()} starts, from the message's start.
     */
    public static final int BUY_ACCOUNT_OFFSET = 34;

    /**
     * Where {@link #buyOrderCapacity()} starts, from the message's start.
     */
    public static final int BUY_ORDER_CAPACITY_OFFSET = 36;

    /**
     * Where {@link #sellAccount()} starts, from the message's start.
     */
    public static final int SELL_ACCOUNT_OFFSET = 45;

    /**
     * Where {@link #sellOrderCapacity()} starts, from the message's start.
     */
    public static final int SELL_ORDER_CAPACITY_OFFSET = 47;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeCaptureMessage() {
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
     * Number of shares
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntLE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price of the order or trade
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Numeric security identifier
     *
     * @return the value
     */
    public long securityIdLong() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade capture type
     *
     * @return the value, or null when the protocol declares none for {@link #tradeCaptureTypeRaw()}
     */
    public TradeCaptureType tradeCaptureType() {
        return TradeCaptureType.get(tradeCaptureTypeRaw());
    }

    /**
     * Trade capture type
     *
     * @return the value as it was sent
     */
    public short tradeCaptureTypeRaw() {
        return (short) (buffer.getByte(offset + TRADE_CAPTURE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Free form tag assigned by trading Member
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long userTag() {
        return Codec.getLongLE(buffer, offset + USER_TAG_OFFSET);
    }

    /**
     * Clearing account identifier of the buy side
     *
     * @return the value
     */
    public int buyAccount() {
        return Codec.getShortLE(buffer, offset + BUY_ACCOUNT_OFFSET) & 0xFFFF;
    }

    /**
     * Order capacity of the buy side
     *
     * @return the value, or null when the protocol declares none for {@link #buyOrderCapacityRaw()}
     */
    public BuyOrderCapacity buyOrderCapacity() {
        return BuyOrderCapacity.get(buyOrderCapacityRaw());
    }

    /**
     * Order capacity of the buy side
     *
     * @return the value as it was sent
     */
    public short buyOrderCapacityRaw() {
        return (short) (buffer.getByte(offset + BUY_ORDER_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Clearing account identifier of the sell side
     *
     * @return the value
     */
    public int sellAccount() {
        return Codec.getShortLE(buffer, offset + SELL_ACCOUNT_OFFSET) & 0xFFFF;
    }

    /**
     * Order capacity of the sell side
     *
     * @return the value, or null when the protocol declares none for {@link #sellOrderCapacityRaw()}
     */
    public SellOrderCapacity sellOrderCapacity() {
        return SellOrderCapacity.get(sellOrderCapacityRaw());
    }

    /**
     * Order capacity of the sell side
     *
     * @return the value as it was sent
     */
    public short sellOrderCapacityRaw() {
        return (short) (buffer.getByte(offset + SELL_ORDER_CAPACITY_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("quantity=").append(quantity());
        builder.append(", price=").append(Long.toUnsignedString(price()));
        builder.append(", securityIdLong=").append(securityIdLong());
        TradeCaptureType tradeCaptureType = tradeCaptureType();
        if (tradeCaptureType == null) {
            builder.append(", tradeCaptureType=").append(tradeCaptureTypeRaw());
        }
        else {
            builder.append(", tradeCaptureType=").append(tradeCaptureType.name());
        }
        builder.append(", userTag=").append(Long.toUnsignedString(userTag()));
        builder.append(", buyAccount=").append(buyAccount());
        BuyOrderCapacity buyOrderCapacity = buyOrderCapacity();
        if (buyOrderCapacity == null) {
            builder.append(", buyOrderCapacity=").append(buyOrderCapacityRaw());
        }
        else {
            builder.append(", buyOrderCapacity=").append(buyOrderCapacity.name());
        }
        builder.append(", sellAccount=").append(sellAccount());
        SellOrderCapacity sellOrderCapacity = sellOrderCapacity();
        if (sellOrderCapacity == null) {
            builder.append(", sellOrderCapacity=").append(sellOrderCapacityRaw());
        }
        else {
            builder.append(", sellOrderCapacity=").append(sellOrderCapacity.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
