package omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.types.TextView;

/**
 * Represents the BondsIsinInformationTextMessage message from the BondA protocol.
 *
 * <p>
 * Bonds ISIN Information TEXT (IFMSRID0040) — Bonds A. Free-form text fields: issue name, conditions, ELS conditions.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BondsIsinInformationTextMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Bonds Isin Information Text Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 649;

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
     * Where {@link #issueNameLong()} starts, from the message's start.
     */
    public static final int ISSUE_NAME_LONG_OFFSET = 28;

    /**
     * Where {@link #englishIssueName()} starts, from the message's start.
     */
    public static final int ENGLISH_ISSUE_NAME_OFFSET = 108;

    /**
     * Where {@link #unusualIssuanceCondition()} starts, from the message's start.
     */
    public static final int UNUSUAL_ISSUANCE_CONDITION_OFFSET = 188;

    /**
     * Where {@link #reasonForExercisingACall()} starts, from the message's start.
     */
    public static final int REASON_FOR_EXERCISING_A_CALL_OFFSET = 248;

    /**
     * Where {@link #reasonForExercisingAPut()} starts, from the message's start.
     */
    public static final int REASON_FOR_EXERCISING_A_PUT_OFFSET = 298;

    /**
     * Where {@link #contentsOfUnderlyingAsset()} starts, from the message's start.
     */
    public static final int CONTENTS_OF_UNDERLYING_ASSET_OFFSET = 348;

    /**
     * Where {@link #elsCondition1()} starts, from the message's start.
     */
    public static final int ELS_CONDITION_1_OFFSET = 448;

    /**
     * Where {@link #elsCondition2()} starts, from the message's start.
     */
    public static final int ELS_CONDITION_2_OFFSET = 548;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 648;

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView issueNameLongView = new TextView(80, (byte) ' ', false, true);

    private final TextView englishIssueNameView = new TextView(80, (byte) ' ', false, true);

    private final TextView unusualIssuanceConditionView = new TextView(60, (byte) ' ', false, true);

    private final TextView reasonForExercisingACallView = new TextView(50, (byte) ' ', false, true);

    private final TextView reasonForExercisingAPutView = new TextView(50, (byte) ' ', false, true);

    private final TextView contentsOfUnderlyingAssetView = new TextView(100, (byte) ' ', false, true);

    private final TextView elsCondition1View = new TextView(100, (byte) ' ', false, true);

    private final TextView elsCondition2View = new TextView(100, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BondsIsinInformationTextMessage() {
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
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long messageSequenceNumber() {
        return Codec.getDigits(buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
    }

    /**
     * ISIN Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isinCode() {
        return isinCodeView.wrap(buffer, offset + ISIN_CODE_OFFSET);
    }

    /**
     * Transmission Date
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long transmissionDate() {
        return Codec.getClock(buffer, offset + TRANSMISSION_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Issue Name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issueNameLong() {
        return issueNameLongView.wrap(buffer, offset + ISSUE_NAME_LONG_OFFSET);
    }

    /**
     * English Issue Name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView englishIssueName() {
        return englishIssueNameView.wrap(buffer, offset + ENGLISH_ISSUE_NAME_OFFSET);
    }

    /**
     * Unusual Issuance Condition
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView unusualIssuanceCondition() {
        return unusualIssuanceConditionView.wrap(buffer, offset + UNUSUAL_ISSUANCE_CONDITION_OFFSET);
    }

    /**
     * Reason for Exercising a Call
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reasonForExercisingACall() {
        return reasonForExercisingACallView.wrap(buffer, offset + REASON_FOR_EXERCISING_A_CALL_OFFSET);
    }

    /**
     * Reason for Exercising a Put
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reasonForExercisingAPut() {
        return reasonForExercisingAPutView.wrap(buffer, offset + REASON_FOR_EXERCISING_A_PUT_OFFSET);
    }

    /**
     * Contents of Underlying Asset
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contentsOfUnderlyingAsset() {
        return contentsOfUnderlyingAssetView.wrap(buffer, offset + CONTENTS_OF_UNDERLYING_ASSET_OFFSET);
    }

    /**
     * ELS Condition 1
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView elsCondition1() {
        return elsCondition1View.wrap(buffer, offset + ELS_CONDITION_1_OFFSET);
    }

    /**
     * ELS Condition 2
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView elsCondition2() {
        return elsCondition2View.wrap(buffer, offset + ELS_CONDITION_2_OFFSET);
    }

    /**
     * A keyword indicating the end of a message. (%HFF)
     *
     * @return the value, or null when the protocol declares none for {@link #endKeywordRaw()}
     */
    public EndKeyword endKeyword() {
        return EndKeyword.get(endKeywordRaw());
    }

    /**
     * A keyword indicating the end of a message. (%HFF)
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
        builder.append(", issueNameLong=").append(issueNameLong());
        builder.append(", englishIssueName=").append(englishIssueName());
        builder.append(", unusualIssuanceCondition=").append(unusualIssuanceCondition());
        builder.append(", reasonForExercisingACall=").append(reasonForExercisingACall());
        builder.append(", reasonForExercisingAPut=").append(reasonForExercisingAPut());
        builder.append(", contentsOfUnderlyingAsset=").append(contentsOfUnderlyingAsset());
        builder.append(", elsCondition1=").append(elsCondition1());
        builder.append(", elsCondition2=").append(elsCondition2());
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
