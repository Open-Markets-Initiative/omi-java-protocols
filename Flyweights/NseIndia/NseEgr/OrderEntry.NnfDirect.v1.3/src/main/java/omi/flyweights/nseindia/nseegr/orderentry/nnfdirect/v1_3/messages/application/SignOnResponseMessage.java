package omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.messages.application;

import omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.types.Codec;
import omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.types.Flyweight;
import omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.types.Message;
import omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.types.TextView;

/**
 * Represents the SignOnResponseMessage message from the OrderEntry protocol.
 *
 * <p>
 * Sent as SIGN_ON_REQUEST_OUT
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SignOnResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Sign On Response Message";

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
     * Where {@link #endTime()} starts, from the message's start.
     */
    public static final int END_TIME_OFFSET = 78;

    /**
     * Where {@link #userType()} starts, from the message's start.
     */
    public static final int USER_TYPE_OFFSET = 134;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 136;

    /**
     * Where {@link #brokerStatus()} starts, from the message's start.
     */
    public static final int BROKER_STATUS_OFFSET = 158;

    /**
     * Where {@link #brokerEligibilityPerMarketOut()} starts, from the message's start.
     */
    public static final int BROKER_ELIGIBILITY_PER_MARKET_OUT_OFFSET = 160;

    /**
     * Where {@link #brokerName()} starts, from the message's start.
     */
    public static final int BROKER_NAME_OFFSET = 162;

    private final TextView passwordView = new TextView(8, (byte) ' ', false, true);

    private final TextView newPasswordView = new TextView(8, (byte) ' ', false, true);

    private final TextView traderNameView = new TextView(26, (byte) ' ', false, true);

    private final TextView brokerIdView = new TextView(5, (byte) ' ', false, true);

    private final TextView brokerNameView = new TextView(26, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SignOnResponseMessage() {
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
     * Last Password Change Date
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
     * This field contains the time the markets last closed and is sent as the number of seconds since midnight of January 1, 1980
     *
     * @return the value
     */
    public int endTime() {
        return Codec.getIntBE(buffer, offset + END_TIME_OFFSET);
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
     * This field should be set to blank
     *
     * @return the character
     */
    public char brokerStatus() {
        return (char) (buffer.getByte(offset + BROKER_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Flags packed into 2 bytes
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short brokerEligibilityPerMarketOut() {
        return Codec.getShortBE(buffer, offset + BROKER_ELIGIBILITY_PER_MARKET_OUT_OFFSET);
    }

    /**
     * Order belongs to the pre open session
     *
     * @return bit 0 of {@link #brokerEligibilityPerMarketOut()}
     */
    public boolean brokerEligibilityPerMarketOutPreopen() {
        return (brokerEligibilityPerMarketOut() & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 1 through 7 of {@link #brokerEligibilityPerMarketOut()}
     */
    public int brokerEligibilityPerMarketOutBrokerEligibilityReservedUpper() {
        return (int) ((brokerEligibilityPerMarketOut() >>> 1) & 0x7FL);
    }

    /**
     * Reserved
     *
     * @return bits 8 through 9 of {@link #brokerEligibilityPerMarketOut()}
     */
    public int brokerEligibilityPerMarketOutBrokerEligibilityReservedLower() {
        return (int) ((brokerEligibilityPerMarketOut() >>> 8) & 0x3L);
    }

    /**
     * Reserved
     *
     * @return bit 10 of {@link #brokerEligibilityPerMarketOut()}
     */
    public boolean brokerEligibilityPerMarketOutBrokerEligibilityReservedEleven() {
        return ((brokerEligibilityPerMarketOut() >>> 10) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bit 11 of {@link #brokerEligibilityPerMarketOut()}
     */
    public boolean brokerEligibilityPerMarketOutBrokerEligibilityReservedTwelve() {
        return ((brokerEligibilityPerMarketOut() >>> 11) & 1L) != 0L;
    }

    /**
     * Broker is eligible to trade in the auction market
     *
     * @return bit 12 of {@link #brokerEligibilityPerMarketOut()}
     */
    public boolean brokerEligibilityPerMarketOutAuctionMarket() {
        return ((brokerEligibilityPerMarketOut() >>> 12) & 1L) != 0L;
    }

    /**
     * Spot market eligibility, as Table 8.2 prints it. Table 8.1 reserves this bit and EGR has no spot market
     *
     * @return bit 13 of {@link #brokerEligibilityPerMarketOut()}
     */
    public boolean brokerEligibilityPerMarketOutSpotMarket() {
        return ((brokerEligibilityPerMarketOut() >>> 13) & 1L) != 0L;
    }

    /**
     * Odd lot market eligibility, as Table 8.2 prints it. Table 8.1 reserves this bit and EGR has no odd lot market
     *
     * @return bit 14 of {@link #brokerEligibilityPerMarketOut()}
     */
    public boolean brokerEligibilityPerMarketOutOddlotMarket() {
        return ((brokerEligibilityPerMarketOut() >>> 14) & 1L) != 0L;
    }

    /**
     * Broker is eligible to trade in the normal market
     *
     * @return bit 15 of {@link #brokerEligibilityPerMarketOut()}
     */
    public boolean brokerEligibilityPerMarketOutNormalMarket() {
        return ((brokerEligibilityPerMarketOut() >>> 15) & 1L) != 0L;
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
        builder.append(", lastPasswordChangeDate=").append(lastPasswordChangeDate());
        builder.append(", brokerId=").append(brokerId());
        builder.append(", branchId=").append(branchId());
        builder.append(", versionNumber=").append(versionNumber());
        builder.append(", endTime=").append(endTime());
        builder.append(", userType=").append(userType());
        long sequenceNumber = sequenceNumber();
        if (sequenceNumber < 0) {
            builder.append(", sequenceNumber=").append(sequenceNumberRaw());
        }
        else {
            builder.append(", sequenceNumber=").append(sequenceNumber);
        }
        builder.append(", brokerStatus=").append(brokerStatus());
        builder.append(", brokerEligibilityPerMarketOut=").append(brokerEligibilityPerMarketOut());
        builder.append(", brokerName=").append(brokerName());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
