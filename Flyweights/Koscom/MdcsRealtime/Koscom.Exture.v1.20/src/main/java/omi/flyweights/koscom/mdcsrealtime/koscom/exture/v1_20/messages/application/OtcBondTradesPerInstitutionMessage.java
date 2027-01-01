package omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.messages.application;

import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Message;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.TextView;

/**
 * Represents the OtcBondTradesPerInstitutionMessage message from the Koscom protocol.
 *
 * <p>
 * OTC Bond trade aggregates per institution. Reports bid and ask yields and trading volumes/values per institution code and bond type.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OtcBondTradesPerInstitutionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Otc Bond Trades Per Institution Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 105;

    /**
     * Where {@link #dataProcessCategory()} starts, from the message's start.
     */
    public static final int DATA_PROCESS_CATEGORY_OFFSET = 0;

    /**
     * Where {@link #date()} starts, from the message's start.
     */
    public static final int DATE_OFFSET = 1;

    /**
     * Where {@link #institutionCode()} starts, from the message's start.
     */
    public static final int INSTITUTION_CODE_OFFSET = 9;

    /**
     * Where {@link #bondTypeCode()} starts, from the message's start.
     */
    public static final int BOND_TYPE_CODE_OFFSET = 13;

    /**
     * Where {@link #askYieldInstitution()} starts, from the message's start.
     */
    public static final int ASK_YIELD_INSTITUTION_OFFSET = 17;

    /**
     * The decimal places of {@link #askYieldInstitution()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_YIELD_INSTITUTION_DECIMALS = 4;

    /**
     * Where {@link #askTradingVolumeInstitution()} starts, from the message's start.
     */
    public static final int ASK_TRADING_VOLUME_INSTITUTION_OFFSET = 25;

    /**
     * Where {@link #askTradingValueInstitution()} starts, from the message's start.
     */
    public static final int ASK_TRADING_VALUE_INSTITUTION_OFFSET = 40;

    /**
     * Where {@link #bidYieldInstitution()} starts, from the message's start.
     */
    public static final int BID_YIELD_INSTITUTION_OFFSET = 55;

    /**
     * The decimal places of {@link #bidYieldInstitution()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_YIELD_INSTITUTION_DECIMALS = 4;

    /**
     * Where {@link #bidTradingVolumeInstitution()} starts, from the message's start.
     */
    public static final int BID_TRADING_VOLUME_INSTITUTION_OFFSET = 63;

    /**
     * Where {@link #bidTradingValueInstitution()} starts, from the message's start.
     */
    public static final int BID_TRADING_VALUE_INSTITUTION_OFFSET = 78;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 104;

    private final TextView institutionCodeView = new TextView(4, (byte) ' ', false, true);

    private final TextView bondTypeCodeView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OtcBondTradesPerInstitutionMessage() {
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
     * I:Normal D:Delete E:End.
     *
     * @return the character
     */
    public char dataProcessCategory() {
        return (char) (buffer.getByte(offset + DATA_PROCESS_CATEGORY_OFFSET) & 0xFF);
    }

    /**
     * YYYMMDD:Last business day.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long date() {
        return Codec.getClock(buffer, offset + DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * Refer to Code Table.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView institutionCode() {
        return institutionCodeView.wrap(buffer, offset + INSTITUTION_CODE_OFFSET);
    }

    /**
     * Refer to Code Table.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long institutionCodeRaw() {
        return (Codec.getIntBE(buffer, offset + INSTITUTION_CODE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * 1:KTB 2:MB 3:Special Bond 4:MSB 5:Financial Bond 6:Corporate Bond.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bondTypeCode() {
        return bondTypeCodeView.wrap(buffer, offset + BOND_TYPE_CODE_OFFSET);
    }

    /**
     * 1:KTB 2:MB 3:Special Bond 4:MSB 5:Financial Bond 6:Corporate Bond.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long bondTypeCodeRaw() {
        return (Codec.getIntBE(buffer, offset + BOND_TYPE_CODE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * 9999V9999.
     *
     * @return the raw integer, the value times ten to the power of ASK_YIELD_INSTITUTION_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long askYieldInstitution() {
        return Codec.getTextDecimal(buffer, offset + ASK_YIELD_INSTITUTION_OFFSET, 8, 4, false);
    }

    /**
     * Unit:Thousand KRW.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askTradingVolumeInstitution() {
        return Codec.getDigits(buffer, offset + ASK_TRADING_VOLUME_INSTITUTION_OFFSET, 15);
    }

    /**
     * Unit:Thousand KRW.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long askTradingValueInstitution() {
        return Codec.getDigits(buffer, offset + ASK_TRADING_VALUE_INSTITUTION_OFFSET, 15);
    }

    /**
     * 9999V9999.
     *
     * @return the raw integer, the value times ten to the power of BID_YIELD_INSTITUTION_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long bidYieldInstitution() {
        return Codec.getTextDecimal(buffer, offset + BID_YIELD_INSTITUTION_OFFSET, 8, 4, false);
    }

    /**
     * Unit:Thousand KRW.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidTradingVolumeInstitution() {
        return Codec.getDigits(buffer, offset + BID_TRADING_VOLUME_INSTITUTION_OFFSET, 15);
    }

    /**
     * Unit:Thousand KRW.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long bidTradingValueInstitution() {
        return Codec.getDigits(buffer, offset + BID_TRADING_VALUE_INSTITUTION_OFFSET, 15);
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
        builder.append("dataProcessCategory=").append(dataProcessCategory());
        builder.append(", date=");
        Codec.appendText(builder, buffer, offset + DATE_OFFSET, 8);
        builder.append(", institutionCode=").append(institutionCode());
        builder.append(", bondTypeCode=").append(bondTypeCode());
        builder.append(", askYieldInstitution=");
        Codec.appendText(builder, buffer, offset + ASK_YIELD_INSTITUTION_OFFSET, 8);
        builder.append(", askTradingVolumeInstitution=");
        Codec.appendText(builder, buffer, offset + ASK_TRADING_VOLUME_INSTITUTION_OFFSET, 15);
        builder.append(", askTradingValueInstitution=");
        Codec.appendText(builder, buffer, offset + ASK_TRADING_VALUE_INSTITUTION_OFFSET, 15);
        builder.append(", bidYieldInstitution=");
        Codec.appendText(builder, buffer, offset + BID_YIELD_INSTITUTION_OFFSET, 8);
        builder.append(", bidTradingVolumeInstitution=");
        Codec.appendText(builder, buffer, offset + BID_TRADING_VOLUME_INSTITUTION_OFFSET, 15);
        builder.append(", bidTradingValueInstitution=");
        Codec.appendText(builder, buffer, offset + BID_TRADING_VALUE_INSTITUTION_OFFSET, 15);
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
