package omi.gpw.wse.quotes.xdp.v6_8.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.gpw.wse.quotes.xdp.v6_8.fields.FirmIdField;
import omi.gpw.wse.quotes.xdp.v6_8.fields.IoiQtyField;
import omi.gpw.wse.quotes.xdp.v6_8.fields.IoiTransTypeField;
import omi.gpw.wse.quotes.xdp.v6_8.fields.IoiutpidField;
import omi.gpw.wse.quotes.xdp.v6_8.fields.PriceField;
import omi.gpw.wse.quotes.xdp.v6_8.fields.PriceScaleCodeField;
import omi.gpw.wse.quotes.xdp.v6_8.fields.SettlementDateField;
import omi.gpw.wse.quotes.xdp.v6_8.fields.SideField;
import omi.gpw.wse.quotes.xdp.v6_8.fields.SourceSeqNumField;
import omi.gpw.wse.quotes.xdp.v6_8.fields.SourceTimeField;
import omi.gpw.wse.quotes.xdp.v6_8.fields.SourceTimeMicroSecsField;
import omi.gpw.wse.quotes.xdp.v6_8.fields.SymbolIndexField;
import omi.gpw.wse.quotes.xdp.v6_8.fields.SystemIdField;
import omi.gpw.wse.quotes.xdp.v6_8.fields.TextField;
import omi.gpw.wse.quotes.xdp.v6_8.fields.TradeTypeField;
import omi.gpw.wse.quotes.xdp.v6_8.fields.ValidityTimeField;
import omi.gpw.wse.quotes.xdp.v6_8.types.Field;
import omi.gpw.wse.quotes.xdp.v6_8.types.Message;
import omi.gpw.wse.quotes.xdp.v6_8.types.PrintOptions;

/**
 * Represents the IndicationOfInterestMessage message from the Quotes protocol.
 *
 * <p>The Indication of Interest message disseminates an indication of interest for a given instrument to all participants</p>
 */
public final class IndicationOfInterestMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 160;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Indication Of Interest Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 157, 3 };

    /**
     * UTP-MD proprietary identification of the instrument
     */
    private final SymbolIndexField symbolIndex = new SymbolIndexField();

    /**
     * This field specifies the sequence number assigned by the source system to this message
     */
    private final SourceSeqNumField sourceSeqNum = new SourceSeqNumField();

    /**
     * This field specifies the message generation time
     */
    private final SourceTimeField sourceTime = new SourceTimeField();

    /**
     * IOI identifier: uniqueness is guaranteed for the day for all instruments
     */
    private final IoiutpidField ioiutpid = new IoiutpidField();

    /**
     * Optional, IOI quantity
     */
    private final IoiQtyField ioiQty = new IoiQtyField();

    /**
     * Optional, IOI price, to be calculated with PriceScaleCode
     */
    private final PriceField price = new PriceField();

    /**
     * Optional, indicates the IOI end of validity time (HHMMSS)
     */
    private final ValidityTimeField validityTime = new ValidityTimeField();

    /**
     * The ID of the originating Exchange/System of the message
     */
    private final SystemIdField systemId = new SystemIdField();

    /**
     * Number of micro seconds
     */
    private final SourceTimeMicroSecsField sourceTimeMicroSecs = new SourceTimeMicroSecsField();

    /**
     * Applicable to all prices in the message
     */
    private final PriceScaleCodeField priceScaleCode = new PriceScaleCodeField();

    /**
     * Indicates the IOI type
     */
    private final IoiTransTypeField ioiTransType = new IoiTransTypeField();

    /**
     * Indicates the Firm ID who issued the indication of interest if the IOI is not anonymous
     */
    private final FirmIdField firmId = new FirmIdField();

    /**
     * Indicates the side of the IOI
     */
    private final SideField side = new SideField();

    /**
     * Optional, settlement date (YYYYMMDD)
     */
    private final SettlementDateField settlementDate = new SettlementDateField();

    /**
     * Free text
     */
    private final TextField text = new TextField();

    /**
     * IOI trade type
     */
    private final TradeTypeField tradeType = new TradeTypeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(symbolIndex, sourceSeqNum, sourceTime, ioiutpid, ioiQty, price, validityTime, systemId, sourceTimeMicroSecs, priceScaleCode, ioiTransType, firmId, side, settlementDate, text, tradeType);

    private byte[] buffer;

    private boolean decoded;

    /**
     * UTP-MD proprietary identification of the instrument
     *
     * @return the SymbolIndex field
     */
    public SymbolIndexField symbolIndex() {
        return symbolIndex;
    }

    /**
     * This field specifies the sequence number assigned by the source system to this message
     *
     * @return the SourceSeqNum field
     */
    public SourceSeqNumField sourceSeqNum() {
        return sourceSeqNum;
    }

    /**
     * This field specifies the message generation time
     *
     * @return the SourceTime field
     */
    public SourceTimeField sourceTime() {
        return sourceTime;
    }

    /**
     * IOI identifier: uniqueness is guaranteed for the day for all instruments
     *
     * @return the Ioiutpid field
     */
    public IoiutpidField ioiutpid() {
        return ioiutpid;
    }

    /**
     * Optional, IOI quantity
     *
     * @return the IoiQty field
     */
    public IoiQtyField ioiQty() {
        return ioiQty;
    }

    /**
     * Optional, IOI price, to be calculated with PriceScaleCode
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Optional, indicates the IOI end of validity time (HHMMSS)
     *
     * @return the ValidityTime field
     */
    public ValidityTimeField validityTime() {
        return validityTime;
    }

    /**
     * The ID of the originating Exchange/System of the message
     *
     * @return the SystemId field
     */
    public SystemIdField systemId() {
        return systemId;
    }

    /**
     * Number of micro seconds
     *
     * @return the SourceTimeMicroSecs field
     */
    public SourceTimeMicroSecsField sourceTimeMicroSecs() {
        return sourceTimeMicroSecs;
    }

    /**
     * Applicable to all prices in the message
     *
     * @return the PriceScaleCode field
     */
    public PriceScaleCodeField priceScaleCode() {
        return priceScaleCode;
    }

    /**
     * Indicates the IOI type
     *
     * @return the IoiTransType field
     */
    public IoiTransTypeField ioiTransType() {
        return ioiTransType;
    }

    /**
     * Indicates the Firm ID who issued the indication of interest if the IOI is not anonymous
     *
     * @return the FirmId field
     */
    public FirmIdField firmId() {
        return firmId;
    }

    /**
     * Indicates the side of the IOI
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * Optional, settlement date (YYYYMMDD)
     *
     * @return the SettlementDate field
     */
    public SettlementDateField settlementDate() {
        return settlementDate;
    }

    /**
     * Free text
     *
     * @return the Text field
     */
    public TextField text() {
        return text;
    }

    /**
     * IOI trade type
     *
     * @return the TradeType field
     */
    public TradeTypeField tradeType() {
        return tradeType;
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
        if (!symbolIndex.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolIndexField.BYTE_LENGTH;
        if (!sourceSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += SourceSeqNumField.BYTE_LENGTH;
        if (!sourceTime.parse(data, cursor)) {
            return false;
        }
        cursor += SourceTimeField.BYTE_LENGTH;
        if (!ioiutpid.parse(data, cursor)) {
            return false;
        }
        cursor += IoiutpidField.BYTE_LENGTH;
        if (!ioiQty.parse(data, cursor)) {
            return false;
        }
        cursor += IoiQtyField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!validityTime.parse(data, cursor)) {
            return false;
        }
        cursor += ValidityTimeField.BYTE_LENGTH;
        if (!systemId.parse(data, cursor)) {
            return false;
        }
        cursor += SystemIdField.BYTE_LENGTH;
        if (!sourceTimeMicroSecs.parse(data, cursor)) {
            return false;
        }
        cursor += SourceTimeMicroSecsField.BYTE_LENGTH;
        if (!priceScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += PriceScaleCodeField.BYTE_LENGTH;
        if (!ioiTransType.parse(data, cursor)) {
            return false;
        }
        cursor += IoiTransTypeField.BYTE_LENGTH;
        if (!firmId.parse(data, cursor)) {
            return false;
        }
        cursor += FirmIdField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!settlementDate.parse(data, cursor)) {
            return false;
        }
        cursor += SettlementDateField.BYTE_LENGTH;
        if (!text.parse(data, cursor)) {
            return false;
        }
        cursor += TextField.BYTE_LENGTH;
        if (!tradeType.parse(data, cursor)) {
            return false;
        }
        cursor += TradeTypeField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = symbolIndex.encode(data, cursor);
        cursor = sourceSeqNum.encode(data, cursor);
        cursor = sourceTime.encode(data, cursor);
        cursor = ioiutpid.encode(data, cursor);
        cursor = ioiQty.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = validityTime.encode(data, cursor);
        cursor = systemId.encode(data, cursor);
        cursor = sourceTimeMicroSecs.encode(data, cursor);
        cursor = priceScaleCode.encode(data, cursor);
        cursor = ioiTransType.encode(data, cursor);
        cursor = firmId.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = settlementDate.encode(data, cursor);
        cursor = text.encode(data, cursor);
        cursor = tradeType.encode(data, cursor);
        if (buffer != null && buffer.length >= 160) {
            System.arraycopy(buffer, 157, data, cursor, 3); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 3, (byte) 0); // padding
        }
        cursor += 3;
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
            case "SymbolIndex" -> Optional.of(symbolIndex);
            case "SourceSeqNum" -> Optional.of(sourceSeqNum);
            case "SourceTime" -> Optional.of(sourceTime);
            case "Ioiutpid" -> Optional.of(ioiutpid);
            case "IoiQty" -> Optional.of(ioiQty);
            case "Price" -> Optional.of(price);
            case "ValidityTime" -> Optional.of(validityTime);
            case "SystemId" -> Optional.of(systemId);
            case "SourceTimeMicroSecs" -> Optional.of(sourceTimeMicroSecs);
            case "PriceScaleCode" -> Optional.of(priceScaleCode);
            case "IoiTransType" -> Optional.of(ioiTransType);
            case "FirmId" -> Optional.of(firmId);
            case "Side" -> Optional.of(side);
            case "SettlementDate" -> Optional.of(settlementDate);
            case "Text" -> Optional.of(text);
            case "TradeType" -> Optional.of(tradeType);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof IndicationOfInterestMessage message)) {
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
        if (!(other instanceof IndicationOfInterestMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
