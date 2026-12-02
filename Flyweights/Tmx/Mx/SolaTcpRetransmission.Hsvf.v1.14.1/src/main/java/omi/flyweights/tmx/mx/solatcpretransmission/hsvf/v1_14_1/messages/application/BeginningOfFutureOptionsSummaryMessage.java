package omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_14_1.messages.application;

import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_14_1.enums.ExchangeId;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_14_1.types.Flyweight;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_14_1.types.Message;

/**
 * Represents the BeginningOfFutureOptionsSummaryMessage message from the SolaTcpRetransmission protocol.
 *
 * <p>
 * This message indicates that the beginning and the end of day NB: Future Options Summary messages are to follow. Other messages (such as bulletins) can be interspersed with the summaries.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BeginningOfFutureOptionsSummaryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Beginning Of Future Options Summary Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * Where {@link #exchangeId()} starts, from the message's start.
     */
    public static final int EXCHANGE_ID_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BeginningOfFutureOptionsSummaryMessage() {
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
     * Exchange on which the trade occurred
     *
     * @return the value, or null when the protocol declares none for {@link #exchangeIdRaw()}
     */
    public ExchangeId exchangeId() {
        return ExchangeId.get(exchangeIdRaw());
    }

    /**
     * Exchange on which the trade occurred
     *
     * @return the value as it was sent
     */
    public char exchangeIdRaw() {
        return (char) (buffer.getByte(offset + EXCHANGE_ID_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        ExchangeId exchangeId = exchangeId();
        if (exchangeId == null) {
            builder.append("exchangeId=").append(exchangeIdRaw());
        }
        else {
            builder.append("exchangeId=").append(exchangeId.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
