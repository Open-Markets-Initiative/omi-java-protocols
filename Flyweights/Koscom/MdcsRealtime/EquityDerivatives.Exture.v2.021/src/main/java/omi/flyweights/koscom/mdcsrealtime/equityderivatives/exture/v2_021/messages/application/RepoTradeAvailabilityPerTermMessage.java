package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.TextView;

/**
 * Represents the RepoTradeAvailabilityPerTermMessage message from the EquityDerivatives protocol.
 *
 * <p>
 * REPO Trade Availability per Term.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RepoTradeAvailabilityPerTermMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Repo Trade Availability Per Term Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 54;

    /**
     * Where {@link #messageSequenceNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 8;

    /**
     * Where {@link #numberOfRepoTradePeriods()} starts, from the message's start.
     */
    public static final int NUMBER_OF_REPO_TRADE_PERIODS_OFFSET = 20;

    /**
     * Where {@link #repoTradePeriod1()} starts, from the message's start.
     */
    public static final int REPO_TRADE_PERIOD_1_OFFSET = 23;

    /**
     * Where {@link #repoTradePeriod2()} starts, from the message's start.
     */
    public static final int REPO_TRADE_PERIOD_2_OFFSET = 26;

    /**
     * Where {@link #repoTradePeriod3()} starts, from the message's start.
     */
    public static final int REPO_TRADE_PERIOD_3_OFFSET = 29;

    /**
     * Where {@link #repoTradePeriod4()} starts, from the message's start.
     */
    public static final int REPO_TRADE_PERIOD_4_OFFSET = 32;

    /**
     * Where {@link #repoTradePeriod5()} starts, from the message's start.
     */
    public static final int REPO_TRADE_PERIOD_5_OFFSET = 35;

    /**
     * Where {@link #repoTradePeriod6()} starts, from the message's start.
     */
    public static final int REPO_TRADE_PERIOD_6_OFFSET = 38;

    /**
     * Where {@link #repoTradePeriod7()} starts, from the message's start.
     */
    public static final int REPO_TRADE_PERIOD_7_OFFSET = 41;

    /**
     * Where {@link #repoTradePeriod8()} starts, from the message's start.
     */
    public static final int REPO_TRADE_PERIOD_8_OFFSET = 44;

    /**
     * Where {@link #repoTradePeriod9()} starts, from the message's start.
     */
    public static final int REPO_TRADE_PERIOD_9_OFFSET = 47;

    /**
     * Where {@link #repoTradePeriod10()} starts, from the message's start.
     */
    public static final int REPO_TRADE_PERIOD_10_OFFSET = 50;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 53;

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RepoTradeAvailabilityPerTermMessage() {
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
     * Acutal number of Repo trade periods in Spec.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfRepoTradePeriods() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_REPO_TRADE_PERIODS_OFFSET, 3);
    }

    /**
     * Duration of Term Repo (such as 1 day, 3 days, 5 days, 7 days).
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long repoTradePeriod1() {
        return Codec.getDigits(buffer, offset + REPO_TRADE_PERIOD_1_OFFSET, 3);
    }

    /**
     * Duration of Term Repo (such as 1 day, 3 days, 5 days, 7 days).
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long repoTradePeriod2() {
        return Codec.getDigits(buffer, offset + REPO_TRADE_PERIOD_2_OFFSET, 3);
    }

    /**
     * Duration of Term Repo (such as 1 day, 3 days, 5 days, 7 days).
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long repoTradePeriod3() {
        return Codec.getDigits(buffer, offset + REPO_TRADE_PERIOD_3_OFFSET, 3);
    }

    /**
     * Duration of Term Repo (such as 1 day, 3 days, 5 days, 7 days).
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long repoTradePeriod4() {
        return Codec.getDigits(buffer, offset + REPO_TRADE_PERIOD_4_OFFSET, 3);
    }

    /**
     * Duration of Term Repo (such as 1 day, 3 days, 5 days, 7 days).
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long repoTradePeriod5() {
        return Codec.getDigits(buffer, offset + REPO_TRADE_PERIOD_5_OFFSET, 3);
    }

    /**
     * Duration of Term Repo (such as 1 day, 3 days, 5 days, 7 days).
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long repoTradePeriod6() {
        return Codec.getDigits(buffer, offset + REPO_TRADE_PERIOD_6_OFFSET, 3);
    }

    /**
     * Duration of Term Repo (such as 1 day, 3 days, 5 days, 7 days).
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long repoTradePeriod7() {
        return Codec.getDigits(buffer, offset + REPO_TRADE_PERIOD_7_OFFSET, 3);
    }

    /**
     * Duration of Term Repo (such as 1 day, 3 days, 5 days, 7 days).
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long repoTradePeriod8() {
        return Codec.getDigits(buffer, offset + REPO_TRADE_PERIOD_8_OFFSET, 3);
    }

    /**
     * Duration of Term Repo (such as 1 day, 3 days, 5 days, 7 days).
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long repoTradePeriod9() {
        return Codec.getDigits(buffer, offset + REPO_TRADE_PERIOD_9_OFFSET, 3);
    }

    /**
     * Duration of Term Repo (such as 1 day, 3 days, 5 days, 7 days).
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long repoTradePeriod10() {
        return Codec.getDigits(buffer, offset + REPO_TRADE_PERIOD_10_OFFSET, 3);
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
        builder.append(", numberOfRepoTradePeriods=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_REPO_TRADE_PERIODS_OFFSET, 3);
        builder.append(", repoTradePeriod1=");
        Codec.appendText(builder, buffer, offset + REPO_TRADE_PERIOD_1_OFFSET, 3);
        builder.append(", repoTradePeriod2=");
        Codec.appendText(builder, buffer, offset + REPO_TRADE_PERIOD_2_OFFSET, 3);
        builder.append(", repoTradePeriod3=");
        Codec.appendText(builder, buffer, offset + REPO_TRADE_PERIOD_3_OFFSET, 3);
        builder.append(", repoTradePeriod4=");
        Codec.appendText(builder, buffer, offset + REPO_TRADE_PERIOD_4_OFFSET, 3);
        builder.append(", repoTradePeriod5=");
        Codec.appendText(builder, buffer, offset + REPO_TRADE_PERIOD_5_OFFSET, 3);
        builder.append(", repoTradePeriod6=");
        Codec.appendText(builder, buffer, offset + REPO_TRADE_PERIOD_6_OFFSET, 3);
        builder.append(", repoTradePeriod7=");
        Codec.appendText(builder, buffer, offset + REPO_TRADE_PERIOD_7_OFFSET, 3);
        builder.append(", repoTradePeriod8=");
        Codec.appendText(builder, buffer, offset + REPO_TRADE_PERIOD_8_OFFSET, 3);
        builder.append(", repoTradePeriod9=");
        Codec.appendText(builder, buffer, offset + REPO_TRADE_PERIOD_9_OFFSET, 3);
        builder.append(", repoTradePeriod10=");
        Codec.appendText(builder, buffer, offset + REPO_TRADE_PERIOD_10_OFFSET, 3);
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
