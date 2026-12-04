package omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_0.messages.application;

import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_0.enums.LiqIndicator;
import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_0.types.Codec;
import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_0.types.Flyweight;
import omi.flyweights.aquis.aquisequities.tradingprotocol.atp.v4_0.types.Message;

/**
 * Represents the TradeMessage message from the TradingProtocol protocol.
 *
 * <p>
 * The Trade message is published by Aquis when an order executes. The Trade message is also used to communicate indicative trade reports at lock time for Market at Close orders, and matched firm VWAP orders beginning their crossing duration.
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
    public static final int BYTE_LENGTH = 42;

    /**
     * Where {@link #orderRef()} starts, from the message's start.
     */
    public static final int ORDER_REF_OFFSET = 0;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 4;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 8;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 5;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 16;

    /**
     * Where {@link #tradeRef()} starts, from the message's start.
     */
    public static final int TRADE_REF_OFFSET = 17;

    /**
     * Where {@link #ccpCode()} starts, from the message's start.
     */
    public static final int CCP_CODE_OFFSET = 21;

    /**
     * Where {@link #liqIndicator()} starts, from the message's start.
     */
    public static final int LIQ_INDICATOR_OFFSET = 22;

    /**
     * Where {@link #securityIdShort()} starts, from the message's start.
     */
    public static final int SECURITY_ID_SHORT_OFFSET = 23;

    /**
     * Where {@link #tradeTimestamp()} starts, from the message's start.
     */
    public static final int TRADE_TIMESTAMP_OFFSET = 25;

    /**
     * Where {@link #userTag()} starts, from the message's start.
     */
    public static final int USER_TAG_OFFSET = 33;

    /**
     * Where {@link #tradeFlags()} starts, from the message's start.
     */
    public static final int TRADE_FLAGS_OFFSET = 41;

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
     * @return the value
     */
    public long orderRef() {
        return Codec.getIntLE(buffer, offset + ORDER_REF_OFFSET) & 0xFFFFFFFFL;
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
     * Side of the order
     *
     * @return the value
     */
    public short side() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Trade reference number. Corresponds to the TVTIC (RTS 24 Art.12 &amp; RTS 22 Field 3 Table 2).
     *
     * @return the value
     */
    public long tradeRef() {
        return Codec.getIntLE(buffer, offset + TRADE_REF_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Clearing CCP code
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
    public int securityIdShort() {
        return Codec.getShortLE(buffer, offset + SECURITY_ID_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Time that the trade occurred on the Aquis system
     *
     * @return nanoseconds since the Unix epoch
     */
    public long tradeTimestamp() {
        return Codec.getLongLE(buffer, offset + TRADE_TIMESTAMP_OFFSET);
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
     * Trade flags
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte tradeFlags() {
        return buffer.getByte(offset + TRADE_FLAGS_OFFSET);
    }

    /**
     * Reserved
     *
     * @return bits 0 through 5 of {@link #tradeFlags()}
     */
    public int tradeFlagsUnused() {
        return (int) (tradeFlags() & 0x3FL);
    }

    /**
     * The pre-trade transparency waiver of the order or trade, set by the system. Only valid when OrderType=12.
     *
     * @return bit 6 of {@link #tradeFlags()}
     */
    public boolean tradeFlagsLis() {
        return ((tradeFlags() >>> 6) & 1L) != 0L;
    }

    /**
     * Indicates whether the order, order modify request or trade is on the dark order book
     *
     * @return bit 7 of {@link #tradeFlags()}
     */
    public boolean tradeFlagsDarkFlag() {
        return ((tradeFlags() >>> 7) & 1L) != 0L;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderRef=").append(orderRef());
        builder.append(", quantity=").append(quantity());
        builder.append(", price=").append(Long.toUnsignedString(price()));
        builder.append(", side=").append(side());
        builder.append(", tradeRef=").append(tradeRef());
        builder.append(", ccpCode=").append(ccpCode());
        LiqIndicator liqIndicator = liqIndicator();
        if (liqIndicator == null) {
            builder.append(", liqIndicator=").append(liqIndicatorRaw());
        }
        else {
            builder.append(", liqIndicator=").append(liqIndicator.name());
        }
        builder.append(", securityIdShort=").append(securityIdShort());
        builder.append(", tradeTimestamp=").append(tradeTimestamp());
        builder.append(", userTag=").append(Long.toUnsignedString(userTag()));
        builder.append(", tradeFlags=").append(tradeFlags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
