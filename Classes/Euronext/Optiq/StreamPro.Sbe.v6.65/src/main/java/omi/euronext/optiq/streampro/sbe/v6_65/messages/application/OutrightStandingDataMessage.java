package omi.euronext.optiq.streampro.sbe.v6_65.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.euronext.optiq.streampro.sbe.v6_65.fields.CfiOptionalField;
import omi.euronext.optiq.streampro.sbe.v6_65.fields.ContractSymbolIndexField;
import omi.euronext.optiq.streampro.sbe.v6_65.fields.DaysToExpiryField;
import omi.euronext.optiq.streampro.sbe.v6_65.fields.DerivativesInstrumentTradingCodeOptionalField;
import omi.euronext.optiq.streampro.sbe.v6_65.fields.DerivativesInstrumentTypeField;
import omi.euronext.optiq.streampro.sbe.v6_65.fields.ExpirationDateField;
import omi.euronext.optiq.streampro.sbe.v6_65.fields.ExpiryCycleTypeField;
import omi.euronext.optiq.streampro.sbe.v6_65.fields.InstrumentEventDateField;
import omi.euronext.optiq.streampro.sbe.v6_65.fields.IsinCodeField;
import omi.euronext.optiq.streampro.sbe.v6_65.fields.LastTradingDateField;
import omi.euronext.optiq.streampro.sbe.v6_65.fields.LotMultiplierField;
import omi.euronext.optiq.streampro.sbe.v6_65.fields.LotSizeField;
import omi.euronext.optiq.streampro.sbe.v6_65.fields.MaturityDateField;
import omi.euronext.optiq.streampro.sbe.v6_65.fields.MdSeqNumField;
import omi.euronext.optiq.streampro.sbe.v6_65.fields.RebroadcastIndicatorField;
import omi.euronext.optiq.streampro.sbe.v6_65.fields.StrikePriceField;
import omi.euronext.optiq.streampro.sbe.v6_65.fields.SymbolIndexField;
import omi.euronext.optiq.streampro.sbe.v6_65.fields.TradingUnitField;
import omi.euronext.optiq.streampro.sbe.v6_65.fields.UnderlyingDerivativesInstrumentTradingCodeField;
import omi.euronext.optiq.streampro.sbe.v6_65.fields.UnderlyingSymbolIndexField;
import omi.euronext.optiq.streampro.sbe.v6_65.structs.OutrightStandingDataMessageOutrightRepGroups;
import omi.euronext.optiq.streampro.sbe.v6_65.types.Field;
import omi.euronext.optiq.streampro.sbe.v6_65.types.Message;
import omi.euronext.optiq.streampro.sbe.v6_65.types.PrintOptions;

/**
 * Represents the OutrightStandingDataMessage message from the StreamPro protocol.
 *
 * <p>OutrightStandingDataMessage</p>
 */
public final class OutrightStandingDataMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 127;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Outright Standing Data Message";

    /**
     * mDSeqNum
     */
    private final MdSeqNumField mdSeqNum = new MdSeqNumField();

    /**
     * rebroadcastIndicator
     */
    private final RebroadcastIndicatorField rebroadcastIndicator = new RebroadcastIndicatorField();

    /**
     * symbolIndex
     */
    private final SymbolIndexField symbolIndex = new SymbolIndexField();

    /**
     * contractSymbolIndex
     */
    private final ContractSymbolIndexField contractSymbolIndex = new ContractSymbolIndexField();

    /**
     * instrumentEventDate
     */
    private final InstrumentEventDateField instrumentEventDate = new InstrumentEventDateField();

    /**
     * iSINCode
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * cFI
     */
    private final CfiOptionalField cfiOptional = new CfiOptionalField();

    /**
     * maturityDate
     */
    private final MaturityDateField maturityDate = new MaturityDateField();

    /**
     * lotSize
     */
    private final LotSizeField lotSize = new LotSizeField();

    /**
     * strikePrice
     */
    private final StrikePriceField strikePrice = new StrikePriceField();

    /**
     * lastTradingDate
     */
    private final LastTradingDateField lastTradingDate = new LastTradingDateField();

    /**
     * daysToExpiry
     */
    private final DaysToExpiryField daysToExpiry = new DaysToExpiryField();

    /**
     * derivativesInstrumentTradingCode
     */
    private final DerivativesInstrumentTradingCodeOptionalField derivativesInstrumentTradingCodeOptional = new DerivativesInstrumentTradingCodeOptionalField();

    /**
     * derivativesInstrumentType
     */
    private final DerivativesInstrumentTypeField derivativesInstrumentType = new DerivativesInstrumentTypeField();

    /**
     * expiryCycleType
     */
    private final ExpiryCycleTypeField expiryCycleType = new ExpiryCycleTypeField();

    /**
     * underlyingDerivativesInstrumentTradingCode
     */
    private final UnderlyingDerivativesInstrumentTradingCodeField underlyingDerivativesInstrumentTradingCode = new UnderlyingDerivativesInstrumentTradingCodeField();

    /**
     * underlyingSymbolIndex
     */
    private final UnderlyingSymbolIndexField underlyingSymbolIndex = new UnderlyingSymbolIndexField();

    /**
     * tradingUnit
     */
    private final TradingUnitField tradingUnit = new TradingUnitField();

    /**
     * lotMultiplier
     */
    private final LotMultiplierField lotMultiplier = new LotMultiplierField();

    /**
     * expirationDate
     */
    private final ExpirationDateField expirationDate = new ExpirationDateField();

    /**
     * OutrightRep Block
     */
    private final OutrightStandingDataMessageOutrightRepGroups outrightStandingDataMessageOutrightRepGroups = new OutrightStandingDataMessageOutrightRepGroups();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(mdSeqNum, rebroadcastIndicator, symbolIndex, contractSymbolIndex, instrumentEventDate, isinCode, cfiOptional, maturityDate, lotSize, strikePrice, lastTradingDate, daysToExpiry, derivativesInstrumentTradingCodeOptional, derivativesInstrumentType, expiryCycleType, underlyingDerivativesInstrumentTradingCode, underlyingSymbolIndex, tradingUnit, lotMultiplier, expirationDate);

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
     * symbolIndex
     *
     * @return the SymbolIndex field
     */
    public SymbolIndexField symbolIndex() {
        return symbolIndex;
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
     * instrumentEventDate
     *
     * @return the InstrumentEventDate field
     */
    public InstrumentEventDateField instrumentEventDate() {
        return instrumentEventDate;
    }

    /**
     * iSINCode
     *
     * @return the IsinCode field
     */
    public IsinCodeField isinCode() {
        return isinCode;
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
     * maturityDate
     *
     * @return the MaturityDate field
     */
    public MaturityDateField maturityDate() {
        return maturityDate;
    }

    /**
     * lotSize
     *
     * @return the LotSize field
     */
    public LotSizeField lotSize() {
        return lotSize;
    }

    /**
     * strikePrice
     *
     * @return the StrikePrice field
     */
    public StrikePriceField strikePrice() {
        return strikePrice;
    }

    /**
     * lastTradingDate
     *
     * @return the LastTradingDate field
     */
    public LastTradingDateField lastTradingDate() {
        return lastTradingDate;
    }

    /**
     * daysToExpiry
     *
     * @return the DaysToExpiry field
     */
    public DaysToExpiryField daysToExpiry() {
        return daysToExpiry;
    }

    /**
     * derivativesInstrumentTradingCode
     *
     * @return the DerivativesInstrumentTradingCodeOptional field
     */
    public DerivativesInstrumentTradingCodeOptionalField derivativesInstrumentTradingCodeOptional() {
        return derivativesInstrumentTradingCodeOptional;
    }

    /**
     * derivativesInstrumentType
     *
     * @return the DerivativesInstrumentType field
     */
    public DerivativesInstrumentTypeField derivativesInstrumentType() {
        return derivativesInstrumentType;
    }

    /**
     * expiryCycleType
     *
     * @return the ExpiryCycleType field
     */
    public ExpiryCycleTypeField expiryCycleType() {
        return expiryCycleType;
    }

    /**
     * underlyingDerivativesInstrumentTradingCode
     *
     * @return the UnderlyingDerivativesInstrumentTradingCode field
     */
    public UnderlyingDerivativesInstrumentTradingCodeField underlyingDerivativesInstrumentTradingCode() {
        return underlyingDerivativesInstrumentTradingCode;
    }

    /**
     * underlyingSymbolIndex
     *
     * @return the UnderlyingSymbolIndex field
     */
    public UnderlyingSymbolIndexField underlyingSymbolIndex() {
        return underlyingSymbolIndex;
    }

    /**
     * tradingUnit
     *
     * @return the TradingUnit field
     */
    public TradingUnitField tradingUnit() {
        return tradingUnit;
    }

    /**
     * lotMultiplier
     *
     * @return the LotMultiplier field
     */
    public LotMultiplierField lotMultiplier() {
        return lotMultiplier;
    }

    /**
     * expirationDate
     *
     * @return the ExpirationDate field
     */
    public ExpirationDateField expirationDate() {
        return expirationDate;
    }

    /**
     * OutrightRep Block
     *
     * @return the OutrightStandingDataMessageOutrightRepGroups record
     */
    public OutrightStandingDataMessageOutrightRepGroups outrightStandingDataMessageOutrightRepGroups() {
        return outrightStandingDataMessageOutrightRepGroups;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + outrightStandingDataMessageOutrightRepGroups.byteLength() - OutrightStandingDataMessageOutrightRepGroups.MINIMUM_BYTE_LENGTH;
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
        if (!symbolIndex.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolIndexField.BYTE_LENGTH;
        if (!contractSymbolIndex.parse(data, cursor)) {
            return false;
        }
        cursor += ContractSymbolIndexField.BYTE_LENGTH;
        if (!instrumentEventDate.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentEventDateField.BYTE_LENGTH;
        if (!isinCode.parse(data, cursor)) {
            return false;
        }
        cursor += IsinCodeField.BYTE_LENGTH;
        if (!cfiOptional.parse(data, cursor)) {
            return false;
        }
        cursor += CfiOptionalField.BYTE_LENGTH;
        if (!maturityDate.parse(data, cursor)) {
            return false;
        }
        cursor += MaturityDateField.BYTE_LENGTH;
        if (!lotSize.parse(data, cursor)) {
            return false;
        }
        cursor += LotSizeField.BYTE_LENGTH;
        if (!strikePrice.parse(data, cursor)) {
            return false;
        }
        cursor += StrikePriceField.BYTE_LENGTH;
        if (!lastTradingDate.parse(data, cursor)) {
            return false;
        }
        cursor += LastTradingDateField.BYTE_LENGTH;
        if (!daysToExpiry.parse(data, cursor)) {
            return false;
        }
        cursor += DaysToExpiryField.BYTE_LENGTH;
        if (!derivativesInstrumentTradingCodeOptional.parse(data, cursor)) {
            return false;
        }
        cursor += DerivativesInstrumentTradingCodeOptionalField.BYTE_LENGTH;
        if (!derivativesInstrumentType.parse(data, cursor)) {
            return false;
        }
        cursor += DerivativesInstrumentTypeField.BYTE_LENGTH;
        if (!expiryCycleType.parse(data, cursor)) {
            return false;
        }
        cursor += ExpiryCycleTypeField.BYTE_LENGTH;
        if (!underlyingDerivativesInstrumentTradingCode.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingDerivativesInstrumentTradingCodeField.BYTE_LENGTH;
        if (!underlyingSymbolIndex.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingSymbolIndexField.BYTE_LENGTH;
        if (!tradingUnit.parse(data, cursor)) {
            return false;
        }
        cursor += TradingUnitField.BYTE_LENGTH;
        if (!lotMultiplier.parse(data, cursor)) {
            return false;
        }
        cursor += LotMultiplierField.BYTE_LENGTH;
        if (!expirationDate.parse(data, cursor)) {
            return false;
        }
        cursor += ExpirationDateField.BYTE_LENGTH;
        if (!outrightStandingDataMessageOutrightRepGroups.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += outrightStandingDataMessageOutrightRepGroups.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = mdSeqNum.encode(data, cursor);
        cursor = rebroadcastIndicator.encode(data, cursor);
        cursor = symbolIndex.encode(data, cursor);
        cursor = contractSymbolIndex.encode(data, cursor);
        cursor = instrumentEventDate.encode(data, cursor);
        cursor = isinCode.encode(data, cursor);
        cursor = cfiOptional.encode(data, cursor);
        cursor = maturityDate.encode(data, cursor);
        cursor = lotSize.encode(data, cursor);
        cursor = strikePrice.encode(data, cursor);
        cursor = lastTradingDate.encode(data, cursor);
        cursor = daysToExpiry.encode(data, cursor);
        cursor = derivativesInstrumentTradingCodeOptional.encode(data, cursor);
        cursor = derivativesInstrumentType.encode(data, cursor);
        cursor = expiryCycleType.encode(data, cursor);
        cursor = underlyingDerivativesInstrumentTradingCode.encode(data, cursor);
        cursor = underlyingSymbolIndex.encode(data, cursor);
        cursor = tradingUnit.encode(data, cursor);
        cursor = lotMultiplier.encode(data, cursor);
        cursor = expirationDate.encode(data, cursor);
        cursor = outrightStandingDataMessageOutrightRepGroups.encode(data, cursor);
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
        outrightStandingDataMessageOutrightRepGroups.clear();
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
        return outrightStandingDataMessageOutrightRepGroups.isRecognized();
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
        if (!outrightStandingDataMessageOutrightRepGroups.isValid()) {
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
        if (!symbolIndex.isDecoded()) {
            return Optional.of(symbolIndex);
        }
        if (!contractSymbolIndex.isDecoded()) {
            return Optional.of(contractSymbolIndex);
        }
        if (!instrumentEventDate.isDecoded()) {
            return Optional.of(instrumentEventDate);
        }
        if (!isinCode.isDecoded()) {
            return Optional.of(isinCode);
        }
        if (!cfiOptional.isDecoded()) {
            return Optional.of(cfiOptional);
        }
        if (!maturityDate.isDecoded()) {
            return Optional.of(maturityDate);
        }
        if (!lotSize.isDecoded()) {
            return Optional.of(lotSize);
        }
        if (!strikePrice.isDecoded()) {
            return Optional.of(strikePrice);
        }
        if (!lastTradingDate.isDecoded()) {
            return Optional.of(lastTradingDate);
        }
        if (!daysToExpiry.isDecoded()) {
            return Optional.of(daysToExpiry);
        }
        if (!derivativesInstrumentTradingCodeOptional.isDecoded()) {
            return Optional.of(derivativesInstrumentTradingCodeOptional);
        }
        if (!derivativesInstrumentType.isDecoded()) {
            return Optional.of(derivativesInstrumentType);
        }
        if (!expiryCycleType.isDecoded()) {
            return Optional.of(expiryCycleType);
        }
        if (!underlyingDerivativesInstrumentTradingCode.isDecoded()) {
            return Optional.of(underlyingDerivativesInstrumentTradingCode);
        }
        if (!underlyingSymbolIndex.isDecoded()) {
            return Optional.of(underlyingSymbolIndex);
        }
        if (!tradingUnit.isDecoded()) {
            return Optional.of(tradingUnit);
        }
        if (!lotMultiplier.isDecoded()) {
            return Optional.of(lotMultiplier);
        }
        if (!expirationDate.isDecoded()) {
            return Optional.of(expirationDate);
        }
        if (!outrightStandingDataMessageOutrightRepGroups.isDecoded()) {
            return outrightStandingDataMessageOutrightRepGroups.failedAt();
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
            case "SymbolIndex" -> Optional.of(symbolIndex);
            case "ContractSymbolIndex" -> Optional.of(contractSymbolIndex);
            case "InstrumentEventDate" -> Optional.of(instrumentEventDate);
            case "IsinCode" -> Optional.of(isinCode);
            case "CfiOptional" -> Optional.of(cfiOptional);
            case "MaturityDate" -> Optional.of(maturityDate);
            case "LotSize" -> Optional.of(lotSize);
            case "StrikePrice" -> Optional.of(strikePrice);
            case "LastTradingDate" -> Optional.of(lastTradingDate);
            case "DaysToExpiry" -> Optional.of(daysToExpiry);
            case "DerivativesInstrumentTradingCodeOptional" -> Optional.of(derivativesInstrumentTradingCodeOptional);
            case "DerivativesInstrumentType" -> Optional.of(derivativesInstrumentType);
            case "ExpiryCycleType" -> Optional.of(expiryCycleType);
            case "UnderlyingDerivativesInstrumentTradingCode" -> Optional.of(underlyingDerivativesInstrumentTradingCode);
            case "UnderlyingSymbolIndex" -> Optional.of(underlyingSymbolIndex);
            case "TradingUnit" -> Optional.of(tradingUnit);
            case "LotMultiplier" -> Optional.of(lotMultiplier);
            case "ExpirationDate" -> Optional.of(expirationDate);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OutrightStandingDataMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(outrightStandingDataMessageOutrightRepGroups.diffFields(message.outrightStandingDataMessageOutrightRepGroups));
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
            outrightStandingDataMessageOutrightRepGroups.toFormattedString(builder, options);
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
        outrightStandingDataMessageOutrightRepGroups.toFormattedString(builder, nested);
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
        if (!(other instanceof OutrightStandingDataMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && outrightStandingDataMessageOutrightRepGroups.equals(message.outrightStandingDataMessageOutrightRepGroups);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, outrightStandingDataMessageOutrightRepGroups);
    }
}
