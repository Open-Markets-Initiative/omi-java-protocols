package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application;

import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.RfcStatus;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Codec;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Flyweight;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Message;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.TextView;

/**
 * Represents the NewOrderCrossReportMessage message from the Bgw protocol.
 *
 * <p>
 * NewOrderCrossReportMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewOrderCrossReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Order Cross Report Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 145;

    /**
     * Where {@link #originatorUserId()} starts, from the message's start.
     */
    public static final int ORIGINATOR_USER_ID_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 20;

    /**
     * Where {@link #crossId()} starts, from the message's start.
     */
    public static final int CROSS_ID_OFFSET = 24;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 32;

    /**
     * Where {@link #rfcStatus()} starts, from the message's start.
     */
    public static final int RFC_STATUS_OFFSET = 40;

    /**
     * Where {@link #exchangeCode()} starts, from the message's start.
     */
    public static final int EXCHANGE_CODE_OFFSET = 41;

    /**
     * Where {@link #text()} starts, from the message's start.
     */
    public static final int TEXT_OFFSET = 45;

    private final TextView originatorUserIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView textView = new TextView(100, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewOrderCrossReportMessage() {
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
     * symbol
     *
     * @return the value
     */
    public int symbol() {
        return Codec.getIntLE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * crossID
     *
     * @return the value
     */
    public long crossId() {
        return Codec.getLongLE(buffer, offset + CROSS_ID_OFFSET);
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
     * rfcStatus
     *
     * @return the value, or null when the protocol declares none for {@link #rfcStatusRaw()}
     */
    public RfcStatus rfcStatus() {
        return RfcStatus.get(rfcStatusRaw());
    }

    /**
     * rfcStatus
     *
     * @return the value as it was sent
     */
    public short rfcStatusRaw() {
        return (short) (buffer.getByte(offset + RFC_STATUS_OFFSET) & 0xFF);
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
        builder.append(", symbol=").append(symbol());
        builder.append(", crossId=").append(crossId());
        builder.append(", transactTime=").append(transactTime());
        RfcStatus rfcStatus = rfcStatus();
        if (rfcStatus == null) {
            builder.append(", rfcStatus=").append(rfcStatusRaw());
        }
        else {
            builder.append(", rfcStatus=").append(rfcStatus.name());
        }
        builder.append(", exchangeCode=").append(exchangeCode());
        builder.append(", text=").append(text());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
