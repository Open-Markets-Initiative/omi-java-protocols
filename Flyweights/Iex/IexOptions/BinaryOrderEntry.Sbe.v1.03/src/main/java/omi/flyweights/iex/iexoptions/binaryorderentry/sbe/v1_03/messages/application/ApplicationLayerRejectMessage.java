package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.messages.application;

import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.ReasonCodeOptional;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.RejectType;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.ThrottleIndicatorOptional;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Codec;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Flyweight;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Message;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.TextView;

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
     * Where {@link #underlyingIdOptional()} starts, from the message's start.
     */
    public static final int UNDERLYING_ID_OPTIONAL_OFFSET = 8;

    /**
     * Where {@link #instrumentIdInstrumentIdOptional()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_INSTRUMENT_ID_OPTIONAL_OFFSET = 12;

    /**
     * Where {@link #marketParticipantId()} starts, from the message's start.
     */
    public static final int MARKET_PARTICIPANT_ID_OFFSET = 16;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 20;

    /**
     * Where {@link #accountString16Optional()} starts, from the message's start.
     */
    public static final int ACCOUNT_STRING_16_OPTIONAL_OFFSET = 28;

    /**
     * Where {@link #reasonCodeOptional()} starts, from the message's start.
     */
    public static final int REASON_CODE_OPTIONAL_OFFSET = 44;

    /**
     * Where {@link #rejectType()} starts, from the message's start.
     */
    public static final int REJECT_TYPE_OFFSET = 45;

    /**
     * Where {@link #throttleIndicatorOptional()} starts, from the message's start.
     */
    public static final int THROTTLE_INDICATOR_OPTIONAL_OFFSET = 46;

    private final TextView marketParticipantIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView accountString16OptionalView = new TextView(16, (byte) '\u0000', false, true);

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
    public long underlyingIdOptional() {
        return Codec.getIntLE(buffer, offset + UNDERLYING_ID_OPTIONAL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * instrumentId
     *
     * @return the value
     */
    public long instrumentIdInstrumentIdOptional() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_INSTRUMENT_ID_OPTIONAL_OFFSET) & 0xFFFFFFFFL;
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
    public TextView accountString16Optional() {
        return accountString16OptionalView.wrap(buffer, offset + ACCOUNT_STRING_16_OPTIONAL_OFFSET);
    }

    /**
     * reasonCode
     *
     * @return the value, or null when the protocol declares none for {@link #reasonCodeOptionalRaw()}
     */
    public ReasonCodeOptional reasonCodeOptional() {
        return ReasonCodeOptional.get(reasonCodeOptionalRaw());
    }

    /**
     * reasonCode
     *
     * @return the value as it was sent
     */
    public short reasonCodeOptionalRaw() {
        return (short) (buffer.getByte(offset + REASON_CODE_OPTIONAL_OFFSET) & 0xFF);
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
     * @return the value, or null when the protocol declares none for {@link #throttleIndicatorOptionalRaw()}
     */
    public ThrottleIndicatorOptional throttleIndicatorOptional() {
        return ThrottleIndicatorOptional.get(throttleIndicatorOptionalRaw());
    }

    /**
     * throttleIndicator
     *
     * @return the value as it was sent
     */
    public byte throttleIndicatorOptionalRaw() {
        return buffer.getByte(offset + THROTTLE_INDICATOR_OPTIONAL_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", underlyingIdOptional=").append(underlyingIdOptional());
        builder.append(", instrumentIdInstrumentIdOptional=").append(instrumentIdInstrumentIdOptional());
        builder.append(", marketParticipantId=").append(marketParticipantId());
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", accountString16Optional=").append(accountString16Optional());
        ReasonCodeOptional reasonCodeOptional = reasonCodeOptional();
        if (reasonCodeOptional == null) {
            builder.append(", reasonCodeOptional=").append(reasonCodeOptionalRaw());
        }
        else {
            builder.append(", reasonCodeOptional=").append(reasonCodeOptional.name());
        }
        RejectType rejectType = rejectType();
        if (rejectType == null) {
            builder.append(", rejectType=").append(rejectTypeRaw());
        }
        else {
            builder.append(", rejectType=").append(rejectType.name());
        }
        ThrottleIndicatorOptional throttleIndicatorOptional = throttleIndicatorOptional();
        if (throttleIndicatorOptional == null) {
            builder.append(", throttleIndicatorOptional=").append(throttleIndicatorOptionalRaw());
        }
        else {
            builder.append(", throttleIndicatorOptional=").append(throttleIndicatorOptional.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
