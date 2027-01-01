package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.messages.application;

import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums.ReasonCode;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums.RejectType;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums.ThrottleIndicator;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.Codec;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.Flyweight;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.Message;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.TextView;

/**
 * Represents the ApplicationLayerRejectMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * ApplicationLayerRejectMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ApplicationLayerRejectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Application Layer Reject Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 47;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #underlyingId()} starts, from the message's start.
     */
    public static final int UNDERLYING_ID_OFFSET = 8;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 12;

    /**
     * Where {@link #marketParticipantId()} starts, from the message's start.
     */
    public static final int MARKET_PARTICIPANT_ID_OFFSET = 16;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 20;

    /**
     * Where {@link #accountString()} starts, from the message's start.
     */
    public static final int ACCOUNT_STRING_OFFSET = 28;

    /**
     * Where {@link #reasonCode()} starts, from the message's start.
     */
    public static final int REASON_CODE_OFFSET = 44;

    /**
     * Where {@link #rejectType()} starts, from the message's start.
     */
    public static final int REJECT_TYPE_OFFSET = 45;

    /**
     * Where {@link #throttleIndicator()} starts, from the message's start.
     */
    public static final int THROTTLE_INDICATOR_OFFSET = 46;

    private final TextView marketParticipantIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView accountStringView = new TextView(16, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ApplicationLayerRejectMessage() {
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
     * transactTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * underlyingId
     *
     * @return the value
     */
    public long underlyingId() {
        return Codec.getIntLE(buffer, offset + UNDERLYING_ID_OFFSET) & 0xFFFFFFFFL;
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
     * marketParticipantId
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketParticipantId() {
        return marketParticipantIdView.wrap(buffer, offset + MARKET_PARTICIPANT_ID_OFFSET);
    }

    /**
     * marketParticipantId
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketParticipantIdRaw() {
        return (Codec.getIntBE(buffer, offset + MARKET_PARTICIPANT_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * clOrdId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView accountString() {
        return accountStringView.wrap(buffer, offset + ACCOUNT_STRING_OFFSET);
    }

    /**
     * reasonCode
     *
     * @return the value, or null when the protocol declares none for {@link #reasonCodeRaw()}
     */
    public ReasonCode reasonCode() {
        return ReasonCode.get(reasonCodeRaw());
    }

    /**
     * reasonCode
     *
     * @return the value as it was sent
     */
    public short reasonCodeRaw() {
        return (short) (buffer.getByte(offset + REASON_CODE_OFFSET) & 0xFF);
    }

    /**
     * rejectType
     *
     * @return the value, or null when the protocol declares none for {@link #rejectTypeRaw()}
     */
    public RejectType rejectType() {
        return RejectType.get(rejectTypeRaw());
    }

    /**
     * rejectType
     *
     * @return the value as it was sent
     */
    public byte rejectTypeRaw() {
        return buffer.getByte(offset + REJECT_TYPE_OFFSET);
    }

    /**
     * throttleIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #throttleIndicatorRaw()}
     */
    public ThrottleIndicator throttleIndicator() {
        return ThrottleIndicator.get(throttleIndicatorRaw());
    }

    /**
     * throttleIndicator
     *
     * @return the value as it was sent
     */
    public byte throttleIndicatorRaw() {
        return buffer.getByte(offset + THROTTLE_INDICATOR_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", underlyingId=").append(underlyingId());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", marketParticipantId=").append(marketParticipantId());
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", accountString=").append(accountString());
        ReasonCode reasonCode = reasonCode();
        if (reasonCode == null) {
            builder.append(", reasonCode=").append(reasonCodeRaw());
        }
        else {
            builder.append(", reasonCode=").append(reasonCode.name());
        }
        RejectType rejectType = rejectType();
        if (rejectType == null) {
            builder.append(", rejectType=").append(rejectTypeRaw());
        }
        else {
            builder.append(", rejectType=").append(rejectType.name());
        }
        ThrottleIndicator throttleIndicator = throttleIndicator();
        if (throttleIndicator == null) {
            builder.append(", throttleIndicator=").append(throttleIndicatorRaw());
        }
        else {
            builder.append(", throttleIndicator=").append(throttleIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
