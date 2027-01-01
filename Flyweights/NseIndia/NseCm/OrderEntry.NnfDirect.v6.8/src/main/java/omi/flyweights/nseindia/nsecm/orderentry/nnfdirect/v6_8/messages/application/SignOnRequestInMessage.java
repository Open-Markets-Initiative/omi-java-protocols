package omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_8.messages.application;

import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_8.types.Codec;
import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_8.types.Flyweight;
import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_8.types.Message;
import omi.flyweights.nseindia.nsecm.orderentry.nnfdirect.v6_8.types.TextView;

/**
 * Represents the SignOnRequestInMessage message from the OrderEntry protocol.
 *
 * <p>
 * Sent as SIGN_ON_REQUEST_IN, SIGN_OFF_TRADER_IN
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
    public static final int BYTE_LENGTH = 236;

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
     * Where {@link #lastPasswordChangeDateTime()} starts, from the message's start.
     */
    public static final int LAST_PASSWORD_CHANGE_DATE_TIME_OFFSET = 62;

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
     * Where {@link #userType()} starts, from the message's start.
     */
    public static final int USER_TYPE_OFFSET = 134;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 136;

    /**
     * Where {@link #workstationNumber()} starts, from the message's start.
     */
    public static final int WORKSTATION_NUMBER_OFFSET = 144;

    /**
     * Where {@link #brokerStatus()} starts, from the message's start.
     */
    public static final int BROKER_STATUS_OFFSET = 158;

    /**
     * Where {@link #showIndex()} starts, from the message's start.
     */
    public static final int SHOW_INDEX_OFFSET = 159;

    /**
     * Where {@link #brokerEligibilityPerMarket()} starts, from the message's start.
     */
    public static final int BROKER_ELIGIBILITY_PER_MARKET_OFFSET = 160;

    /**
     * Where {@link #brokerName()} starts, from the message's start.
     */
    public static final int BROKER_NAME_OFFSET = 162;

    private final TextView passwordView = new TextView(8, (byte) ' ', false, true);

    private final TextView newPasswordView = new TextView(8, (byte) ' ', false, true);

    private final TextView traderNameView = new TextView(26, (byte) ' ', false, true);

    private final TextView brokerIdView = new TextView(5, (byte) ' ', false, true);

    private final TextView workstationNumberView = new TextView(14, (byte) ' ', false, true);

    private final TextView brokerNameView = new TextView(26, (byte) ' ', false, true);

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
     * This field should contain User ID of user/broker
     *
     * @return the value
     */
    public int userId() {
        return Codec.getIntBE(buffer, offset + USER_ID_OFFSET);
    }

    /**
     * This field should contain the password entered by the user
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView password() {
        return passwordView.wrap(buffer, offset + PASSWORD_OFFSET);
    }

    /**
     * This field should contain the password entered by the user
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
     * This field should contain the new password entered by the user
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView newPassword() {
        return newPasswordView.wrap(buffer, offset + NEW_PASSWORD_OFFSET);
    }

    /**
     * This field should contain the new password entered by the user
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
     * This field when received from the host contains the user’s name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView traderName() {
        return traderNameView.wrap(buffer, offset + TRADER_NAME_OFFSET);
    }

    /**
     * Last Password Change Date Time
     *
     * @return the value
     */
    public int lastPasswordChangeDateTime() {
        return Codec.getIntBE(buffer, offset + LAST_PASSWORD_CHANGE_DATE_TIME_OFFSET);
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
     * This field indicates the type of user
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
     * Workstation Number
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView workstationNumber() {
        return workstationNumberView.wrap(buffer, offset + WORKSTATION_NUMBER_OFFSET);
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
     * ‘T’ = to use Trimmed-NNF protocol with Total Traded Quantity and Value Data Type Change Note: Only Trimmed-NNF protocol is supported by Direct Interface 167 HEARTBEAT
     *
     * @return the character
     */
    public char showIndex() {
        return (char) (buffer.getByte(offset + SHOW_INDEX_OFFSET) & 0xFF);
    }

    /**
     * Flags packed into 2 bytes
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short brokerEligibilityPerMarket() {
        return Codec.getShortBE(buffer, offset + BROKER_ELIGIBILITY_PER_MARKET_OFFSET);
    }

    /**
     * Order belongs to the pre open session
     *
     * @return bit 0 of {@link #brokerEligibilityPerMarket()}
     */
    public boolean brokerEligibilityPerMarketPreopen() {
        return (brokerEligibilityPerMarket() & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 1 through 7 of {@link #brokerEligibilityPerMarket()}
     */
    public int brokerEligibilityPerMarketBrokerEligibilityReservedUpper() {
        return (int) ((brokerEligibilityPerMarket() >>> 1) & 0x7FL);
    }

    /**
     * Reserved
     *
     * @return bits 8 through 9 of {@link #brokerEligibilityPerMarket()}
     */
    public int brokerEligibilityPerMarketBrokerEligibilityReservedLower() {
        return (int) ((brokerEligibilityPerMarket() >>> 8) & 0x3L);
    }

    /**
     * Broker is eligible to trade in the second call auction market
     *
     * @return bit 10 of {@link #brokerEligibilityPerMarket()}
     */
    public boolean brokerEligibilityPerMarketCallAuction2Market() {
        return ((brokerEligibilityPerMarket() >>> 10) & 1L) != 0L;
    }

    /**
     * Broker is eligible to trade in the first call auction market
     *
     * @return bit 11 of {@link #brokerEligibilityPerMarket()}
     */
    public boolean brokerEligibilityPerMarketCallAuction1Market() {
        return ((brokerEligibilityPerMarket() >>> 11) & 1L) != 0L;
    }

    /**
     * Broker is eligible to trade in the auction market
     *
     * @return bit 12 of {@link #brokerEligibilityPerMarket()}
     */
    public boolean brokerEligibilityPerMarketAuctionMarket() {
        return ((brokerEligibilityPerMarket() >>> 12) & 1L) != 0L;
    }

    /**
     * Broker is eligible to trade in the spot market
     *
     * @return bit 13 of {@link #brokerEligibilityPerMarket()}
     */
    public boolean brokerEligibilityPerMarketSpotMarket() {
        return ((brokerEligibilityPerMarket() >>> 13) & 1L) != 0L;
    }

    /**
     * Broker is eligible to trade in the odd lot market
     *
     * @return bit 14 of {@link #brokerEligibilityPerMarket()}
     */
    public boolean brokerEligibilityPerMarketOddlotMarket() {
        return ((brokerEligibilityPerMarket() >>> 14) & 1L) != 0L;
    }

    /**
     * Broker is eligible to trade in the normal market
     *
     * @return bit 15 of {@link #brokerEligibilityPerMarket()}
     */
    public boolean brokerEligibilityPerMarketNormalMarket() {
        return ((brokerEligibilityPerMarket() >>> 15) & 1L) != 0L;
    }

    /**
     * This field should be set to blank This field contains the broker’s name (trading member name)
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
        builder.append(", lastPasswordChangeDateTime=").append(lastPasswordChangeDateTime());
        builder.append(", brokerId=").append(brokerId());
        builder.append(", branchId=").append(branchId());
        builder.append(", versionNumber=").append(versionNumber());
        builder.append(", userType=").append(userType());
        long sequenceNumber = sequenceNumber();
        if (sequenceNumber < 0) {
            builder.append(", sequenceNumber=").append(sequenceNumberRaw());
        }
        else {
            builder.append(", sequenceNumber=").append(sequenceNumber);
        }
        builder.append(", workstationNumber=").append(workstationNumber());
        builder.append(", brokerStatus=").append(brokerStatus());
        builder.append(", showIndex=").append(showIndex());
        builder.append(", brokerEligibilityPerMarket=").append(brokerEligibilityPerMarket());
        builder.append(", brokerName=").append(brokerName());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
