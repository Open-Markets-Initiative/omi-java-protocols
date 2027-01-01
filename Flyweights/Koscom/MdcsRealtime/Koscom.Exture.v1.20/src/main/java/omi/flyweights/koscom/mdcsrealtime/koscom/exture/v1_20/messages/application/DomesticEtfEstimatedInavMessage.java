package omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.messages.application;

import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Message;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.TextView;

/**
 * Represents the DomesticEtfEstimatedInavMessage message from the Koscom protocol.
 *
 * <p>
 * Domestic ETF Estimated iNAV. Carries previous-day and during-market/final estimated NAV.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DomesticEtfEstimatedInavMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Domestic Etf Estimated Inav Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 45;

    /**
     * Where {@link #isin()} starts, from the message's start.
     */
    public static final int ISIN_OFFSET = 0;

    /**
     * Where {@link #time()} starts, from the message's start.
     */
    public static final int TIME_OFFSET = 12;

    /**
     * Where {@link #previousNav()} starts, from the message's start.
     */
    public static final int PREVIOUS_NAV_OFFSET = 18;

    /**
     * The decimal places of {@link #previousNav()}: its raw integer is the value times ten to this power.
     */
    public static final int PREVIOUS_NAV_DECIMALS = 2;

    /**
     * Where {@link #duringMarketfinalMarketNav()} starts, from the message's start.
     */
    public static final int DURING_MARKETFINAL_MARKET_NAV_OFFSET = 27;

    /**
     * The decimal places of {@link #duringMarketfinalMarketNav()}: its raw integer is the value times ten to this power.
     */
    public static final int DURING_MARKETFINAL_MARKET_NAV_DECIMALS = 2;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 44;

    private final TextView isinView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DomesticEtfEstimatedInavMessage() {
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
     * During market: HHMMSS (Time:min:Sec) 090000 ~ Market Closing: JUNJJJ.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long time() {
        return Codec.getClock(buffer, offset + TIME_OFFSET, 6, "hhiiss");
    }

    /**
     * 9(7)V9(2) Information Category 03S: Fund unit, 05S: TU unit.
     *
     * @return the raw integer, the value times ten to the power of PREVIOUS_NAV_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long previousNav() {
        return Codec.getTextDecimal(buffer, offset + PREVIOUS_NAV_OFFSET, 9, 2, false);
    }

    /**
     * 9(7)V9(2) Information Category 03S: Fund unit, 05S: TU unit.
     *
     * @return the raw integer, the value times ten to the power of DURING_MARKETFINAL_MARKET_NAV_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long duringMarketfinalMarketNav() {
        return Codec.getTextDecimal(buffer, offset + DURING_MARKETFINAL_MARKET_NAV_OFFSET, 9, 2, false);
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
        builder.append(", time=");
        Codec.appendText(builder, buffer, offset + TIME_OFFSET, 6);
        builder.append(", previousNav=");
        Codec.appendText(builder, buffer, offset + PREVIOUS_NAV_OFFSET, 9);
        builder.append(", duringMarketfinalMarketNav=");
        Codec.appendText(builder, buffer, offset + DURING_MARKETFINAL_MARKET_NAV_OFFSET, 9);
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
