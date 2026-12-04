package omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application;

import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.IoiQltyInd;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.IoiTransType;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.Side;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.TradingSessionId;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.types.Codec;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.types.Flyweight;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.types.Message;

/**
 * Represents the IndicationOfInterestMessage message from the MarketAndOrder protocol.
 *
 * <p>
 * Used by the Server to notify an indication of interest on a specific instrument. This functionality is available in Fixed Income and Derivatives
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IndicationOfInterestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Indication Of Interest Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 36;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #securityCode()} starts, from the message's start.
     */
    public static final int SECURITY_CODE_OFFSET = 4;

    /**
     * Where {@link #transactionDateAndTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_DATE_AND_TIME_OFFSET = 8;

    /**
     * Where {@link #ioiid()} starts, from the message's start.
     */
    public static final int IOIID_OFFSET = 16;

    /**
     * Where {@link #ioiTransType()} starts, from the message's start.
     */
    public static final int IOI_TRANS_TYPE_OFFSET = 20;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 21;

    /**
     * Where {@link #ioiQty()} starts, from the message's start.
     */
    public static final int IOI_QTY_OFFSET = 22;

    /**
     * Where {@link #ioiPrice()} starts, from the message's start.
     */
    public static final int IOI_PRICE_OFFSET = 26;

    /**
     * The decimal places of {@link #ioiPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int IOI_PRICE_DECIMALS = 6;

    /**
     * Where {@link #ioiQltyInd()} starts, from the message's start.
     */
    public static final int IOI_QLTY_IND_OFFSET = 34;

    /**
     * Where {@link #tradingSessionId()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_ID_OFFSET = 35;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IndicationOfInterestMessage() {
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
     * Message sequence number
     *
     * @return the value
     */
    public long sequenceNumber() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Instrument (or Book) code
     *
     * @return the value
     */
    public long securityCode() {
        return Codec.getIntLE(buffer, offset + SECURITY_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Transaction Date and Time in nanoseconds since 1-jan-1970 UTC
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionDateAndTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_DATE_AND_TIME_OFFSET);
    }

    /**
     * RFQ identifier
     *
     * @return the value
     */
    public long ioiid() {
        return Codec.getIntLE(buffer, offset + IOIID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Message type
     *
     * @return the value, or null when the protocol declares none for {@link #ioiTransTypeRaw()}
     */
    public IoiTransType ioiTransType() {
        return IoiTransType.get(ioiTransTypeRaw());
    }

    /**
     * Message type
     *
     * @return the value as it was sent
     */
    public char ioiTransTypeRaw() {
        return (char) (buffer.getByte(offset + IOI_TRANS_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Requested indicative volume
     *
     * @return the value
     */
    public long ioiQty() {
        return Codec.getIntLE(buffer, offset + IOI_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Requested indicative price
     *
     * @return the raw integer, the value times ten to the power of IOI_PRICE_DECIMALS
     */
    public long ioiPrice() {
        return Codec.getLongLE(buffer, offset + IOI_PRICE_OFFSET);
    }

    /**
     * Request type
     *
     * @return the value, or null when the protocol declares none for {@link #ioiQltyIndRaw()}
     */
    public IoiQltyInd ioiQltyInd() {
        return IoiQltyInd.get(ioiQltyIndRaw());
    }

    /**
     * Request type
     *
     * @return the value as it was sent
     */
    public char ioiQltyIndRaw() {
        return (char) (buffer.getByte(offset + IOI_QLTY_IND_OFFSET) & 0xFF);
    }

    /**
     * Trading mode
     *
     * @return the value, or null when the protocol declares none for {@link #tradingSessionIdRaw()}
     */
    public TradingSessionId tradingSessionId() {
        return TradingSessionId.get(tradingSessionIdRaw());
    }

    /**
     * Trading mode
     *
     * @return the value as it was sent
     */
    public short tradingSessionIdRaw() {
        return (short) (buffer.getByte(offset + TRADING_SESSION_ID_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequenceNumber=").append(sequenceNumber());
        builder.append(", securityCode=").append(securityCode());
        builder.append(", transactionDateAndTime=").append(transactionDateAndTime());
        builder.append(", ioiid=").append(ioiid());
        IoiTransType ioiTransType = ioiTransType();
        if (ioiTransType == null) {
            builder.append(", ioiTransType=").append(ioiTransTypeRaw());
        }
        else {
            builder.append(", ioiTransType=").append(ioiTransType.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", ioiQty=").append(ioiQty());
        builder.append(", ioiPrice=").append(ioiPrice());
        IoiQltyInd ioiQltyInd = ioiQltyInd();
        if (ioiQltyInd == null) {
            builder.append(", ioiQltyInd=").append(ioiQltyIndRaw());
        }
        else {
            builder.append(", ioiQltyInd=").append(ioiQltyInd.name());
        }
        TradingSessionId tradingSessionId = tradingSessionId();
        if (tradingSessionId == null) {
            builder.append(", tradingSessionId=").append(tradingSessionIdRaw());
        }
        else {
            builder.append(", tradingSessionId=").append(tradingSessionId.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
