package omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.messages.application;

import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Message;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.TextView;

/**
 * Represents the EtnIivMessage message from the Koscom protocol.
 *
 * <p>
 * ETN intraday indicative value. Previous-day and during-market/final iIV per ETN.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EtnIivMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Etn Iiv Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 65;

    /**
     * Where {@link #isin()} starts, from the message's start.
     */
    public static final int ISIN_OFFSET = 0;

    /**
     * Where {@link #hours()} starts, from the message's start.
     */
    public static final int HOURS_OFFSET = 12;

    /**
     * Where {@link #previousDaysIv()} starts, from the message's start.
     */
    public static final int PREVIOUS_DAYS_IV_OFFSET = 18;

    /**
     * The decimal places of {@link #previousDaysIv()}: its raw integer is the value times ten to this power.
     */
    public static final int PREVIOUS_DAYS_IV_DECIMALS = 2;

    /**
     * Where {@link #duringMarketHoursFinalIv()} starts, from the message's start.
     */
    public static final int DURING_MARKET_HOURS_FINAL_IV_OFFSET = 27;

    /**
     * The decimal places of {@link #duringMarketHoursFinalIv()}: its raw integer is the value times ten to this power.
     */
    public static final int DURING_MARKET_HOURS_FINAL_IV_DECIMALS = 2;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 64;

    private final TextView isinView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EtnIivMessage() {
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
     * Standard Code(ISIN) ISIN ← ETN Symbol Code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isin() {
        return isinView.wrap(buffer, offset + ISIN_OFFSET);
    }

    /**
     * HHMMSS:During Market hours JUNJJJ:Market Closure.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long hours() {
        return Codec.getClock(buffer, offset + HOURS_OFFSET, 6, "hhiiss");
    }

    /**
     * 9(7)V9(2).
     *
     * @return the raw integer, the value times ten to the power of PREVIOUS_DAYS_IV_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long previousDaysIv() {
        return Codec.getTextDecimal(buffer, offset + PREVIOUS_DAYS_IV_OFFSET, 9, 2, false);
    }

    /**
     * 9(7)V9(2).
     *
     * @return the raw integer, the value times ten to the power of DURING_MARKET_HOURS_FINAL_IV_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long duringMarketHoursFinalIv() {
        return Codec.getTextDecimal(buffer, offset + DURING_MARKET_HOURS_FINAL_IV_OFFSET, 9, 2, false);
    }

    /**
     * End of text sentinel (0xFF). Workbook field name: 정보분배메세지종료키워드.
     *
     * @return the value, or null when the protocol declares none for {@link #endKeywordRaw()}
     */
    public EndKeyword endKeyword() {
        return EndKeyword.get(endKeywordRaw());
    }

    /**
     * End of text sentinel (0xFF). Workbook field name: 정보분배메세지종료키워드.
     *
     * @return the value as it was sent
     */
    public short endKeywordRaw() {
        return (short) (buffer.getByte(offset + END_KEYWORD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("isin=").append(isin());
        builder.append(", hours=");
        Codec.appendText(builder, buffer, offset + HOURS_OFFSET, 6);
        builder.append(", previousDaysIv=");
        Codec.appendText(builder, buffer, offset + PREVIOUS_DAYS_IV_OFFSET, 9);
        builder.append(", duringMarketHoursFinalIv=");
        Codec.appendText(builder, buffer, offset + DURING_MARKET_HOURS_FINAL_IV_OFFSET, 9);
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
