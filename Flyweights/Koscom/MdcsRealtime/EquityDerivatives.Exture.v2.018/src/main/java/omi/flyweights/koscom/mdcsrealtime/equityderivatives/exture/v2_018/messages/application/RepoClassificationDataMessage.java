package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_018.messages.application;

import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_018.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_018.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_018.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_018.types.Message;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_018.types.TextView;

/**
 * Represents the RepoClassificationDataMessage message from the EquityDerivatives protocol.
 *
 * <p>
 * REPO Classification Data.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RepoClassificationDataMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Repo Classification Data Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 39;

    /**
     * Where {@link #messageSequenceNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #businessDate()} starts, from the message's start.
     */
    public static final int BUSINESS_DATE_OFFSET = 8;

    /**
     * Where {@link #repoClassificationCode()} starts, from the message's start.
     */
    public static final int REPO_CLASSIFICATION_CODE_OFFSET = 16;

    /**
     * Where {@link #repoClassificationName()} starts, from the message's start.
     */
    public static final int REPO_CLASSIFICATION_NAME_OFFSET = 18;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 38;

    private final TextView repoClassificationCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView repoClassificationNameView = new TextView(20, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RepoClassificationDataMessage() {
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
     * Business Date.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long businessDate() {
        return Codec.getClock(buffer, offset + BUSINESS_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * REPO Classification Code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView repoClassificationCode() {
        return repoClassificationCodeView.wrap(buffer, offset + REPO_CLASSIFICATION_CODE_OFFSET);
    }

    /**
     * REPO Classification Code.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long repoClassificationCodeRaw() {
        return (Codec.getShortBE(buffer, offset + REPO_CLASSIFICATION_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * REPO Classification Name.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView repoClassificationName() {
        return repoClassificationNameView.wrap(buffer, offset + REPO_CLASSIFICATION_NAME_OFFSET);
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
        builder.append(", businessDate=");
        Codec.appendText(builder, buffer, offset + BUSINESS_DATE_OFFSET, 8);
        builder.append(", repoClassificationCode=").append(repoClassificationCode());
        builder.append(", repoClassificationName=").append(repoClassificationName());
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
