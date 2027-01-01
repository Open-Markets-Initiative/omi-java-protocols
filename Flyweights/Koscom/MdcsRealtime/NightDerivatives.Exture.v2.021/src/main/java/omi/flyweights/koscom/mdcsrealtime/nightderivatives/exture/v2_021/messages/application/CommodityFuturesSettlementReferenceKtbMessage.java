package omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_021.types.TextView;

/**
 * Represents the CommodityFuturesSettlementReferenceKtbMessage message from the NightDerivatives protocol.
 *
 * <p>
 * Commodity Futures Settlement Reference for KTB.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CommodityFuturesSettlementReferenceKtbMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Commodity Futures Settlement Reference Ktb Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 66;

    /**
     * Where {@link #messageSequenceNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #applicationDate()} starts, from the message's start.
     */
    public static final int APPLICATION_DATE_OFFSET = 8;

    /**
     * Where {@link #underlyingAssetId()} starts, from the message's start.
     */
    public static final int UNDERLYING_ASSET_ID_OFFSET = 16;

    /**
     * Where {@link #ktbIsin()} starts, from the message's start.
     */
    public static final int KTB_ISIN_OFFSET = 19;

    /**
     * Where {@link #isinOfBaseIssueForPayment()} starts, from the message's start.
     */
    public static final int ISIN_OF_BASE_ISSUE_FOR_PAYMENT_OFFSET = 31;

    /**
     * Where {@link #conversionFactor()} starts, from the message's start.
     */
    public static final int CONVERSION_FACTOR_OFFSET = 43;

    /**
     * The decimal places of {@link #conversionFactor()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int CONVERSION_FACTOR_DECIMALS = 8;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 65;

    private final TextView underlyingAssetIdView = new TextView(3, (byte) ' ', false, true);

    private final TextView ktbIsinView = new TextView(12, (byte) ' ', false, true);

    private final TextView isinOfBaseIssueForPaymentView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CommodityFuturesSettlementReferenceKtbMessage() {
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
     * Application Date.
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long applicationDate() {
        return Codec.getClock(buffer, offset + APPLICATION_DATE_OFFSET, 8, "yyyyoodd");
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
     * Conversion Factor.
     *
     * @return the raw integer, the value times ten to the power of CONVERSION_FACTOR_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long conversionFactor() {
        return Codec.getTextDecimal(buffer, offset + CONVERSION_FACTOR_OFFSET, 22, 8, true);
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
        builder.append(", applicationDate=");
        Codec.appendText(builder, buffer, offset + APPLICATION_DATE_OFFSET, 8);
        builder.append(", underlyingAssetId=").append(underlyingAssetId());
        builder.append(", ktbIsin=").append(ktbIsin());
        builder.append(", isinOfBaseIssueForPayment=").append(isinOfBaseIssueForPayment());
        builder.append(", conversionFactor=");
        Codec.appendText(builder, buffer, offset + CONVERSION_FACTOR_OFFSET, 22);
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
