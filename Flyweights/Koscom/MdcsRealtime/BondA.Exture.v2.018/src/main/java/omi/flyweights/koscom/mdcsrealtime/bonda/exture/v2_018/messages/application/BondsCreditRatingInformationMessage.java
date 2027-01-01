package omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_018.messages.application;

import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_018.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_018.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_018.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_018.types.Message;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_018.types.TextView;

/**
 * Represents the BondsCreditRatingInformationMessage message from the BondA protocol.
 *
 * <p>
 * Bonds Credit Rating Information.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BondsCreditRatingInformationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Bonds Credit Rating Information Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 65;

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
     * Where {@link #creditRatingAgencyCodeNo1()} starts, from the message's start.
     */
    public static final int CREDIT_RATING_AGENCY_CODE_NO_1_OFFSET = 28;

    /**
     * Where {@link #creditRatingPerAgencyCodeNo1()} starts, from the message's start.
     */
    public static final int CREDIT_RATING_PER_AGENCY_CODE_NO_1_OFFSET = 32;

    /**
     * Where {@link #sfRatings1()} starts, from the message's start.
     */
    public static final int SF_RATINGS_1_OFFSET = 36;

    /**
     * Where {@link #creditRatingAgencyCodeNo2()} starts, from the message's start.
     */
    public static final int CREDIT_RATING_AGENCY_CODE_NO_2_OFFSET = 37;

    /**
     * Where {@link #creditRatingPerAgencyCodeNo2()} starts, from the message's start.
     */
    public static final int CREDIT_RATING_PER_AGENCY_CODE_NO_2_OFFSET = 41;

    /**
     * Where {@link #sfRatings2()} starts, from the message's start.
     */
    public static final int SF_RATINGS_2_OFFSET = 45;

    /**
     * Where {@link #creditRatingAgencyCodeNo3()} starts, from the message's start.
     */
    public static final int CREDIT_RATING_AGENCY_CODE_NO_3_OFFSET = 46;

    /**
     * Where {@link #creditRatingPerAgencyCodeNo3()} starts, from the message's start.
     */
    public static final int CREDIT_RATING_PER_AGENCY_CODE_NO_3_OFFSET = 50;

    /**
     * Where {@link #sfRatings3()} starts, from the message's start.
     */
    public static final int SF_RATINGS_3_OFFSET = 54;

    /**
     * Where {@link #creditRatingAgencyCodeNo4()} starts, from the message's start.
     */
    public static final int CREDIT_RATING_AGENCY_CODE_NO_4_OFFSET = 55;

    /**
     * Where {@link #creditRatingPerAgencyCodeNo4()} starts, from the message's start.
     */
    public static final int CREDIT_RATING_PER_AGENCY_CODE_NO_4_OFFSET = 59;

    /**
     * Where {@link #sfRatings4()} starts, from the message's start.
     */
    public static final int SF_RATINGS_4_OFFSET = 63;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 64;

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView creditRatingAgencyCodeNo1View = new TextView(4, (byte) ' ', false, true);

    private final TextView creditRatingPerAgencyCodeNo1View = new TextView(4, (byte) ' ', false, true);

    private final TextView creditRatingAgencyCodeNo2View = new TextView(4, (byte) ' ', false, true);

    private final TextView creditRatingPerAgencyCodeNo2View = new TextView(4, (byte) ' ', false, true);

    private final TextView creditRatingAgencyCodeNo3View = new TextView(4, (byte) ' ', false, true);

    private final TextView creditRatingPerAgencyCodeNo3View = new TextView(4, (byte) ' ', false, true);

    private final TextView creditRatingAgencyCodeNo4View = new TextView(4, (byte) ' ', false, true);

    private final TextView creditRatingPerAgencyCodeNo4View = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BondsCreditRatingInformationMessage() {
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
     * Credit Rating Agency_Code no. 1.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView creditRatingAgencyCodeNo1() {
        return creditRatingAgencyCodeNo1View.wrap(buffer, offset + CREDIT_RATING_AGENCY_CODE_NO_1_OFFSET);
    }

    /**
     * Credit Rating Agency_Code no. 1.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long creditRatingAgencyCodeNo1Raw() {
        return (Codec.getIntBE(buffer, offset + CREDIT_RATING_AGENCY_CODE_NO_1_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Credit Rating Per Agency_Code no. 1.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView creditRatingPerAgencyCodeNo1() {
        return creditRatingPerAgencyCodeNo1View.wrap(buffer, offset + CREDIT_RATING_PER_AGENCY_CODE_NO_1_OFFSET);
    }

    /**
     * Credit Rating Per Agency_Code no. 1.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long creditRatingPerAgencyCodeNo1Raw() {
        return (Codec.getIntBE(buffer, offset + CREDIT_RATING_PER_AGENCY_CODE_NO_1_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * SF Ratings 1.
     *
     * @return the character
     */
    public char sfRatings1() {
        return (char) (buffer.getByte(offset + SF_RATINGS_1_OFFSET) & 0xFF);
    }

    /**
     * Credit Rating Agency_Code no. 2.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView creditRatingAgencyCodeNo2() {
        return creditRatingAgencyCodeNo2View.wrap(buffer, offset + CREDIT_RATING_AGENCY_CODE_NO_2_OFFSET);
    }

    /**
     * Credit Rating Agency_Code no. 2.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long creditRatingAgencyCodeNo2Raw() {
        return (Codec.getIntBE(buffer, offset + CREDIT_RATING_AGENCY_CODE_NO_2_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Credit Rating Per Agency_Code no. 2.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView creditRatingPerAgencyCodeNo2() {
        return creditRatingPerAgencyCodeNo2View.wrap(buffer, offset + CREDIT_RATING_PER_AGENCY_CODE_NO_2_OFFSET);
    }

    /**
     * Credit Rating Per Agency_Code no. 2.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long creditRatingPerAgencyCodeNo2Raw() {
        return (Codec.getIntBE(buffer, offset + CREDIT_RATING_PER_AGENCY_CODE_NO_2_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * SF Ratings 2.
     *
     * @return the character
     */
    public char sfRatings2() {
        return (char) (buffer.getByte(offset + SF_RATINGS_2_OFFSET) & 0xFF);
    }

    /**
     * Credit Rating Agency_Code no. 3.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView creditRatingAgencyCodeNo3() {
        return creditRatingAgencyCodeNo3View.wrap(buffer, offset + CREDIT_RATING_AGENCY_CODE_NO_3_OFFSET);
    }

    /**
     * Credit Rating Agency_Code no. 3.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long creditRatingAgencyCodeNo3Raw() {
        return (Codec.getIntBE(buffer, offset + CREDIT_RATING_AGENCY_CODE_NO_3_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Credit Rating Per Agency_Code no. 3.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView creditRatingPerAgencyCodeNo3() {
        return creditRatingPerAgencyCodeNo3View.wrap(buffer, offset + CREDIT_RATING_PER_AGENCY_CODE_NO_3_OFFSET);
    }

    /**
     * Credit Rating Per Agency_Code no. 3.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long creditRatingPerAgencyCodeNo3Raw() {
        return (Codec.getIntBE(buffer, offset + CREDIT_RATING_PER_AGENCY_CODE_NO_3_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * SF Ratings 3.
     *
     * @return the character
     */
    public char sfRatings3() {
        return (char) (buffer.getByte(offset + SF_RATINGS_3_OFFSET) & 0xFF);
    }

    /**
     * Credit Rating Agency_Code no. 4.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView creditRatingAgencyCodeNo4() {
        return creditRatingAgencyCodeNo4View.wrap(buffer, offset + CREDIT_RATING_AGENCY_CODE_NO_4_OFFSET);
    }

    /**
     * Credit Rating Agency_Code no. 4.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long creditRatingAgencyCodeNo4Raw() {
        return (Codec.getIntBE(buffer, offset + CREDIT_RATING_AGENCY_CODE_NO_4_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Credit Rating Per Agency_Code no. 4.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView creditRatingPerAgencyCodeNo4() {
        return creditRatingPerAgencyCodeNo4View.wrap(buffer, offset + CREDIT_RATING_PER_AGENCY_CODE_NO_4_OFFSET);
    }

    /**
     * Credit Rating Per Agency_Code no. 4.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long creditRatingPerAgencyCodeNo4Raw() {
        return (Codec.getIntBE(buffer, offset + CREDIT_RATING_PER_AGENCY_CODE_NO_4_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * SF Ratings 4.
     *
     * @return the character
     */
    public char sfRatings4() {
        return (char) (buffer.getByte(offset + SF_RATINGS_4_OFFSET) & 0xFF);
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
        builder.append(", creditRatingAgencyCodeNo1=").append(creditRatingAgencyCodeNo1());
        builder.append(", creditRatingPerAgencyCodeNo1=").append(creditRatingPerAgencyCodeNo1());
        builder.append(", sfRatings1=").append(sfRatings1());
        builder.append(", creditRatingAgencyCodeNo2=").append(creditRatingAgencyCodeNo2());
        builder.append(", creditRatingPerAgencyCodeNo2=").append(creditRatingPerAgencyCodeNo2());
        builder.append(", sfRatings2=").append(sfRatings2());
        builder.append(", creditRatingAgencyCodeNo3=").append(creditRatingAgencyCodeNo3());
        builder.append(", creditRatingPerAgencyCodeNo3=").append(creditRatingPerAgencyCodeNo3());
        builder.append(", sfRatings3=").append(sfRatings3());
        builder.append(", creditRatingAgencyCodeNo4=").append(creditRatingAgencyCodeNo4());
        builder.append(", creditRatingPerAgencyCodeNo4=").append(creditRatingPerAgencyCodeNo4());
        builder.append(", sfRatings4=").append(sfRatings4());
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
