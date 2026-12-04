package omi.lseg.fxmatching.marketdata.sbe.v1_12.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.fields.BookDepthPriceThresholdField;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.fields.ClsField;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.fields.Currency1Field;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.fields.Currency2Field;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.fields.DepthOfBookField;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.fields.LastUpdateTimeField;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.fields.LeftDpsField;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.fields.RatePrecisionField;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.fields.RightDpsField;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.fields.SecurityIdField;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.fields.SecurityIdSourceField;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.fields.SecurityTypeField;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.fields.SecurityUpdateActionField;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.fields.SymbolField;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.structs.IncRefreshConflationInterval;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.structs.SecurityDefinitionConflationInterval;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.structs.SettlDate;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.structs.SnapshotConflationInterval;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.structs.TradesFeedConflationInterval;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.types.Field;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.types.Message;
import omi.lseg.fxmatching.marketdata.sbe.v1_12.types.PrintOptions;

/**
 * Represents the SecurityDefinition message from the MarketData protocol.
 *
 * <p>Instrument list and definition</p>
 */
public final class SecurityDefinition implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 74;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Security Definition";

    /**
     * Security update action
     */
    private final SecurityUpdateActionField securityUpdateAction = new SecurityUpdateActionField();

    /**
     * Date and Time of the Last Security Definition Add/Modify or Delete for the instrument
     */
    private final LastUpdateTimeField lastUpdateTime = new LastUpdateTimeField();

    /**
     * Instrument Name or Symbol
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * Instrument ID
     */
    private final SecurityIdField securityId = new SecurityIdField();

    /**
     * Security ID Source
     */
    private final SecurityIdSourceField securityIdSource = new SecurityIdSourceField();

    /**
     * Indicates type of security
     */
    private final SecurityTypeField securityType = new SecurityTypeField();

    /**
     * Identifies currency used for price
     */
    private final Currency1Field currency1 = new Currency1Field();

    /**
     * Identifies currency used for price
     */
    private final Currency2Field currency2 = new Currency2Field();

    /**
     * Integer value representing the highest decimal precision used to show prevailing prices in the currency pair specified by Symbol
     */
    private final RatePrecisionField ratePrecision = new RatePrecisionField();

    /**
     * The maximum number of permitted left decimal places
     */
    private final LeftDpsField leftDps = new LeftDpsField();

    /**
     * The maximum number of permitted right decimal places
     */
    private final RightDpsField rightDps = new RightDpsField();

    /**
     * Indicates if the instrument is eligible for CLS
     */
    private final ClsField cls = new ClsField();

    /**
     * The Book Depth Price Threshold for the instrument is the maximum price offset from TOB for which price updates are sent
     */
    private final BookDepthPriceThresholdField bookDepthPriceThreshold = new BookDepthPriceThresholdField();

    /**
     * the number of the price levels to be displayed in the Book for the instrument
     */
    private final DepthOfBookField depthOfBook = new DepthOfBookField();

    /**
     * Instrument list and definition
     */
    private final SettlDate settlDate = new SettlDate();

    /**
     * Instrument list and definition
     */
    private final SnapshotConflationInterval snapshotConflationInterval = new SnapshotConflationInterval();

    /**
     * Instrument list and definition
     */
    private final IncRefreshConflationInterval incRefreshConflationInterval = new IncRefreshConflationInterval();

    /**
     * Instrument list and definition
     */
    private final TradesFeedConflationInterval tradesFeedConflationInterval = new TradesFeedConflationInterval();

    /**
     * Instrument list and definition
     */
    private final SecurityDefinitionConflationInterval securityDefinitionConflationInterval = new SecurityDefinitionConflationInterval();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(securityUpdateAction), List.<Field>of(lastUpdateTime), List.<Field>of(symbol), List.<Field>of(securityId), List.<Field>of(securityIdSource), List.<Field>of(securityType), settlDate.fields(), List.<Field>of(currency1), List.<Field>of(currency2), List.<Field>of(ratePrecision), List.<Field>of(leftDps), List.<Field>of(rightDps), List.<Field>of(cls), List.<Field>of(bookDepthPriceThreshold), snapshotConflationInterval.fields(), incRefreshConflationInterval.fields(), tradesFeedConflationInterval.fields(), securityDefinitionConflationInterval.fields(), List.<Field>of(depthOfBook)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Security update action
     *
     * @return the SecurityUpdateAction field
     */
    public SecurityUpdateActionField securityUpdateAction() {
        return securityUpdateAction;
    }

    /**
     * Date and Time of the Last Security Definition Add/Modify or Delete for the instrument
     *
     * @return the LastUpdateTime field
     */
    public LastUpdateTimeField lastUpdateTime() {
        return lastUpdateTime;
    }

    /**
     * Instrument Name or Symbol
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
    }

    /**
     * Instrument ID
     *
     * @return the SecurityId field
     */
    public SecurityIdField securityId() {
        return securityId;
    }

    /**
     * Security ID Source
     *
     * @return the SecurityIdSource field
     */
    public SecurityIdSourceField securityIdSource() {
        return securityIdSource;
    }

    /**
     * Indicates type of security
     *
     * @return the SecurityType field
     */
    public SecurityTypeField securityType() {
        return securityType;
    }

    /**
     * Identifies currency used for price
     *
     * @return the Currency1 field
     */
    public Currency1Field currency1() {
        return currency1;
    }

    /**
     * Identifies currency used for price
     *
     * @return the Currency2 field
     */
    public Currency2Field currency2() {
        return currency2;
    }

    /**
     * Integer value representing the highest decimal precision used to show prevailing prices in the currency pair specified by Symbol
     *
     * @return the RatePrecision field
     */
    public RatePrecisionField ratePrecision() {
        return ratePrecision;
    }

    /**
     * The maximum number of permitted left decimal places
     *
     * @return the LeftDps field
     */
    public LeftDpsField leftDps() {
        return leftDps;
    }

    /**
     * The maximum number of permitted right decimal places
     *
     * @return the RightDps field
     */
    public RightDpsField rightDps() {
        return rightDps;
    }

    /**
     * Indicates if the instrument is eligible for CLS
     *
     * @return the Cls field
     */
    public ClsField cls() {
        return cls;
    }

    /**
     * The Book Depth Price Threshold for the instrument is the maximum price offset from TOB for which price updates are sent
     *
     * @return the BookDepthPriceThreshold field
     */
    public BookDepthPriceThresholdField bookDepthPriceThreshold() {
        return bookDepthPriceThreshold;
    }

    /**
     * the number of the price levels to be displayed in the Book for the instrument
     *
     * @return the DepthOfBook field
     */
    public DepthOfBookField depthOfBook() {
        return depthOfBook;
    }

    /**
     * Instrument list and definition
     *
     * @return the SettlDate record
     */
    public SettlDate settlDate() {
        return settlDate;
    }

    /**
     * Instrument list and definition
     *
     * @return the SnapshotConflationInterval record
     */
    public SnapshotConflationInterval snapshotConflationInterval() {
        return snapshotConflationInterval;
    }

    /**
     * Instrument list and definition
     *
     * @return the IncRefreshConflationInterval record
     */
    public IncRefreshConflationInterval incRefreshConflationInterval() {
        return incRefreshConflationInterval;
    }

    /**
     * Instrument list and definition
     *
     * @return the TradesFeedConflationInterval record
     */
    public TradesFeedConflationInterval tradesFeedConflationInterval() {
        return tradesFeedConflationInterval;
    }

    /**
     * Instrument list and definition
     *
     * @return the SecurityDefinitionConflationInterval record
     */
    public SecurityDefinitionConflationInterval securityDefinitionConflationInterval() {
        return securityDefinitionConflationInterval;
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
        return Optional.ofNullable(lastUpdateTime.value());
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
        if (!securityUpdateAction.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityUpdateActionField.BYTE_LENGTH;
        if (!lastUpdateTime.parse(data, cursor)) {
            return false;
        }
        cursor += LastUpdateTimeField.BYTE_LENGTH;
        if (!symbol.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolField.BYTE_LENGTH;
        if (!securityId.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityIdField.BYTE_LENGTH;
        if (!securityIdSource.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityIdSourceField.BYTE_LENGTH;
        if (!securityType.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityTypeField.BYTE_LENGTH;
        if (!settlDate.parseFrom(data, cursor, end - 39)) {
            return false;
        }
        cursor += settlDate.byteLength();
        if (!currency1.parse(data, cursor)) {
            return false;
        }
        cursor += Currency1Field.BYTE_LENGTH;
        if (!currency2.parse(data, cursor)) {
            return false;
        }
        cursor += Currency2Field.BYTE_LENGTH;
        if (!ratePrecision.parse(data, cursor)) {
            return false;
        }
        cursor += RatePrecisionField.BYTE_LENGTH;
        if (!leftDps.parse(data, cursor)) {
            return false;
        }
        cursor += LeftDpsField.BYTE_LENGTH;
        if (!rightDps.parse(data, cursor)) {
            return false;
        }
        cursor += RightDpsField.BYTE_LENGTH;
        if (!cls.parse(data, cursor)) {
            return false;
        }
        cursor += ClsField.BYTE_LENGTH;
        if (!bookDepthPriceThreshold.parse(data, cursor)) {
            return false;
        }
        cursor += BookDepthPriceThresholdField.BYTE_LENGTH;
        if (!snapshotConflationInterval.parseFrom(data, cursor, end - 16)) {
            return false;
        }
        cursor += snapshotConflationInterval.byteLength();
        if (!incRefreshConflationInterval.parseFrom(data, cursor, end - 11)) {
            return false;
        }
        cursor += incRefreshConflationInterval.byteLength();
        if (!tradesFeedConflationInterval.parseFrom(data, cursor, end - 6)) {
            return false;
        }
        cursor += tradesFeedConflationInterval.byteLength();
        if (!securityDefinitionConflationInterval.parseFrom(data, cursor, end - 1)) {
            return false;
        }
        cursor += securityDefinitionConflationInterval.byteLength();
        return depthOfBook.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = securityUpdateAction.encode(data, cursor);
        cursor = lastUpdateTime.encode(data, cursor);
        cursor = symbol.encode(data, cursor);
        cursor = securityId.encode(data, cursor);
        cursor = securityIdSource.encode(data, cursor);
        cursor = securityType.encode(data, cursor);
        cursor = settlDate.encode(data, cursor);
        cursor = currency1.encode(data, cursor);
        cursor = currency2.encode(data, cursor);
        cursor = ratePrecision.encode(data, cursor);
        cursor = leftDps.encode(data, cursor);
        cursor = rightDps.encode(data, cursor);
        cursor = cls.encode(data, cursor);
        cursor = bookDepthPriceThreshold.encode(data, cursor);
        cursor = snapshotConflationInterval.encode(data, cursor);
        cursor = incRefreshConflationInterval.encode(data, cursor);
        cursor = tradesFeedConflationInterval.encode(data, cursor);
        cursor = securityDefinitionConflationInterval.encode(data, cursor);
        cursor = depthOfBook.encode(data, cursor);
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
        settlDate.clear();
        snapshotConflationInterval.clear();
        incRefreshConflationInterval.clear();
        tradesFeedConflationInterval.clear();
        securityDefinitionConflationInterval.clear();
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
            case "SecurityUpdateAction" -> Optional.of(securityUpdateAction);
            case "LastUpdateTime" -> Optional.of(lastUpdateTime);
            case "Symbol" -> Optional.of(symbol);
            case "SecurityId" -> Optional.of(securityId);
            case "SecurityIdSource" -> Optional.of(securityIdSource);
            case "SecurityType" -> Optional.of(securityType);
            case "Currency1" -> Optional.of(currency1);
            case "Currency2" -> Optional.of(currency2);
            case "RatePrecision" -> Optional.of(ratePrecision);
            case "LeftDps" -> Optional.of(leftDps);
            case "RightDps" -> Optional.of(rightDps);
            case "Cls" -> Optional.of(cls);
            case "BookDepthPriceThreshold" -> Optional.of(bookDepthPriceThreshold);
            case "DepthOfBook" -> Optional.of(depthOfBook);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SecurityDefinition message)) {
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
        if (!(other instanceof SecurityDefinition message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
