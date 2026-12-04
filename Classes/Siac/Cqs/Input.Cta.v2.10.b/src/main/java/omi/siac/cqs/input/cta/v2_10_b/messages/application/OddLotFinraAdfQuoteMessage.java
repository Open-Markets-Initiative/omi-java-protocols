package omi.siac.cqs.input.cta.v2_10_b.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.siac.cqs.input.cta.v2_10_b.fields.ClearPriorOddLotQuotesField;
import omi.siac.cqs.input.cta.v2_10_b.fields.CountOfOddLotBidAppendagesField;
import omi.siac.cqs.input.cta.v2_10_b.fields.CountOfOddLotOfferAppendagesField;
import omi.siac.cqs.input.cta.v2_10_b.fields.SecuritySymbolField;
import omi.siac.cqs.input.cta.v2_10_b.groups.OddLotBidExtendedQuoteAppendageEntry;
import omi.siac.cqs.input.cta.v2_10_b.groups.OddLotBidExtendedQuoteAppendageList;
import omi.siac.cqs.input.cta.v2_10_b.groups.OddLotOfferExtendedQuoteAppendageEntry;
import omi.siac.cqs.input.cta.v2_10_b.groups.OddLotOfferExtendedQuoteAppendageList;
import omi.siac.cqs.input.cta.v2_10_b.types.Field;
import omi.siac.cqs.input.cta.v2_10_b.types.Message;
import omi.siac.cqs.input.cta.v2_10_b.types.PrintOptions;

/**
 * Represents the OddLotFinraAdfQuoteMessage message from the Input protocol.
 *
 * <p>Used only by FINRA ADF to report odd lot bids and offers via optional repeatable Odd Lot Extended Quote Appendages.</p>
 */
public final class OddLotFinraAdfQuoteMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 14;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Odd Lot Finra Adf Quote Message";

    /**
     * Left justified, space-filled. Root symbol may be 1 to 6 characters with remaining characters available for possible suffixes
     */
    private final SecuritySymbolField securitySymbol = new SecuritySymbolField();

    /**
     * Identifies whether to clear all previously reported odd lot bids and/or offers for the Participant
     */
    private final ClearPriorOddLotQuotesField clearPriorOddLotQuotes = new ClearPriorOddLotQuotesField();

    /**
     * Number of odd lot bid appendages on a quote message. Optional set to zero. Bid appendages are populated before any offer appendage
     */
    private final CountOfOddLotBidAppendagesField countOfOddLotBidAppendages = new CountOfOddLotBidAppendagesField();

    /**
     * Number of odd lot offer appendages on a quote message. Optional set to zero. Offer appendages are populated after any odd lot bid appendages
     */
    private final CountOfOddLotOfferAppendagesField countOfOddLotOfferAppendages = new CountOfOddLotOfferAppendagesField();

    /**
     * Repeating Odd Lot Extended Quote Appendage for the bid side, including FINRA Market Maker ID
     */
    private final OddLotBidExtendedQuoteAppendageList oddLotBidExtendedQuoteAppendage = new OddLotBidExtendedQuoteAppendageList();

    /**
     * Repeating Odd Lot Extended Quote Appendage for the offer side, including FINRA Market Maker ID
     */
    private final OddLotOfferExtendedQuoteAppendageList oddLotOfferExtendedQuoteAppendage = new OddLotOfferExtendedQuoteAppendageList();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(securitySymbol, clearPriorOddLotQuotes, countOfOddLotBidAppendages, countOfOddLotOfferAppendages);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Left justified, space-filled. Root symbol may be 1 to 6 characters with remaining characters available for possible suffixes
     *
     * @return the SecuritySymbol field
     */
    public SecuritySymbolField securitySymbol() {
        return securitySymbol;
    }

    /**
     * Identifies whether to clear all previously reported odd lot bids and/or offers for the Participant
     *
     * @return the ClearPriorOddLotQuotes field
     */
    public ClearPriorOddLotQuotesField clearPriorOddLotQuotes() {
        return clearPriorOddLotQuotes;
    }

    /**
     * Number of odd lot bid appendages on a quote message. Optional set to zero. Bid appendages are populated before any offer appendage
     *
     * @return the CountOfOddLotBidAppendages field
     */
    public CountOfOddLotBidAppendagesField countOfOddLotBidAppendages() {
        return countOfOddLotBidAppendages;
    }

    /**
     * Number of odd lot offer appendages on a quote message. Optional set to zero. Offer appendages are populated after any odd lot bid appendages
     *
     * @return the CountOfOddLotOfferAppendages field
     */
    public CountOfOddLotOfferAppendagesField countOfOddLotOfferAppendages() {
        return countOfOddLotOfferAppendages;
    }

    /**
     * Repeating Odd Lot Extended Quote Appendage for the bid side, including FINRA Market Maker ID
     *
     * <p>Encode writes this list's size to the CountOfOddLotBidAppendages field.</p>
     *
     * @return the OddLotBidExtendedQuoteAppendage entries
     */
    public OddLotBidExtendedQuoteAppendageList oddLotBidExtendedQuoteAppendage() {
        return oddLotBidExtendedQuoteAppendage;
    }

    /**
     * Repeating Odd Lot Extended Quote Appendage for the offer side, including FINRA Market Maker ID
     *
     * <p>Encode writes this list's size to the CountOfOddLotOfferAppendages field.</p>
     *
     * @return the OddLotOfferExtendedQuoteAppendage entries
     */
    public OddLotOfferExtendedQuoteAppendageList oddLotOfferExtendedQuoteAppendage() {
        return oddLotOfferExtendedQuoteAppendage;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + oddLotBidExtendedQuoteAppendage.byteLength() + oddLotOfferExtendedQuoteAppendage.byteLength();
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.empty();
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!securitySymbol.parse(data, cursor)) {
            return false;
        }
        cursor += SecuritySymbolField.BYTE_LENGTH;
        if (!clearPriorOddLotQuotes.parse(data, cursor)) {
            return false;
        }
        cursor += ClearPriorOddLotQuotesField.BYTE_LENGTH;
        if (!countOfOddLotBidAppendages.parse(data, cursor)) {
            return false;
        }
        cursor += CountOfOddLotBidAppendagesField.BYTE_LENGTH;
        if (!countOfOddLotOfferAppendages.parse(data, cursor)) {
            return false;
        }
        cursor += CountOfOddLotOfferAppendagesField.BYTE_LENGTH;
        if (!oddLotBidExtendedQuoteAppendage.parse(data, cursor, end, countOfOddLotBidAppendages.value())) {
            return false;
        }
        cursor += oddLotBidExtendedQuoteAppendage.byteLength();
        if (end - cursor < 0) {
            return false;
        }
        if (!oddLotOfferExtendedQuoteAppendage.parse(data, cursor, end, countOfOddLotOfferAppendages.value())) {
            return false;
        }
        cursor += oddLotOfferExtendedQuoteAppendage.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (oddLotBidExtendedQuoteAppendage.size() > 255) {
            throw new IllegalStateException("oddLotBidExtendedQuoteAppendage holds " + oddLotBidExtendedQuoteAppendage.size() + " entries, more than its count field can state");
        }
        if (oddLotOfferExtendedQuoteAppendage.size() > 255) {
            throw new IllegalStateException("oddLotOfferExtendedQuoteAppendage holds " + oddLotOfferExtendedQuoteAppendage.size() + " entries, more than its count field can state");
        }
        countOfOddLotBidAppendages.value((short) oddLotBidExtendedQuoteAppendage.size());
        countOfOddLotOfferAppendages.value((short) oddLotOfferExtendedQuoteAppendage.size());
        int cursor = offset;
        cursor = securitySymbol.encode(data, cursor);
        cursor = clearPriorOddLotQuotes.encode(data, cursor);
        cursor = countOfOddLotBidAppendages.encode(data, cursor);
        cursor = countOfOddLotOfferAppendages.encode(data, cursor);
        cursor = oddLotBidExtendedQuoteAppendage.encode(data, cursor);
        cursor = oddLotOfferExtendedQuoteAppendage.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[byteLength()];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        oddLotBidExtendedQuoteAppendage.clear();
        oddLotOfferExtendedQuoteAppendage.clear();
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != countOfOddLotBidAppendages && field != countOfOddLotOfferAppendages && !field.isRecognized()) {
                return false;
            }
        }
        if (!oddLotBidExtendedQuoteAppendage.isRecognized()) {
            return false;
        }
        return oddLotOfferExtendedQuoteAppendage.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != countOfOddLotBidAppendages && field != countOfOddLotOfferAppendages && !field.isValid()) {
                return false;
            }
        }
        if (!oddLotBidExtendedQuoteAppendage.isValid()) {
            return false;
        }
        if (!oddLotOfferExtendedQuoteAppendage.isValid()) {
            return false;
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this message was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the message bytes, or empty when no decode has been attempted
     */
    @Override
    public Optional<byte[]> raw() {
        if (buffer == null) {
            return Optional.empty();
        }
        return Optional.of(buffer.clone());
    }

    @Override
    public Optional<Field> failedAt() {
        if (buffer == null || decoded) {
            return Optional.empty();
        }
        if (!securitySymbol.isDecoded()) {
            return Optional.of(securitySymbol);
        }
        if (!clearPriorOddLotQuotes.isDecoded()) {
            return Optional.of(clearPriorOddLotQuotes);
        }
        if (!countOfOddLotBidAppendages.isDecoded()) {
            return Optional.of(countOfOddLotBidAppendages);
        }
        if (!countOfOddLotOfferAppendages.isDecoded()) {
            return Optional.of(countOfOddLotOfferAppendages);
        }
        if (!oddLotBidExtendedQuoteAppendage.isDecoded()) {
            return Optional.of(oddLotBidExtendedQuoteAppendage.failedEntry().flatMap(OddLotBidExtendedQuoteAppendageEntry::failedAt).orElse(countOfOddLotBidAppendages));
        }
        if (!oddLotOfferExtendedQuoteAppendage.isDecoded()) {
            return Optional.of(oddLotOfferExtendedQuoteAppendage.failedEntry().flatMap(OddLotOfferExtendedQuoteAppendageEntry::failedAt).orElse(countOfOddLotOfferAppendages));
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return switch (name) {
            case "SecuritySymbol" -> Optional.of(securitySymbol);
            case "ClearPriorOddLotQuotes" -> Optional.of(clearPriorOddLotQuotes);
            case "CountOfOddLotBidAppendages" -> Optional.of(countOfOddLotBidAppendages);
            case "CountOfOddLotOfferAppendages" -> Optional.of(countOfOddLotOfferAppendages);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OddLotFinraAdfQuoteMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(oddLotBidExtendedQuoteAppendage.diffFields(message.oddLotBidExtendedQuoteAppendage));
        changed.addAll(oddLotOfferExtendedQuoteAppendage.diffFields(message.oddLotOfferExtendedQuoteAppendage));
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this message's formatted representation.
     *
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line. Repeating groups follow the fields.</p>
     *
     * @param builder the destination
     * @param options the display options
     */
    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        if (options.identifier()) {
            builder.append(NAME);
            return;
        }

        if (options.compact()) {
            builder.append(NAME).append(" { ");
            for (int index = 0; index < fields.size(); index++) {
                if (index > 0) {
                    builder.append(", ");
                }
                fields.get(index).toFormattedString(builder, options);
            }
            builder.append(", ");
            oddLotBidExtendedQuoteAppendage.toFormattedString(builder, options);
            builder.append(", ");
            oddLotOfferExtendedQuoteAppendage.toFormattedString(builder, options);
            builder.append(" }");
            return;
        }

        builder.append(options.prefix()).append(NAME).append(System.lineSeparator());
        PrintOptions nested = options.nested();
        for (Field field : fields) {
            builder.append(nested.prefix());
            field.toFormattedString(builder, nested);
            builder.append(System.lineSeparator());
        }
        oddLotBidExtendedQuoteAppendage.toFormattedString(builder, nested);
        oddLotOfferExtendedQuoteAppendage.toFormattedString(builder, nested);
    }

    @Override
    public String toString() {
        return toFormattedString(PrintOptions.DEFAULT);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OddLotFinraAdfQuoteMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && oddLotBidExtendedQuoteAppendage.equals(message.oddLotBidExtendedQuoteAppendage) && oddLotOfferExtendedQuoteAppendage.equals(message.oddLotOfferExtendedQuoteAppendage);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, oddLotBidExtendedQuoteAppendage, oddLotOfferExtendedQuoteAppendage);
    }
}
