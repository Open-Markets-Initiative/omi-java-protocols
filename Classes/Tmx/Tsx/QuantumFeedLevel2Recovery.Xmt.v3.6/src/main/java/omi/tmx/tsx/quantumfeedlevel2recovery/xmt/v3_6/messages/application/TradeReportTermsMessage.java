package omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.fields.BuyBrokerNumberField;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.fields.BuyDisplayVolumeField;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.fields.BuyOrderIdField;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.fields.CrossTypeField;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.fields.NonResidentField;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.fields.PriceField;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.fields.SellBrokerNumberField;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.fields.SellDisplayVolumeField;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.fields.SellOrderIdField;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.fields.SettlementDateField;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.fields.SettlementTermsField;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.fields.SymbolField;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.fields.TradeNumberField;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.fields.TradeTimeStampField;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.fields.TradingSystemTimeStampField;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.fields.VolumeField;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.types.Field;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.types.Message;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.types.PrintOptions;

/**
 * Represents the TradeReportTermsMessage message from the QuantumFeedLevel2Recovery protocol.
 */
public final class TradeReportTermsMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'p';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 75;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Trade Report Terms Message";

    /**
     * A Unique Alphanumeric Identifier For A Security
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * Unique Identifier Assigned To Each Trade On A Per Stock Basis
     */
    private final TradeNumberField tradeNumber = new TradeNumberField();

    /**
     * The Price In A Valid Currency
     */
    private final PriceField price = new PriceField();

    /**
     * The Quantity Of Shares For An Order Or Fill
     */
    private final VolumeField volume = new VolumeField();

    /**
     * An Exchange Assigned Public Number Uniquely Identifying A Partici Pating Organization Associated With A Buy Order
     */
    private final BuyBrokerNumberField buyBrokerNumber = new BuyBrokerNumberField();

    /**
     * Public Numeric Identifier Assigned To The Buy Order By The Trading System
     */
    private final BuyOrderIdField buyOrderId = new BuyOrderIdField();

    /**
     * Public Remaining Display Volume For The Buy Order
     */
    private final BuyDisplayVolumeField buyDisplayVolume = new BuyDisplayVolumeField();

    /**
     * An Exchange Assigned Number Uniquely Identifying A Partici Pating Organization Associated With A Sell Order
     */
    private final SellBrokerNumberField sellBrokerNumber = new SellBrokerNumberField();

    /**
     * Public Numeric Identifier Assigned To A Sell Order By The Trading System
     */
    private final SellOrderIdField sellOrderId = new SellOrderIdField();

    /**
     * Public Remaining Volume For The Sell Order
     */
    private final SellDisplayVolumeField sellDisplayVolume = new SellDisplayVolumeField();

    /**
     * The Time At Which The Trade Occurred Manually Set When A Trade Is Added
     */
    private final TradeTimeStampField tradeTimeStamp = new TradeTimeStampField();

    /**
     * A Terms Marker Indicating That Trade Participant Is Not A Canadian Resident
     */
    private final NonResidentField nonResident = new NonResidentField();

    /**
     * Settlement Terms Associated With The Order
     */
    private final SettlementTermsField settlementTerms = new SettlementTermsField();

    /**
     * Settlement Date Associated With The Order
     */
    private final SettlementDateField settlementDate = new SettlementDateField();

    /**
     * Type Of Crosses Originating From A Participating Organization Between Managed Accounts That Have The Same Manager
     */
    private final CrossTypeField crossType = new CrossTypeField();

    /**
     * The Time At Which The Event Being Reported Occurred In The Trading Engine
     */
    private final TradingSystemTimeStampField tradingSystemTimeStamp = new TradingSystemTimeStampField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(symbol, tradeNumber, price, volume, buyBrokerNumber, buyOrderId, buyDisplayVolume, sellBrokerNumber, sellOrderId, sellDisplayVolume, tradeTimeStamp, nonResident, settlementTerms, settlementDate, crossType, tradingSystemTimeStamp);

    private byte[] buffer;

    private boolean decoded;

    /**
     * A Unique Alphanumeric Identifier For A Security
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
    }

    /**
     * Unique Identifier Assigned To Each Trade On A Per Stock Basis
     *
     * @return the TradeNumber field
     */
    public TradeNumberField tradeNumber() {
        return tradeNumber;
    }

    /**
     * The Price In A Valid Currency
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * The Quantity Of Shares For An Order Or Fill
     *
     * @return the Volume field
     */
    public VolumeField volume() {
        return volume;
    }

    /**
     * An Exchange Assigned Public Number Uniquely Identifying A Partici Pating Organization Associated With A Buy Order
     *
     * @return the BuyBrokerNumber field
     */
    public BuyBrokerNumberField buyBrokerNumber() {
        return buyBrokerNumber;
    }

    /**
     * Public Numeric Identifier Assigned To The Buy Order By The Trading System
     *
     * @return the BuyOrderId field
     */
    public BuyOrderIdField buyOrderId() {
        return buyOrderId;
    }

    /**
     * Public Remaining Display Volume For The Buy Order
     *
     * @return the BuyDisplayVolume field
     */
    public BuyDisplayVolumeField buyDisplayVolume() {
        return buyDisplayVolume;
    }

    /**
     * An Exchange Assigned Number Uniquely Identifying A Partici Pating Organization Associated With A Sell Order
     *
     * @return the SellBrokerNumber field
     */
    public SellBrokerNumberField sellBrokerNumber() {
        return sellBrokerNumber;
    }

    /**
     * Public Numeric Identifier Assigned To A Sell Order By The Trading System
     *
     * @return the SellOrderId field
     */
    public SellOrderIdField sellOrderId() {
        return sellOrderId;
    }

    /**
     * Public Remaining Volume For The Sell Order
     *
     * @return the SellDisplayVolume field
     */
    public SellDisplayVolumeField sellDisplayVolume() {
        return sellDisplayVolume;
    }

    /**
     * The Time At Which The Trade Occurred Manually Set When A Trade Is Added
     *
     * @return the TradeTimeStamp field
     */
    public TradeTimeStampField tradeTimeStamp() {
        return tradeTimeStamp;
    }

    /**
     * A Terms Marker Indicating That Trade Participant Is Not A Canadian Resident
     *
     * @return the NonResident field
     */
    public NonResidentField nonResident() {
        return nonResident;
    }

    /**
     * Settlement Terms Associated With The Order
     *
     * @return the SettlementTerms field
     */
    public SettlementTermsField settlementTerms() {
        return settlementTerms;
    }

    /**
     * Settlement Date Associated With The Order
     *
     * @return the SettlementDate field
     */
    public SettlementDateField settlementDate() {
        return settlementDate;
    }

    /**
     * Type Of Crosses Originating From A Participating Organization Between Managed Accounts That Have The Same Manager
     *
     * @return the CrossType field
     */
    public CrossTypeField crossType() {
        return crossType;
    }

    /**
     * The Time At Which The Event Being Reported Occurred In The Trading Engine
     *
     * @return the TradingSystemTimeStamp field
     */
    public TradingSystemTimeStampField tradingSystemTimeStamp() {
        return tradingSystemTimeStamp;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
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
        return Optional.ofNullable(tradingSystemTimeStamp.value());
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
        if (!symbol.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolField.BYTE_LENGTH;
        if (!tradeNumber.parse(data, cursor)) {
            return false;
        }
        cursor += TradeNumberField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!volume.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeField.BYTE_LENGTH;
        if (!buyBrokerNumber.parse(data, cursor)) {
            return false;
        }
        cursor += BuyBrokerNumberField.BYTE_LENGTH;
        if (!buyOrderId.parse(data, cursor)) {
            return false;
        }
        cursor += BuyOrderIdField.BYTE_LENGTH;
        if (!buyDisplayVolume.parse(data, cursor)) {
            return false;
        }
        cursor += BuyDisplayVolumeField.BYTE_LENGTH;
        if (!sellBrokerNumber.parse(data, cursor)) {
            return false;
        }
        cursor += SellBrokerNumberField.BYTE_LENGTH;
        if (!sellOrderId.parse(data, cursor)) {
            return false;
        }
        cursor += SellOrderIdField.BYTE_LENGTH;
        if (!sellDisplayVolume.parse(data, cursor)) {
            return false;
        }
        cursor += SellDisplayVolumeField.BYTE_LENGTH;
        if (!tradeTimeStamp.parse(data, cursor)) {
            return false;
        }
        cursor += TradeTimeStampField.BYTE_LENGTH;
        if (!nonResident.parse(data, cursor)) {
            return false;
        }
        cursor += NonResidentField.BYTE_LENGTH;
        if (!settlementTerms.parse(data, cursor)) {
            return false;
        }
        cursor += SettlementTermsField.BYTE_LENGTH;
        if (!settlementDate.parse(data, cursor)) {
            return false;
        }
        cursor += SettlementDateField.BYTE_LENGTH;
        if (!crossType.parse(data, cursor)) {
            return false;
        }
        cursor += CrossTypeField.BYTE_LENGTH;
        return tradingSystemTimeStamp.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = symbol.encode(data, cursor);
        cursor = tradeNumber.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = volume.encode(data, cursor);
        cursor = buyBrokerNumber.encode(data, cursor);
        cursor = buyOrderId.encode(data, cursor);
        cursor = buyDisplayVolume.encode(data, cursor);
        cursor = sellBrokerNumber.encode(data, cursor);
        cursor = sellOrderId.encode(data, cursor);
        cursor = sellDisplayVolume.encode(data, cursor);
        cursor = tradeTimeStamp.encode(data, cursor);
        cursor = nonResident.encode(data, cursor);
        cursor = settlementTerms.encode(data, cursor);
        cursor = settlementDate.encode(data, cursor);
        cursor = crossType.encode(data, cursor);
        cursor = tradingSystemTimeStamp.encode(data, cursor);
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
            case "Symbol" -> Optional.of(symbol);
            case "TradeNumber" -> Optional.of(tradeNumber);
            case "Price" -> Optional.of(price);
            case "Volume" -> Optional.of(volume);
            case "BuyBrokerNumber" -> Optional.of(buyBrokerNumber);
            case "BuyOrderId" -> Optional.of(buyOrderId);
            case "BuyDisplayVolume" -> Optional.of(buyDisplayVolume);
            case "SellBrokerNumber" -> Optional.of(sellBrokerNumber);
            case "SellOrderId" -> Optional.of(sellOrderId);
            case "SellDisplayVolume" -> Optional.of(sellDisplayVolume);
            case "TradeTimeStamp" -> Optional.of(tradeTimeStamp);
            case "NonResident" -> Optional.of(nonResident);
            case "SettlementTerms" -> Optional.of(settlementTerms);
            case "SettlementDate" -> Optional.of(settlementDate);
            case "CrossType" -> Optional.of(crossType);
            case "TradingSystemTimeStamp" -> Optional.of(tradingSystemTimeStamp);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof TradeReportTermsMessage message)) {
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
        if (!(other instanceof TradeReportTermsMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
