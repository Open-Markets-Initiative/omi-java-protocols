package omi.cme.globex.streamlined.sbe.v5_9.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.cme.globex.streamlined.sbe.v5_9.fields.ApplIdField;
import omi.cme.globex.streamlined.sbe.v5_9.fields.CurrencyField;
import omi.cme.globex.streamlined.sbe.v5_9.fields.MdFeedTypeField;
import omi.cme.globex.streamlined.sbe.v5_9.fields.ProductField;
import omi.cme.globex.streamlined.sbe.v5_9.fields.SecurityExchangeField;
import omi.cme.globex.streamlined.sbe.v5_9.fields.SecurityUpdateActionField;
import omi.cme.globex.streamlined.sbe.v5_9.fields.SymbolField;
import omi.cme.globex.streamlined.sbe.v5_9.structs.IndicesEventsGroups;
import omi.cme.globex.streamlined.sbe.v5_9.structs.InstAttribGroups;
import omi.cme.globex.streamlined.sbe.v5_9.types.Field;
import omi.cme.globex.streamlined.sbe.v5_9.types.Message;
import omi.cme.globex.streamlined.sbe.v5_9.types.PrintOptions;

/**
 * Represents the MdInstrumentDefinitionIndices message from the Streamlined protocol.
 *
 * <p>MDInstrumentDefinitionIndices</p>
 */
public final class MdInstrumentDefinitionIndices implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 71;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Md Instrument Definition Indices";

    /**
     * Instrument Name or Symbol.
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * Indicates the type of product the instrument is associated with in the message
     */
    private final ProductField product = new ProductField();

    /**
     * Market used to help identify an instrument
     */
    private final SecurityExchangeField securityExchange = new SecurityExchangeField();

    /**
     * Identifies the currency for the instrument traded.
     */
    private final CurrencyField currency = new CurrencyField();

    /**
     * Included on the message when a modification or deletion occurs.
     */
    private final SecurityUpdateActionField securityUpdateAction = new SecurityUpdateActionField();

    /**
     * Describes a class of service for a given data feed.
     */
    private final MdFeedTypeField mdFeedType = new MdFeedTypeField();

    /**
     * This value indicates the channel ID as defined in the XML configuration file.
     */
    private final ApplIdField applId = new ApplIdField();

    /**
     * NoInstAttrib Block
     */
    private final InstAttribGroups instAttribGroups = new InstAttribGroups();

    /**
     * NoEvents Block
     */
    private final IndicesEventsGroups indicesEventsGroups = new IndicesEventsGroups();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(symbol, product, securityExchange, currency, securityUpdateAction, mdFeedType, applId);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Instrument Name or Symbol.
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
    }

    /**
     * Indicates the type of product the instrument is associated with in the message
     *
     * @return the Product field
     */
    public ProductField product() {
        return product;
    }

    /**
     * Market used to help identify an instrument
     *
     * @return the SecurityExchange field
     */
    public SecurityExchangeField securityExchange() {
        return securityExchange;
    }

    /**
     * Identifies the currency for the instrument traded.
     *
     * @return the Currency field
     */
    public CurrencyField currency() {
        return currency;
    }

    /**
     * Included on the message when a modification or deletion occurs.
     *
     * @return the SecurityUpdateAction field
     */
    public SecurityUpdateActionField securityUpdateAction() {
        return securityUpdateAction;
    }

    /**
     * Describes a class of service for a given data feed.
     *
     * @return the MdFeedType field
     */
    public MdFeedTypeField mdFeedType() {
        return mdFeedType;
    }

    /**
     * This value indicates the channel ID as defined in the XML configuration file.
     *
     * @return the ApplId field
     */
    public ApplIdField applId() {
        return applId;
    }

    /**
     * NoInstAttrib Block
     *
     * @return the InstAttribGroups record
     */
    public InstAttribGroups instAttribGroups() {
        return instAttribGroups;
    }

    /**
     * NoEvents Block
     *
     * @return the IndicesEventsGroups record
     */
    public IndicesEventsGroups indicesEventsGroups() {
        return indicesEventsGroups;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + instAttribGroups.byteLength() - InstAttribGroups.MINIMUM_BYTE_LENGTH + indicesEventsGroups.byteLength() - IndicesEventsGroups.MINIMUM_BYTE_LENGTH;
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
        if (!symbol.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolField.BYTE_LENGTH;
        if (!product.parse(data, cursor)) {
            return false;
        }
        cursor += ProductField.BYTE_LENGTH;
        if (!securityExchange.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityExchangeField.BYTE_LENGTH;
        if (!currency.parse(data, cursor)) {
            return false;
        }
        cursor += CurrencyField.BYTE_LENGTH;
        if (!securityUpdateAction.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityUpdateActionField.BYTE_LENGTH;
        if (!mdFeedType.parse(data, cursor)) {
            return false;
        }
        cursor += MdFeedTypeField.BYTE_LENGTH;
        if (!applId.parse(data, cursor)) {
            return false;
        }
        cursor += ApplIdField.BYTE_LENGTH;
        if (!instAttribGroups.parseFrom(data, cursor, end - 4)) {
            return false;
        }
        cursor += instAttribGroups.byteLength();
        if (end - cursor < 4) {
            return false;
        }
        if (!indicesEventsGroups.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += indicesEventsGroups.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = symbol.encode(data, cursor);
        cursor = product.encode(data, cursor);
        cursor = securityExchange.encode(data, cursor);
        cursor = currency.encode(data, cursor);
        cursor = securityUpdateAction.encode(data, cursor);
        cursor = mdFeedType.encode(data, cursor);
        cursor = applId.encode(data, cursor);
        cursor = instAttribGroups.encode(data, cursor);
        cursor = indicesEventsGroups.encode(data, cursor);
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
        instAttribGroups.clear();
        indicesEventsGroups.clear();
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
            if (!field.isRecognized()) {
                return false;
            }
        }
        if (!instAttribGroups.isRecognized()) {
            return false;
        }
        return indicesEventsGroups.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        if (!instAttribGroups.isValid()) {
            return false;
        }
        if (!indicesEventsGroups.isValid()) {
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
        if (!symbol.isDecoded()) {
            return Optional.of(symbol);
        }
        if (!product.isDecoded()) {
            return Optional.of(product);
        }
        if (!securityExchange.isDecoded()) {
            return Optional.of(securityExchange);
        }
        if (!currency.isDecoded()) {
            return Optional.of(currency);
        }
        if (!securityUpdateAction.isDecoded()) {
            return Optional.of(securityUpdateAction);
        }
        if (!mdFeedType.isDecoded()) {
            return Optional.of(mdFeedType);
        }
        if (!applId.isDecoded()) {
            return Optional.of(applId);
        }
        if (!instAttribGroups.isDecoded()) {
            return instAttribGroups.failedAt();
        }
        if (!indicesEventsGroups.isDecoded()) {
            return indicesEventsGroups.failedAt();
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
            case "Symbol" -> Optional.of(symbol);
            case "Product" -> Optional.of(product);
            case "SecurityExchange" -> Optional.of(securityExchange);
            case "Currency" -> Optional.of(currency);
            case "SecurityUpdateAction" -> Optional.of(securityUpdateAction);
            case "MdFeedType" -> Optional.of(mdFeedType);
            case "ApplId" -> Optional.of(applId);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof MdInstrumentDefinitionIndices message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(instAttribGroups.diffFields(message.instAttribGroups));
        changed.addAll(indicesEventsGroups.diffFields(message.indicesEventsGroups));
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
            instAttribGroups.toFormattedString(builder, options);
            builder.append(", ");
            indicesEventsGroups.toFormattedString(builder, options);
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
        instAttribGroups.toFormattedString(builder, nested);
        indicesEventsGroups.toFormattedString(builder, nested);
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
        if (!(other instanceof MdInstrumentDefinitionIndices message)) {
            return false;
        }
        return fields.equals(message.fields) && instAttribGroups.equals(message.instAttribGroups) && indicesEventsGroups.equals(message.indicesEventsGroups);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, instAttribGroups, indicesEventsGroups);
    }
}
