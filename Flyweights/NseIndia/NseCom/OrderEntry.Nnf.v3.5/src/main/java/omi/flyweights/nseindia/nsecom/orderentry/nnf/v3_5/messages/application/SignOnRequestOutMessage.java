package omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_5.messages.application;

import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_5.types.Codec;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_5.types.Flyweight;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_5.types.Message;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_5.types.TextView;

/**
 * Represents the SignOnRequestOutMessage message from the OrderEntry protocol.
 *
 * <p>
 * 2301 MS_SIGNON 278 I, carried in the MS_SIGNON structure
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SignOnRequestOutMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Sign On Request Out Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 238;

    /**
     * Where {@link #userId()} starts, from the message's start.
     */
    public static final int USER_ID_OFFSET = 0;

    /**
     * Where {@link #password()} starts, from the message's start.
     */
    public static final int PASSWORD_OFFSET = 12;

    /**
     * Where {@link #newPassword()} starts, from the message's start.
     */
    public static final int NEW_PASSWORD_OFFSET = 28;

    /**
     * Where {@link #traderName()} starts, from the message's start.
     */
    public static final int TRADER_NAME_OFFSET = 36;

    /**
     * Where {@link #lastPasswordChangeDate()} starts, from the message's start.
     */
    public static final int LAST_PASSWORD_CHANGE_DATE_OFFSET = 62;

    /**
     * Where {@link #brokerId()} starts, from the message's start.
     */
    public static final int BROKER_ID_OFFSET = 66;

    /**
     * Where {@link #branchId()} starts, from the message's start.
     */
    public static final int BRANCH_ID_OFFSET = 72;

    /**
     * Where {@link #versionNumber()} starts, from the message's start.
     */
    public static final int VERSION_NUMBER_OFFSET = 74;

    /**
     * Where {@link #batch2StartTime()} starts, from the message's start.
     */
    public static final int BATCH_2_START_TIME_OFFSET = 78;

    /**
     * Where {@link #hostSwitchContext()} starts, from the message's start.
     */
    public static final int HOST_SWITCH_CONTEXT_OFFSET = 82;

    /**
     * Where {@link #colour()} starts, from the message's start.
     */
    public static final int COLOUR_OFFSET = 83;

    /**
     * Where {@link #userType()} starts, from the message's start.
     */
    public static final int USER_TYPE_OFFSET = 134;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 136;

    /**
     * Where {@link #wsClassName()} starts, from the message's start.
     */
    public static final int WS_CLASS_NAME_OFFSET = 144;

    /**
     * Where {@link #brokerStatus()} starts, from the message's start.
     */
    public static final int BROKER_STATUS_OFFSET = 158;

    /**
     * Where {@link #showIndex()} starts, from the message's start.
     */
    public static final int SHOW_INDEX_OFFSET = 159;

    /**
     * Where {@link #stBrokerEligibilityPerMkt()} starts, from the message's start.
     */
    public static final int ST_BROKER_ELIGIBILITY_PER_MKT_OFFSET = 160;

    /**
     * Where {@link #memberType()} starts, from the message's start.
     */
    public static final int MEMBER_TYPE_OFFSET = 162;

    /**
     * Where {@link #clearingStatus()} starts, from the message's start.
     */
    public static final int CLEARING_STATUS_OFFSET = 164;

    /**
     * Where {@link #brokerName()} starts, from the message's start.
     */
    public static final int BROKER_NAME_OFFSET = 165;

    private final TextView passwordView = new TextView(8, (byte) ' ', false, true);

    private final TextView newPasswordView = new TextView(8, (byte) ' ', false, true);

    private final TextView traderNameView = new TextView(26, (byte) ' ', false, true);

    private final TextView brokerIdView = new TextView(5, (byte) ' ', false, true);

    private final TextView colourView = new TextView(50, (byte) ' ', false, true);

    private final TextView wsClassNameView = new TextView(14, (byte) ' ', false, true);

    private final TextView brokerNameView = new TextView(25, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SignOnRequestOutMessage() {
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
     * UserID
     *
     * @return the value
     */
    public int userId() {
        return Codec.getIntBE(buffer, offset + USER_ID_OFFSET);
    }

    /**
     * The password should be of exact eight characters in length.The password should be alphanumeric i.e password should contain 1 upper case letter,1 lower case letter,1 numeral and 1 special character from the list @#$%&amp;*&#47;\. Note: The trader sh
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView password() {
        return passwordView.wrap(buffer, offset + PASSWORD_OFFSET);
    }

    /**
     * The password should be of exact eight characters in length.The password should be alphanumeric i.e password should contain 1 upper case letter,1 lower case letter,1 numeral and 1 special character from the list @#$%&amp;*&#47;\. Note: The trader sh
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long passwordRaw() {
        return Codec.getLongBE(buffer, offset + PASSWORD_OFFSET);
    }

    /**
     * This field should be entered only when the trader wishes to change the password or the password has expired
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView newPassword() {
        return newPasswordView.wrap(buffer, offset + NEW_PASSWORD_OFFSET);
    }

    /**
     * This field should be entered only when the trader wishes to change the password or the password has expired
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long newPasswordRaw() {
        return Codec.getLongBE(buffer, offset + NEW_PASSWORD_OFFSET);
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

    /**
     * LastPasswordChangeDate
     *
     * @return the value
     */
    public int lastPasswordChangeDate() {
        return Codec.getIntBE(buffer, offset + LAST_PASSWORD_CHANGE_DATE_OFFSET);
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
     * This field should contain the Branch ID to which the broker belongs
     *
     * @return the value
     */
    public short branchId() {
        return Codec.getShortBE(buffer, offset + BRANCH_ID_OFFSET);
    }

    /**
     * This field should contain the version number of the trading system
     *
     * @return the value
     */
    public int versionNumber() {
        return Codec.getIntBE(buffer, offset + VERSION_NUMBER_OFFSET);
    }

    /**
     * This field should be set to numerical zero
     *
     * @return the value
     */
    public int batch2StartTime() {
        return Codec.getIntBE(buffer, offset + BATCH_2_START_TIME_OFFSET);
    }

    /**
     * This field should be set to blank
     *
     * @return the character
     */
    public char hostSwitchContext() {
        return (char) (buffer.getByte(offset + HOST_SWITCH_CONTEXT_OFFSET) & 0xFF);
    }

    /**
     * This field should be set to blank
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView colour() {
        return colourView.wrap(buffer, offset + COLOUR_OFFSET);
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
     * This field should be set to numerical zero while sending the request to host
     *
     * @return the whole number the double carries, or -1 when {@link #sequenceNumberRaw()} is no whole number from 0 to 2^53
     */
    public long sequenceNumber() {
        double carried = sequenceNumberRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * This field should be set to numerical zero while sending the request to host
     *
     * @return the double as it was sent
     */
    public double sequenceNumberRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + SEQUENCE_NUMBER_OFFSET));
    }

    /**
     * WsClassName
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView wsClassName() {
        return wsClassNameView.wrap(buffer, offset + WS_CLASS_NAME_OFFSET);
    }

    /**
     * This field should be set to blank
     *
     * @return the character
     */
    public char brokerStatus() {
        return (char) (buffer.getByte(offset + BROKER_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Should be =‘T’ for Trim-NNF protocol
     *
     * @return the character
     */
    public char showIndex() {
        return (char) (buffer.getByte(offset + SHOW_INDEX_OFFSET) & 0xFF);
    }

    /**
     * St Broker Eligibility Per Mkt
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short stBrokerEligibilityPerMkt() {
        return Codec.getShortBE(buffer, offset + ST_BROKER_ELIGIBILITY_PER_MKT_OFFSET);
    }

    /**
     * Reserved
     *
     * @return bits 0 through 11 of {@link #stBrokerEligibilityPerMkt()}
     */
    public int stBrokerEligibilityPerMktReserved() {
        return (int) (stBrokerEligibilityPerMkt() & 0xFFFL);
    }

    /**
     * Oddlot market
     *
     * @return bit 12 of {@link #stBrokerEligibilityPerMkt()}
     */
    public boolean stBrokerEligibilityPerMktOddlotMarket() {
        return ((stBrokerEligibilityPerMkt() >>> 12) & 1L) != 0L;
    }

    /**
     * Spot market
     *
     * @return bit 13 of {@link #stBrokerEligibilityPerMkt()}
     */
    public boolean stBrokerEligibilityPerMktSpotMarket() {
        return ((stBrokerEligibilityPerMkt() >>> 13) & 1L) != 0L;
    }

    /**
     * Auction market
     *
     * @return bit 14 of {@link #stBrokerEligibilityPerMkt()}
     */
    public boolean stBrokerEligibilityPerMktAuctionMarket() {
        return ((stBrokerEligibilityPerMkt() >>> 14) & 1L) != 0L;
    }

    /**
     * Normal market
     *
     * @return bit 15 of {@link #stBrokerEligibilityPerMkt()}
     */
    public boolean stBrokerEligibilityPerMktNormalMarket() {
        return ((stBrokerEligibilityPerMkt() >>> 15) & 1L) != 0L;
    }

    /**
     * This field should be set to numerical zero
     *
     * @return the value
     */
    public short memberType() {
        return Codec.getShortBE(buffer, offset + MEMBER_TYPE_OFFSET);
    }

    /**
     * This field should be set to blank
     *
     * @return the character
     */
    public char clearingStatus() {
        return (char) (buffer.getByte(offset + CLEARING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * This field should contain the broker’s name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView brokerName() {
        return brokerNameView.wrap(buffer, offset + BROKER_NAME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("userId=").append(userId());
        builder.append(", password=").append(password());
        builder.append(", newPassword=").append(newPassword());
        builder.append(", traderName=").append(traderName());
        builder.append(", lastPasswordChangeDate=").append(lastPasswordChangeDate());
        builder.append(", brokerId=").append(brokerId());
        builder.append(", branchId=").append(branchId());
        builder.append(", versionNumber=").append(versionNumber());
        builder.append(", batch2StartTime=").append(batch2StartTime());
        builder.append(", hostSwitchContext=").append(hostSwitchContext());
        builder.append(", colour=").append(colour());
        builder.append(", userType=").append(userType());
        long sequenceNumber = sequenceNumber();
        if (sequenceNumber < 0) {
            builder.append(", sequenceNumber=").append(sequenceNumberRaw());
        }
        else {
            builder.append(", sequenceNumber=").append(sequenceNumber);
        }
        builder.append(", wsClassName=").append(wsClassName());
        builder.append(", brokerStatus=").append(brokerStatus());
        builder.append(", showIndex=").append(showIndex());
        builder.append(", stBrokerEligibilityPerMkt=").append(stBrokerEligibilityPerMkt());
        builder.append(", memberType=").append(memberType());
        builder.append(", clearingStatus=").append(clearingStatus());
        builder.append(", brokerName=").append(brokerName());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
