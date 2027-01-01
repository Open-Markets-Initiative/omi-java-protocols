package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.messages.application;

import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.AckType;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.ReasonCodeOptional;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.RestatementReason;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Codec;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Flyweight;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Message;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.TextView;

/**
 * Represents the UnsolicitedModifyAckMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * UnsolicitedModifyAckMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class UnsolicitedModifyAckMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Unsolicited Modify Ack Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 67;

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
     * Where {@link #origClOrdId()} starts, from the message's start.
     */
    public static final int ORIG_CL_ORD_ID_OFFSET = 16;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 24;

    /**
     * Where {@link #pricePrice()} starts, from the message's start.
     */
    public static final int PRICE_PRICE_OFFSET = 32;

    /**
     * The decimal places of {@link #pricePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 40;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 44;

    /**
     * Where {@link #effectiveLimitPrice()} starts, from the message's start.
     */
    public static final int EFFECTIVE_LIMIT_PRICE_OFFSET = 48;

    /**
     * The decimal places of {@link #effectiveLimitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EFFECTIVE_LIMIT_PRICE_DECIMALS = 8;

    /**
     * Where {@link #displayPrice()} starts, from the message's start.
     */
    public static final int DISPLAY_PRICE_OFFSET = 56;

    /**
     * The decimal places of {@link #displayPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int DISPLAY_PRICE_DECIMALS = 8;

    /**
     * Where {@link #restatementReason()} starts, from the message's start.
     */
    public static final int RESTATEMENT_REASON_OFFSET = 64;

    /**
     * Where {@link #reasonCodeOptional()} starts, from the message's start.
     */
    public static final int REASON_CODE_OPTIONAL_OFFSET = 65;

    /**
     * Where {@link #ackType()} starts, from the message's start.
     */
    public static final int ACK_TYPE_OFFSET = 66;

    private final TextView marketParticipantIdView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public UnsolicitedModifyAckMessage() {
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
     * origClOrdId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long origClOrdId() {
        return Codec.getLongLE(buffer, offset + ORIG_CL_ORD_ID_OFFSET);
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
     * price
     *
     * @return the raw integer, the value times ten to the power of PRICE_PRICE_DECIMALS
     */
    public long pricePrice() {
        return Codec.getLongLE(buffer, offset + PRICE_PRICE_OFFSET);
    }

    /**
     * orderQty
     *
     * @return the value
     */
    public long orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * leavesQty
     *
     * @return the value
     */
    public long leavesQty() {
        return Codec.getIntLE(buffer, offset + LEAVES_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * effectiveLimitPrice
     *
     * @return the raw integer, the value times ten to the power of EFFECTIVE_LIMIT_PRICE_DECIMALS
     */
    public long effectiveLimitPrice() {
        return Codec.getLongLE(buffer, offset + EFFECTIVE_LIMIT_PRICE_OFFSET);
    }

    /**
     * displayPrice
     *
     * @return the raw integer, the value times ten to the power of DISPLAY_PRICE_DECIMALS
     */
    public long displayPrice() {
        return Codec.getLongLE(buffer, offset + DISPLAY_PRICE_OFFSET);
    }

    /**
     * restatementReason
     *
     * @return the value, or null when the protocol declares none for {@link #restatementReasonRaw()}
     */
    public RestatementReason restatementReason() {
        return RestatementReason.get(restatementReasonRaw());
    }

    /**
     * restatementReason
     *
     * @return the value as it was sent
     */
    public byte restatementReasonRaw() {
        return buffer.getByte(offset + RESTATEMENT_REASON_OFFSET);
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
     * ackType
     *
     * @return the value, or null when the protocol declares none for {@link #ackTypeRaw()}
     */
    public AckType ackType() {
        return AckType.get(ackTypeRaw());
    }

    /**
     * ackType
     *
     * @return the value as it was sent
     */
    public byte ackTypeRaw() {
        return buffer.getByte(offset + ACK_TYPE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", marketParticipantId=").append(marketParticipantId());
        builder.append(", origClOrdId=").append(Long.toUnsignedString(origClOrdId()));
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", pricePrice=").append(pricePrice());
        builder.append(", orderQty=").append(orderQty());
        builder.append(", leavesQty=").append(leavesQty());
        builder.append(", effectiveLimitPrice=").append(effectiveLimitPrice());
        builder.append(", displayPrice=").append(displayPrice());
        RestatementReason restatementReason = restatementReason();
        if (restatementReason == null) {
            builder.append(", restatementReason=").append(restatementReasonRaw());
        }
        else {
            builder.append(", restatementReason=").append(restatementReason.name());
        }
        ReasonCodeOptional reasonCodeOptional = reasonCodeOptional();
        if (reasonCodeOptional == null) {
            builder.append(", reasonCodeOptional=").append(reasonCodeOptionalRaw());
        }
        else {
            builder.append(", reasonCodeOptional=").append(reasonCodeOptional.name());
        }
        AckType ackType = ackType();
        if (ackType == null) {
            builder.append(", ackType=").append(ackTypeRaw());
        }
        else {
            builder.append(", ackType=").append(ackType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
