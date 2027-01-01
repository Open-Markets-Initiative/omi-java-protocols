package omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_021.enums.IndexConstituent;
import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.referenceinfoinvestoractivities.exture.v2_021.types.TextView;

/**
 * Represents the BondKtbIndexTermStructureMessage message from the ReferenceInfoInvestorActivities protocol.
 *
 * <p>
 * Bond KTB Index TermStructure. One record per ISIN constituent of a KTB Index showing its basis price, clean price, YTM, and the Index Constituent flag.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BondKtbIndexTermStructureMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Bond Ktb Index Term Structure Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 61;

    /**
     * Where {@link #bondIndexId()} starts, from the message's start.
     */
    public static final int BOND_INDEX_ID_OFFSET = 0;

    /**
     * Where {@link #baseDate()} starts, from the message's start.
     */
    public static final int BASE_DATE_OFFSET = 6;

    /**
     * Where {@link #baseTime()} starts, from the message's start.
     */
    public static final int BASE_TIME_OFFSET = 14;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 20;

    /**
     * Where {@link #basisPrice()} starts, from the message's start.
     */
    public static final int BASIS_PRICE_OFFSET = 32;

    /**
     * The decimal places of {@link #basisPrice()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int BASIS_PRICE_DECIMALS = 2;

    /**
     * Where {@link #cleanPrice()} starts, from the message's start.
     */
    public static final int CLEAN_PRICE_OFFSET = 42;

    /**
     * The decimal places of {@link #cleanPrice()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int CLEAN_PRICE_DECIMALS = 2;

    /**
     * Where {@link #averageYtm()} starts, from the message's start.
     */
    public static final int AVERAGE_YTM_OFFSET = 52;

    /**
     * The decimal places of {@link #averageYtm()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int AVERAGE_YTM_DECIMALS = 3;

    /**
     * Where {@link #indexConstituent()} starts, from the message's start.
     */
    public static final int INDEX_CONSTITUENT_OFFSET = 59;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 60;

    private final TextView bondIndexIdView = new TextView(6, (byte) ' ', false, true);

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BondKtbIndexTermStructureMessage() {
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
     * Bond index identifier. Examples: BGG01T (KTB Index), BGG03T (KTB 10Y Index).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bondIndexId() {
        return bondIndexIdView.wrap(buffer, offset + BOND_INDEX_ID_OFFSET);
    }

    /**
     * Bond index identifier. Examples: BGG01T (KTB Index), BGG03T (KTB 10Y Index).
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long bondIndexIdRaw() {
        return Codec.getUnsigned6BE(buffer, offset + BOND_INDEX_ID_OFFSET);
    }

    /**
     * Base date for the index calculation in YYYYMMDD format.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long baseDate() {
        return Codec.getClock(buffer, offset + BASE_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Base time for the index calculation in HHMMSS format.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long baseTime() {
        return Codec.getClock(buffer, offset + BASE_TIME_OFFSET, 6, "hhiiss");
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
     * Basis price of the constituent (10 ASCII digits with 2 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of BASIS_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long basisPrice() {
        return Codec.getTextDecimal(buffer, offset + BASIS_PRICE_OFFSET, 10, 2, true);
    }

    /**
     * Clean price of the constituent (10 ASCII digits with 2 implied decimal places).
     *
     * @return the raw integer, the value times ten to the power of CLEAN_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long cleanPrice() {
        return Codec.getTextDecimal(buffer, offset + CLEAN_PRICE_OFFSET, 10, 2, true);
    }

    /**
     * Average yield to maturity (7 ASCII digits with 3 implied decimal places). Unit: percent.
     *
     * @return the raw integer, the value times ten to the power of AVERAGE_YTM_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long averageYtm() {
        return Codec.getTextDecimal(buffer, offset + AVERAGE_YTM_OFFSET, 7, 3, true);
    }

    /**
     * Flag identifying whether the security is included in the index. '0' securities are included in the ETF but not in the Index; '1' securities are included in the Index.
     *
     * @return the value, or null when the protocol declares none for {@link #indexConstituentRaw()}
     */
    public IndexConstituent indexConstituent() {
        return IndexConstituent.get(indexConstituentRaw());
    }

    /**
     * Flag identifying whether the security is included in the index. '0' securities are included in the ETF but not in the Index; '1' securities are included in the Index.
     *
     * @return the value as it was sent
     */
    public char indexConstituentRaw() {
        return (char) (buffer.getByte(offset + INDEX_CONSTITUENT_OFFSET) & 0xFF);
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
        builder.append("bondIndexId=").append(bondIndexId());
        builder.append(", baseDate=");
        Codec.appendText(builder, buffer, offset + BASE_DATE_OFFSET, 8);
        builder.append(", baseTime=");
        Codec.appendText(builder, buffer, offset + BASE_TIME_OFFSET, 6);
        builder.append(", isinCode=").append(isinCode());
        builder.append(", basisPrice=");
        Codec.appendText(builder, buffer, offset + BASIS_PRICE_OFFSET, 10);
        builder.append(", cleanPrice=");
        Codec.appendText(builder, buffer, offset + CLEAN_PRICE_OFFSET, 10);
        builder.append(", averageYtm=");
        Codec.appendText(builder, buffer, offset + AVERAGE_YTM_OFFSET, 7);
        IndexConstituent indexConstituent = indexConstituent();
        if (indexConstituent == null) {
            builder.append(", indexConstituent=").append(indexConstituentRaw());
        }
        else {
            builder.append(", indexConstituent=").append(indexConstituent.name());
        }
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
