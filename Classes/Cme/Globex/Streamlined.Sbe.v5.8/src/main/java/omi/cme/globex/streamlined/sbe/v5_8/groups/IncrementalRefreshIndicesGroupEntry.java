package omi.cme.globex.streamlined.sbe.v5_8.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.cme.globex.streamlined.sbe.v5_8.fields.IndicesOpenCloseSettlFlagField;
import omi.cme.globex.streamlined.sbe.v5_8.fields.MdEntryCodeField;
import omi.cme.globex.streamlined.sbe.v5_8.fields.MdEntryDateField;
import omi.cme.globex.streamlined.sbe.v5_8.fields.MdEntrySizeOptionalField;
import omi.cme.globex.streamlined.sbe.v5_8.fields.MdEntryTimeField;
import omi.cme.globex.streamlined.sbe.v5_8.fields.MdEntryTypeIndicesField;
import omi.cme.globex.streamlined.sbe.v5_8.fields.ReferenceIdField;
import omi.cme.globex.streamlined.sbe.v5_8.fields.RptSeqField;
import omi.cme.globex.streamlined.sbe.v5_8.fields.SymbolField;
import omi.cme.globex.streamlined.sbe.v5_8.fields.YieldTypeField;
import omi.cme.globex.streamlined.sbe.v5_8.structs.MdEntryPxDecimal;
import omi.cme.globex.streamlined.sbe.v5_8.structs.NetChgPrevDay;
import omi.cme.globex.streamlined.sbe.v5_8.structs.NetPctChg;
import omi.cme.globex.streamlined.sbe.v5_8.structs.PercentTrading;
import omi.cme.globex.streamlined.sbe.v5_8.structs.Yield;
import omi.cme.globex.streamlined.sbe.v5_8.types.Field;
import omi.cme.globex.streamlined.sbe.v5_8.types.GroupEntry;
import omi.cme.globex.streamlined.sbe.v5_8.types.PrintOptions;

/**
 * One entry of the IncrementalRefreshIndicesGroup repeating group.
 *
 * <p>Number of entries in Market Data message</p>
 */
public final class IncrementalRefreshIndicesGroupEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 176;

    /**
     * The width of this entry's fixed part, which its block length states on the wire.
     */
    public static final int ROOT_BYTE_LENGTH = 176;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "IncrementalRefreshIndicesGroup";

    /**
     * Indicates Market Data Entry Type
     */
    private final MdEntryTypeIndicesField mdEntryTypeIndices = new MdEntryTypeIndicesField();

    /**
     * Sequence number per Index update
     */
    private final RptSeqField rptSeq = new RptSeqField();

    /**
     * Quantity or volume represented by the Market Data Entry
     */
    private final MdEntrySizeOptionalField mdEntrySizeOptional = new MdEntrySizeOptionalField();

    /**
     * Instrument Name or Symbol.
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * Indicates whether the price is preliminary or previous day
     */
    private final IndicesOpenCloseSettlFlagField indicesOpenCloseSettlFlag = new IndicesOpenCloseSettlFlagField();

    /**
     * Type of yield
     */
    private final YieldTypeField yieldType = new YieldTypeField();

    /**
     * List of conditions describing a index value
     */
    private final MdEntryCodeField mdEntryCode = new MdEntryCodeField();

    /**
     * Indicates Market Data Entry Date
     */
    private final MdEntryDateField mdEntryDate = new MdEntryDateField();

    /**
     * Indicates Market Data Entry Timestamp
     */
    private final MdEntryTimeField mdEntryTime = new MdEntryTimeField();

    /**
     * For future use
     */
    private final ReferenceIdField referenceId = new ReferenceIdField();

    /**
     * Number of entries in Market Data message
     */
    private final MdEntryPxDecimal mdEntryPxDecimal = new MdEntryPxDecimal();

    /**
     * Number of entries in Market Data message
     */
    private final Yield yield = new Yield();

    /**
     * Number of entries in Market Data message
     */
    private final NetChgPrevDay netChgPrevDay = new NetChgPrevDay();

    /**
     * Number of entries in Market Data message
     */
    private final NetPctChg netPctChg = new NetPctChg();

    /**
     * Number of entries in Market Data message
     */
    private final PercentTrading percentTrading = new PercentTrading();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(mdEntryTypeIndices), List.<Field>of(rptSeq), mdEntryPxDecimal.fields(), List.<Field>of(mdEntrySizeOptional), List.<Field>of(symbol), List.<Field>of(indicesOpenCloseSettlFlag), List.<Field>of(yieldType), yield.fields(), netChgPrevDay.fields(), netPctChg.fields(), percentTrading.fields(), List.<Field>of(mdEntryCode), List.<Field>of(mdEntryDate), List.<Field>of(mdEntryTime), List.<Field>of(referenceId)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Indicates Market Data Entry Type
     *
     * @return the MdEntryTypeIndices field
     */
    public MdEntryTypeIndicesField mdEntryTypeIndices() {
        return mdEntryTypeIndices;
    }

    /**
     * Sequence number per Index update
     *
     * @return the RptSeq field
     */
    public RptSeqField rptSeq() {
        return rptSeq;
    }

    /**
     * Quantity or volume represented by the Market Data Entry
     *
     * @return the MdEntrySizeOptional field
     */
    public MdEntrySizeOptionalField mdEntrySizeOptional() {
        return mdEntrySizeOptional;
    }

    /**
     * Instrument Name or Symbol.
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
    }

    /**
     * Indicates whether the price is preliminary or previous day
     *
     * @return the IndicesOpenCloseSettlFlag field
     */
    public IndicesOpenCloseSettlFlagField indicesOpenCloseSettlFlag() {
        return indicesOpenCloseSettlFlag;
    }

    /**
     * Type of yield
     *
     * @return the YieldType field
     */
    public YieldTypeField yieldType() {
        return yieldType;
    }

    /**
     * List of conditions describing a index value
     *
     * @return the MdEntryCode field
     */
    public MdEntryCodeField mdEntryCode() {
        return mdEntryCode;
    }

    /**
     * Indicates Market Data Entry Date
     *
     * @return the MdEntryDate field
     */
    public MdEntryDateField mdEntryDate() {
        return mdEntryDate;
    }

    /**
     * Indicates Market Data Entry Timestamp
     *
     * @return the MdEntryTime field
     */
    public MdEntryTimeField mdEntryTime() {
        return mdEntryTime;
    }

    /**
     * For future use
     *
     * @return the ReferenceId field
     */
    public ReferenceIdField referenceId() {
        return referenceId;
    }

    private int wireBlock = ROOT_BYTE_LENGTH;

    private byte[] blockTrailer = new byte[0];

    /**
     * Sets the width the wire gives this entry's fixed part, as the list holding it states.
     *
     * @param wireBlock the width in bytes
     */
    public void wireBlock(int wireBlock) {
        this.wireBlock = wireBlock;
    }

    /**
     * Returns the bytes of this entry's known fields that lie wholly inside its block.
     *
     * @return the width in bytes; a field past it is absent
     */
    public int knownBytes() {
        if (wireBlock >= 176) {
            return 176;
        }
        if (wireBlock >= 126) {
            return 126;
        }
        if (wireBlock >= 122) {
            return 122;
        }
        if (wireBlock >= 118) {
            return 118;
        }
        if (wireBlock >= 117) {
            return 117;
        }
        if (wireBlock >= 108) {
            return 108;
        }
        if (wireBlock >= 99) {
            return 99;
        }
        if (wireBlock >= 90) {
            return 90;
        }
        if (wireBlock >= 81) {
            return 81;
        }
        if (wireBlock >= 73) {
            return 73;
        }
        if (wireBlock >= 72) {
            return 72;
        }
        if (wireBlock >= 22) {
            return 22;
        }
        if (wireBlock >= 14) {
            return 14;
        }
        if (wireBlock >= 5) {
            return 5;
        }
        if (wireBlock >= 1) {
            return 1;
        }
        return 0;
    }

    /**
     * Returns what this entry's block held past the fields this class knows.
     *
     * @return a copy of those bytes, empty when the block held no more
     */
    public byte[] blockTrailer() {
        return blockTrailer.clone();
    }

    /**
     * Number of entries in Market Data message
     *
     * @return the MdEntryPxDecimal record
     */
    public MdEntryPxDecimal mdEntryPxDecimal() {
        return mdEntryPxDecimal;
    }

    /**
     * Number of entries in Market Data message
     *
     * @return the Yield record
     */
    public Yield yield() {
        return yield;
    }

    /**
     * Number of entries in Market Data message
     *
     * @return the NetChgPrevDay record
     */
    public NetChgPrevDay netChgPrevDay() {
        return netChgPrevDay;
    }

    /**
     * Number of entries in Market Data message
     *
     * @return the NetPctChg record
     */
    public NetPctChg netPctChg() {
        return netPctChg;
    }

    /**
     * Number of entries in Market Data message
     *
     * @return the PercentTrading record
     */
    public PercentTrading percentTrading() {
        return percentTrading;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH - ROOT_BYTE_LENGTH + wireBlock;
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
        return parseBlock(data, offset, end, ROOT_BYTE_LENGTH);
    }

    /**
     * Decodes this entry given the width the wire states for its fixed part.
     *
     * @param data   the buffer to decode from
     * @param offset the index of this entry's first byte
     * @param end    the index just past the last byte this entry may read
     * @param block  the width of the fixed part
     * @return true when every field inside the block, and what follows it, decoded
     */
    public boolean parseBlock(byte[] data, int offset, int end, int block) {
        clear();
        this.wireBlock = block;
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH - ROOT_BYTE_LENGTH + wireBlock) {
            return false;
        }

        int cursor = offset;
        int known = knownBytes();
        if (known >= 1) {
            if (!mdEntryTypeIndices.parse(data, cursor)) {
                return false;
            }
            cursor += MdEntryTypeIndicesField.BYTE_LENGTH;
        }
        if (known >= 5) {
            if (!rptSeq.parse(data, cursor)) {
                return false;
            }
            cursor += RptSeqField.BYTE_LENGTH;
        }
        if (known >= 14) {
            if (!mdEntryPxDecimal.parseFrom(data, cursor, end)) {
                return false;
            }
            cursor += mdEntryPxDecimal.byteLength();
        }
        if (known >= 22) {
            if (!mdEntrySizeOptional.parse(data, cursor)) {
                return false;
            }
            cursor += MdEntrySizeOptionalField.BYTE_LENGTH;
        }
        if (known >= 72) {
            if (!symbol.parse(data, cursor)) {
                return false;
            }
            cursor += SymbolField.BYTE_LENGTH;
        }
        if (known >= 73) {
            if (!indicesOpenCloseSettlFlag.parse(data, cursor)) {
                return false;
            }
            cursor += IndicesOpenCloseSettlFlagField.BYTE_LENGTH;
        }
        if (known >= 81) {
            if (!yieldType.parse(data, cursor)) {
                return false;
            }
            cursor += YieldTypeField.BYTE_LENGTH;
        }
        if (known >= 90) {
            if (!yield.parseFrom(data, cursor, end)) {
                return false;
            }
            cursor += yield.byteLength();
        }
        if (known >= 99) {
            if (!netChgPrevDay.parseFrom(data, cursor, end)) {
                return false;
            }
            cursor += netChgPrevDay.byteLength();
        }
        if (known >= 108) {
            if (!netPctChg.parseFrom(data, cursor, end)) {
                return false;
            }
            cursor += netPctChg.byteLength();
        }
        if (known >= 117) {
            if (!percentTrading.parseFrom(data, cursor, end)) {
                return false;
            }
            cursor += percentTrading.byteLength();
        }
        if (known >= 118) {
            if (!mdEntryCode.parse(data, cursor)) {
                return false;
            }
            cursor += MdEntryCodeField.BYTE_LENGTH;
        }
        if (known >= 122) {
            if (!mdEntryDate.parse(data, cursor)) {
                return false;
            }
            cursor += MdEntryDateField.BYTE_LENGTH;
        }
        if (known >= 126) {
            if (!mdEntryTime.parse(data, cursor)) {
                return false;
            }
            cursor += MdEntryTimeField.BYTE_LENGTH;
        }
        if (known >= 176) {
            if (!referenceId.parse(data, cursor)) {
                return false;
            }
            cursor += ReferenceIdField.BYTE_LENGTH;
        }
        if (wireBlock > known) {
            this.blockTrailer = Arrays.copyOfRange(data, offset + known, offset + wireBlock);
        }
        cursor = offset + wireBlock;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        int known = knownBytes();
        if (known >= 1) {
            cursor = mdEntryTypeIndices.encode(data, cursor);
        }
        if (known >= 5) {
            cursor = rptSeq.encode(data, cursor);
        }
        if (known >= 14) {
            cursor = mdEntryPxDecimal.encode(data, cursor);
        }
        if (known >= 22) {
            cursor = mdEntrySizeOptional.encode(data, cursor);
        }
        if (known >= 72) {
            cursor = symbol.encode(data, cursor);
        }
        if (known >= 73) {
            cursor = indicesOpenCloseSettlFlag.encode(data, cursor);
        }
        if (known >= 81) {
            cursor = yieldType.encode(data, cursor);
        }
        if (known >= 90) {
            cursor = yield.encode(data, cursor);
        }
        if (known >= 99) {
            cursor = netChgPrevDay.encode(data, cursor);
        }
        if (known >= 108) {
            cursor = netPctChg.encode(data, cursor);
        }
        if (known >= 117) {
            cursor = percentTrading.encode(data, cursor);
        }
        if (known >= 118) {
            cursor = mdEntryCode.encode(data, cursor);
        }
        if (known >= 122) {
            cursor = mdEntryDate.encode(data, cursor);
        }
        if (known >= 126) {
            cursor = mdEntryTime.encode(data, cursor);
        }
        if (known >= 176) {
            cursor = referenceId.encode(data, cursor);
        }
        int kept = Math.min(blockTrailer.length, wireBlock - known);
        System.arraycopy(blockTrailer, 0, data, offset + known, kept);
        Arrays.fill(data, offset + known + kept, offset + wireBlock, (byte) 0);
        cursor = offset + wireBlock;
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
        mdEntryPxDecimal.clear();
        yield.clear();
        netChgPrevDay.clear();
        netPctChg.clear();
        percentTrading.clear();
        this.blockTrailer = new byte[0];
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
            if ((!decoded || field.hasValue()) && !field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if ((!decoded || field.hasValue()) && !field.isValid()) {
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
            case "MdEntryTypeIndices" -> Optional.of(mdEntryTypeIndices);
            case "RptSeq" -> Optional.of(rptSeq);
            case "MdEntrySizeOptional" -> Optional.of(mdEntrySizeOptional);
            case "Symbol" -> Optional.of(symbol);
            case "IndicesOpenCloseSettlFlag" -> Optional.of(indicesOpenCloseSettlFlag);
            case "YieldType" -> Optional.of(yieldType);
            case "MdEntryCode" -> Optional.of(mdEntryCode);
            case "MdEntryDate" -> Optional.of(mdEntryDate);
            case "MdEntryTime" -> Optional.of(mdEntryTime);
            case "ReferenceId" -> Optional.of(referenceId);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof IncrementalRefreshIndicesGroupEntry message)) {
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
        if (!(other instanceof IncrementalRefreshIndicesGroupEntry message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
