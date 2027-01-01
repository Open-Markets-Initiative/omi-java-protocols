package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.messages.application;

import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.enums.SelfTradingMode;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.enums.Side;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.enums.TimeInForce;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.types.Codec;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.types.Flyweight;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.types.Message;

/**
 * Represents the NewOrderRequestMessage message from the OrdersApi protocol.
 *
 * <p>
 * NewOrderRequestMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewOrderRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Order Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 63;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #correlationId()} starts, from the message's start.
     */
    public static final int CORRELATION_ID_OFFSET = 8;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 16;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 9;

    /**
     * Where {@link #mantissa()} starts, from the message's start.
     */
    public static final int MANTISSA_OFFSET = 32;

    /**
     * Where {@link #quantityExponent()} starts, from the message's start.
     */
    public static final int QUANTITY_EXPONENT_OFFSET = 40;

    /**
     * Where {@link #mantissaOptional()} starts, from the message's start.
     */
    public static final int MANTISSA_OPTIONAL_OFFSET = 41;

    /**
     * Where {@link #showQtyExponent()} starts, from the message's start.
     */
    public static final int SHOW_QTY_EXPONENT_OFFSET = 49;

    /**
     * Where {@link #selfMatchPreventionId()} starts, from the message's start.
     */
    public static final int SELF_MATCH_PREVENTION_ID_OFFSET = 50;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 58;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 59;

    /**
     * Where {@link #flagsOrderFlags()} starts, from the message's start.
     */
    public static final int FLAGS_ORDER_FLAGS_OFFSET = 60;

    /**
     * Where {@link #selfTradingMode()} starts, from the message's start.
     */
    public static final int SELF_TRADING_MODE_OFFSET = 62;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewOrderRequestMessage() {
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
     * clientOrderId
     *
     * @return the value
     */
    public long clientOrderId() {
        return Codec.getLongLE(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * correlationId
     *
     * @return the value
     */
    public long correlationId() {
        return Codec.getLongLE(buffer, offset + CORRELATION_ID_OFFSET);
    }

    /**
     * instrumentId
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * mantissa
     *
     * @return the value
     */
    public long mantissa() {
        return Codec.getLongLE(buffer, offset + MANTISSA_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte quantityExponent() {
        return buffer.getByte(offset + QUANTITY_EXPONENT_OFFSET);
    }

    /**
     * mantissa
     *
     * @return the value
     */
    public long mantissaOptional() {
        return Codec.getLongLE(buffer, offset + MANTISSA_OPTIONAL_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte showQtyExponent() {
        return buffer.getByte(offset + SHOW_QTY_EXPONENT_OFFSET);
    }

    /**
     * selfMatchPreventionId
     *
     * @return the value
     */
    public long selfMatchPreventionId() {
        return Codec.getLongLE(buffer, offset + SELF_MATCH_PREVENTION_ID_OFFSET);
    }

    /**
     * side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * side
     *
     * @return the value as it was sent
     */
    public byte sideRaw() {
        return buffer.getByte(offset + SIDE_OFFSET);
    }

    /**
     * timeInForce
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * timeInForce
     *
     * @return the value as it was sent
     */
    public byte timeInForceRaw() {
        return buffer.getByte(offset + TIME_IN_FORCE_OFFSET);
    }

    /**
     * OrderFlags bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short flagsOrderFlags() {
        return Codec.getShortLE(buffer, offset + FLAGS_ORDER_FLAGS_OFFSET);
    }

    /**
     * cancelOnDisconnect
     *
     * @return bit 0 of {@link #flagsOrderFlags()}
     */
    public boolean flagsOrderFlagsCancelOnDisconnect() {
        return (flagsOrderFlags() & 1L) != 0L;
    }

    /**
     * postOnly
     *
     * @return bit 1 of {@link #flagsOrderFlags()}
     */
    public boolean flagsOrderFlagsPostOnly() {
        return ((flagsOrderFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * postOnlyReject
     *
     * @return bit 2 of {@link #flagsOrderFlags()}
     */
    public boolean flagsOrderFlagsPostOnlyReject() {
        return ((flagsOrderFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * marketLimit
     *
     * @return bit 3 of {@link #flagsOrderFlags()}
     */
    public boolean flagsOrderFlagsMarketLimit() {
        return ((flagsOrderFlags() >>> 3) & 1L) != 0L;
    }

    /**
     * mmp
     *
     * @return bit 4 of {@link #flagsOrderFlags()}
     */
    public boolean flagsOrderFlagsMmp() {
        return ((flagsOrderFlags() >>> 4) & 1L) != 0L;
    }

    /**
     * resetMmp
     *
     * @return bit 5 of {@link #flagsOrderFlags()}
     */
    public boolean flagsOrderFlagsResetMmp() {
        return ((flagsOrderFlags() >>> 5) & 1L) != 0L;
    }

    /**
     * 10 reserved bits
     *
     * @return bits 6 through 15 of {@link #flagsOrderFlags()}
     */
    public int flagsOrderFlagsReserved7To() {
        return (int) ((flagsOrderFlags() >>> 6) & 0x3FFL);
    }

    /**
     * selfTradingMode
     *
     * @return the value, or null when the protocol declares none for {@link #selfTradingModeRaw()}
     */
    public SelfTradingMode selfTradingMode() {
        return SelfTradingMode.get(selfTradingModeRaw());
    }

    /**
     * selfTradingMode
     *
     * @return the value as it was sent
     */
    public byte selfTradingModeRaw() {
        return buffer.getByte(offset + SELF_TRADING_MODE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clientOrderId=").append(clientOrderId());
        builder.append(", correlationId=").append(correlationId());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", price=").append(price());
        builder.append(", mantissa=").append(mantissa());
        builder.append(", quantityExponent=").append(quantityExponent());
        builder.append(", mantissaOptional=").append(mantissaOptional());
        builder.append(", showQtyExponent=").append(showQtyExponent());
        builder.append(", selfMatchPreventionId=").append(selfMatchPreventionId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        builder.append(", flagsOrderFlags=").append(flagsOrderFlags());
        SelfTradingMode selfTradingMode = selfTradingMode();
        if (selfTradingMode == null) {
            builder.append(", selfTradingMode=").append(selfTradingModeRaw());
        }
        else {
            builder.append(", selfTradingMode=").append(selfTradingMode.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
