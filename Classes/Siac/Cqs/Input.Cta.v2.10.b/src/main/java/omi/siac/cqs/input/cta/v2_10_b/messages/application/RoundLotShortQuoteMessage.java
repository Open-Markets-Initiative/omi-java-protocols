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
import omi.siac.cqs.input.cta.v2_10_b.fields.RoundLotBidPriceShortField;
import omi.siac.cqs.input.cta.v2_10_b.fields.RoundLotBidSizeShortField;
import omi.siac.cqs.input.cta.v2_10_b.fields.RoundLotOfferPriceShortField;
import omi.siac.cqs.input.cta.v2_10_b.fields.RoundLotOfferSizeShortField;
import omi.siac.cqs.input.cta.v2_10_b.fields.SecuritySymbolShortField;
import omi.siac.cqs.input.cta.v2_10_b.groups.OddLotBidShortQuoteAppendageEntry;
import omi.siac.cqs.input.cta.v2_10_b.groups.OddLotBidShortQuoteAppendageList;
import omi.siac.cqs.input.cta.v2_10_b.groups.OddLotOfferShortQuoteAppendageEntry;
import omi.siac.cqs.input.cta.v2_10_b.groups.OddLotOfferShortQuoteAppendageList;
import omi.siac.cqs.input.cta.v2_10_b.types.Field;
import omi.siac.cqs.input.cta.v2_10_b.types.Message;
import omi.siac.cqs.input.cta.v2_10_b.types.PrintOptions;

/**
 * Represents the RoundLotShortQuoteMessage message from the Input protocol.
 *
 * <p>Reports round lot quotes for a symbol when the quote meets Short Quote criteria. Odd lot bids and/or offers can be included via optional Odd Lot Short Quote Appendages.</p>
 */
public final class RoundLotShortQuoteMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 16;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Round Lot Short Quote Message";

    /**
     * Left justified, space-filled. Short form security symbol used in Short Quote messages
     */
    private final SecuritySymbolShortField securitySymbolShort = new SecuritySymbolShortField();

    /**
     * Round Lot bid price (Short form). Implied 2 decimal places
     */
    private final RoundLotBidPriceShortField roundLotBidPriceShort = new RoundLotBidPriceShortField();

    /**
     * Round Lot bid size (Short form)
     */
    private final RoundLotBidSizeShortField roundLotBidSizeShort = new RoundLotBidSizeShortField();

    /**
     * Round Lot offer price (Short form). Implied 2 decimal places
     */
    private final RoundLotOfferPriceShortField roundLotOfferPriceShort = new RoundLotOfferPriceShortField();

    /**
     * Round Lot offer size (Short form)
     */
    private final RoundLotOfferSizeShortField roundLotOfferSizeShort = new RoundLotOfferSizeShortField();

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
     * Repeating Odd Lot Short Quote Appendage for the bid side
     */
    private final OddLotBidShortQuoteAppendageList oddLotBidShortQuoteAppendage = new OddLotBidShortQuoteAppendageList();

    /**
     * Repeating Odd Lot Short Quote Appendage for the offer side
     */
    private final OddLotOfferShortQuoteAppendageList oddLotOfferShortQuoteAppendage = new OddLotOfferShortQuoteAppendageList();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(securitySymbolShort, roundLotBidPriceShort, roundLotBidSizeShort, roundLotOfferPriceShort, roundLotOfferSizeShort, clearPriorOddLotQuotes, countOfOddLotBidAppendages, countOfOddLotOfferAppendages);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Left justified, space-filled. Short form security symbol used in Short Quote messages
     *
     * @return the SecuritySymbolShort field
     */
    public SecuritySymbolShortField securitySymbolShort() {
        return securitySymbolShort;
    }

    /**
     * Round Lot bid price (Short form). Implied 2 decimal places
     *
     * @return the RoundLotBidPriceShort field
     */
    public RoundLotBidPriceShortField roundLotBidPriceShort() {
        return roundLotBidPriceShort;
    }

    /**
     * Round Lot bid size (Short form)
     *
     * @return the RoundLotBidSizeShort field
     */
    public RoundLotBidSizeShortField roundLotBidSizeShort() {
        return roundLotBidSizeShort;
    }

    /**
     * Round Lot offer price (Short form). Implied 2 decimal places
     *
     * @return the RoundLotOfferPriceShort field
     */
    public RoundLotOfferPriceShortField roundLotOfferPriceShort() {
        return roundLotOfferPriceShort;
    }

    /**
     * Round Lot offer size (Short form)
     *
     * @return the RoundLotOfferSizeShort field
     */
    public RoundLotOfferSizeShortField roundLotOfferSizeShort() {
        return roundLotOfferSizeShort;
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
     * Repeating Odd Lot Short Quote Appendage for the bid side
     *
     * <p>Encode writes this list's size to the CountOfOddLotBidAppendages field.</p>
     *
     * @return the OddLotBidShortQuoteAppendage entries
     */
    public OddLotBidShortQuoteAppendageList oddLotBidShortQuoteAppendage() {
        return oddLotBidShortQuoteAppendage;
    }

    /**
     * Repeating Odd Lot Short Quote Appendage for the offer side
     *
     * <p>Encode writes this list's size to the CountOfOddLotOfferAppendages field.</p>
     *
     * @return the OddLotOfferShortQuoteAppendage entries
     */
    public OddLotOfferShortQuoteAppendageList oddLotOfferShortQuoteAppendage() {
        return oddLotOfferShortQuoteAppendage;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + oddLotBidShortQuoteAppendage.byteLength() + oddLotOfferShortQuoteAppendage.byteLength();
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
        if (!securitySymbolShort.parse(data, cursor)) {
            return false;
        }
        cursor += SecuritySymbolShortField.BYTE_LENGTH;
        if (!roundLotBidPriceShort.parse(data, cursor)) {
            return false;
        }
        cursor += RoundLotBidPriceShortField.BYTE_LENGTH;
        if (!roundLotBidSizeShort.parse(data, cursor)) {
            return false;
        }
        cursor += RoundLotBidSizeShortField.BYTE_LENGTH;
        if (!roundLotOfferPriceShort.parse(data, cursor)) {
            return false;
        }
        cursor += RoundLotOfferPriceShortField.BYTE_LENGTH;
        if (!roundLotOfferSizeShort.parse(data, cursor)) {
            return false;
        }
        cursor += RoundLotOfferSizeShortField.BYTE_LENGTH;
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
        if (!oddLotBidShortQuoteAppendage.parse(data, cursor, end, countOfOddLotBidAppendages.value())) {
            return false;
        }
        cursor += oddLotBidShortQuoteAppendage.byteLength();
        if (end - cursor < 0) {
            return false;
        }
        if (!oddLotOfferShortQuoteAppendage.parse(data, cursor, end, countOfOddLotOfferAppendages.value())) {
            return false;
        }
        cursor += oddLotOfferShortQuoteAppendage.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (oddLotBidShortQuoteAppendage.size() > 255) {
            throw new IllegalStateException("oddLotBidShortQuoteAppendage holds " + oddLotBidShortQuoteAppendage.size() + " entries, more than its count field can state");
        }
        if (oddLotOfferShortQuoteAppendage.size() > 255) {
            throw new IllegalStateException("oddLotOfferShortQuoteAppendage holds " + oddLotOfferShortQuoteAppendage.size() + " entries, more than its count field can state");
        }
        countOfOddLotBidAppendages.value((short) oddLotBidShortQuoteAppendage.size());
        countOfOddLotOfferAppendages.value((short) oddLotOfferShortQuoteAppendage.size());
        int cursor = offset;
        cursor = securitySymbolShort.encode(data, cursor);
        cursor = roundLotBidPriceShort.encode(data, cursor);
        cursor = roundLotBidSizeShort.encode(data, cursor);
        cursor = roundLotOfferPriceShort.encode(data, cursor);
        cursor = roundLotOfferSizeShort.encode(data, cursor);
        cursor = clearPriorOddLotQuotes.encode(data, cursor);
        cursor = countOfOddLotBidAppendages.encode(data, cursor);
        cursor = countOfOddLotOfferAppendages.encode(data, cursor);
        cursor = oddLotBidShortQuoteAppendage.encode(data, cursor);
        cursor = oddLotOfferShortQuoteAppendage.encode(data, cursor);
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
        oddLotBidShortQuoteAppendage.clear();
        oddLotOfferShortQuoteAppendage.clear();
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
        if (!oddLotBidShortQuoteAppendage.isRecognized()) {
            return false;
        }
        return oddLotOfferShortQuoteAppendage.isRecognized();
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
        if (!oddLotBidShortQuoteAppendage.isValid()) {
            return false;
        }
        if (!oddLotOfferShortQuoteAppendage.isValid()) {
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
        if (!securitySymbolShort.isDecoded()) {
            return Optional.of(securitySymbolShort);
        }
        if (!roundLotBidPriceShort.isDecoded()) {
            return Optional.of(roundLotBidPriceShort);
        }
        if (!roundLotBidSizeShort.isDecoded()) {
            return Optional.of(roundLotBidSizeShort);
        }
        if (!roundLotOfferPriceShort.isDecoded()) {
            return Optional.of(roundLotOfferPriceShort);
        }
        if (!roundLotOfferSizeShort.isDecoded()) {
            return Optional.of(roundLotOfferSizeShort);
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
        if (!oddLotBidShortQuoteAppendage.isDecoded()) {
            return Optional.of(oddLotBidShortQuoteAppendage.failedEntry().flatMap(OddLotBidShortQuoteAppendageEntry::failedAt).orElse(countOfOddLotBidAppendages));
        }
        if (!oddLotOfferShortQuoteAppendage.isDecoded()) {
            return Optional.of(oddLotOfferShortQuoteAppendage.failedEntry().flatMap(OddLotOfferShortQuoteAppendageEntry::failedAt).orElse(countOfOddLotOfferAppendages));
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
            case "SecuritySymbolShort" -> Optional.of(securitySymbolShort);
            case "RoundLotBidPriceShort" -> Optional.of(roundLotBidPriceShort);
            case "RoundLotBidSizeShort" -> Optional.of(roundLotBidSizeShort);
            case "RoundLotOfferPriceShort" -> Optional.of(roundLotOfferPriceShort);
            case "RoundLotOfferSizeShort" -> Optional.of(roundLotOfferSizeShort);
            case "ClearPriorOddLotQuotes" -> Optional.of(clearPriorOddLotQuotes);
            case "CountOfOddLotBidAppendages" -> Optional.of(countOfOddLotBidAppendages);
            case "CountOfOddLotOfferAppendages" -> Optional.of(countOfOddLotOfferAppendages);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof RoundLotShortQuoteMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(oddLotBidShortQuoteAppendage.diffFields(message.oddLotBidShortQuoteAppendage));
        changed.addAll(oddLotOfferShortQuoteAppendage.diffFields(message.oddLotOfferShortQuoteAppendage));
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
            oddLotBidShortQuoteAppendage.toFormattedString(builder, options);
            builder.append(", ");
            oddLotOfferShortQuoteAppendage.toFormattedString(builder, options);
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
        oddLotBidShortQuoteAppendage.toFormattedString(builder, nested);
        oddLotOfferShortQuoteAppendage.toFormattedString(builder, nested);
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
        if (!(other instanceof RoundLotShortQuoteMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && oddLotBidShortQuoteAppendage.equals(message.oddLotBidShortQuoteAppendage) && oddLotOfferShortQuoteAppendage.equals(message.oddLotOfferShortQuoteAppendage);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, oddLotBidShortQuoteAppendage, oddLotOfferShortQuoteAppendage);
    }
}
