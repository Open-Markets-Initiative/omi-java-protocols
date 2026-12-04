package omi.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.fields.MdStreamIdField;
import omi.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.fields.StockNumField;
import omi.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.fields.TradingPhaseCodeField;
import omi.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.types.Field;
import omi.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.types.GroupEntry;
import omi.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.types.PrintOptions;

/**
 * One entry of the MdStreamIDs repeating group.
 *
 * <p>One entry per market data category carried on the channel</p>
 */
public final class MdStreamIDsEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 15;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "MdStreamIDs";

    /**
     * Market data category
     */
    private final MdStreamIdField mdStreamId = new MdStreamIdField();

    /**
     * Number of securities
     */
    private final StockNumField stockNum = new StockNumField();

    /**
     * Trading phase code of the product. Only the first two characters are used: character 0 is the phase, S = start before the open, O = opening call auction, T = continuous trading, E = closed, H = temporary halt, V = volatility interruption; character 1 is 0 = cannot trade normally (before the open, suspended all day or after the close) or 1 = can trade normally
     */
    private final TradingPhaseCodeField tradingPhaseCode = new TradingPhaseCodeField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(mdStreamId, stockNum, tradingPhaseCode);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Market data category
     *
     * @return the MdStreamId field
     */
    public MdStreamIdField mdStreamId() {
        return mdStreamId;
    }

    /**
     * Number of securities
     *
     * @return the StockNum field
     */
    public StockNumField stockNum() {
        return stockNum;
    }

    /**
     * Trading phase code of the product. Only the first two characters are used: character 0 is the phase, S = start before the open, O = opening call auction, T = continuous trading, E = closed, H = temporary halt, V = volatility interruption; character 1 is 0 = cannot trade normally (before the open, suspended all day or after the close) or 1 = can trade normally
     *
     * @return the TradingPhaseCode field
     */
    public TradingPhaseCodeField tradingPhaseCode() {
        return tradingPhaseCode;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this entry's declared padding runs, as consecutive offset and length pairs relative to the start of the entry.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a entry assembled from values. Use this to check a received entry's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return new int[0];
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
        if (!mdStreamId.parse(data, cursor)) {
            return false;
        }
        cursor += MdStreamIdField.BYTE_LENGTH;
        if (!stockNum.parse(data, cursor)) {
            return false;
        }
        cursor += StockNumField.BYTE_LENGTH;
        return tradingPhaseCode.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = mdStreamId.encode(data, cursor);
        cursor = stockNum.encode(data, cursor);
        cursor = tradingPhaseCode.encode(data, cursor);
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
     * Returns a copy of the bytes this entry was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the entry bytes, or empty when no decode has been attempted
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
            case "MdStreamId" -> Optional.of(mdStreamId);
            case "StockNum" -> Optional.of(stockNum);
            case "TradingPhaseCode" -> Optional.of(tradingPhaseCode);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof MdStreamIDsEntry message)) {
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
     * Appends this entry's formatted representation.
     *
     * <p>The identifier form renders the entry name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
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
        if (!(other instanceof MdStreamIDsEntry message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
