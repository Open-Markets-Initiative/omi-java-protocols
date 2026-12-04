package omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_9.messages.application;

import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_9.enums.HaltReason;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_9.enums.InstrumentStatus;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_9.enums.IsLastMessage;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_9.enums.SecurityType;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_9.types.Codec;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_9.types.Flyweight;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_9.types.Message;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_9.types.TextView;

/**
 * Represents the InstrumentInfoMessage message from the OrdersApi protocol.
 *
 * <p>
 * InstrumentInfoMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InstrumentInfoMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Instrument Info Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 49;

    /**
     * Where {@link #correlationId()} starts, from the message's start.
     */
    public static final int CORRELATION_ID_OFFSET = 0;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 8;

    /**
     * Where {@link #securityType()} starts, from the message's start.
     */
    public static final int SECURITY_TYPE_OFFSET = 12;

    /**
     * Where {@link #instrumentStatus()} starts, from the message's start.
     */
    public static final int INSTRUMENT_STATUS_OFFSET = 13;

    /**
     * Where {@link #isLastMessage()} starts, from the message's start.
     */
    public static final int IS_LAST_MESSAGE_OFFSET = 14;

    /**
     * Where {@link #reservedByte()} starts, from the message's start.
     */
    public static final int RESERVED_BYTE_OFFSET = 15;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 16;

    /**
     * Where {@link #haltReason()} starts, from the message's start.
     */
    public static final int HALT_REASON_OFFSET = 48;

    private final TextView symbolView = new TextView(32, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InstrumentInfoMessage() {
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
     * instrumentId
     *
     * @return the value
     */
    public int instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * securityType
     *
     * @return the value, or null when the protocol declares none for {@link #securityTypeRaw()}
     */
    public SecurityType securityType() {
        return SecurityType.get(securityTypeRaw());
    }

    /**
     * securityType
     *
     * @return the value as it was sent
     */
    public short securityTypeRaw() {
        return (short) (buffer.getByte(offset + SECURITY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * status
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentStatusRaw()}
     */
    public InstrumentStatus instrumentStatus() {
        return InstrumentStatus.get(instrumentStatusRaw());
    }

    /**
     * status
     *
     * @return the value as it was sent
     */
    public short instrumentStatusRaw() {
        return (short) (buffer.getByte(offset + INSTRUMENT_STATUS_OFFSET) & 0xFF);
    }

    /**
     * isLastMessage
     *
     * @return the value, or null when the protocol declares none for {@link #isLastMessageRaw()}
     */
    public IsLastMessage isLastMessage() {
        return IsLastMessage.get(isLastMessageRaw());
    }

    /**
     * isLastMessage
     *
     * @return the value as it was sent
     */
    public byte isLastMessageRaw() {
        return buffer.getByte(offset + IS_LAST_MESSAGE_OFFSET);
    }

    /**
     * reserved
     *
     * @return the value
     */
    public byte reservedByte() {
        return buffer.getByte(offset + RESERVED_BYTE_OFFSET);
    }

    /**
     * Instrument symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * haltReason
     *
     * @return the value, or null when the protocol declares none for {@link #haltReasonRaw()}
     */
    public HaltReason haltReason() {
        return HaltReason.get(haltReasonRaw());
    }

    /**
     * haltReason
     *
     * @return the value as it was sent
     */
    public short haltReasonRaw() {
        return (short) (buffer.getByte(offset + HALT_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("correlationId=").append(correlationId());
        builder.append(", instrumentId=").append(instrumentId());
        SecurityType securityType = securityType();
        if (securityType == null) {
            builder.append(", securityType=").append(securityTypeRaw());
        }
        else {
            builder.append(", securityType=").append(securityType.name());
        }
        InstrumentStatus instrumentStatus = instrumentStatus();
        if (instrumentStatus == null) {
            builder.append(", instrumentStatus=").append(instrumentStatusRaw());
        }
        else {
            builder.append(", instrumentStatus=").append(instrumentStatus.name());
        }
        IsLastMessage isLastMessage = isLastMessage();
        if (isLastMessage == null) {
            builder.append(", isLastMessage=").append(isLastMessageRaw());
        }
        else {
            builder.append(", isLastMessage=").append(isLastMessage.name());
        }
        builder.append(", reservedByte=").append(reservedByte());
        builder.append(", symbol=").append(symbol());
        HaltReason haltReason = haltReason();
        if (haltReason == null) {
            builder.append(", haltReason=").append(haltReasonRaw());
        }
        else {
            builder.append(", haltReason=").append(haltReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
