package omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_3.messages.application;

import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_3.enums.CurrentSessionOnly;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_3.enums.RequestTradingLock;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_3.enums.Side;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_3.types.Codec;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_3.types.Flyweight;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_3.types.Message;

/**
 * Represents the MassCancelOrderMessage message from the OrdersApi protocol.
 *
 * <p>
 * MassCancelOrderMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassCancelOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Cancel Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 23;

    /**
     * Where {@link #correlationId()} starts, from the message's start.
     */
    public static final int CORRELATION_ID_OFFSET = 0;

    /**
     * Where {@link #limitPrice()} starts, from the message's start.
     */
    public static final int LIMIT_PRICE_OFFSET = 8;

    /**
     * The decimal places of {@link #limitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LIMIT_PRICE_DECIMALS = 9;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 16;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 20;

    /**
     * Where {@link #currentSessionOnly()} starts, from the message's start.
     */
    public static final int CURRENT_SESSION_ONLY_OFFSET = 21;

    /**
     * Where {@link #requestTradingLock()} starts, from the message's start.
     */
    public static final int REQUEST_TRADING_LOCK_OFFSET = 22;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassCancelOrderMessage() {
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
     * correlationId
     *
     * @return the value
     */
    public long correlationId() {
        return Codec.getLongLE(buffer, offset + CORRELATION_ID_OFFSET);
    }

    /**
     * limitPrice
     *
     * @return the raw integer, the value times ten to the power of LIMIT_PRICE_DECIMALS
     */
    public long limitPrice() {
        return Codec.getLongLE(buffer, offset + LIMIT_PRICE_OFFSET);
    }

    /**
     * instrumentId
     *
     * @return the value
     */
    public int instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * 1 buy, -1 sell
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * 1 buy, -1 sell
     *
     * @return the value as it was sent
     */
    public byte sideRaw() {
        return buffer.getByte(offset + SIDE_OFFSET);
    }

    /**
     * currentSessionOnly
     *
     * @return the value, or null when the protocol declares none for {@link #currentSessionOnlyRaw()}
     */
    public CurrentSessionOnly currentSessionOnly() {
        return CurrentSessionOnly.get(currentSessionOnlyRaw());
    }

    /**
     * currentSessionOnly
     *
     * @return the value as it was sent
     */
    public byte currentSessionOnlyRaw() {
        return buffer.getByte(offset + CURRENT_SESSION_ONLY_OFFSET);
    }

    /**
     * requestTradingLock
     *
     * @return the value, or null when the protocol declares none for {@link #requestTradingLockRaw()}
     */
    public RequestTradingLock requestTradingLock() {
        return RequestTradingLock.get(requestTradingLockRaw());
    }

    /**
     * requestTradingLock
     *
     * @return the value as it was sent
     */
    public byte requestTradingLockRaw() {
        return buffer.getByte(offset + REQUEST_TRADING_LOCK_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("correlationId=").append(correlationId());
        builder.append(", limitPrice=").append(limitPrice());
        builder.append(", instrumentId=").append(instrumentId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        CurrentSessionOnly currentSessionOnly = currentSessionOnly();
        if (currentSessionOnly == null) {
            builder.append(", currentSessionOnly=").append(currentSessionOnlyRaw());
        }
        else {
            builder.append(", currentSessionOnly=").append(currentSessionOnly.name());
        }
        RequestTradingLock requestTradingLock = requestTradingLock();
        if (requestTradingLock == null) {
            builder.append(", requestTradingLock=").append(requestTradingLockRaw());
        }
        else {
            builder.append(", requestTradingLock=").append(requestTradingLock.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
