package omi.moex.asts.instrumentdefinitions.simba.v1_13.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.moex.asts.instrumentdefinitions.simba.v1_13.fields.BaseSwapPxField;
import omi.moex.asts.instrumentdefinitions.simba.v1_13.fields.BoardField;
import omi.moex.asts.instrumentdefinitions.simba.v1_13.fields.CurrencyField;
import omi.moex.asts.instrumentdefinitions.simba.v1_13.fields.FaceValueField;
import omi.moex.asts.instrumentdefinitions.simba.v1_13.fields.HighLimitPxField;
import omi.moex.asts.instrumentdefinitions.simba.v1_13.fields.LotDividerField;
import omi.moex.asts.instrumentdefinitions.simba.v1_13.fields.LowLimitPxField;
import omi.moex.asts.instrumentdefinitions.simba.v1_13.fields.MarketSegmentIdField;
import omi.moex.asts.instrumentdefinitions.simba.v1_13.fields.MinPriceIncrementField;
import omi.moex.asts.instrumentdefinitions.simba.v1_13.fields.PricePrecisionField;
import omi.moex.asts.instrumentdefinitions.simba.v1_13.fields.RoundLotField;
import omi.moex.asts.instrumentdefinitions.simba.v1_13.fields.SecStatusField;
import omi.moex.asts.instrumentdefinitions.simba.v1_13.fields.SecurityTypeField;
import omi.moex.asts.instrumentdefinitions.simba.v1_13.fields.SettlCurrencyField;
import omi.moex.asts.instrumentdefinitions.simba.v1_13.fields.SettlTypeField;
import omi.moex.asts.instrumentdefinitions.simba.v1_13.fields.SymbolField;
import omi.moex.asts.instrumentdefinitions.simba.v1_13.fields.TotNumReportsField;
import omi.moex.asts.instrumentdefinitions.simba.v1_13.fields.TradingSessionIdField;
import omi.moex.asts.instrumentdefinitions.simba.v1_13.fields.TradingSessionSubIdField;
import omi.moex.asts.instrumentdefinitions.simba.v1_13.structs.EncodedSecurityDesc;
import omi.moex.asts.instrumentdefinitions.simba.v1_13.structs.EncodedShortSecurityDesc;
import omi.moex.asts.instrumentdefinitions.simba.v1_13.structs.SecurityDesc;
import omi.moex.asts.instrumentdefinitions.simba.v1_13.structs.SettlDate1;
import omi.moex.asts.instrumentdefinitions.simba.v1_13.structs.SettlDate2;
import omi.moex.asts.instrumentdefinitions.simba.v1_13.types.Field;
import omi.moex.asts.instrumentdefinitions.simba.v1_13.types.Message;
import omi.moex.asts.instrumentdefinitions.simba.v1_13.types.PrintOptions;

/**
 * Represents the SecurityDefinitionMessage message from the InstrumentDefinitions protocol.
 *
 * <p>SecurityDefinitionMessage</p>
 */
public final class SecurityDefinitionMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 111;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Security Definition Message";

    /**
     * TotNumReports
     */
    private final TotNumReportsField totNumReports = new TotNumReportsField();

    /**
     * Board
     */
    private final BoardField board = new BoardField();

    /**
     * Symbol
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * TradingSessionID
     */
    private final TradingSessionIdField tradingSessionId = new TradingSessionIdField();

    /**
     * TradingSessionSubID
     */
    private final TradingSessionSubIdField tradingSessionSubId = new TradingSessionSubIdField();

    /**
     * SecurityType
     */
    private final SecurityTypeField securityType = new SecurityTypeField();

    /**
     * RoundLot
     */
    private final RoundLotField roundLot = new RoundLotField();

    /**
     * LotDivider
     */
    private final LotDividerField lotDivider = new LotDividerField();

    /**
     * PricePrecision
     */
    private final PricePrecisionField pricePrecision = new PricePrecisionField();

    /**
     * MinPriceIncrement
     */
    private final MinPriceIncrementField minPriceIncrement = new MinPriceIncrementField();

    /**
     * Currency
     */
    private final CurrencyField currency = new CurrencyField();

    /**
     * FaceValue
     */
    private final FaceValueField faceValue = new FaceValueField();

    /**
     * SettlCurrency
     */
    private final SettlCurrencyField settlCurrency = new SettlCurrencyField();

    /**
     * SettlType
     */
    private final SettlTypeField settlType = new SettlTypeField();

    /**
     * BaseSwapPx
     */
    private final BaseSwapPxField baseSwapPx = new BaseSwapPxField();

    /**
     * MarketSegmentID
     */
    private final MarketSegmentIdField marketSegmentId = new MarketSegmentIdField();

    /**
     * LowLimitPx
     */
    private final LowLimitPxField lowLimitPx = new LowLimitPxField();

    /**
     * HighLimitPx
     */
    private final HighLimitPxField highLimitPx = new HighLimitPxField();

    /**
     * SecStatus
     */
    private final SecStatusField secStatus = new SecStatusField();

    /**
     * SecurityDefinitionMessage
     */
    private final SettlDate1 settlDate1 = new SettlDate1();

    /**
     * SecurityDefinitionMessage
     */
    private final SettlDate2 settlDate2 = new SettlDate2();

    /**
     * EncodedSecurityDesc data struct
     */
    private final EncodedSecurityDesc encodedSecurityDesc = new EncodedSecurityDesc();

    /**
     * SecurityDesc data struct
     */
    private final SecurityDesc securityDesc = new SecurityDesc();

    /**
     * EncodedShortSecurityDesc data struct
     */
    private final EncodedShortSecurityDesc encodedShortSecurityDesc = new EncodedShortSecurityDesc();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(totNumReports), List.<Field>of(board), List.<Field>of(symbol), List.<Field>of(tradingSessionId), List.<Field>of(tradingSessionSubId), List.<Field>of(securityType), List.<Field>of(roundLot), List.<Field>of(lotDivider), List.<Field>of(pricePrecision), List.<Field>of(minPriceIncrement), List.<Field>of(currency), List.<Field>of(faceValue), List.<Field>of(settlCurrency), settlDate1.fields(), settlDate2.fields(), List.<Field>of(settlType), List.<Field>of(baseSwapPx), List.<Field>of(marketSegmentId), List.<Field>of(lowLimitPx), List.<Field>of(highLimitPx), List.<Field>of(secStatus), encodedSecurityDesc.fields(), securityDesc.fields(), encodedShortSecurityDesc.fields()).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * TotNumReports
     *
     * @return the TotNumReports field
     */
    public TotNumReportsField totNumReports() {
        return totNumReports;
    }

    /**
     * Board
     *
     * @return the Board field
     */
    public BoardField board() {
        return board;
    }

    /**
     * Symbol
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
    }

    /**
     * TradingSessionID
     *
     * @return the TradingSessionId field
     */
    public TradingSessionIdField tradingSessionId() {
        return tradingSessionId;
    }

    /**
     * TradingSessionSubID
     *
     * @return the TradingSessionSubId field
     */
    public TradingSessionSubIdField tradingSessionSubId() {
        return tradingSessionSubId;
    }

    /**
     * SecurityType
     *
     * @return the SecurityType field
     */
    public SecurityTypeField securityType() {
        return securityType;
    }

    /**
     * RoundLot
     *
     * @return the RoundLot field
     */
    public RoundLotField roundLot() {
        return roundLot;
    }

    /**
     * LotDivider
     *
     * @return the LotDivider field
     */
    public LotDividerField lotDivider() {
        return lotDivider;
    }

    /**
     * PricePrecision
     *
     * @return the PricePrecision field
     */
    public PricePrecisionField pricePrecision() {
        return pricePrecision;
    }

    /**
     * MinPriceIncrement
     *
     * @return the MinPriceIncrement field
     */
    public MinPriceIncrementField minPriceIncrement() {
        return minPriceIncrement;
    }

    /**
     * Currency
     *
     * @return the Currency field
     */
    public CurrencyField currency() {
        return currency;
    }

    /**
     * FaceValue
     *
     * @return the FaceValue field
     */
    public FaceValueField faceValue() {
        return faceValue;
    }

    /**
     * SettlCurrency
     *
     * @return the SettlCurrency field
     */
    public SettlCurrencyField settlCurrency() {
        return settlCurrency;
    }

    /**
     * SettlType
     *
     * @return the SettlType field
     */
    public SettlTypeField settlType() {
        return settlType;
    }

    /**
     * BaseSwapPx
     *
     * @return the BaseSwapPx field
     */
    public BaseSwapPxField baseSwapPx() {
        return baseSwapPx;
    }

    /**
     * MarketSegmentID
     *
     * @return the MarketSegmentId field
     */
    public MarketSegmentIdField marketSegmentId() {
        return marketSegmentId;
    }

    /**
     * LowLimitPx
     *
     * @return the LowLimitPx field
     */
    public LowLimitPxField lowLimitPx() {
        return lowLimitPx;
    }

    /**
     * HighLimitPx
     *
     * @return the HighLimitPx field
     */
    public HighLimitPxField highLimitPx() {
        return highLimitPx;
    }

    /**
     * SecStatus
     *
     * @return the SecStatus field
     */
    public SecStatusField secStatus() {
        return secStatus;
    }

    /**
     * SecurityDefinitionMessage
     *
     * @return the SettlDate1 record
     */
    public SettlDate1 settlDate1() {
        return settlDate1;
    }

    /**
     * SecurityDefinitionMessage
     *
     * @return the SettlDate2 record
     */
    public SettlDate2 settlDate2() {
        return settlDate2;
    }

    /**
     * EncodedSecurityDesc data struct
     *
     * @return the EncodedSecurityDesc record
     */
    public EncodedSecurityDesc encodedSecurityDesc() {
        return encodedSecurityDesc;
    }

    /**
     * SecurityDesc data struct
     *
     * @return the SecurityDesc record
     */
    public SecurityDesc securityDesc() {
        return securityDesc;
    }

    /**
     * EncodedShortSecurityDesc data struct
     *
     * @return the EncodedShortSecurityDesc record
     */
    public EncodedShortSecurityDesc encodedShortSecurityDesc() {
        return encodedShortSecurityDesc;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + encodedSecurityDesc.byteLength() - EncodedSecurityDesc.MINIMUM_BYTE_LENGTH + securityDesc.byteLength() - SecurityDesc.MINIMUM_BYTE_LENGTH + encodedShortSecurityDesc.byteLength() - EncodedShortSecurityDesc.MINIMUM_BYTE_LENGTH;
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
        if (!totNumReports.parse(data, cursor)) {
            return false;
        }
        cursor += TotNumReportsField.BYTE_LENGTH;
        if (!board.parse(data, cursor)) {
            return false;
        }
        cursor += BoardField.BYTE_LENGTH;
        if (!symbol.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolField.BYTE_LENGTH;
        if (!tradingSessionId.parse(data, cursor)) {
            return false;
        }
        cursor += TradingSessionIdField.BYTE_LENGTH;
        if (!tradingSessionSubId.parse(data, cursor)) {
            return false;
        }
        cursor += TradingSessionSubIdField.BYTE_LENGTH;
        if (!securityType.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityTypeField.BYTE_LENGTH;
        if (!roundLot.parse(data, cursor)) {
            return false;
        }
        cursor += RoundLotField.BYTE_LENGTH;
        if (!lotDivider.parse(data, cursor)) {
            return false;
        }
        cursor += LotDividerField.BYTE_LENGTH;
        if (!pricePrecision.parse(data, cursor)) {
            return false;
        }
        cursor += PricePrecisionField.BYTE_LENGTH;
        if (!minPriceIncrement.parse(data, cursor)) {
            return false;
        }
        cursor += MinPriceIncrementField.BYTE_LENGTH;
        if (!currency.parse(data, cursor)) {
            return false;
        }
        cursor += CurrencyField.BYTE_LENGTH;
        if (!faceValue.parse(data, cursor)) {
            return false;
        }
        cursor += FaceValueField.BYTE_LENGTH;
        if (!settlCurrency.parse(data, cursor)) {
            return false;
        }
        cursor += SettlCurrencyField.BYTE_LENGTH;
        if (!settlDate1.parseFrom(data, cursor, end - 48)) {
            return false;
        }
        cursor += settlDate1.byteLength();
        if (!settlDate2.parseFrom(data, cursor, end - 44)) {
            return false;
        }
        cursor += settlDate2.byteLength();
        if (!settlType.parse(data, cursor)) {
            return false;
        }
        cursor += SettlTypeField.BYTE_LENGTH;
        if (!baseSwapPx.parse(data, cursor)) {
            return false;
        }
        cursor += BaseSwapPxField.BYTE_LENGTH;
        if (!marketSegmentId.parse(data, cursor)) {
            return false;
        }
        cursor += MarketSegmentIdField.BYTE_LENGTH;
        if (!lowLimitPx.parse(data, cursor)) {
            return false;
        }
        cursor += LowLimitPxField.BYTE_LENGTH;
        if (!highLimitPx.parse(data, cursor)) {
            return false;
        }
        cursor += HighLimitPxField.BYTE_LENGTH;
        if (!secStatus.parse(data, cursor)) {
            return false;
        }
        cursor += SecStatusField.BYTE_LENGTH;
        if (!encodedSecurityDesc.parseFrom(data, cursor, end - 4)) {
            return false;
        }
        cursor += encodedSecurityDesc.byteLength();
        if (end - cursor < 4) {
            return false;
        }
        if (!securityDesc.parseFrom(data, cursor, end - 2)) {
            return false;
        }
        cursor += securityDesc.byteLength();
        if (end - cursor < 2) {
            return false;
        }
        if (!encodedShortSecurityDesc.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += encodedShortSecurityDesc.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = totNumReports.encode(data, cursor);
        cursor = board.encode(data, cursor);
        cursor = symbol.encode(data, cursor);
        cursor = tradingSessionId.encode(data, cursor);
        cursor = tradingSessionSubId.encode(data, cursor);
        cursor = securityType.encode(data, cursor);
        cursor = roundLot.encode(data, cursor);
        cursor = lotDivider.encode(data, cursor);
        cursor = pricePrecision.encode(data, cursor);
        cursor = minPriceIncrement.encode(data, cursor);
        cursor = currency.encode(data, cursor);
        cursor = faceValue.encode(data, cursor);
        cursor = settlCurrency.encode(data, cursor);
        cursor = settlDate1.encode(data, cursor);
        cursor = settlDate2.encode(data, cursor);
        cursor = settlType.encode(data, cursor);
        cursor = baseSwapPx.encode(data, cursor);
        cursor = marketSegmentId.encode(data, cursor);
        cursor = lowLimitPx.encode(data, cursor);
        cursor = highLimitPx.encode(data, cursor);
        cursor = secStatus.encode(data, cursor);
        cursor = encodedSecurityDesc.encode(data, cursor);
        cursor = securityDesc.encode(data, cursor);
        cursor = encodedShortSecurityDesc.encode(data, cursor);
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
        settlDate1.clear();
        settlDate2.clear();
        encodedSecurityDesc.clear();
        securityDesc.clear();
        encodedShortSecurityDesc.clear();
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
            if (field != encodedSecurityDesc.encodedSecurityDescLength() && field != securityDesc.securityDescLength() && field != encodedShortSecurityDesc.encodedShortSecurityDescLength() && !field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (field != encodedSecurityDesc.encodedSecurityDescLength() && field != securityDesc.securityDescLength() && field != encodedShortSecurityDesc.encodedShortSecurityDescLength() && !field.isValid()) {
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
            case "TotNumReports" -> Optional.of(totNumReports);
            case "Board" -> Optional.of(board);
            case "Symbol" -> Optional.of(symbol);
            case "TradingSessionId" -> Optional.of(tradingSessionId);
            case "TradingSessionSubId" -> Optional.of(tradingSessionSubId);
            case "SecurityType" -> Optional.of(securityType);
            case "RoundLot" -> Optional.of(roundLot);
            case "LotDivider" -> Optional.of(lotDivider);
            case "PricePrecision" -> Optional.of(pricePrecision);
            case "MinPriceIncrement" -> Optional.of(minPriceIncrement);
            case "Currency" -> Optional.of(currency);
            case "FaceValue" -> Optional.of(faceValue);
            case "SettlCurrency" -> Optional.of(settlCurrency);
            case "SettlType" -> Optional.of(settlType);
            case "BaseSwapPx" -> Optional.of(baseSwapPx);
            case "MarketSegmentId" -> Optional.of(marketSegmentId);
            case "LowLimitPx" -> Optional.of(lowLimitPx);
            case "HighLimitPx" -> Optional.of(highLimitPx);
            case "SecStatus" -> Optional.of(secStatus);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SecurityDefinitionMessage message)) {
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
        if (!(other instanceof SecurityDefinitionMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
