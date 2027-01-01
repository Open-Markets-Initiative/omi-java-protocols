package omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.messages.application;

import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.Codec;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.Flyweight;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.Message;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_51_basic.types.TextView;

/**
 * Represents the SignOnRequestInMessage message from the OrderEntry protocol.
 *
 * <p>
 * Logs a trader on to the trading system
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SignOnRequestInMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Sign On Request In Message";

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
    public SignOnRequestInMessage() {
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
     * Id of the user signing on
     *
     * @return the value
     */
    public int userId() {
        return Codec.getIntBE(buffer, offset + USER_ID_OFFSET);
    }

    /**
     * Password of the user
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView password() {
        return passwordView.wrap(buffer, offset + PASSWORD_OFFSET);
    }

    /**
     * Password of the user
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
     * New password when the user is changing it
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView newPassword() {
        return newPasswordView.wrap(buffer, offset + NEW_PASSWORD_OFFSET);
    }

    /**
     * New password when the user is changing it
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
     * Name of the trader
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView traderName() {
        return traderNameView.wrap(buffer, offset + TRADER_NAME_OFFSET);
    }

    /**
     * Date the password was last changed
     *
     * @return the value
     */
    public int lastPasswordChangeDate() {
        return Codec.getIntBE(buffer, offset + LAST_PASSWORD_CHANGE_DATE_OFFSET);
    }

    /**
     * Trading member Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView brokerId() {
        return brokerIdView.wrap(buffer, offset + BROKER_ID_OFFSET);
    }

    /**
     * Trading member Id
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
     * Branch Id of the trading member
     *
     * @return the value
     */
    public short branchId() {
        return Codec.getShortBE(buffer, offset + BRANCH_ID_OFFSET);
    }

    /**
     * Version number of the front end
     *
     * @return the value
     */
    public int versionNumber() {
        return Codec.getIntBE(buffer, offset + VERSION_NUMBER_OFFSET);
    }

    /**
     * Start time of the second batch
     *
     * @return the value
     */
    public int batch2StartTime() {
        return Codec.getIntBE(buffer, offset + BATCH_2_START_TIME_OFFSET);
    }

    /**
     * Host switch context
     *
     * @return the character
     */
    public char hostSwitchContext() {
        return (char) (buffer.getByte(offset + HOST_SWITCH_CONTEXT_OFFSET) & 0xFF);
    }

    /**
     * Colour
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView colour() {
        return colourView.wrap(buffer, offset + COLOUR_OFFSET);
    }

    /**
     * Type of the user
     *
     * @return the value
     */
    public short userType() {
        return Codec.getShortBE(buffer, offset + USER_TYPE_OFFSET);
    }

    /**
     * Sequence number
     *
     * @return the whole number the double carries, or -1 when {@link #sequenceNumberRaw()} is no whole number from 0 to 2^53
     */
    public long sequenceNumber() {
        double carried = sequenceNumberRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Sequence number
     *
     * @return the double as it was sent
     */
    public double sequenceNumberRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + SEQUENCE_NUMBER_OFFSET));
    }

    /**
     * Workstation class name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView wsClassName() {
        return wsClassNameView.wrap(buffer, offset + WS_CLASS_NAME_OFFSET);
    }

    /**
     * Status of the trading member
     *
     * @return the character
     */
    public char brokerStatus() {
        return (char) (buffer.getByte(offset + BROKER_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Whether the index is shown
     *
     * @return the character
     */
    public char showIndex() {
        return (char) (buffer.getByte(offset + SHOW_INDEX_OFFSET) & 0xFF);
    }

    /**
     * Markets the trading member may place orders in
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short stBrokerEligibilityPerMkt() {
        return Codec.getShortBE(buffer, offset + ST_BROKER_ELIGIBILITY_PER_MKT_OFFSET);
    }

    /**
     * Eligible for the pre open market
     *
     * @return bit 0 of {@link #stBrokerEligibilityPerMkt()}
     */
    public boolean stBrokerEligibilityPerMktPreOpen() {
        return (stBrokerEligibilityPerMkt() & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 1 through 11 of {@link #stBrokerEligibilityPerMkt()}
     */
    public int stBrokerEligibilityPerMktReserved() {
        return (int) ((stBrokerEligibilityPerMkt() >>> 1) & 0x7FFL);
    }

    /**
     * Eligible for the auction market
     *
     * @return bit 12 of {@link #stBrokerEligibilityPerMkt()}
     */
    public boolean stBrokerEligibilityPerMktAuctionMarket() {
        return ((stBrokerEligibilityPerMkt() >>> 12) & 1L) != 0L;
    }

    /**
     * Eligible for the spot market
     *
     * @return bit 13 of {@link #stBrokerEligibilityPerMkt()}
     */
    public boolean stBrokerEligibilityPerMktSpotMarket() {
        return ((stBrokerEligibilityPerMkt() >>> 13) & 1L) != 0L;
    }

    /**
     * Eligible for the odd lot market
     *
     * @return bit 14 of {@link #stBrokerEligibilityPerMkt()}
     */
    public boolean stBrokerEligibilityPerMktOddlotMarket() {
        return ((stBrokerEligibilityPerMkt() >>> 14) & 1L) != 0L;
    }

    /**
     * Eligible for the normal market
     *
     * @return bit 15 of {@link #stBrokerEligibilityPerMkt()}
     */
    public boolean stBrokerEligibilityPerMktNormalMarket() {
        return ((stBrokerEligibilityPerMkt() >>> 15) & 1L) != 0L;
    }

    /**
     * Type of the trading member
     *
     * @return the value
     */
    public short memberType() {
        return Codec.getShortBE(buffer, offset + MEMBER_TYPE_OFFSET);
    }

    /**
     * Clearing status of the trading member
     *
     * @return the character
     */
    public char clearingStatus() {
        return (char) (buffer.getByte(offset + CLEARING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Name of the trading member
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
