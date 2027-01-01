package omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_13_3.messages.application;

import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_13_3.enums.ExchangeId;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_13_3.types.Codec;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_13_3.types.Flyweight;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_13_3.types.Message;

/**
 * Represents the StartOfDayMessage message from the SolaTcpRetransmission protocol.
 *
 * <p>
 * This message is sent at the beginning of the day to provide the Business Date.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StartOfDayMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Start Of Day Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #exchangeId()} starts, from the message's start.
     */
    public static final int EXCHANGE_ID_OFFSET = 0;

    /**
     * Where {@link #businessDate()} starts, from the message's start.
     */
    public static final int BUSINESS_DATE_OFFSET = 1;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StartOfDayMessage() {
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

    /**
     * Current Business date, YYYYMMDD
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long businessDate() {
        return Codec.getClock(buffer, offset + BUSINESS_DATE_OFFSET, 8, "yyyyoodd");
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
        builder.append(", businessDate=");
        Codec.appendText(builder, buffer, offset + BUSINESS_DATE_OFFSET, 8);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
