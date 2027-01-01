package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.types.TextView;

/**
 * Represents the RepoBatchDataMessage message from the EquityDerivatives protocol.
 *
 * <p>
 * REPO Batch Data. Per-issue reference data dumped at start-of-day for REPO instruments.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RepoBatchDataMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Repo Batch Data Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 95;

    /**
     * Where {@link #messageSequenceNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #totalNumberOfInstrumentsOfTheContract()} starts, from the message's start.
     */
    public static final int TOTAL_NUMBER_OF_INSTRUMENTS_OF_THE_CONTRACT_OFFSET = 8;

    /**
     * Where {@link #businessDate()} starts, from the message's start.
     */
    public static final int BUSINESS_DATE_OFFSET = 14;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 22;

    /**
     * Where {@link #aDesignatedNumberForAnIssue()} starts, from the message's start.
     */
    public static final int A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET = 34;

    /**
     * Where {@link #marketOperationProductId()} starts, from the message's start.
     */
    public static final int MARKET_OPERATION_PRODUCT_ID_OFFSET = 40;

    /**
     * Where {@link #abbreviatedIssueName()} starts, from the message's start.
     */
    public static final int ABBREVIATED_ISSUE_NAME_OFFSET = 43;

    /**
     * Where {@link #marketValue()} starts, from the message's start.
     */
    public static final int MARKET_VALUE_OFFSET = 83;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 94;

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView marketOperationProductIdView = new TextView(3, (byte) ' ', false, true);

    private final TextView abbreviatedIssueNameView = new TextView(40, (byte) ' ', false, true);

    private final TextView marketValueView = new TextView(11, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RepoBatchDataMessage() {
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
     * - Total number of instruments per each Information Category.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalNumberOfInstrumentsOfTheContract() {
        return Codec.getDigits(buffer, offset + TOTAL_NUMBER_OF_INSTRUMENTS_OF_THE_CONTRACT_OFFSET, 6);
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
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long aDesignatedNumberForAnIssue() {
        return Codec.getDigits(buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET, 6);
    }

    /**
     * The ID refers to a group of products that are traded with the same trading schedule control.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketOperationProductId() {
        return marketOperationProductIdView.wrap(buffer, offset + MARKET_OPERATION_PRODUCT_ID_OFFSET);
    }

    /**
     * The ID refers to a group of products that are traded with the same trading schedule control.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketOperationProductIdRaw() {
        return Codec.getUnsigned3BE(buffer, offset + MARKET_OPERATION_PRODUCT_ID_OFFSET);
    }

    /**
     * Abbreviated issue Name.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView abbreviatedIssueName() {
        return abbreviatedIssueNameView.wrap(buffer, offset + ABBREVIATED_ISSUE_NAME_OFFSET);
    }

    /**
     * Market Value.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketValue() {
        return marketValueView.wrap(buffer, offset + MARKET_VALUE_OFFSET);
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
        builder.append(", totalNumberOfInstrumentsOfTheContract=");
        Codec.appendText(builder, buffer, offset + TOTAL_NUMBER_OF_INSTRUMENTS_OF_THE_CONTRACT_OFFSET, 6);
        builder.append(", businessDate=");
        Codec.appendText(builder, buffer, offset + BUSINESS_DATE_OFFSET, 8);
        builder.append(", isinCode=").append(isinCode());
        builder.append(", aDesignatedNumberForAnIssue=");
        Codec.appendText(builder, buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET, 6);
        builder.append(", marketOperationProductId=").append(marketOperationProductId());
        builder.append(", abbreviatedIssueName=").append(abbreviatedIssueName());
        builder.append(", marketValue=").append(marketValue());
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
