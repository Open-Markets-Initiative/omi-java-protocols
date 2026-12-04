package omi.euronext.optiq.streampro.sbe.v6_65.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.euronext.optiq.streampro.sbe.v6_65.fields.CfiOptionalField;
import omi.euronext.optiq.streampro.sbe.v6_65.fields.ContractSymbolIndexField;
import omi.euronext.optiq.streampro.sbe.v6_65.fields.DerivativesInstrumentTradingCodeField;
import omi.euronext.optiq.streampro.sbe.v6_65.fields.EmmField;
import omi.euronext.optiq.streampro.sbe.v6_65.fields.ExchangeCodeField;
import omi.euronext.optiq.streampro.sbe.v6_65.fields.MaturityDateField;
import omi.euronext.optiq.streampro.sbe.v6_65.fields.MdSeqNumField;
import omi.euronext.optiq.streampro.sbe.v6_65.fields.RebroadcastIndicatorField;
import omi.euronext.optiq.streampro.sbe.v6_65.fields.StrategyCodeField;
import omi.euronext.optiq.streampro.sbe.v6_65.fields.SymbolIndexField;
import omi.euronext.optiq.streampro.sbe.v6_65.structs.StrategyStandingDataMessageStrategyStandingDatarep1Groups;
import omi.euronext.optiq.streampro.sbe.v6_65.types.Field;
import omi.euronext.optiq.streampro.sbe.v6_65.types.Message;
import omi.euronext.optiq.streampro.sbe.v6_65.types.PrintOptions;

/**
 * Represents the StrategyStandingDataMessage message from the StreamPro protocol.
 *
 * <p>StrategyStandingDataMessage</p>
 */
public final class StrategyStandingDataMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 54;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Strategy Standing Data Message";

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
     * symbolIndex
     */
    private final SymbolIndexField symbolIndex = new SymbolIndexField();

    /**
     * derivativesInstrumentTradingCode
     */
    private final DerivativesInstrumentTradingCodeField derivativesInstrumentTradingCode = new DerivativesInstrumentTradingCodeField();

    /**
     * exchangeCode
     */
    private final ExchangeCodeField exchangeCode = new ExchangeCodeField();

    /**
     * maturityDate
     */
    private final MaturityDateField maturityDate = new MaturityDateField();

    /**
     * strategyCode
     */
    private final StrategyCodeField strategyCode = new StrategyCodeField();

    /**
     * contractSymbolIndex
     */
    private final ContractSymbolIndexField contractSymbolIndex = new ContractSymbolIndexField();

    /**
     * cFI
     */
    private final CfiOptionalField cfiOptional = new CfiOptionalField();

    /**
     * StrategyStandingDatarep1 Block
     */
    private final StrategyStandingDataMessageStrategyStandingDatarep1Groups strategyStandingDataMessageStrategyStandingDatarep1Groups = new StrategyStandingDataMessageStrategyStandingDatarep1Groups();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(mdSeqNum, rebroadcastIndicator, emm, symbolIndex, derivativesInstrumentTradingCode, exchangeCode, maturityDate, strategyCode, contractSymbolIndex, cfiOptional);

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
     * symbolIndex
     *
     * @return the SymbolIndex field
     */
    public SymbolIndexField symbolIndex() {
        return symbolIndex;
    }

    /**
     * derivativesInstrumentTradingCode
     *
     * @return the DerivativesInstrumentTradingCode field
     */
    public DerivativesInstrumentTradingCodeField derivativesInstrumentTradingCode() {
        return derivativesInstrumentTradingCode;
    }

    /**
     * exchangeCode
     *
     * @return the ExchangeCode field
     */
    public ExchangeCodeField exchangeCode() {
        return exchangeCode;
    }

    /**
     * maturityDate
     *
     * @return the MaturityDate field
     */
    public MaturityDateField maturityDate() {
        return maturityDate;
    }

    /**
     * strategyCode
     *
     * @return the StrategyCode field
     */
    public StrategyCodeField strategyCode() {
        return strategyCode;
    }

    /**
     * contractSymbolIndex
     *
     * @return the ContractSymbolIndex field
     */
    public ContractSymbolIndexField contractSymbolIndex() {
        return contractSymbolIndex;
    }

    /**
     * cFI
     *
     * @return the CfiOptional field
     */
    public CfiOptionalField cfiOptional() {
        return cfiOptional;
    }

    /**
     * StrategyStandingDatarep1 Block
     *
     * @return the StrategyStandingDataMessageStrategyStandingDatarep1Groups record
     */
    public StrategyStandingDataMessageStrategyStandingDatarep1Groups strategyStandingDataMessageStrategyStandingDatarep1Groups() {
        return strategyStandingDataMessageStrategyStandingDatarep1Groups;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + strategyStandingDataMessageStrategyStandingDatarep1Groups.byteLength() - StrategyStandingDataMessageStrategyStandingDatarep1Groups.MINIMUM_BYTE_LENGTH;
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
        if (!symbolIndex.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolIndexField.BYTE_LENGTH;
        if (!derivativesInstrumentTradingCode.parse(data, cursor)) {
            return false;
        }
        cursor += DerivativesInstrumentTradingCodeField.BYTE_LENGTH;
        if (!exchangeCode.parse(data, cursor)) {
            return false;
        }
        cursor += ExchangeCodeField.BYTE_LENGTH;
        if (!maturityDate.parse(data, cursor)) {
            return false;
        }
        cursor += MaturityDateField.BYTE_LENGTH;
        if (!strategyCode.parse(data, cursor)) {
            return false;
        }
        cursor += StrategyCodeField.BYTE_LENGTH;
        if (!contractSymbolIndex.parse(data, cursor)) {
            return false;
        }
        cursor += ContractSymbolIndexField.BYTE_LENGTH;
        if (!cfiOptional.parse(data, cursor)) {
            return false;
        }
        cursor += CfiOptionalField.BYTE_LENGTH;
        if (!strategyStandingDataMessageStrategyStandingDatarep1Groups.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += strategyStandingDataMessageStrategyStandingDatarep1Groups.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = mdSeqNum.encode(data, cursor);
        cursor = rebroadcastIndicator.encode(data, cursor);
        cursor = emm.encode(data, cursor);
        cursor = symbolIndex.encode(data, cursor);
        cursor = derivativesInstrumentTradingCode.encode(data, cursor);
        cursor = exchangeCode.encode(data, cursor);
        cursor = maturityDate.encode(data, cursor);
        cursor = strategyCode.encode(data, cursor);
        cursor = contractSymbolIndex.encode(data, cursor);
        cursor = cfiOptional.encode(data, cursor);
        cursor = strategyStandingDataMessageStrategyStandingDatarep1Groups.encode(data, cursor);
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
        strategyStandingDataMessageStrategyStandingDatarep1Groups.clear();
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
        return strategyStandingDataMessageStrategyStandingDatarep1Groups.isRecognized();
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
        if (!strategyStandingDataMessageStrategyStandingDatarep1Groups.isValid()) {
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
        if (!mdSeqNum.isDecoded()) {
            return Optional.of(mdSeqNum);
        }
        if (!rebroadcastIndicator.isDecoded()) {
            return Optional.of(rebroadcastIndicator);
        }
        if (!emm.isDecoded()) {
            return Optional.of(emm);
        }
        if (!symbolIndex.isDecoded()) {
            return Optional.of(symbolIndex);
        }
        if (!derivativesInstrumentTradingCode.isDecoded()) {
            return Optional.of(derivativesInstrumentTradingCode);
        }
        if (!exchangeCode.isDecoded()) {
            return Optional.of(exchangeCode);
        }
        if (!maturityDate.isDecoded()) {
            return Optional.of(maturityDate);
        }
        if (!strategyCode.isDecoded()) {
            return Optional.of(strategyCode);
        }
        if (!contractSymbolIndex.isDecoded()) {
            return Optional.of(contractSymbolIndex);
        }
        if (!cfiOptional.isDecoded()) {
            return Optional.of(cfiOptional);
        }
        if (!strategyStandingDataMessageStrategyStandingDatarep1Groups.isDecoded()) {
            return strategyStandingDataMessageStrategyStandingDatarep1Groups.failedAt();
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
            case "SymbolIndex" -> Optional.of(symbolIndex);
            case "DerivativesInstrumentTradingCode" -> Optional.of(derivativesInstrumentTradingCode);
            case "ExchangeCode" -> Optional.of(exchangeCode);
            case "MaturityDate" -> Optional.of(maturityDate);
            case "StrategyCode" -> Optional.of(strategyCode);
            case "ContractSymbolIndex" -> Optional.of(contractSymbolIndex);
            case "CfiOptional" -> Optional.of(cfiOptional);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof StrategyStandingDataMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(strategyStandingDataMessageStrategyStandingDatarep1Groups.diffFields(message.strategyStandingDataMessageStrategyStandingDatarep1Groups));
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
            strategyStandingDataMessageStrategyStandingDatarep1Groups.toFormattedString(builder, options);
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
        strategyStandingDataMessageStrategyStandingDatarep1Groups.toFormattedString(builder, nested);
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
        if (!(other instanceof StrategyStandingDataMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && strategyStandingDataMessageStrategyStandingDatarep1Groups.equals(message.strategyStandingDataMessageStrategyStandingDatarep1Groups);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, strategyStandingDataMessageStrategyStandingDatarep1Groups);
    }
}
