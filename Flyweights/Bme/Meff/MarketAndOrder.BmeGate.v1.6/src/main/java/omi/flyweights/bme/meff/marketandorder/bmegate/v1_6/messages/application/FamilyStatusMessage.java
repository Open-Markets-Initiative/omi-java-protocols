package omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.messages.application;

import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.NonAvailabilityReason;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.enums.SecurityTradingStatus;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.types.Codec;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.types.Flyweight;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.types.Message;
import omi.flyweights.bme.meff.marketandorder.bmegate.v1_6.types.TextView;

/**
 * Represents the FamilyStatusMessage message from the MarketAndOrder protocol.
 *
 * <p>
 * Message sent by the server in the Derivatives environment to inform about the status a Family of products
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FamilyStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Family Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 21;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #securityGroup()} starts, from the message's start.
     */
    public static final int SECURITY_GROUP_OFFSET = 4;

    /**
     * Where {@link #familyCode()} starts, from the message's start.
     */
    public static final int FAMILY_CODE_OFFSET = 6;

    /**
     * Where {@link #transactionDateAndTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_DATE_AND_TIME_OFFSET = 11;

    /**
     * Where {@link #securityTradingStatus()} starts, from the message's start.
     */
    public static final int SECURITY_TRADING_STATUS_OFFSET = 19;

    /**
     * Where {@link #nonAvailabilityReason()} starts, from the message's start.
     */
    public static final int NON_AVAILABILITY_REASON_OFFSET = 20;

    private final TextView securityGroupView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView familyCodeView = new TextView(5, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FamilyStatusMessage() {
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
     * Underlying code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityGroup() {
        return securityGroupView.wrap(buffer, offset + SECURITY_GROUP_OFFSET);
    }

    /**
     * Underlying code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityGroupRaw() {
        return (Codec.getShortBE(buffer, offset + SECURITY_GROUP_OFFSET) & 0xFFFFL);
    }

    /**
     * Family of instruments code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView familyCode() {
        return familyCodeView.wrap(buffer, offset + FAMILY_CODE_OFFSET);
    }

    /**
     * Family of instruments code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long familyCodeRaw() {
        return Codec.getUnsigned5BE(buffer, offset + FAMILY_CODE_OFFSET);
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
     * Security Trading Status
     *
     * @return the value, or null when the protocol declares none for {@link #securityTradingStatusRaw()}
     */
    public SecurityTradingStatus securityTradingStatus() {
        return SecurityTradingStatus.get(securityTradingStatusRaw());
    }

    /**
     * Security Trading Status
     *
     * @return the value as it was sent
     */
    public short securityTradingStatusRaw() {
        return (short) (buffer.getByte(offset + SECURITY_TRADING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Reason security halted
     *
     * @return the value, or null when the protocol declares none for {@link #nonAvailabilityReasonRaw()}
     */
    public NonAvailabilityReason nonAvailabilityReason() {
        return NonAvailabilityReason.get(nonAvailabilityReasonRaw());
    }

    /**
     * Reason security halted
     *
     * @return the value as it was sent
     */
    public short nonAvailabilityReasonRaw() {
        return (short) (buffer.getByte(offset + NON_AVAILABILITY_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequenceNumber=").append(sequenceNumber());
        builder.append(", securityGroup=").append(securityGroup());
        builder.append(", familyCode=").append(familyCode());
        builder.append(", transactionDateAndTime=").append(transactionDateAndTime());
        SecurityTradingStatus securityTradingStatus = securityTradingStatus();
        if (securityTradingStatus == null) {
            builder.append(", securityTradingStatus=").append(securityTradingStatusRaw());
        }
        else {
            builder.append(", securityTradingStatus=").append(securityTradingStatus.name());
        }
        NonAvailabilityReason nonAvailabilityReason = nonAvailabilityReason();
        if (nonAvailabilityReason == null) {
            builder.append(", nonAvailabilityReason=").append(nonAvailabilityReasonRaw());
        }
        else {
            builder.append(", nonAvailabilityReason=").append(nonAvailabilityReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
