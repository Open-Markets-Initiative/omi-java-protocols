package omi.euronext.optiq.marketdatagateway.sbe.v5_35.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.euronext.optiq.marketdatagateway.sbe.v5_35.fields.EmmField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_35.fields.EventTimeField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_35.fields.IndexLevelField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_35.fields.IndexLevelTypeField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_35.fields.IndexPriceCodeField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_35.fields.MdSeqNumField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_35.fields.NumTradedInstrumentsField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_35.fields.PctgOfCapitalizationField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_35.fields.PrctVarfromPrevCloseField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_35.fields.RebroadcastIndicatorField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_35.fields.SymbolIndexField;
import omi.euronext.optiq.marketdatagateway.sbe.v5_35.types.Field;
import omi.euronext.optiq.marketdatagateway.sbe.v5_35.types.Message;
import omi.euronext.optiq.marketdatagateway.sbe.v5_35.types.PrintOptions;

/**
 * Represents the RealTimeIndexMessage message from the MarketDataGateway protocol.
 *
 * <p>RealTimeIndexMessage</p>
 */
public final class RealTimeIndexMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 50;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Real Time Index Message";

    /**
     * mDSeqNum
     */
    private final MdSeqNumField mdSeqNum = new MdSeqNumField();

    /**
     * rebroadcastIndicator
     */
    private final RebroadcastIndicatorField rebroadcastIndicator = new RebroadcastIndicatorField();

    /**
     * eMM
     */
    private final EmmField emm = new EmmField();

    /**
     * eventTime
     */
    private final EventTimeField eventTime = new EventTimeField();

    /**
     * symbolIndex
     */
    private final SymbolIndexField symbolIndex = new SymbolIndexField();

    /**
     * indexLevel
     */
    private final IndexLevelField indexLevel = new IndexLevelField();

    /**
     * pctgOfCapitalization
     */
    private final PctgOfCapitalizationField pctgOfCapitalization = new PctgOfCapitalizationField();

    /**
     * prctVarfromPrevClose
     */
    private final PrctVarfromPrevCloseField prctVarfromPrevClose = new PrctVarfromPrevCloseField();

    /**
     * numTradedInstruments
     */
    private final NumTradedInstrumentsField numTradedInstruments = new NumTradedInstrumentsField();

    /**
     * indexLevelType
     */
    private final IndexLevelTypeField indexLevelType = new IndexLevelTypeField();

    /**
     * indexPriceCode
     */
    private final IndexPriceCodeField indexPriceCode = new IndexPriceCodeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(mdSeqNum, rebroadcastIndicator, emm, eventTime, symbolIndex, indexLevel, pctgOfCapitalization, prctVarfromPrevClose, numTradedInstruments, indexLevelType, indexPriceCode);

    private byte[] buffer;

    private boolean decoded;

    /**
     * mDSeqNum
     *
     * @return the MdSeqNum field
     */
    public MdSeqNumField mdSeqNum() {
        return mdSeqNum;
    }

    /**
     * rebroadcastIndicator
     *
     * @return the RebroadcastIndicator field
     */
    public RebroadcastIndicatorField rebroadcastIndicator() {
        return rebroadcastIndicator;
    }

    /**
     * eMM
     *
     * @return the Emm field
     */
    public EmmField emm() {
        return emm;
    }

    /**
     * eventTime
     *
     * @return the EventTime field
     */
    public EventTimeField eventTime() {
        return eventTime;
    }

    /**
     * symbolIndex
     *
     * @return the SymbolIndex field
     */
    public SymbolIndexField symbolIndex() {
        return symbolIndex;
    }

    /**
     * indexLevel
     *
     * @return the IndexLevel field
     */
    public IndexLevelField indexLevel() {
        return indexLevel;
    }

    /**
     * pctgOfCapitalization
     *
     * @return the PctgOfCapitalization field
     */
    public PctgOfCapitalizationField pctgOfCapitalization() {
        return pctgOfCapitalization;
    }

    /**
     * prctVarfromPrevClose
     *
     * @return the PrctVarfromPrevClose field
     */
    public PrctVarfromPrevCloseField prctVarfromPrevClose() {
        return prctVarfromPrevClose;
    }

    /**
     * numTradedInstruments
     *
     * @return the NumTradedInstruments field
     */
    public NumTradedInstrumentsField numTradedInstruments() {
        return numTradedInstruments;
    }

    /**
     * indexLevelType
     *
     * @return the IndexLevelType field
     */
    public IndexLevelTypeField indexLevelType() {
        return indexLevelType;
    }

    /**
     * indexPriceCode
     *
     * @return the IndexPriceCode field
     */
    public IndexPriceCodeField indexPriceCode() {
        return indexPriceCode;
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
        return Optional.ofNullable(eventTime.value());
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
        if (!mdSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += MdSeqNumField.BYTE_LENGTH;
        if (!rebroadcastIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += RebroadcastIndicatorField.BYTE_LENGTH;
        if (!emm.parse(data, cursor)) {
            return false;
        }
        cursor += EmmField.BYTE_LENGTH;
        if (!eventTime.parse(data, cursor)) {
            return false;
        }
        cursor += EventTimeField.BYTE_LENGTH;
        if (!symbolIndex.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolIndexField.BYTE_LENGTH;
        if (!indexLevel.parse(data, cursor)) {
            return false;
        }
        cursor += IndexLevelField.BYTE_LENGTH;
        if (!pctgOfCapitalization.parse(data, cursor)) {
            return false;
        }
        cursor += PctgOfCapitalizationField.BYTE_LENGTH;
        if (!prctVarfromPrevClose.parse(data, cursor)) {
            return false;
        }
        cursor += PrctVarfromPrevCloseField.BYTE_LENGTH;
        if (!numTradedInstruments.parse(data, cursor)) {
            return false;
        }
        cursor += NumTradedInstrumentsField.BYTE_LENGTH;
        if (!indexLevelType.parse(data, cursor)) {
            return false;
        }
        cursor += IndexLevelTypeField.BYTE_LENGTH;
        return indexPriceCode.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = mdSeqNum.encode(data, cursor);
        cursor = rebroadcastIndicator.encode(data, cursor);
        cursor = emm.encode(data, cursor);
        cursor = eventTime.encode(data, cursor);
        cursor = symbolIndex.encode(data, cursor);
        cursor = indexLevel.encode(data, cursor);
        cursor = pctgOfCapitalization.encode(data, cursor);
        cursor = prctVarfromPrevClose.encode(data, cursor);
        cursor = numTradedInstruments.encode(data, cursor);
        cursor = indexLevelType.encode(data, cursor);
        cursor = indexPriceCode.encode(data, cursor);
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
            case "MdSeqNum" -> Optional.of(mdSeqNum);
            case "RebroadcastIndicator" -> Optional.of(rebroadcastIndicator);
            case "Emm" -> Optional.of(emm);
            case "EventTime" -> Optional.of(eventTime);
            case "SymbolIndex" -> Optional.of(symbolIndex);
            case "IndexLevel" -> Optional.of(indexLevel);
            case "PctgOfCapitalization" -> Optional.of(pctgOfCapitalization);
            case "PrctVarfromPrevClose" -> Optional.of(prctVarfromPrevClose);
            case "NumTradedInstruments" -> Optional.of(numTradedInstruments);
            case "IndexLevelType" -> Optional.of(indexLevelType);
            case "IndexPriceCode" -> Optional.of(indexPriceCode);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof RealTimeIndexMessage message)) {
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
        if (!(other instanceof RealTimeIndexMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
