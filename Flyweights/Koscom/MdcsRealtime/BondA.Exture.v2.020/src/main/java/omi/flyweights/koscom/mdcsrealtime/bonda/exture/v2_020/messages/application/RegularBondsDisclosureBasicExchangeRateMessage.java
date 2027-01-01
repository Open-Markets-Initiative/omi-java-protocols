package omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_020.messages.application;

import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_020.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_020.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_020.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_020.types.Message;
import omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_020.types.TextView;

/**
 * Represents the RegularBondsDisclosureBasicExchangeRateMessage message from the BondA protocol.
 *
 * <p>
 * Regular Bonds Disclosure of Basic Exchange Rate for Settlement.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RegularBondsDisclosureBasicExchangeRateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Regular Bonds Disclosure Basic Exchange Rate Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 27;

    /**
     * Where {@link #disclosingDataTypeCode()} starts, from the message's start.
     */
    public static final int DISCLOSING_DATA_TYPE_CODE_OFFSET = 0;

    /**
     * Where {@link #disclosureTime()} starts, from the message's start.
     */
    public static final int DISCLOSURE_TIME_OFFSET = 3;

    /**
     * Where {@link #appliedExchangeRate()} starts, from the message's start.
     */
    public static final int APPLIED_EXCHANGE_RATE_OFFSET = 12;

    /**
     * The decimal places of {@link #appliedExchangeRate()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int APPLIED_EXCHANGE_RATE_DECIMALS = 6;

    /**
     * Where {@link #currencyTypeCode()} starts, from the message's start.
     */
    public static final int CURRENCY_TYPE_CODE_OFFSET = 25;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 26;

    private final TextView disclosingDataTypeCodeView = new TextView(3, (byte) ' ', false, true);

    private final TextView disclosureTimeView = new TextView(9, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RegularBondsDisclosureBasicExchangeRateMessage() {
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
     * A data type code indicating a Batch data change and imposing/lifting sanctions to/from member firm.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView disclosingDataTypeCode() {
        return disclosingDataTypeCodeView.wrap(buffer, offset + DISCLOSING_DATA_TYPE_CODE_OFFSET);
    }

    /**
     * A data type code indicating a Batch data change and imposing/lifting sanctions to/from member firm.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long disclosingDataTypeCodeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + DISCLOSING_DATA_TYPE_CODE_OFFSET);
    }

    /**
     * The time to disclose market operation information and market measures for trade such as corrections for the previous day's notice, and today's notice.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView disclosureTime() {
        return disclosureTimeView.wrap(buffer, offset + DISCLOSURE_TIME_OFFSET);
    }

    /**
     * Applied Exchange Rate.
     *
     * @return the raw integer, the value times ten to the power of APPLIED_EXCHANGE_RATE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long appliedExchangeRate() {
        return Codec.getTextDecimal(buffer, offset + APPLIED_EXCHANGE_RATE_OFFSET, 13, 6, true);
    }

    /**
     * Currency Codes 1: Korean Won(KRW) 2: US Dollar(USD) 3: Japanese Yen(JPY) 4: Euro(EUR) 5: Yuan Renminbi(CNY) 6: Pound Sterling(GBP) 7: Hong Kong Dollar(HKD) 8: Austrailian Dollar(AUD) 9: Singap
     *
     * @return the character
     */
    public char currencyTypeCode() {
        return (char) (buffer.getByte(offset + CURRENCY_TYPE_CODE_OFFSET) & 0xFF);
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
        builder.append("disclosingDataTypeCode=").append(disclosingDataTypeCode());
        builder.append(", disclosureTime=").append(disclosureTime());
        builder.append(", appliedExchangeRate=");
        Codec.appendText(builder, buffer, offset + APPLIED_EXCHANGE_RATE_OFFSET, 13);
        builder.append(", currencyTypeCode=").append(currencyTypeCode());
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
