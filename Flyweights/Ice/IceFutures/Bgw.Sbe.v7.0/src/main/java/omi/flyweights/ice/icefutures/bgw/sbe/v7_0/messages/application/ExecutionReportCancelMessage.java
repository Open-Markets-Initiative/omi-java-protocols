package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application;

import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.CancelReason;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.OrdType;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.Side;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Codec;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Flyweight;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Message;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.TextView;

/**
 * Represents the ExecutionReportCancelMessage message from the Bgw protocol.
 *
 * <p>
 * ExecutionReport_CancelMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExecutionReportCancelMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Execution Report Cancel Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 199;

    /**
     * Where {@link #originatorUserId()} starts, from the message's start.
     */
    public static final int ORIGINATOR_USER_ID_OFFSET = 0;

    /**
     * Where {@link #systemId()} starts, from the message's start.
     */
    public static final int SYSTEM_ID_OFFSET = 20;

    /**
     * Where {@link #systemSequenceId()} starts, from the message's start.
     */
    public static final int SYSTEM_SEQUENCE_ID_OFFSET = 28;

    /**
     * Where {@link #transactTimeUtcTimestamp()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_UTC_TIMESTAMP_OFFSET = 32;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 40;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 48;

    /**
     * Where {@link #ordType()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OFFSET = 52;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 53;

    /**
     * Where {@link #originalSystemId()} starts, from the message's start.
     */
    public static final int ORIGINAL_SYSTEM_ID_OFFSET = 54;

    /**
     * Where {@link #originalCreationTimestamp()} starts, from the message's start.
     */
    public static final int ORIGINAL_CREATION_TIMESTAMP_OFFSET = 62;

    /**
     * Where {@link #origClOrdIDOptional()} starts, from the message's start.
     */
    public static final int ORIG_CL_ORD_ID_OPTIONAL_OFFSET = 70;

    /**
     * Where {@link #meAcceptanceTime()} starts, from the message's start.
     */
    public static final int ME_ACCEPTANCE_TIME_OFFSET = 78;

    /**
     * Where {@link #exchangeCode()} starts, from the message's start.
     */
    public static final int EXCHANGE_CODE_OFFSET = 86;

    /**
     * Where {@link #cancelReason()} starts, from the message's start.
     */
    public static final int CANCEL_REASON_OFFSET = 90;

    /**
     * Where {@link #crossIDOptional()} starts, from the message's start.
     */
    public static final int CROSS_ID_OPTIONAL_OFFSET = 91;

    /**
     * Where {@link #text()} starts, from the message's start.
     */
    public static final int TEXT_OFFSET = 99;

    private final TextView originatorUserIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView textView = new TextView(100, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExecutionReportCancelMessage() {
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
     * originatorUserID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView originatorUserId() {
        return originatorUserIdView.wrap(buffer, offset + ORIGINATOR_USER_ID_OFFSET);
    }

    /**
     * systemID
     *
     * @return the value
     */
    public long systemId() {
        return Codec.getLongLE(buffer, offset + SYSTEM_ID_OFFSET);
    }

    /**
     * systemSequenceID
     *
     * @return the value
     */
    public int systemSequenceId() {
        return Codec.getIntLE(buffer, offset + SYSTEM_SEQUENCE_ID_OFFSET);
    }

    /**
     * transactTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTimeUtcTimestamp() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_UTC_TIMESTAMP_OFFSET);
    }

    /**
     * clOrdID
     *
     * @return the value
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * symbol
     *
     * @return the value
     */
    public int symbol() {
        return Codec.getIntLE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * ordType
     *
     * @return the value, or null when the protocol declares none for {@link #ordTypeRaw()}
     */
    public OrdType ordType() {
        return OrdType.get(ordTypeRaw());
    }

    /**
     * ordType
     *
     * @return the value as it was sent
     */
    public short ordTypeRaw() {
        return (short) (buffer.getByte(offset + ORD_TYPE_OFFSET) & 0xFF);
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
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * originalSystemID
     *
     * @return the value
     */
    public long originalSystemId() {
        return Codec.getLongLE(buffer, offset + ORIGINAL_SYSTEM_ID_OFFSET);
    }

    /**
     * originalCreationTimestamp
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long originalCreationTimestamp() {
        return Codec.getLongLE(buffer, offset + ORIGINAL_CREATION_TIMESTAMP_OFFSET);
    }

    /**
     * origClOrdID
     *
     * @return the value
     */
    public long origClOrdIDOptional() {
        return Codec.getLongLE(buffer, offset + ORIG_CL_ORD_ID_OPTIONAL_OFFSET);
    }

    /**
     * meAcceptanceTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long meAcceptanceTime() {
        return Codec.getLongLE(buffer, offset + ME_ACCEPTANCE_TIME_OFFSET);
    }

    /**
     * exchangeCode
     *
     * @return the value
     */
    public int exchangeCode() {
        return Codec.getIntLE(buffer, offset + EXCHANGE_CODE_OFFSET);
    }

    /**
     * cancelReason
     *
     * @return the value, or null when the protocol declares none for {@link #cancelReasonRaw()}
     */
    public CancelReason cancelReason() {
        return CancelReason.get(cancelReasonRaw());
    }

    /**
     * cancelReason
     *
     * @return the value as it was sent
     */
    public short cancelReasonRaw() {
        return (short) (buffer.getByte(offset + CANCEL_REASON_OFFSET) & 0xFF);
    }

    /**
     * crossID
     *
     * @return the value
     */
    public long crossIDOptional() {
        return Codec.getLongLE(buffer, offset + CROSS_ID_OPTIONAL_OFFSET);
    }

    /**
     * text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView text() {
        return textView.wrap(buffer, offset + TEXT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("originatorUserId=").append(originatorUserId());
        builder.append(", systemId=").append(systemId());
        builder.append(", systemSequenceId=").append(systemSequenceId());
        builder.append(", transactTimeUtcTimestamp=").append(transactTimeUtcTimestamp());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", symbol=").append(symbol());
        OrdType ordType = ordType();
        if (ordType == null) {
            builder.append(", ordType=").append(ordTypeRaw());
        }
        else {
            builder.append(", ordType=").append(ordType.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", originalSystemId=").append(originalSystemId());
        builder.append(", originalCreationTimestamp=").append(Long.toUnsignedString(originalCreationTimestamp()));
        builder.append(", origClOrdIDOptional=").append(origClOrdIDOptional());
        builder.append(", meAcceptanceTime=").append(meAcceptanceTime());
        builder.append(", exchangeCode=").append(exchangeCode());
        CancelReason cancelReason = cancelReason();
        if (cancelReason == null) {
            builder.append(", cancelReason=").append(cancelReasonRaw());
        }
        else {
            builder.append(", cancelReason=").append(cancelReason.name());
        }
        builder.append(", crossIDOptional=").append(crossIDOptional());
        builder.append(", text=").append(text());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
