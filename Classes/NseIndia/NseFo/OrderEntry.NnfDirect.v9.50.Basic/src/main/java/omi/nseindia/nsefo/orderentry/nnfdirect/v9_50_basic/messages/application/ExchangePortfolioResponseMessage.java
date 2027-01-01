package omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.MoreRecordsField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.NoOfRecordsField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.groups.PortfolioDataEntry;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.groups.PortfolioDataList;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.Field;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.Message;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.PrintOptions;

/**
 * Represents the ExchangePortfolioResponseMessage message from the OrderEntry protocol.
 *
 * <p>Exchange defined portfolios, up to fifteen a packet</p>
 */
public final class ExchangePortfolioResponseMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 289;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Exchange Portfolio Response Message";

    /**
     * The number of entries that PortfolioData carries on the wire.
     */
    public static final int PORTFOLIO_DATA_COUNT = 15;

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 3, 1 };

    /**
     * Number of portfolio records filled in
     */
    private final NoOfRecordsField noOfRecords = new NoOfRecordsField();

    /**
     * Y if more records follow in the next packet, N on the last
     */
    private final MoreRecordsField moreRecords = new MoreRecordsField();

    /**
     * PORTFOLIO_DATA
     */
    private final PortfolioDataList portfolioData = new PortfolioDataList(PORTFOLIO_DATA_COUNT);

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(noOfRecords, moreRecords);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Number of portfolio records filled in
     *
     * @return the NoOfRecords field
     */
    public NoOfRecordsField noOfRecords() {
        return noOfRecords;
    }

    /**
     * Y if more records follow in the next packet, N on the last
     *
     * @return the MoreRecords field
     */
    public MoreRecordsField moreRecords() {
        return moreRecords;
    }

    /**
     * PORTFOLIO_DATA
     *
     * <p>This list always holds 15 entries: replace one with {@code set}, or set the values of those it holds.</p>
     *
     * @return the PortfolioData entries
     */
    public PortfolioDataList portfolioData() {
        return portfolioData;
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
        return PADDING.clone();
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
        if (!noOfRecords.parse(data, cursor)) {
            return false;
        }
        cursor += NoOfRecordsField.BYTE_LENGTH;
        if (!moreRecords.parse(data, cursor)) {
            return false;
        }
        cursor += MoreRecordsField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!portfolioData.parse(data, cursor, end, PORTFOLIO_DATA_COUNT)) {
            return false;
        }
        cursor += portfolioData.byteLength();

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = noOfRecords.encode(data, cursor);
        cursor = moreRecords.encode(data, cursor);
        if (buffer != null && buffer.length >= 4) {
            System.arraycopy(buffer, 3, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = portfolioData.encode(data, cursor);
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
        portfolioData.clear();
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
        return portfolioData.isRecognized();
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
        if (!portfolioData.isValid()) {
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
        if (!noOfRecords.isDecoded()) {
            return Optional.of(noOfRecords);
        }
        if (!moreRecords.isDecoded()) {
            return Optional.of(moreRecords);
        }
        if (!portfolioData.isDecoded()) {
            return portfolioData.failedEntry().flatMap(PortfolioDataEntry::failedAt);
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
            case "NoOfRecords" -> Optional.of(noOfRecords);
            case "MoreRecords" -> Optional.of(moreRecords);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ExchangePortfolioResponseMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(portfolioData.diffFields(message.portfolioData));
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
            portfolioData.toFormattedString(builder, options);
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
        portfolioData.toFormattedString(builder, nested);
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
        if (!(other instanceof ExchangePortfolioResponseMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && portfolioData.equals(message.portfolioData);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, portfolioData);
    }
}
