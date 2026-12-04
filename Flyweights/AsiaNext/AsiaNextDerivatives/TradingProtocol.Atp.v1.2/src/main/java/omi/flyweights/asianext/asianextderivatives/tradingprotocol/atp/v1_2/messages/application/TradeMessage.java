package omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application;

import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.enums.LiqIndicator;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.enums.Side;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.Codec;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.Flyweight;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.Message;

/**
 * Represents the TradeMessage message from the TradingProtocol protocol.
 *
 * <p>
 * The Trade message is published by AsiaNext when an order executes.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 52;

    /**
     * Where {@link #orderRef()} starts, from the message's start.
     */
    public static final int ORDER_REF_OFFSET = 0;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 8;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 12;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 5;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 20;

    /**
     * Where {@link #tradeRef()} starts, from the message's start.
     */
    public static final int TRADE_REF_OFFSET = 21;

    /**
     * Where {@link #ccpCode()} starts, from the message's start.
     */
    public static final int CCP_CODE_OFFSET = 29;

    /**
     * Where {@link #liqIndicator()} starts, from the message's start.
     */
    public static final int LIQ_INDICATOR_OFFSET = 30;

    /**
     * Where {@link #securityIdLong()} starts, from the message's start.
     */
    public static final int SECURITY_ID_LONG_OFFSET = 31;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 35;

    /**
     * Where {@link #userTag()} starts, from the message's start.
     */
    public static final int USER_TAG_OFFSET = 43;

    /**
     * Where {@link #tradeFlags()} starts, from the message's start.
     */
    public static final int TRADE_FLAGS_OFFSET = 51;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeMessage() {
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
     * Order reference number
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderRef() {
        return Codec.getLongLE(buffer, offset + ORDER_REF_OFFSET);
    }

    /**
     * Number of contracts
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntLE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Limit price of the order
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * 1 = Buy Order, 2 = Sell Order
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * 1 = Buy Order, 2 = Sell Order
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Trade reference number. Corresponds to the TVTIC (RTS 24 Art.12 &amp; RTS 22 Field 3 Table 2).
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeRef() {
        return Codec.getLongLE(buffer, offset + TRADE_REF_OFFSET);
    }

    /**
     * CCP Code
     *
     * @return the value
     */
    public short ccpCode() {
        return (short) (buffer.getByte(offset + CCP_CODE_OFFSET) & 0xFF);
    }

    /**
     * Liquidity indicator
     *
     * @return the value, or null when the protocol declares none for {@link #liqIndicatorRaw()}
     */
    public LiqIndicator liqIndicator() {
        return LiqIndicator.get(liqIndicatorRaw());
    }

    /**
     * Liquidity indicator
     *
     * @return the value as it was sent
     */
    public short liqIndicatorRaw() {
        return (short) (buffer.getByte(offset + LIQ_INDICATOR_OFFSET) & 0xFF);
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
     * Time that the order was accepted or rejected by the AsiaNext system
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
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
     * Reserved
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte tradeFlags() {
        return buffer.getByte(offset + TRADE_FLAGS_OFFSET);
    }

    /**
     * Reserved
     *
     * @return bits 0 through 7 of {@link #tradeFlags()}
     */
    public int tradeFlagsUnused() {
        return (int) (tradeFlags() & 0xFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderRef=").append(Long.toUnsignedString(orderRef()));
        builder.append(", quantity=").append(quantity());
        builder.append(", price=").append(Long.toUnsignedString(price()));
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", tradeRef=").append(Long.toUnsignedString(tradeRef()));
        builder.append(", ccpCode=").append(ccpCode());
        LiqIndicator liqIndicator = liqIndicator();
        if (liqIndicator == null) {
            builder.append(", liqIndicator=").append(liqIndicatorRaw());
        }
        else {
            builder.append(", liqIndicator=").append(liqIndicator.name());
        }
        builder.append(", securityIdLong=").append(securityIdLong());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", userTag=").append(Long.toUnsignedString(userTag()));
        builder.append(", tradeFlags=").append(tradeFlags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
