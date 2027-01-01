package omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.messages.application;

import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.enums.Capacity;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.enums.LiquidityEventType;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.enums.Side;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.types.Codec;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.types.Flyweight;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.types.Message;
import omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.types.TextView;

/**
 * Represents the LiquidityEventNotificationMessage message from the MarketData protocol.
 *
 * <p>
 * LiquidityEventNotificationMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LiquidityEventNotificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Liquidity Event Notification Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 39;

    /**
     * Where {@link #time()} starts, from the message's start.
     */
    public static final int TIME_OFFSET = 0;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 8;

    /**
     * Where {@link #eventId()} starts, from the message's start.
     */
    public static final int EVENT_ID_OFFSET = 12;

    /**
     * Where {@link #liquidityEventType()} starts, from the message's start.
     */
    public static final int LIQUIDITY_EVENT_TYPE_OFFSET = 16;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 17;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 18;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #contracts()} starts, from the message's start.
     */
    public static final int CONTRACTS_OFFSET = 26;

    /**
     * Where {@link #capacity()} starts, from the message's start.
     */
    public static final int CAPACITY_OFFSET = 30;

    /**
     * Where {@link #participantId()} starts, from the message's start.
     */
    public static final int PARTICIPANT_ID_OFFSET = 31;

    /**
     * Where {@link #eventEndOffset()} starts, from the message's start.
     */
    public static final int EVENT_END_OFFSET_OFFSET = 35;

    private final TextView participantIdView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LiquidityEventNotificationMessage() {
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
     * time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long time() {
        return Codec.getLongLE(buffer, offset + TIME_OFFSET);
    }

    /**
     * instrumentId
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * eventId
     *
     * @return the value
     */
    public long eventId() {
        return Codec.getIntLE(buffer, offset + EVENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * liquidityEventType
     *
     * @return the value, or null when the protocol declares none for {@link #liquidityEventTypeRaw()}
     */
    public LiquidityEventType liquidityEventType() {
        return LiquidityEventType.get(liquidityEventTypeRaw());
    }

    /**
     * liquidityEventType
     *
     * @return the value as it was sent
     */
    public byte liquidityEventTypeRaw() {
        return buffer.getByte(offset + LIQUIDITY_EVENT_TYPE_OFFSET);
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
     * price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * contracts
     *
     * @return the value
     */
    public long contracts() {
        return Codec.getIntLE(buffer, offset + CONTRACTS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * capacity
     *
     * @return the value, or null when the protocol declares none for {@link #capacityRaw()}
     */
    public Capacity capacity() {
        return Capacity.get(capacityRaw());
    }

    /**
     * capacity
     *
     * @return the value as it was sent
     */
    public byte capacityRaw() {
        return buffer.getByte(offset + CAPACITY_OFFSET);
    }

    /**
     * participantId
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView participantId() {
        return participantIdView.wrap(buffer, offset + PARTICIPANT_ID_OFFSET);
    }

    /**
     * participantId
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long participantIdRaw() {
        return (Codec.getIntBE(buffer, offset + PARTICIPANT_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * eventEndOffset
     *
     * @return the value
     */
    public long eventEndOffset() {
        return Codec.getIntLE(buffer, offset + EVENT_END_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("time=").append(time());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", eventId=").append(eventId());
        LiquidityEventType liquidityEventType = liquidityEventType();
        if (liquidityEventType == null) {
            builder.append(", liquidityEventType=").append(liquidityEventTypeRaw());
        }
        else {
            builder.append(", liquidityEventType=").append(liquidityEventType.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", price=").append(price());
        builder.append(", contracts=").append(contracts());
        Capacity capacity = capacity();
        if (capacity == null) {
            builder.append(", capacity=").append(capacityRaw());
        }
        else {
            builder.append(", capacity=").append(capacity.name());
        }
        builder.append(", participantId=").append(participantId());
        builder.append(", eventEndOffset=").append(eventEndOffset());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
