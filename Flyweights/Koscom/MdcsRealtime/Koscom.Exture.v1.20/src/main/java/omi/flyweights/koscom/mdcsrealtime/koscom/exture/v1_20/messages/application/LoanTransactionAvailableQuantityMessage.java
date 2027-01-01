package omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.messages.application;

import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.Message;
import omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.types.TextView;

/**
 * Represents the LoanTransactionAvailableQuantityMessage message from the Koscom protocol.
 *
 * <p>
 * Loan transaction available quantity public disclosure. Reports the available stock lending quantity for one issue (ISIN) in shares.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LoanTransactionAvailableQuantityMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Loan Transaction Available Quantity Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 45;

    /**
     * Where {@link #issueCode()} starts, from the message's start.
     */
    public static final int ISSUE_CODE_OFFSET = 0;

    /**
     * Where {@link #businessCode()} starts, from the message's start.
     */
    public static final int BUSINESS_CODE_OFFSET = 12;

    /**
     * Where {@link #availableLendingQuantity()} starts, from the message's start.
     */
    public static final int AVAILABLE_LENDING_QUANTITY_OFFSET = 15;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 44;

    private final TextView issueCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView businessCodeView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LoanTransactionAvailableQuantityMessage() {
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
     * Standard Code (ISIN) of the issue. Workbook field name: 종목코드.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issueCode() {
        return issueCodeView.wrap(buffer, offset + ISSUE_CODE_OFFSET);
    }

    /**
     * Business code identifying the disclosure type. 001 = Loan transaction available quantity public disclosure. Workbook field name: 업무코드.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView businessCode() {
        return businessCodeView.wrap(buffer, offset + BUSINESS_CODE_OFFSET);
    }

    /**
     * Business code identifying the disclosure type. 001 = Loan transaction available quantity public disclosure. Workbook field name: 업무코드.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long businessCodeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + BUSINESS_CODE_OFFSET);
    }

    /**
     * Available stock-lending quantity (10 ASCII digits). Workbook field name: 대주가능수량.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long availableLendingQuantity() {
        return Codec.getDigits(buffer, offset + AVAILABLE_LENDING_QUANTITY_OFFSET, 10);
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
        builder.append("issueCode=").append(issueCode());
        builder.append(", businessCode=").append(businessCode());
        builder.append(", availableLendingQuantity=");
        Codec.appendText(builder, buffer, offset + AVAILABLE_LENDING_QUANTITY_OFFSET, 10);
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
