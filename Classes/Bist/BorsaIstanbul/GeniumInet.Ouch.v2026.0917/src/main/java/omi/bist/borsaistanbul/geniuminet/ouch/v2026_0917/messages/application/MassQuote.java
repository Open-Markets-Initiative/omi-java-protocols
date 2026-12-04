package omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.fields.ClientAccountField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.fields.ClientCategoryField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.fields.ExchangeInfoAlphaField2;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.fields.NoQuoteEntriesField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.fields.OrderTokenField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.groups.QuoteSetEntry;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.groups.QuoteSetList;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.types.Field;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.types.Message;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.types.PrintOptions;

/**
 * Represents the MassQuote message from the GeniumInet protocol.
 *
 * <p>Used by market makers to send two-sided quotes into a market. Allows submission of multiple quotes (currently restricted to 5) in a single message. Quotes for different securities must belong to the same partition. One quote (two-sided) per participant per instrument is allowed. Quotes can be replaced or cancelled by sending a new Mass Quote for the same instrument(s).</p>
 */
public final class MassQuote implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'Q';

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 49;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Mass Quote";

    /**
     * Client-generated order identifier
     */
    private final OrderTokenField orderToken = new OrderTokenField();

    /**
     * Type of client. Not used by the derivatives market
     */
    private final ClientCategoryField clientCategory = new ClientCategoryField();

    /**
     * Pass-thru field. Mandatory for Fund orders (Agency/Fund Code). Account Info should use this field for the derivatives market
     */
    private final ClientAccountField clientAccount = new ClientAccountField();

    /**
     * Client account number
     */
    private final ExchangeInfoAlphaField2 exchangeInfoAlpha = new ExchangeInfoAlphaField2();

    /**
     * Number of double-sided quotes in the following QuoteSet repeating group. Currently restricted to a maximum of 5
     */
    private final NoQuoteEntriesField noQuoteEntries = new NoQuoteEntriesField();

    /**
     * One double-sided quote entry in a repeating Mass Quote QuoteSet group. Repeats No Quote Entries times, up to a maximum of 5, within the containing Mass Quote message.
     */
    private final QuoteSetList quoteSet = new QuoteSetList();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(orderToken, clientCategory, clientAccount, exchangeInfoAlpha, noQuoteEntries);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Client-generated order identifier
     *
     * @return the OrderToken field
     */
    public OrderTokenField orderToken() {
        return orderToken;
    }

    /**
     * Type of client. Not used by the derivatives market
     *
     * @return the ClientCategory field
     */
    public ClientCategoryField clientCategory() {
        return clientCategory;
    }

    /**
     * Pass-thru field. Mandatory for Fund orders (Agency/Fund Code). Account Info should use this field for the derivatives market
     *
     * @return the ClientAccount field
     */
    public ClientAccountField clientAccount() {
        return clientAccount;
    }

    /**
     * Client account number
     *
     * @return the ExchangeInfoAlpha field
     */
    public ExchangeInfoAlphaField2 exchangeInfoAlpha() {
        return exchangeInfoAlpha;
    }

    /**
     * Number of double-sided quotes in the following QuoteSet repeating group. Currently restricted to a maximum of 5
     *
     * @return the NoQuoteEntries field
     */
    public NoQuoteEntriesField noQuoteEntries() {
        return noQuoteEntries;
    }

    /**
     * One double-sided quote entry in a repeating Mass Quote QuoteSet group. Repeats No Quote Entries times, up to a maximum of 5, within the containing Mass Quote message.
     *
     * <p>Encode writes this list's size to the NoQuoteEntries field.</p>
     *
     * @return the QuoteSet entries
     */
    public QuoteSetList quoteSet() {
        return quoteSet;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + quoteSet.byteLength();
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
        if (!orderToken.parse(data, cursor)) {
            return false;
        }
        cursor += OrderTokenField.BYTE_LENGTH;
        if (!clientCategory.parse(data, cursor)) {
            return false;
        }
        cursor += ClientCategoryField.BYTE_LENGTH;
        if (!clientAccount.parse(data, cursor)) {
            return false;
        }
        cursor += ClientAccountField.BYTE_LENGTH;
        if (!exchangeInfoAlpha.parse(data, cursor)) {
            return false;
        }
        cursor += ExchangeInfoAlphaField2.BYTE_LENGTH;
        if (!noQuoteEntries.parse(data, cursor)) {
            return false;
        }
        cursor += NoQuoteEntriesField.BYTE_LENGTH;
        if (!quoteSet.parse(data, cursor, end, noQuoteEntries.value())) {
            return false;
        }
        cursor += quoteSet.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (quoteSet.size() > 65535) {
            throw new IllegalStateException("quoteSet holds " + quoteSet.size() + " entries, more than its count field can state");
        }
        noQuoteEntries.value(quoteSet.size());
        int cursor = offset;
        cursor = orderToken.encode(data, cursor);
        cursor = clientCategory.encode(data, cursor);
        cursor = clientAccount.encode(data, cursor);
        cursor = exchangeInfoAlpha.encode(data, cursor);
        cursor = noQuoteEntries.encode(data, cursor);
        cursor = quoteSet.encode(data, cursor);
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
        quoteSet.clear();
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
            if (field != noQuoteEntries && !field.isRecognized()) {
                return false;
            }
        }
        return quoteSet.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != noQuoteEntries && !field.isValid()) {
                return false;
            }
        }
        if (!quoteSet.isValid()) {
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
        if (!orderToken.isDecoded()) {
            return Optional.of(orderToken);
        }
        if (!clientCategory.isDecoded()) {
            return Optional.of(clientCategory);
        }
        if (!clientAccount.isDecoded()) {
            return Optional.of(clientAccount);
        }
        if (!exchangeInfoAlpha.isDecoded()) {
            return Optional.of(exchangeInfoAlpha);
        }
        if (!noQuoteEntries.isDecoded()) {
            return Optional.of(noQuoteEntries);
        }
        if (!quoteSet.isDecoded()) {
            return Optional.of(quoteSet.failedEntry().flatMap(QuoteSetEntry::failedAt).orElse(noQuoteEntries));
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
            case "OrderToken" -> Optional.of(orderToken);
            case "ClientCategory" -> Optional.of(clientCategory);
            case "ClientAccount" -> Optional.of(clientAccount);
            case "ExchangeInfoAlpha" -> Optional.of(exchangeInfoAlpha);
            case "NoQuoteEntries" -> Optional.of(noQuoteEntries);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof MassQuote message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(quoteSet.diffFields(message.quoteSet));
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
            quoteSet.toFormattedString(builder, options);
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
        quoteSet.toFormattedString(builder, nested);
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
        if (!(other instanceof MassQuote message)) {
            return false;
        }
        return fields.equals(message.fields) && quoteSet.equals(message.quoteSet);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, quoteSet);
    }
}
