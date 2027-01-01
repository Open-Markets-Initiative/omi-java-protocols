package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.messages.application;

import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.AckType;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.ReasonCodeOptional;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.Side;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.ThrottleIndicator;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Codec;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Flyweight;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Message;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.TextView;

/**
 * Represents the NewIocQuoteAckMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * NewIocQuoteAckMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewIocQuoteAckMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Ioc Quote Ack Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 51;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #marketParticipantId()} starts, from the message's start.
     */
    public static final int MARKET_PARTICIPANT_ID_OFFSET = 8;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 12;

    /**
     * Where {@link #clearingAccount()} starts, from the message's start.
     */
    public static final int CLEARING_ACCOUNT_OFFSET = 20;

    /**
     * Where {@link #aiq()} starts, from the message's start.
     */
    public static final int AIQ_OFFSET = 24;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 27;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 31;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 32;

    /**
     * Where {@link #ackType()} starts, from the message's start.
     */
    public static final int ACK_TYPE_OFFSET = 40;

    /**
     * Where {@link #pricePrice4Optional()} starts, from the message's start.
     */
    public static final int PRICE_PRICE_4_OPTIONAL_OFFSET = 41;

    /**
     * The decimal places of {@link #pricePrice4Optional()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_PRICE_4_OPTIONAL_DECIMALS = 4;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 45;

    /**
     * Where {@link #reasonCodeOptional()} starts, from the message's start.
     */
    public static final int REASON_CODE_OPTIONAL_OFFSET = 49;

    /**
     * Where {@link #throttleIndicator()} starts, from the message's start.
     */
    public static final int THROTTLE_INDICATOR_OFFSET = 50;

    private final TextView marketParticipantIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView aiqView = new TextView(3, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewIocQuoteAckMessage() {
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
     * clearingAccount
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingAccount() {
        return clearingAccountView.wrap(buffer, offset + CLEARING_ACCOUNT_OFFSET);
    }

    /**
     * clearingAccount
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingAccountRaw() {
        return (Codec.getIntBE(buffer, offset + CLEARING_ACCOUNT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * aiq
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView aiq() {
        return aiqView.wrap(buffer, offset + AIQ_OFFSET);
    }

    /**
     * aiq
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long aiqRaw() {
        return Codec.getUnsigned3BE(buffer, offset + AIQ_OFFSET);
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
     * orderId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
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

    /**
     * price
     *
     * @return the raw integer, the value times ten to the power of PRICE_PRICE_4_OPTIONAL_DECIMALS
     */
    public int pricePrice4Optional() {
        return Codec.getIntLE(buffer, offset + PRICE_PRICE_4_OPTIONAL_OFFSET);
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
        builder.append(", marketParticipantId=").append(marketParticipantId());
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", clearingAccount=").append(clearingAccount());
        builder.append(", aiq=").append(aiq());
        builder.append(", instrumentId=").append(instrumentId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        AckType ackType = ackType();
        if (ackType == null) {
            builder.append(", ackType=").append(ackTypeRaw());
        }
        else {
            builder.append(", ackType=").append(ackType.name());
        }
        builder.append(", pricePrice4Optional=").append(pricePrice4Optional());
        builder.append(", orderQty=").append(orderQty());
        ReasonCodeOptional reasonCodeOptional = reasonCodeOptional();
        if (reasonCodeOptional == null) {
            builder.append(", reasonCodeOptional=").append(reasonCodeOptionalRaw());
        }
        else {
            builder.append(", reasonCodeOptional=").append(reasonCodeOptional.name());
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
