package omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_020.messages.application;

import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_020.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_020.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_020.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_020.types.Message;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_020.types.TextView;

/**
 * Represents the CommodityFuturesSpotSettlementReferenceMessage message from the NightDerivatives protocol.
 *
 * <p>
 * Commodity Futures Spot Market Info Settlement Reference.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CommodityFuturesSpotSettlementReferenceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Commodity Futures Spot Settlement Reference Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 55;

    /**
     * Where {@link #bisAnnouncementDate()} starts, from the message's start.
     */
    public static final int BIS_ANNOUNCEMENT_DATE_OFFSET = 0;

    /**
     * Where {@link #bisAnnouncementTime()} starts, from the message's start.
     */
    public static final int BIS_ANNOUNCEMENT_TIME_OFFSET = 8;

    /**
     * Where {@link #underlyingAssetId()} starts, from the message's start.
     */
    public static final int UNDERLYING_ASSET_ID_OFFSET = 14;

    /**
     * Where {@link #bisYieldRatio()} starts, from the message's start.
     */
    public static final int BIS_YIELD_RATIO_OFFSET = 17;

    /**
     * The decimal places of {@link #bisYieldRatio()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int BIS_YIELD_RATIO_DECIMALS = 5;

    /**
     * Where {@link #isinOfBaseIssueForPayment()} starts, from the message's start.
     */
    public static final int ISIN_OF_BASE_ISSUE_FOR_PAYMENT_OFFSET = 26;

    /**
     * Where {@link #ktbIsin()} starts, from the message's start.
     */
    public static final int KTB_ISIN_OFFSET = 38;

    /**
     * Where {@link #bisTimeOfInputtingYieldRate()} starts, from the message's start.
     */
    public static final int BIS_TIME_OF_INPUTTING_YIELD_RATE_OFFSET = 50;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 54;

    private final TextView underlyingAssetIdView = new TextView(3, (byte) ' ', false, true);

    private final TextView isinOfBaseIssueForPaymentView = new TextView(12, (byte) ' ', false, true);

    private final TextView ktbIsinView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CommodityFuturesSpotSettlementReferenceMessage() {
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
     * BIS_Announcement Date.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long bisAnnouncementDate() {
        return Codec.getClock(buffer, offset + BIS_ANNOUNCEMENT_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * BIS_Announcement Time (HHMMSS).
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long bisAnnouncementTime() {
        return Codec.getClock(buffer, offset + BIS_ANNOUNCEMENT_TIME_OFFSET, 6, "hhiiss");
    }

    /**
     * Underlying Asset ID of Derivatives.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingAssetId() {
        return underlyingAssetIdView.wrap(buffer, offset + UNDERLYING_ASSET_ID_OFFSET);
    }

    /**
     * Underlying Asset ID of Derivatives.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long underlyingAssetIdRaw() {
        return Codec.getUnsigned3BE(buffer, offset + UNDERLYING_ASSET_ID_OFFSET);
    }

    /**
     * BIS_Yield Ratio.
     *
     * @return the raw integer, the value times ten to the power of BIS_YIELD_RATIO_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long bisYieldRatio() {
        return Codec.getTextDecimal(buffer, offset + BIS_YIELD_RATIO_OFFSET, 9, 5, true);
    }

    /**
     * ISIN of Base Issue for Payment.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isinOfBaseIssueForPayment() {
        return isinOfBaseIssueForPaymentView.wrap(buffer, offset + ISIN_OF_BASE_ISSUE_FOR_PAYMENT_OFFSET);
    }

    /**
     * KTB_ISIN.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ktbIsin() {
        return ktbIsinView.wrap(buffer, offset + KTB_ISIN_OFFSET);
    }

    /**
     * BIS_Time of Inputting Yield Rate (HHMM or HH" ").
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long bisTimeOfInputtingYieldRate() {
        return Codec.getClock(buffer, offset + BIS_TIME_OF_INPUTTING_YIELD_RATE_OFFSET, 4, "hhii");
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
        builder.append("bisAnnouncementDate=");
        Codec.appendText(builder, buffer, offset + BIS_ANNOUNCEMENT_DATE_OFFSET, 8);
        builder.append(", bisAnnouncementTime=");
        Codec.appendText(builder, buffer, offset + BIS_ANNOUNCEMENT_TIME_OFFSET, 6);
        builder.append(", underlyingAssetId=").append(underlyingAssetId());
        builder.append(", bisYieldRatio=");
        Codec.appendText(builder, buffer, offset + BIS_YIELD_RATIO_OFFSET, 9);
        builder.append(", isinOfBaseIssueForPayment=").append(isinOfBaseIssueForPayment());
        builder.append(", ktbIsin=").append(ktbIsin());
        builder.append(", bisTimeOfInputtingYieldRate=");
        Codec.appendText(builder, buffer, offset + BIS_TIME_OF_INPUTTING_YIELD_RATE_OFFSET, 4);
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
