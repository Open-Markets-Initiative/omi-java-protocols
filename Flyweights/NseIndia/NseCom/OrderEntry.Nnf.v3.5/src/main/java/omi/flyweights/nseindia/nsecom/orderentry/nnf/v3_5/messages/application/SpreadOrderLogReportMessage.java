package omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_5.messages.application;

import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_5.types.Codec;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_5.types.Flyweight;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_5.types.Message;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_5.types.TextView;

/**
 * Represents the SpreadOrderLogReportMessage message from the OrderEntry protocol.
 *
 * <p>
 * 1992 MS_RP_HDR 108 I, carried in the MS_RP_HDR structure
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SpreadOrderLogReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Spread Order Log Report Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 68;

    /**
     * Where {@link #messageType()} starts, from the message's start.
     */
    public static final int MESSAGE_TYPE_OFFSET = 0;

    /**
     * Where {@link #reportDate()} starts, from the message's start.
     */
    public static final int REPORT_DATE_OFFSET = 1;

    /**
     * Where {@link #userType()} starts, from the message's start.
     */
    public static final int USER_TYPE_OFFSET = 5;

    /**
     * Where {@link #brokerId()} starts, from the message's start.
     */
    public static final int BROKER_ID_OFFSET = 7;

    /**
     * Where {@link #firmName()} starts, from the message's start.
     */
    public static final int FIRM_NAME_OFFSET = 12;

    /**
     * Where {@link #traderNumber()} starts, from the message's start.
     */
    public static final int TRADER_NUMBER_OFFSET = 37;

    /**
     * Where {@link #traderName()} starts, from the message's start.
     */
    public static final int TRADER_NAME_OFFSET = 41;

    private final TextView brokerIdView = new TextView(5, (byte) ' ', false, true);

    private final TextView firmNameView = new TextView(25, (byte) ' ', false, true);

    private final TextView traderNameView = new TextView(26, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SpreadOrderLogReportMessage() {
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
     * This field is set to ‘H’ denoting Header
     *
     * @return the character
     */
    public char messageType() {
        return (char) (buffer.getByte(offset + MESSAGE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Set to the report date
     *
     * @return the value
     */
    public int reportDate() {
        return Codec.getIntBE(buffer, offset + REPORT_DATE_OFFSET);
    }

    /**
     * This field can take one of the following values. • ‘0’ denotes Dealer • ‘4’ denotes Corporate Manager • ‘5’ denotes Branch Manager This field should be set to zero while sending to the host
     *
     * @return the value
     */
    public short userType() {
        return Codec.getShortBE(buffer, offset + USER_TYPE_OFFSET);
    }

    /**
     * This field should contain the trading member ID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView brokerId() {
        return brokerIdView.wrap(buffer, offset + BROKER_ID_OFFSET);
    }

    /**
     * This field should contain the trading member ID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long brokerIdRaw() {
        return Codec.getUnsigned5BE(buffer, offset + BROKER_ID_OFFSET);
    }

    /**
     * FirmName
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmName() {
        return firmNameView.wrap(buffer, offset + FIRM_NAME_OFFSET);
    }

    /**
     * TraderNumber This field contains the trader or user ID
     *
     * @return the value
     */
    public int traderNumber() {
        return Codec.getIntBE(buffer, offset + TRADER_NUMBER_OFFSET);
    }

    /**
     * This field should be set to blank while sending to the host
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView traderName() {
        return traderNameView.wrap(buffer, offset + TRADER_NAME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("messageType=").append(messageType());
        builder.append(", reportDate=").append(reportDate());
        builder.append(", userType=").append(userType());
        builder.append(", brokerId=").append(brokerId());
        builder.append(", firmName=").append(firmName());
        builder.append(", traderNumber=").append(traderNumber());
        builder.append(", traderName=").append(traderName());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
