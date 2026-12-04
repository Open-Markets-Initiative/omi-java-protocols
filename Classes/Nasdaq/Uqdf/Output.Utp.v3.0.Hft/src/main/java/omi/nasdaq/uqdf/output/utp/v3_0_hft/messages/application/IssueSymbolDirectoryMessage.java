package omi.nasdaq.uqdf.output.utp.v3_0_hft.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nasdaq.uqdf.output.utp.v3_0_hft.fields.AuthenticityField;
import omi.nasdaq.uqdf.output.utp.v3_0_hft.fields.FinancialStatusIndicatorField;
import omi.nasdaq.uqdf.output.utp.v3_0_hft.fields.IssueNameField;
import omi.nasdaq.uqdf.output.utp.v3_0_hft.fields.IssueSubtypeField;
import omi.nasdaq.uqdf.output.utp.v3_0_hft.fields.IssueTypeField;
import omi.nasdaq.uqdf.output.utp.v3_0_hft.fields.MarketTierField;
import omi.nasdaq.uqdf.output.utp.v3_0_hft.fields.OldSymbolField;
import omi.nasdaq.uqdf.output.utp.v3_0_hft.fields.RoundLotSizeField;
import omi.nasdaq.uqdf.output.utp.v3_0_hft.fields.ShortSaleThresholdIndicatorField;
import omi.nasdaq.uqdf.output.utp.v3_0_hft.fields.SymbolLongField;
import omi.nasdaq.uqdf.output.utp.v3_0_hft.types.Field;
import omi.nasdaq.uqdf.output.utp.v3_0_hft.types.Message;
import omi.nasdaq.uqdf.output.utp.v3_0_hft.types.PrintOptions;

/**
 * Represents the IssueSymbolDirectoryMessage message from the Output protocol.
 *
 * <p>Issue Symbol Directory Message providing reference data for NASDAQ-listed securities</p>
 */
public final class IssueSymbolDirectoryMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 61;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Issue Symbol Directory Message";

    /**
     * Security symbol
     */
    private final SymbolLongField symbolLong = new SymbolLongField();

    /**
     * Old Symbol
     */
    private final OldSymbolField oldSymbol = new OldSymbolField();

    /**
     * Issue Name
     */
    private final IssueNameField issueName = new IssueNameField();

    /**
     * Issue Type
     */
    private final IssueTypeField issueType = new IssueTypeField();

    /**
     * Issue Subtype
     */
    private final IssueSubtypeField issueSubtype = new IssueSubtypeField();

    /**
     * Market Tier
     */
    private final MarketTierField marketTier = new MarketTierField();

    /**
     * Authenticity
     */
    private final AuthenticityField authenticity = new AuthenticityField();

    /**
     * Short Sale Threshold Indicator
     */
    private final ShortSaleThresholdIndicatorField shortSaleThresholdIndicator = new ShortSaleThresholdIndicatorField();

    /**
     * Round Lot Size (00001 to 99999)
     */
    private final RoundLotSizeField roundLotSize = new RoundLotSizeField();

    /**
     * Financial Status Indicator
     */
    private final FinancialStatusIndicatorField financialStatusIndicator = new FinancialStatusIndicatorField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(symbolLong, oldSymbol, issueName, issueType, issueSubtype, marketTier, authenticity, shortSaleThresholdIndicator, roundLotSize, financialStatusIndicator);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Security symbol
     *
     * @return the SymbolLong field
     */
    public SymbolLongField symbolLong() {
        return symbolLong;
    }

    /**
     * Old Symbol
     *
     * @return the OldSymbol field
     */
    public OldSymbolField oldSymbol() {
        return oldSymbol;
    }

    /**
     * Issue Name
     *
     * @return the IssueName field
     */
    public IssueNameField issueName() {
        return issueName;
    }

    /**
     * Issue Type
     *
     * @return the IssueType field
     */
    public IssueTypeField issueType() {
        return issueType;
    }

    /**
     * Issue Subtype
     *
     * @return the IssueSubtype field
     */
    public IssueSubtypeField issueSubtype() {
        return issueSubtype;
    }

    /**
     * Market Tier
     *
     * @return the MarketTier field
     */
    public MarketTierField marketTier() {
        return marketTier;
    }

    /**
     * Authenticity
     *
     * @return the Authenticity field
     */
    public AuthenticityField authenticity() {
        return authenticity;
    }

    /**
     * Short Sale Threshold Indicator
     *
     * @return the ShortSaleThresholdIndicator field
     */
    public ShortSaleThresholdIndicatorField shortSaleThresholdIndicator() {
        return shortSaleThresholdIndicator;
    }

    /**
     * Round Lot Size (00001 to 99999)
     *
     * @return the RoundLotSize field
     */
    public RoundLotSizeField roundLotSize() {
        return roundLotSize;
    }

    /**
     * Financial Status Indicator
     *
     * @return the FinancialStatusIndicator field
     */
    public FinancialStatusIndicatorField financialStatusIndicator() {
        return financialStatusIndicator;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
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

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!symbolLong.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolLongField.BYTE_LENGTH;
        if (!oldSymbol.parse(data, cursor)) {
            return false;
        }
        cursor += OldSymbolField.BYTE_LENGTH;
        if (!issueName.parse(data, cursor)) {
            return false;
        }
        cursor += IssueNameField.BYTE_LENGTH;
        if (!issueType.parse(data, cursor)) {
            return false;
        }
        cursor += IssueTypeField.BYTE_LENGTH;
        if (!issueSubtype.parse(data, cursor)) {
            return false;
        }
        cursor += IssueSubtypeField.BYTE_LENGTH;
        if (!marketTier.parse(data, cursor)) {
            return false;
        }
        cursor += MarketTierField.BYTE_LENGTH;
        if (!authenticity.parse(data, cursor)) {
            return false;
        }
        cursor += AuthenticityField.BYTE_LENGTH;
        if (!shortSaleThresholdIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += ShortSaleThresholdIndicatorField.BYTE_LENGTH;
        if (!roundLotSize.parse(data, cursor)) {
            return false;
        }
        cursor += RoundLotSizeField.BYTE_LENGTH;
        return financialStatusIndicator.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = symbolLong.encode(data, cursor);
        cursor = oldSymbol.encode(data, cursor);
        cursor = issueName.encode(data, cursor);
        cursor = issueType.encode(data, cursor);
        cursor = issueSubtype.encode(data, cursor);
        cursor = marketTier.encode(data, cursor);
        cursor = authenticity.encode(data, cursor);
        cursor = shortSaleThresholdIndicator.encode(data, cursor);
        cursor = roundLotSize.encode(data, cursor);
        cursor = financialStatusIndicator.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[BYTE_LENGTH];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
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
        for (Field field : fields) {
            if (!field.isDecoded()) {
                return Optional.of(field);
            }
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
            case "SymbolLong" -> Optional.of(symbolLong);
            case "OldSymbol" -> Optional.of(oldSymbol);
            case "IssueName" -> Optional.of(issueName);
            case "IssueType" -> Optional.of(issueType);
            case "IssueSubtype" -> Optional.of(issueSubtype);
            case "MarketTier" -> Optional.of(marketTier);
            case "Authenticity" -> Optional.of(authenticity);
            case "ShortSaleThresholdIndicator" -> Optional.of(shortSaleThresholdIndicator);
            case "RoundLotSize" -> Optional.of(roundLotSize);
            case "FinancialStatusIndicator" -> Optional.of(financialStatusIndicator);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof IssueSymbolDirectoryMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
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
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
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
        if (!(other instanceof IssueSymbolDirectoryMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
