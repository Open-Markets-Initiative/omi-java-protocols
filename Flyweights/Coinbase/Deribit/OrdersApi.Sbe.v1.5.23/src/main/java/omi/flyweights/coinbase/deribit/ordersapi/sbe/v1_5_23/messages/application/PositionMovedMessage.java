package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.messages.application;

import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.enums.PositionMoveReason;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.enums.Role;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.enums.Side;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.types.Codec;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.types.Flyweight;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.types.Message;

/**
 * Represents the PositionMovedMessage message from the OrdersApi protocol.
 *
 * <p>
 * PositionMovedMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PositionMovedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Position Moved Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 52;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 8;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 16;

    /**
     * Where {@link #matchId()} starts, from the message's start.
     */
    public static final int MATCH_ID_OFFSET = 24;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 32;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 9;

    /**
     * Where {@link #mantissa()} starts, from the message's start.
     */
    public static final int MANTISSA_OFFSET = 40;

    /**
     * Where {@link #exponent()} starts, from the message's start.
     */
    public static final int EXPONENT_OFFSET = 48;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 49;

    /**
     * Where {@link #role()} starts, from the message's start.
     */
    public static final int ROLE_OFFSET = 50;

    /**
     * Where {@link #positionMoveReason()} starts, from the message's start.
     */
    public static final int POSITION_MOVE_REASON_OFFSET = 51;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PositionMovedMessage() {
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
     * timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * execId
     *
     * @return the value
     */
    public long execId() {
        return Codec.getLongLE(buffer, offset + EXEC_ID_OFFSET);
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
     * matchId
     *
     * @return the value
     */
    public long matchId() {
        return Codec.getLongLE(buffer, offset + MATCH_ID_OFFSET);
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
    public byte exponent() {
        return buffer.getByte(offset + EXPONENT_OFFSET);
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
     * role
     *
     * @return the value, or null when the protocol declares none for {@link #roleRaw()}
     */
    public Role role() {
        return Role.get(roleRaw());
    }

    /**
     * role
     *
     * @return the value as it was sent
     */
    public byte roleRaw() {
        return buffer.getByte(offset + ROLE_OFFSET);
    }

    /**
     * reason
     *
     * @return the value, or null when the protocol declares none for {@link #positionMoveReasonRaw()}
     */
    public PositionMoveReason positionMoveReason() {
        return PositionMoveReason.get(positionMoveReasonRaw());
    }

    /**
     * reason
     *
     * @return the value as it was sent
     */
    public byte positionMoveReasonRaw() {
        return buffer.getByte(offset + POSITION_MOVE_REASON_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", execId=").append(execId());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", matchId=").append(matchId());
        builder.append(", price=").append(price());
        builder.append(", mantissa=").append(mantissa());
        builder.append(", exponent=").append(exponent());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        Role role = role();
        if (role == null) {
            builder.append(", role=").append(roleRaw());
        }
        else {
            builder.append(", role=").append(role.name());
        }
        PositionMoveReason positionMoveReason = positionMoveReason();
        if (positionMoveReason == null) {
            builder.append(", positionMoveReason=").append(positionMoveReasonRaw());
        }
        else {
            builder.append(", positionMoveReason=").append(positionMoveReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
