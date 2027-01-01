package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.messages.application;

import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.BustOrCorrection;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.ReasonCodeOptional;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Codec;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Flyweight;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Message;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.TextView;

/**
 * Represents the TradeBustCorrectMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * TradeBustCorrectMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeBustCorrectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Bust Correct Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 86;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 8;

    /**
     * Where {@link #marketParticipantId()} starts, from the message's start.
     */
    public static final int MARKET_PARTICIPANT_ID_OFFSET = 12;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 16;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 24;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 32;

    /**
     * Where {@link #tradeIdOptional()} starts, from the message's start.
     */
    public static final int TRADE_ID_OPTIONAL_OFFSET = 40;

    /**
     * Where {@link #tradeRefId()} starts, from the message's start.
     */
    public static final int TRADE_REF_ID_OFFSET = 48;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 56;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 8;

    /**
     * Where {@link #accountAccountOptional()} starts, from the message's start.
     */
    public static final int ACCOUNT_ACCOUNT_OPTIONAL_OFFSET = 64;

    /**
     * Where {@link #lastQty()} starts, from the message's start.
     */
    public static final int LAST_QTY_OFFSET = 80;

    /**
     * Where {@link #reasonCodeOptional()} starts, from the message's start.
     */
    public static final int REASON_CODE_OPTIONAL_OFFSET = 84;

    /**
     * Where {@link #bustOrCorrection()} starts, from the message's start.
     */
    public static final int BUST_OR_CORRECTION_OFFSET = 85;

    private final TextView marketParticipantIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView accountAccountOptionalView = new TextView(16, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeBustCorrectMessage() {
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
     * orderId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * execId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long execId() {
        return Codec.getLongLE(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * tradeId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeIdOptional() {
        return Codec.getLongLE(buffer, offset + TRADE_ID_OPTIONAL_OFFSET);
    }

    /**
     * tradeRefId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeRefId() {
        return Codec.getLongLE(buffer, offset + TRADE_REF_ID_OFFSET);
    }

    /**
     * lastPx
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongLE(buffer, offset + LAST_PX_OFFSET);
    }

    /**
     * account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView accountAccountOptional() {
        return accountAccountOptionalView.wrap(buffer, offset + ACCOUNT_ACCOUNT_OPTIONAL_OFFSET);
    }

    /**
     * lastQty
     *
     * @return the value
     */
    public long lastQty() {
        return Codec.getIntLE(buffer, offset + LAST_QTY_OFFSET) & 0xFFFFFFFFL;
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
     * bustOrCorrection
     *
     * @return the value, or null when the protocol declares none for {@link #bustOrCorrectionRaw()}
     */
    public BustOrCorrection bustOrCorrection() {
        return BustOrCorrection.get(bustOrCorrectionRaw());
    }

    /**
     * bustOrCorrection
     *
     * @return the value as it was sent
     */
    public byte bustOrCorrectionRaw() {
        return buffer.getByte(offset + BUST_OR_CORRECTION_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", marketParticipantId=").append(marketParticipantId());
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", execId=").append(Long.toUnsignedString(execId()));
        builder.append(", tradeIdOptional=").append(Long.toUnsignedString(tradeIdOptional()));
        builder.append(", tradeRefId=").append(Long.toUnsignedString(tradeRefId()));
        builder.append(", lastPx=").append(lastPx());
        builder.append(", accountAccountOptional=").append(accountAccountOptional());
        builder.append(", lastQty=").append(lastQty());
        ReasonCodeOptional reasonCodeOptional = reasonCodeOptional();
        if (reasonCodeOptional == null) {
            builder.append(", reasonCodeOptional=").append(reasonCodeOptionalRaw());
        }
        else {
            builder.append(", reasonCodeOptional=").append(reasonCodeOptional.name());
        }
        BustOrCorrection bustOrCorrection = bustOrCorrection();
        if (bustOrCorrection == null) {
            builder.append(", bustOrCorrection=").append(bustOrCorrectionRaw());
        }
        else {
            builder.append(", bustOrCorrection=").append(bustOrCorrection.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
