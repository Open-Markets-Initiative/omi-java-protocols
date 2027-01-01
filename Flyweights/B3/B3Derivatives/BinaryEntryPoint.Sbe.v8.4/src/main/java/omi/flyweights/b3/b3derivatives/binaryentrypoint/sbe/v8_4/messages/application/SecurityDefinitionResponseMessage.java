package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.messages.application;

import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.SecurityResponseType;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.Message;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.TextView;

/**
 * Represents the SecurityDefinitionResponseMessage message from the BinaryEntryPoint protocol.
 *
 * <p>
 * SecurityDefinitionResponseMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityDefinitionResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Definition Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 83;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 0;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 4;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 8;

    /**
     * Where {@link #eventIndicator()} starts, from the message's start.
     */
    public static final int EVENT_INDICATOR_OFFSET = 16;

    /**
     * Where {@link #marketSegmentIdOptional()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OPTIONAL_OFFSET = 17;

    /**
     * Where {@link #securityReqId()} starts, from the message's start.
     */
    public static final int SECURITY_REQ_ID_OFFSET = 20;

    /**
     * Where {@link #securityIdOptional()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OPTIONAL_OFFSET = 28;

    /**
     * Where {@link #securityResponseType()} starts, from the message's start.
     */
    public static final int SECURITY_RESPONSE_TYPE_OFFSET = 36;

    /**
     * Where {@link #securityStrategyType()} starts, from the message's start.
     */
    public static final int SECURITY_STRATEGY_TYPE_OFFSET = 37;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 40;

    /**
     * Where {@link #securityResponseId()} starts, from the message's start.
     */
    public static final int SECURITY_RESPONSE_ID_OFFSET = 60;

    /**
     * Where {@link #senderLocation()} starts, from the message's start.
     */
    public static final int SENDER_LOCATION_OFFSET = 68;

    /**
     * Where {@link #enteringTrader()} starts, from the message's start.
     */
    public static final int ENTERING_TRADER_OFFSET = 78;

    private final TextView securityStrategyTypeView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView senderLocationView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView enteringTraderView = new TextView(5, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityDefinitionResponseMessage() {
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
     * sessionID
     *
     * @return the value
     */
    public long sessionId() {
        return Codec.getIntLE(buffer, offset + SESSION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * msgSeqNum
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * sendingTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * EventIndicator bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte eventIndicator() {
        return buffer.getByte(offset + EVENT_INDICATOR_OFFSET);
    }

    /**
     * PossResend
     *
     * @return bit 0 of {@link #eventIndicator()}
     */
    public boolean eventIndicatorPossResend() {
        return (eventIndicator() & 1L) != 0L;
    }

    /**
     * LowPriority
     *
     * @return bit 1 of {@link #eventIndicator()}
     */
    public boolean eventIndicatorLowPriority() {
        return ((eventIndicator() >>> 1) & 1L) != 0L;
    }

    /**
     * 6 reserved bits
     *
     * @return bits 2 through 7 of {@link #eventIndicator()}
     */
    public int eventIndicatorReserved3To() {
        return (int) ((eventIndicator() >>> 2) & 0x3FL);
    }

    /**
     * marketSegmentID
     *
     * @return the value
     */
    public short marketSegmentIdOptional() {
        return (short) (buffer.getByte(offset + MARKET_SEGMENT_ID_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * securityReqID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long securityReqId() {
        return Codec.getLongLE(buffer, offset + SECURITY_REQ_ID_OFFSET);
    }

    /**
     * securityID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long securityIdOptional() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OPTIONAL_OFFSET);
    }

    /**
     * securityResponseType
     *
     * @return the value, or null when the protocol declares none for {@link #securityResponseTypeRaw()}
     */
    public SecurityResponseType securityResponseType() {
        return SecurityResponseType.get(securityResponseTypeRaw());
    }

    /**
     * securityResponseType
     *
     * @return the value as it was sent
     */
    public short securityResponseTypeRaw() {
        return (short) (buffer.getByte(offset + SECURITY_RESPONSE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * securityStrategyType
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityStrategyType() {
        return securityStrategyTypeView.wrap(buffer, offset + SECURITY_STRATEGY_TYPE_OFFSET);
    }

    /**
     * securityStrategyType
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityStrategyTypeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + SECURITY_STRATEGY_TYPE_OFFSET);
    }

    /**
     * symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * securityResponseID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long securityResponseId() {
        return Codec.getLongLE(buffer, offset + SECURITY_RESPONSE_ID_OFFSET);
    }

    /**
     * senderLocation
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView senderLocation() {
        return senderLocationView.wrap(buffer, offset + SENDER_LOCATION_OFFSET);
    }

    /**
     * enteringTrader
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView enteringTrader() {
        return enteringTraderView.wrap(buffer, offset + ENTERING_TRADER_OFFSET);
    }

    /**
     * enteringTrader
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long enteringTraderRaw() {
        return Codec.getUnsigned5BE(buffer, offset + ENTERING_TRADER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sessionId=").append(sessionId());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", eventIndicator=").append(eventIndicator());
        builder.append(", marketSegmentIdOptional=").append(marketSegmentIdOptional());
        builder.append(", securityReqId=").append(Long.toUnsignedString(securityReqId()));
        builder.append(", securityIdOptional=").append(Long.toUnsignedString(securityIdOptional()));
        SecurityResponseType securityResponseType = securityResponseType();
        if (securityResponseType == null) {
            builder.append(", securityResponseType=").append(securityResponseTypeRaw());
        }
        else {
            builder.append(", securityResponseType=").append(securityResponseType.name());
        }
        builder.append(", securityStrategyType=").append(securityStrategyType());
        builder.append(", symbol=").append(symbol());
        builder.append(", securityResponseId=").append(Long.toUnsignedString(securityResponseId()));
        builder.append(", senderLocation=").append(senderLocation());
        builder.append(", enteringTrader=").append(enteringTrader());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
