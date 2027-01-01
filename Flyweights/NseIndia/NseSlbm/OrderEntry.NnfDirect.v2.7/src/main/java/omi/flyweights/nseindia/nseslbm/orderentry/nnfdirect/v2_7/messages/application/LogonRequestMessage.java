package omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.messages.application;

import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.enums.BrokerStatus;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.enums.UserType;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.Codec;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.Flyweight;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.Message;
import omi.flyweights.nseindia.nseslbm.orderentry.nnfdirect.v2_7.types.TextView;

/**
 * Represents the LogonRequestMessage message from the OrderEntry protocol.
 *
 * <p>
 * Sent as SIGN_ON_REQUEST_IN to establish an interactive circuit with the host
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LogonRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Logon Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 172;

    /**
     * Where {@link #userId()} starts, from the message's start.
     */
    public static final int USER_ID_OFFSET = 0;

    /**
     * Where {@link #password()} starts, from the message's start.
     */
    public static final int PASSWORD_OFFSET = 4;

    /**
     * Where {@link #newPassword()} starts, from the message's start.
     */
    public static final int NEW_PASSWORD_OFFSET = 12;

    /**
     * Where {@link #traderName()} starts, from the message's start.
     */
    public static final int TRADER_NAME_OFFSET = 20;

    /**
     * Where {@link #lastPasswordChangeDateTime()} starts, from the message's start.
     */
    public static final int LAST_PASSWORD_CHANGE_DATE_TIME_OFFSET = 46;

    /**
     * Where {@link #brokerId()} starts, from the message's start.
     */
    public static final int BROKER_ID_OFFSET = 50;

    /**
     * Where {@link #branchId()} starts, from the message's start.
     */
    public static final int BRANCH_ID_OFFSET = 56;

    /**
     * Where {@link #versionNumber()} starts, from the message's start.
     */
    public static final int VERSION_NUMBER_OFFSET = 58;

    /**
     * Where {@link #userType()} starts, from the message's start.
     */
    public static final int USER_TYPE_OFFSET = 118;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 120;

    /**
     * Where {@link #workstationNumber()} starts, from the message's start.
     */
    public static final int WORKSTATION_NUMBER_OFFSET = 128;

    /**
     * Where {@link #brokerStatus()} starts, from the message's start.
     */
    public static final int BROKER_STATUS_OFFSET = 142;

    /**
     * Where {@link #showIndex()} starts, from the message's start.
     */
    public static final int SHOW_INDEX_OFFSET = 143;

    /**
     * Where {@link #brokerEligibilityPerMarket()} starts, from the message's start.
     */
    public static final int BROKER_ELIGIBILITY_PER_MARKET_OFFSET = 144;

    /**
     * Where {@link #logonRequestBrokerName()} starts, from the message's start.
     */
    public static final int LOGON_REQUEST_BROKER_NAME_OFFSET = 146;

    private final TextView passwordView = new TextView(8, (byte) ' ', false, true);

    private final TextView newPasswordView = new TextView(8, (byte) ' ', false, true);

    private final TextView traderNameView = new TextView(26, (byte) ' ', false, true);

    private final TextView brokerIdView = new TextView(5, (byte) ' ', false, true);

    private final TextView workstationNumberView = new TextView(14, (byte) ' ', false, true);

    private final TextView logonRequestBrokerNameView = new TextView(26, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LogonRequestMessage() {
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
     * User ID of the user or broker
     *
     * @return the value
     */
    public int userId() {
        return Codec.getIntBE(buffer, offset + USER_ID_OFFSET);
    }

    /**
     * Password entered by the user
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView password() {
        return passwordView.wrap(buffer, offset + PASSWORD_OFFSET);
    }

    /**
     * Password entered by the user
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
     * New password, entered only to change the password; otherwise blank
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView newPassword() {
        return newPasswordView.wrap(buffer, offset + NEW_PASSWORD_OFFSET);
    }

    /**
     * New password, entered only to change the password; otherwise blank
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
     * User's name when received from the host; sent as blanks
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView traderName() {
        return traderNameView.wrap(buffer, offset + TRADER_NAME_OFFSET);
    }

    /**
     * Set to zero while logging on
     *
     * @return the value
     */
    public int lastPasswordChangeDateTime() {
        return Codec.getIntBE(buffer, offset + LAST_PASSWORD_CHANGE_DATE_TIME_OFFSET);
    }

    /**
     * Trading member ID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView brokerId() {
        return brokerIdView.wrap(buffer, offset + BROKER_ID_OFFSET);
    }

    /**
     * Trading member ID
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
     * Branch the broker belongs to
     *
     * @return the value
     */
    public short branchId() {
        return Codec.getShortBE(buffer, offset + BRANCH_ID_OFFSET);
    }

    /**
     * Version number of the trading system, as VERSION RELEASE SUB_RELEASE
     *
     * @return the value
     */
    public int versionNumber() {
        return Codec.getIntBE(buffer, offset + VERSION_NUMBER_OFFSET);
    }

    /**
     * Type of user; set to zero while sending to the host
     *
     * @return the value, or null when the protocol declares none for {@link #userTypeRaw()}
     */
    public UserType userType() {
        return UserType.get(userTypeRaw());
    }

    /**
     * Type of user; set to zero while sending to the host
     *
     * @return the value as it was sent
     */
    public short userTypeRaw() {
        return Codec.getShortBE(buffer, offset + USER_TYPE_OFFSET);
    }

    /**
     * Set to zero while sending the request to the host
     *
     * @return the whole number the double carries, or -1 when {@link #sequenceNumberRaw()} is no whole number from 0 to 2^53
     */
    public long sequenceNumber() {
        double carried = sequenceNumberRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Set to zero while sending the request to the host
     *
     * @return the double as it was sent
     */
    public double sequenceNumberRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + SEQUENCE_NUMBER_OFFSET));
    }

    /**
     * Network ID of the workstation
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView workstationNumber() {
        return workstationNumberView.wrap(buffer, offset + WORKSTATION_NUMBER_OFFSET);
    }

    /**
     * Set to blank
     *
     * @return the value, or null when the protocol declares none for {@link #brokerStatusRaw()}
     */
    public BrokerStatus brokerStatus() {
        return BrokerStatus.get(brokerStatusRaw());
    }

    /**
     * Set to blank
     *
     * @return the value as it was sent
     */
    public char brokerStatusRaw() {
        return (char) (buffer.getByte(offset + BROKER_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Show index
     *
     * @return the character
     */
    public char showIndex() {
        return (char) (buffer.getByte(offset + SHOW_INDEX_OFFSET) & 0xFF);
    }

    /**
     * Markets the trading member may enter orders in, packed into 2 bytes
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short brokerEligibilityPerMarket() {
        return Codec.getShortBE(buffer, offset + BROKER_ELIGIBILITY_PER_MARKET_OFFSET);
    }

    /**
     * Reserved
     *
     * @return bits 0 through 11 of {@link #brokerEligibilityPerMarket()}
     */
    public int brokerEligibilityPerMarketReserved() {
        return (int) (brokerEligibilityPerMarket() & 0xFFFL);
    }

    /**
     * Trading member is eligible for the auction market
     *
     * @return bit 12 of {@link #brokerEligibilityPerMarket()}
     */
    public boolean brokerEligibilityPerMarketAuctionMarket() {
        return ((brokerEligibilityPerMarket() >>> 12) & 1L) != 0L;
    }

    /**
     * Trading member is eligible for the spot market
     *
     * @return bit 13 of {@link #brokerEligibilityPerMarket()}
     */
    public boolean brokerEligibilityPerMarketSpotMarket() {
        return ((brokerEligibilityPerMarket() >>> 13) & 1L) != 0L;
    }

    /**
     * Trading member is eligible for the odd lot market
     *
     * @return bit 14 of {@link #brokerEligibilityPerMarket()}
     */
    public boolean brokerEligibilityPerMarketOddlotMarket() {
        return ((brokerEligibilityPerMarket() >>> 14) & 1L) != 0L;
    }

    /**
     * Trading member is eligible for the normal market
     *
     * @return bit 15 of {@link #brokerEligibilityPerMarket()}
     */
    public boolean brokerEligibilityPerMarketNormalMarket() {
        return ((brokerEligibilityPerMarket() >>> 15) & 1L) != 0L;
    }

    /**
     * Set to blank
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView logonRequestBrokerName() {
        return logonRequestBrokerNameView.wrap(buffer, offset + LOGON_REQUEST_BROKER_NAME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("userId=").append(userId());
        builder.append(", password=").append(password());
        builder.append(", newPassword=").append(newPassword());
        builder.append(", traderName=").append(traderName());
        builder.append(", lastPasswordChangeDateTime=").append(lastPasswordChangeDateTime());
        builder.append(", brokerId=").append(brokerId());
        builder.append(", branchId=").append(branchId());
        builder.append(", versionNumber=").append(versionNumber());
        UserType userType = userType();
        if (userType == null) {
            builder.append(", userType=").append(userTypeRaw());
        }
        else {
            builder.append(", userType=").append(userType.name());
        }
        long sequenceNumber = sequenceNumber();
        if (sequenceNumber < 0) {
            builder.append(", sequenceNumber=").append(sequenceNumberRaw());
        }
        else {
            builder.append(", sequenceNumber=").append(sequenceNumber);
        }
        builder.append(", workstationNumber=").append(workstationNumber());
        BrokerStatus brokerStatus = brokerStatus();
        if (brokerStatus == null) {
            builder.append(", brokerStatus=").append(brokerStatusRaw());
        }
        else {
            builder.append(", brokerStatus=").append(brokerStatus.name());
        }
        builder.append(", showIndex=").append(showIndex());
        builder.append(", brokerEligibilityPerMarket=").append(brokerEligibilityPerMarket());
        builder.append(", logonRequestBrokerName=").append(logonRequestBrokerName());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
