package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.RetailBondGeneratedQuotes;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.TextView;

/**
 * Represents the RetailBondsTypeCodeMessage message from the EquityDerivatives protocol.
 *
 * <p>
 * Retail Bonds Type Code reference (IFMSBTD0018) — Bonds A BND variant.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RetailBondsTypeCodeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Retail Bonds Type Code Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 52;

    /**
     * Where {@link #messageSequenceNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #retailBondTypeCode()} starts, from the message's start.
     */
    public static final int RETAIL_BOND_TYPE_CODE_OFFSET = 8;

    /**
     * Where {@link #retailBondCategoryName()} starts, from the message's start.
     */
    public static final int RETAIL_BOND_CATEGORY_NAME_OFFSET = 10;

    /**
     * Where {@link #retailBondCategoryNameInEn()} starts, from the message's start.
     */
    public static final int RETAIL_BOND_CATEGORY_NAME_IN_EN_OFFSET = 30;

    /**
     * Where {@link #retailBondGeneratedQuotes()} starts, from the message's start.
     */
    public static final int RETAIL_BOND_GENERATED_QUOTES_OFFSET = 50;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 51;

    private final TextView retailBondTypeCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView retailBondCategoryNameView = new TextView(20, (byte) ' ', false, true);

    private final TextView retailBondCategoryNameInEnView = new TextView(20, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RetailBondsTypeCodeMessage() {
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
     * BA: Financial Bonds CA: Corporate Bonds ET: Municipal Bonds EC: Others GA: KTB MA: MSB.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView retailBondTypeCode() {
        return retailBondTypeCodeView.wrap(buffer, offset + RETAIL_BOND_TYPE_CODE_OFFSET);
    }

    /**
     * BA: Financial Bonds CA: Corporate Bonds ET: Municipal Bonds EC: Others GA: KTB MA: MSB.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long retailBondTypeCodeRaw() {
        return (Codec.getShortBE(buffer, offset + RETAIL_BOND_TYPE_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * Retail Bond_Category Name.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView retailBondCategoryName() {
        return retailBondCategoryNameView.wrap(buffer, offset + RETAIL_BOND_CATEGORY_NAME_OFFSET);
    }

    /**
     * Retail Bond_Category Name in EN.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView retailBondCategoryNameInEn() {
        return retailBondCategoryNameInEnView.wrap(buffer, offset + RETAIL_BOND_CATEGORY_NAME_IN_EN_OFFSET);
    }

    /**
     * Y/N to Generated Quotes.
     *
     * @return the value, or null when the protocol declares none for {@link #retailBondGeneratedQuotesRaw()}
     */
    public RetailBondGeneratedQuotes retailBondGeneratedQuotes() {
        return RetailBondGeneratedQuotes.get(retailBondGeneratedQuotesRaw());
    }

    /**
     * Y/N to Generated Quotes.
     *
     * @return the value as it was sent
     */
    public char retailBondGeneratedQuotesRaw() {
        return (char) (buffer.getByte(offset + RETAIL_BOND_GENERATED_QUOTES_OFFSET) & 0xFF);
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
        builder.append(", retailBondTypeCode=").append(retailBondTypeCode());
        builder.append(", retailBondCategoryName=").append(retailBondCategoryName());
        builder.append(", retailBondCategoryNameInEn=").append(retailBondCategoryNameInEn());
        RetailBondGeneratedQuotes retailBondGeneratedQuotes = retailBondGeneratedQuotes();
        if (retailBondGeneratedQuotes == null) {
            builder.append(", retailBondGeneratedQuotes=").append(retailBondGeneratedQuotesRaw());
        }
        else {
            builder.append(", retailBondGeneratedQuotes=").append(retailBondGeneratedQuotes.name());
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
