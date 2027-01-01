package omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_021.enums.BuyInTypeCode;
import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_021.types.TextView;

/**
 * Represents the SecuritiesBuyInVolumeMessage message from the ReferenceInfoInvestorActivities protocol.
 *
 * <p>
 * Buy-in Volume reference.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecuritiesBuyInVolumeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Securities Buy In Volume Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 47;

    /**
     * Where {@link #messageSequenceNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 8;

    /**
     * Where {@link #transmissionDate()} starts, from the message's start.
     */
    public static final int TRANSMISSION_DATE_OFFSET = 20;

    /**
     * Where {@link #buyInTypeCode()} starts, from the message's start.
     */
    public static final int BUY_IN_TYPE_CODE_OFFSET = 28;

    /**
     * Where {@link #securityGroupId()} starts, from the message's start.
     */
    public static final int SECURITY_GROUP_ID_OFFSET = 29;

    /**
     * Where {@link #buyInVolume()} starts, from the message's start.
     */
    public static final int BUY_IN_VOLUME_OFFSET = 31;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 46;

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView securityGroupIdView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecuritiesBuyInVolumeMessage() {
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
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long messageSequenceNumber() {
        return Codec.getDigits(buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
    }

    /**
     * ISIN Code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isinCode() {
        return isinCodeView.wrap(buffer, offset + ISIN_CODE_OFFSET);
    }

    /**
     * Transmission Date.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long transmissionDate() {
        return Codec.getClock(buffer, offset + TRANSMISSION_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Buy-in Type Code 1: Regular Buy-in 2: Same day Buy-in.
     *
     * @return the value, or null when the protocol declares none for {@link #buyInTypeCodeRaw()}
     */
    public BuyInTypeCode buyInTypeCode() {
        return BuyInTypeCode.get(buyInTypeCodeRaw());
    }

    /**
     * Buy-in Type Code 1: Regular Buy-in 2: Same day Buy-in.
     *
     * @return the value as it was sent
     */
    public char buyInTypeCodeRaw() {
        return (char) (buffer.getByte(offset + BUY_IN_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Security Group ID (Equities, Investment firms, ETF, ELW, Futures, Options etc.).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityGroupId() {
        return securityGroupIdView.wrap(buffer, offset + SECURITY_GROUP_ID_OFFSET);
    }

    /**
     * Security Group ID (Equities, Investment firms, ETF, ELW, Futures, Options etc.).
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityGroupIdRaw() {
        return (Codec.getShortBE(buffer, offset + SECURITY_GROUP_ID_OFFSET) & 0xFFFFL);
    }

    /**
     * Buy-in Volume.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long buyInVolume() {
        return Codec.getDigits(buffer, offset + BUY_IN_VOLUME_OFFSET, 15);
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the value, or null when the protocol declares none for {@link #endKeywordRaw()}
     */
    public EndKeyword endKeyword() {
        return EndKeyword.get(endKeywordRaw());
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the value as it was sent
     */
    public short endKeywordRaw() {
        return (short) (buffer.getByte(offset + END_KEYWORD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("messageSequenceNumber=");
        Codec.appendText(builder, buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
        builder.append(", isinCode=").append(isinCode());
        builder.append(", transmissionDate=");
        Codec.appendText(builder, buffer, offset + TRANSMISSION_DATE_OFFSET, 8);
        BuyInTypeCode buyInTypeCode = buyInTypeCode();
        if (buyInTypeCode == null) {
            builder.append(", buyInTypeCode=").append(buyInTypeCodeRaw());
        }
        else {
            builder.append(", buyInTypeCode=").append(buyInTypeCode.name());
        }
        builder.append(", securityGroupId=").append(securityGroupId());
        builder.append(", buyInVolume=");
        Codec.appendText(builder, buffer, offset + BUY_IN_VOLUME_OFFSET, 15);
        EndKeyword endKeyword = endKeyword();
        if (endKeyword == null) {
            builder.append(", endKeyword=").append(endKeywordRaw());
        }
        else {
            builder.append(", endKeyword=").append(endKeyword.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
