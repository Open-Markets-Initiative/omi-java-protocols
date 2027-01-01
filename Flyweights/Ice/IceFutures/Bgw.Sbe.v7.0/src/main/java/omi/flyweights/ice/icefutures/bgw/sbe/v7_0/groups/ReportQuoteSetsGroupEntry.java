package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.groups;

import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.QuoteEntryRejectReason;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Codec;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Flyweight;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Report Quote Sets Group.
 *
 * <p>
 * noQuoteSets
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class ReportQuoteSetsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 121;

    /**
     * Where {@link #quoteSetId()} starts, from the entry's start.
     */
    public static final int QUOTE_SET_ID_OFFSET = 0;

    /**
     * Where {@link #underlyingSymbol()} starts, from the entry's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 4;

    /**
     * Where {@link #quoteEntryId()} starts, from the entry's start.
     */
    public static final int QUOTE_ENTRY_ID_OFFSET = 8;

    /**
     * Where {@link #symbol()} starts, from the entry's start.
     */
    public static final int SYMBOL_OFFSET = 12;

    /**
     * Where {@link #quoteEntryRejectReason()} starts, from the entry's start.
     */
    public static final int QUOTE_ENTRY_REJECT_REASON_OFFSET = 16;

    /**
     * Where {@link #quoteEntryExchangeCode()} starts, from the entry's start.
     */
    public static final int QUOTE_ENTRY_EXCHANGE_CODE_OFFSET = 17;

    /**
     * Where {@link #quoteEntryRejectReasonText()} starts, from the entry's start.
     */
    public static final int QUOTE_ENTRY_REJECT_REASON_TEXT_OFFSET = 21;

    private final TextView quoteEntryRejectReasonTextView = new TextView(100, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public ReportQuoteSetsGroupEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * quoteSetID
     *
     * @return the value
     */
    public int quoteSetId() {
        return Codec.getIntLE(buffer, offset + QUOTE_SET_ID_OFFSET);
    }

    /**
     * underlyingSymbol
     *
     * @return the value
     */
    public int underlyingSymbol() {
        return Codec.getIntLE(buffer, offset + UNDERLYING_SYMBOL_OFFSET);
    }

    /**
     * quoteEntryID
     *
     * @return the value
     */
    public int quoteEntryId() {
        return Codec.getIntLE(buffer, offset + QUOTE_ENTRY_ID_OFFSET);
    }

    /**
     * symbol
     *
     * @return the value
     */
    public int symbol() {
        return Codec.getIntLE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * quoteEntryRejectReason
     *
     * @return the value, or null when the protocol declares none for {@link #quoteEntryRejectReasonRaw()}
     */
    public QuoteEntryRejectReason quoteEntryRejectReason() {
        return QuoteEntryRejectReason.get(quoteEntryRejectReasonRaw());
    }

    /**
     * quoteEntryRejectReason
     *
     * @return the value as it was sent
     */
    public short quoteEntryRejectReasonRaw() {
        return (short) (buffer.getByte(offset + QUOTE_ENTRY_REJECT_REASON_OFFSET) & 0xFF);
    }

    /**
     * quoteEntryExchangeCode
     *
     * @return the value
     */
    public int quoteEntryExchangeCode() {
        return Codec.getIntLE(buffer, offset + QUOTE_ENTRY_EXCHANGE_CODE_OFFSET);
    }

    /**
     * quoteEntryRejectReasonText
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quoteEntryRejectReasonText() {
        return quoteEntryRejectReasonTextView.wrap(buffer, offset + QUOTE_ENTRY_REJECT_REASON_TEXT_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("quoteSetId=").append(quoteSetId());
        builder.append(", underlyingSymbol=").append(underlyingSymbol());
        builder.append(", quoteEntryId=").append(quoteEntryId());
        builder.append(", symbol=").append(symbol());
        QuoteEntryRejectReason quoteEntryRejectReason = quoteEntryRejectReason();
        if (quoteEntryRejectReason == null) {
            builder.append(", quoteEntryRejectReason=").append(quoteEntryRejectReasonRaw());
        }
        else {
            builder.append(", quoteEntryRejectReason=").append(quoteEntryRejectReason.name());
        }
        builder.append(", quoteEntryExchangeCode=").append(quoteEntryExchangeCode());
        builder.append(", quoteEntryRejectReasonText=").append(quoteEntryRejectReasonText());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
