package omi.databento.marketdata.normalized.dbn.v2.frames;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.IntStream;
import omi.databento.marketdata.normalized.dbn.v2.fields.DatasetField;
import omi.databento.marketdata.normalized.dbn.v2.fields.EndField;
import omi.databento.marketdata.normalized.dbn.v2.fields.LimitField;
import omi.databento.marketdata.normalized.dbn.v2.fields.MagicField;
import omi.databento.marketdata.normalized.dbn.v2.fields.MappingsCountField;
import omi.databento.marketdata.normalized.dbn.v2.fields.MetadataLengthField;
import omi.databento.marketdata.normalized.dbn.v2.fields.NotFoundCountField;
import omi.databento.marketdata.normalized.dbn.v2.fields.PartialCountField;
import omi.databento.marketdata.normalized.dbn.v2.fields.SchemaDefinitionLengthField;
import omi.databento.marketdata.normalized.dbn.v2.fields.SchemaField;
import omi.databento.marketdata.normalized.dbn.v2.fields.StartField;
import omi.databento.marketdata.normalized.dbn.v2.fields.StypeInField;
import omi.databento.marketdata.normalized.dbn.v2.fields.StypeOutField;
import omi.databento.marketdata.normalized.dbn.v2.fields.SymbolCstrLenField;
import omi.databento.marketdata.normalized.dbn.v2.fields.SymbolsCountField;
import omi.databento.marketdata.normalized.dbn.v2.fields.TsOutField;
import omi.databento.marketdata.normalized.dbn.v2.fields.VersionField;
import omi.databento.marketdata.normalized.dbn.v2.groups.NotFoundSymbolEntry;
import omi.databento.marketdata.normalized.dbn.v2.groups.NotFoundSymbolList;
import omi.databento.marketdata.normalized.dbn.v2.groups.PartialSymbolEntry;
import omi.databento.marketdata.normalized.dbn.v2.groups.PartialSymbolList;
import omi.databento.marketdata.normalized.dbn.v2.groups.SymbolEntry;
import omi.databento.marketdata.normalized.dbn.v2.groups.SymbolList;
import omi.databento.marketdata.normalized.dbn.v2.groups.SymbolMappingEntry;
import omi.databento.marketdata.normalized.dbn.v2.groups.SymbolMappingList;
import omi.databento.marketdata.normalized.dbn.v2.types.Field;
import omi.databento.marketdata.normalized.dbn.v2.types.Message;
import omi.databento.marketdata.normalized.dbn.v2.types.PrintOptions;
import omi.databento.marketdata.normalized.dbn.v2.types.SizedField;

/**
 * Represents the Metadata record of a Normalized File, which its decoder reads itself.
 *
 * <p>DBN metadata header, once at the start of a file or stream</p>
 */
public final class Metadata implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 128;

    /**
     * This message takes the rest of the bytes it is given, so where those bytes end is its own end.
     */
    public static final boolean RUNS_TO_END = true;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Metadata";

    /**
     * The DBN magic string
     */
    private final MagicField magic = new MagicField();

    /**
     * The DBN schema version number
     */
    private final VersionField version = new VersionField();

    /**
     * The length of the metadata after this field, in bytes
     */
    private final MetadataLengthField metadataLength = new MetadataLengthField();

    /**
     * The dataset code
     */
    private final DatasetField dataset = new DatasetField();

    /**
     * The data record schema; no value for a file of mixed schemas
     */
    private final SchemaField schema = new SchemaField();

    /**
     * The start time of query range in UNIX epoch nanoseconds
     */
    private final StartField start = new StartField();

    /**
     * The end time of query range in UNIX epoch nanoseconds; no value when unbounded
     */
    private final EndField endField = new EndField();

    /**
     * The maximum number of records to return; no value when unlimited
     */
    private final LimitField limit = new LimitField();

    /**
     * The input symbology type
     */
    private final StypeInField stypeIn = new StypeInField();

    /**
     * The output symbology type
     */
    private final StypeOutField stypeOut = new StypeOutField();

    /**
     * Whether every record carries a ts_out trailer, the live gateway send timestamp
     */
    private final TsOutField tsOut = new TsOutField();

    /**
     * The number of bytes in fixed-length symbol strings, including a null terminator byte; 71 in version 3
     */
    private final SymbolCstrLenField symbolCstrLen = new SymbolCstrLenField();

    /**
     * The length of the schema definition; always 0
     */
    private final SchemaDefinitionLengthField schemaDefinitionLength = new SchemaDefinitionLengthField();

    /**
     * The schema definition; always empty
     */
    private final SizedField schemaDefinition = new SizedField("SchemaDefinition", false);

    /**
     * The number of query input symbols
     */
    private final SymbolsCountField symbolsCount = new SymbolsCountField();

    /**
     * The number of symbols that did not resolve for at least one day in the query time range
     */
    private final PartialCountField partialCount = new PartialCountField();

    /**
     * The number of symbols that did not resolve for any day in the query time range
     */
    private final NotFoundCountField notFoundCount = new NotFoundCountField();

    /**
     * The number of symbol mappings
     */
    private final MappingsCountField mappingsCount = new MappingsCountField();

    /**
     * Padding to an 8 byte boundary
     */
    private final SizedField metadataPadding = new SizedField("MetadataPadding", false);

    /**
     * One of the query input symbols
     */
    private final SymbolList symbol = new SymbolList();

    /**
     * One of the symbols that did not resolve for at least one day in the query time range
     */
    private final PartialSymbolList partialSymbol = new PartialSymbolList();

    /**
     * One of the symbols that did not resolve for any day in the query time range
     */
    private final NotFoundSymbolList notFoundSymbol = new NotFoundSymbolList();

    /**
     * The mappings of one raw symbol
     */
    private final SymbolMappingList symbolMapping = new SymbolMappingList();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(magic, version, metadataLength, dataset, schema, start, endField, limit, stypeIn, stypeOut, tsOut, symbolCstrLen, schemaDefinitionLength, schemaDefinition, symbolsCount, partialCount, notFoundCount, mappingsCount, metadataPadding);

    private byte[] buffer;

    private boolean decoded;

    /**
     * The DBN magic string
     *
     * @return the Magic field
     */
    public MagicField magic() {
        return magic;
    }

    /**
     * The DBN schema version number
     *
     * @return the Version field
     */
    public VersionField version() {
        return version;
    }

    /**
     * The length of the metadata after this field, in bytes
     *
     * @return the MetadataLength field
     */
    public MetadataLengthField metadataLength() {
        return metadataLength;
    }

    /**
     * The dataset code
     *
     * @return the Dataset field
     */
    public DatasetField dataset() {
        return dataset;
    }

    /**
     * The data record schema; no value for a file of mixed schemas
     *
     * @return the Schema field
     */
    public SchemaField schema() {
        return schema;
    }

    /**
     * The start time of query range in UNIX epoch nanoseconds
     *
     * @return the Start field
     */
    public StartField start() {
        return start;
    }

    /**
     * The end time of query range in UNIX epoch nanoseconds; no value when unbounded
     *
     * @return the End field
     */
    public EndField endField() {
        return endField;
    }

    /**
     * The maximum number of records to return; no value when unlimited
     *
     * @return the Limit field
     */
    public LimitField limit() {
        return limit;
    }

    /**
     * The input symbology type
     *
     * @return the StypeIn field
     */
    public StypeInField stypeIn() {
        return stypeIn;
    }

    /**
     * The output symbology type
     *
     * @return the StypeOut field
     */
    public StypeOutField stypeOut() {
        return stypeOut;
    }

    /**
     * Whether every record carries a ts_out trailer, the live gateway send timestamp
     *
     * @return the TsOut field
     */
    public TsOutField tsOut() {
        return tsOut;
    }

    /**
     * The number of bytes in fixed-length symbol strings, including a null terminator byte; 71 in version 3
     *
     * @return the SymbolCstrLen field
     */
    public SymbolCstrLenField symbolCstrLen() {
        return symbolCstrLen;
    }

    /**
     * The length of the schema definition; always 0
     *
     * @return the SchemaDefinitionLength field
     */
    public SchemaDefinitionLengthField schemaDefinitionLength() {
        return schemaDefinitionLength;
    }

    /**
     * The schema definition; always empty
     *
     * @return the SchemaDefinition field
     */
    public SizedField schemaDefinition() {
        return schemaDefinition;
    }

    /**
     * The number of query input symbols
     *
     * @return the SymbolsCount field
     */
    public SymbolsCountField symbolsCount() {
        return symbolsCount;
    }

    /**
     * The number of symbols that did not resolve for at least one day in the query time range
     *
     * @return the PartialCount field
     */
    public PartialCountField partialCount() {
        return partialCount;
    }

    /**
     * The number of symbols that did not resolve for any day in the query time range
     *
     * @return the NotFoundCount field
     */
    public NotFoundCountField notFoundCount() {
        return notFoundCount;
    }

    /**
     * The number of symbol mappings
     *
     * @return the MappingsCount field
     */
    public MappingsCountField mappingsCount() {
        return mappingsCount;
    }

    /**
     * Padding to an 8 byte boundary
     *
     * @return the MetadataPadding field
     */
    public SizedField metadataPadding() {
        return metadataPadding;
    }

    /**
     * One of the query input symbols
     *
     * <p>Encode writes this list's size to the SymbolsCount field.</p>
     *
     * @return the Symbol entries
     */
    public SymbolList symbol() {
        return symbol;
    }

    /**
     * One of the symbols that did not resolve for at least one day in the query time range
     *
     * <p>Encode writes this list's size to the PartialCount field.</p>
     *
     * @return the PartialSymbol entries
     */
    public PartialSymbolList partialSymbol() {
        return partialSymbol;
    }

    /**
     * One of the symbols that did not resolve for any day in the query time range
     *
     * <p>Encode writes this list's size to the NotFoundCount field.</p>
     *
     * @return the NotFoundSymbol entries
     */
    public NotFoundSymbolList notFoundSymbol() {
        return notFoundSymbol;
    }

    /**
     * The mappings of one raw symbol
     *
     * <p>Encode writes this list's size to the MappingsCount field.</p>
     *
     * @return the SymbolMapping entries
     */
    public SymbolMappingList symbolMapping() {
        return symbolMapping;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + schemaDefinition.byteLength() + symbol.byteLength() + partialSymbol.byteLength() + notFoundSymbol.byteLength() + symbolMapping.byteLength() + metadataPadding.byteLength();
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
        IntStream.Builder runs = IntStream.builder();
        padding(runs, 0);
        return runs.build().toArray();
    }

    /**
     * Adds the declared padding runs, as offset and length pairs.
     *
     * @param runs   the destination
     * @param offset the offset of this class's first byte, relative to the start of the message
     * @return the offset just past this class's last byte
     */
    public int padding(IntStream.Builder runs, int offset) {
        int cursor = offset;
        cursor += 3;
        cursor += 1;
        cursor += 4;
        cursor += 16;
        cursor += 2;
        cursor += 8;
        cursor += 8;
        cursor += 8;
        cursor += 1;
        cursor += 1;
        cursor += 1;
        cursor += 2;
        runs.add(cursor).add(53);
        cursor += 53;
        cursor += 4;
        cursor += schemaDefinition.byteLength();
        cursor += 4;
        cursor += symbol.byteLength();
        cursor += 4;
        cursor += partialSymbol.byteLength();
        cursor += 4;
        cursor += notFoundSymbol.byteLength();
        cursor += 4;
        cursor += symbolMapping.byteLength();
        cursor += metadataPadding.byteLength();
        return cursor;
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.ofNullable(start.value());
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
        if (!magic.parse(data, cursor)) {
            return false;
        }
        cursor += MagicField.BYTE_LENGTH;
        if (!version.parse(data, cursor)) {
            return false;
        }
        cursor += VersionField.BYTE_LENGTH;
        if (!metadataLength.parse(data, cursor)) {
            return false;
        }
        cursor += MetadataLengthField.BYTE_LENGTH;
        long stated = metadataLength.value() + 8L;
        if (stated < MINIMUM_BYTE_LENGTH || stated > end - offset) {
            return false;
        }
        end = offset + (int) stated;
        if (!dataset.parse(data, cursor)) {
            return false;
        }
        cursor += DatasetField.BYTE_LENGTH;
        if (!schema.parse(data, cursor)) {
            return false;
        }
        cursor += SchemaField.BYTE_LENGTH;
        if (!start.parse(data, cursor)) {
            return false;
        }
        cursor += StartField.BYTE_LENGTH;
        if (!endField.parse(data, cursor)) {
            return false;
        }
        cursor += EndField.BYTE_LENGTH;
        if (!limit.parse(data, cursor)) {
            return false;
        }
        cursor += LimitField.BYTE_LENGTH;
        if (!stypeIn.parse(data, cursor)) {
            return false;
        }
        cursor += StypeInField.BYTE_LENGTH;
        if (!stypeOut.parse(data, cursor)) {
            return false;
        }
        cursor += StypeOutField.BYTE_LENGTH;
        if (!tsOut.parse(data, cursor)) {
            return false;
        }
        cursor += TsOutField.BYTE_LENGTH;
        if (!symbolCstrLen.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolCstrLenField.BYTE_LENGTH;
        cursor += 53; // padding
        if (!schemaDefinitionLength.parse(data, cursor)) {
            return false;
        }
        cursor += SchemaDefinitionLengthField.BYTE_LENGTH;
        if (!schemaDefinition.parse(data, cursor, schemaDefinitionLength.value(), end - 16)) {
            return false;
        }
        cursor += schemaDefinition.byteLength();
        if (end - cursor < 16) {
            return false;
        }
        if (!symbolsCount.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolsCountField.BYTE_LENGTH;
        if (!symbol.parse(data, cursor, end - 12, symbolsCount.value())) {
            return false;
        }
        cursor += symbol.byteLength();
        if (end - cursor < 12) {
            return false;
        }
        if (!partialCount.parse(data, cursor)) {
            return false;
        }
        cursor += PartialCountField.BYTE_LENGTH;
        if (!partialSymbol.parse(data, cursor, end - 8, partialCount.value())) {
            return false;
        }
        cursor += partialSymbol.byteLength();
        if (end - cursor < 8) {
            return false;
        }
        if (!notFoundCount.parse(data, cursor)) {
            return false;
        }
        cursor += NotFoundCountField.BYTE_LENGTH;
        if (!notFoundSymbol.parse(data, cursor, end - 4, notFoundCount.value())) {
            return false;
        }
        cursor += notFoundSymbol.byteLength();
        if (end - cursor < 4) {
            return false;
        }
        if (!mappingsCount.parse(data, cursor)) {
            return false;
        }
        cursor += MappingsCountField.BYTE_LENGTH;
        if (!symbolMapping.parse(data, cursor, end, mappingsCount.value())) {
            return false;
        }
        cursor += symbolMapping.byteLength();
        if (end - cursor < 0) {
            return false;
        }
        if (!metadataPadding.parse(data, cursor, (long) (end) - cursor, end)) {
            return false;
        }
        cursor += metadataPadding.byteLength();
        if (end - cursor < 0) {
            return false;
        }

        return cursor == end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        symbolsCount.value(symbol.size());
        partialCount.value(partialSymbol.size());
        notFoundCount.value(notFoundSymbol.size());
        mappingsCount.value(symbolMapping.size());
        schemaDefinitionLength.value((schemaDefinition.byteLength()));
        metadataLength.value((byteLength() - 8));
        int cursor = offset;
        cursor = magic.encode(data, cursor);
        cursor = version.encode(data, cursor);
        cursor = metadataLength.encode(data, cursor);
        cursor = dataset.encode(data, cursor);
        cursor = schema.encode(data, cursor);
        cursor = start.encode(data, cursor);
        cursor = endField.encode(data, cursor);
        cursor = limit.encode(data, cursor);
        cursor = stypeIn.encode(data, cursor);
        cursor = stypeOut.encode(data, cursor);
        cursor = tsOut.encode(data, cursor);
        cursor = symbolCstrLen.encode(data, cursor);
        if (buffer != null && buffer.length >= 108) {
            System.arraycopy(buffer, 55, data, cursor, 53); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 53, (byte) 0); // padding
        }
        cursor += 53;
        cursor = schemaDefinitionLength.encode(data, cursor);
        cursor = schemaDefinition.encode(data, cursor);
        cursor = symbolsCount.encode(data, cursor);
        cursor = symbol.encode(data, cursor);
        cursor = partialCount.encode(data, cursor);
        cursor = partialSymbol.encode(data, cursor);
        cursor = notFoundCount.encode(data, cursor);
        cursor = notFoundSymbol.encode(data, cursor);
        cursor = mappingsCount.encode(data, cursor);
        cursor = symbolMapping.encode(data, cursor);
        cursor = metadataPadding.encode(data, cursor);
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
        symbol.clear();
        partialSymbol.clear();
        notFoundSymbol.clear();
        symbolMapping.clear();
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
            if (field != metadataLength && field != schemaDefinitionLength && field != symbolsCount && field != partialCount && field != notFoundCount && field != mappingsCount && !field.isRecognized()) {
                return false;
            }
        }
        if (!symbol.isRecognized()) {
            return false;
        }
        if (!partialSymbol.isRecognized()) {
            return false;
        }
        if (!notFoundSymbol.isRecognized()) {
            return false;
        }
        return symbolMapping.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != metadataLength && field != schemaDefinitionLength && field != symbolsCount && field != partialCount && field != notFoundCount && field != mappingsCount && !field.isValid()) {
                return false;
            }
        }
        if (!symbol.isValid()) {
            return false;
        }
        if (!partialSymbol.isValid()) {
            return false;
        }
        if (!notFoundSymbol.isValid()) {
            return false;
        }
        if (!symbolMapping.isValid()) {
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
        if (!magic.isDecoded()) {
            return Optional.of(magic);
        }
        if (!version.isDecoded()) {
            return Optional.of(version);
        }
        if (!metadataLength.isDecoded()) {
            return Optional.of(metadataLength);
        }
        if (!dataset.isDecoded()) {
            return Optional.of(dataset);
        }
        if (!schema.isDecoded()) {
            return Optional.of(schema);
        }
        if (!start.isDecoded()) {
            return Optional.of(start);
        }
        if (!endField.isDecoded()) {
            return Optional.of(endField);
        }
        if (!limit.isDecoded()) {
            return Optional.of(limit);
        }
        if (!stypeIn.isDecoded()) {
            return Optional.of(stypeIn);
        }
        if (!stypeOut.isDecoded()) {
            return Optional.of(stypeOut);
        }
        if (!tsOut.isDecoded()) {
            return Optional.of(tsOut);
        }
        if (!symbolCstrLen.isDecoded()) {
            return Optional.of(symbolCstrLen);
        }
        if (!schemaDefinitionLength.isDecoded()) {
            return Optional.of(schemaDefinitionLength);
        }
        if (!symbolsCount.isDecoded()) {
            return Optional.of(symbolsCount);
        }
        if (!symbol.isDecoded()) {
            return Optional.of(symbol.failedEntry().flatMap(SymbolEntry::failedAt).orElse(symbolsCount));
        }
        if (!partialCount.isDecoded()) {
            return Optional.of(partialCount);
        }
        if (!partialSymbol.isDecoded()) {
            return Optional.of(partialSymbol.failedEntry().flatMap(PartialSymbolEntry::failedAt).orElse(partialCount));
        }
        if (!notFoundCount.isDecoded()) {
            return Optional.of(notFoundCount);
        }
        if (!notFoundSymbol.isDecoded()) {
            return Optional.of(notFoundSymbol.failedEntry().flatMap(NotFoundSymbolEntry::failedAt).orElse(notFoundCount));
        }
        if (!mappingsCount.isDecoded()) {
            return Optional.of(mappingsCount);
        }
        if (!symbolMapping.isDecoded()) {
            return Optional.of(symbolMapping.failedEntry().flatMap(SymbolMappingEntry::failedAt).orElse(mappingsCount));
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
            case "Magic" -> Optional.of(magic);
            case "Version" -> Optional.of(version);
            case "MetadataLength" -> Optional.of(metadataLength);
            case "Dataset" -> Optional.of(dataset);
            case "Schema" -> Optional.of(schema);
            case "Start" -> Optional.of(start);
            case "End" -> Optional.of(endField);
            case "Limit" -> Optional.of(limit);
            case "StypeIn" -> Optional.of(stypeIn);
            case "StypeOut" -> Optional.of(stypeOut);
            case "TsOut" -> Optional.of(tsOut);
            case "SymbolCstrLen" -> Optional.of(symbolCstrLen);
            case "SchemaDefinitionLength" -> Optional.of(schemaDefinitionLength);
            case "SchemaDefinition" -> Optional.of(schemaDefinition);
            case "SymbolsCount" -> Optional.of(symbolsCount);
            case "PartialCount" -> Optional.of(partialCount);
            case "NotFoundCount" -> Optional.of(notFoundCount);
            case "MappingsCount" -> Optional.of(mappingsCount);
            case "MetadataPadding" -> Optional.of(metadataPadding);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof Metadata message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(symbol.diffFields(message.symbol));
        changed.addAll(partialSymbol.diffFields(message.partialSymbol));
        changed.addAll(notFoundSymbol.diffFields(message.notFoundSymbol));
        changed.addAll(symbolMapping.diffFields(message.symbolMapping));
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
            symbol.toFormattedString(builder, options);
            builder.append(", ");
            partialSymbol.toFormattedString(builder, options);
            builder.append(", ");
            notFoundSymbol.toFormattedString(builder, options);
            builder.append(", ");
            symbolMapping.toFormattedString(builder, options);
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
        symbol.toFormattedString(builder, nested);
        partialSymbol.toFormattedString(builder, nested);
        notFoundSymbol.toFormattedString(builder, nested);
        symbolMapping.toFormattedString(builder, nested);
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
        if (!(other instanceof Metadata message)) {
            return false;
        }
        return fields.equals(message.fields) && symbol.equals(message.symbol) && partialSymbol.equals(message.partialSymbol) && notFoundSymbol.equals(message.notFoundSymbol) && symbolMapping.equals(message.symbolMapping);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, symbol, partialSymbol, notFoundSymbol, symbolMapping);
    }
}
