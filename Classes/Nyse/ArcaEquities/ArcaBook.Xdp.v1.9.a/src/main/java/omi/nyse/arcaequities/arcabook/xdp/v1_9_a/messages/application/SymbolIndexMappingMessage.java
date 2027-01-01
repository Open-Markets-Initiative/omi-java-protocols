package omi.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.fields.ExchangeCodeField;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.fields.MarketIdField;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.fields.PrevClosePriceField;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.fields.PrevCloseVolumeField;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.fields.PriceResolutionField;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.fields.PriceScaleCodeField;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.fields.RoundLotField;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.fields.SecurityTypeField;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.fields.SymbolField;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.fields.SymbolIndexField;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.fields.SystemIdField;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.fields.UotField;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.types.Field;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.types.Message;
import omi.nyse.arcaequities.arcabook.xdp.v1_9_a.types.PrintOptions;

/**
 * Represents the SymbolIndexMappingMessage message from the ArcaBook protocol.
 *
 * <p>This message is sent to Subscribers via TCP/IP or Multicast upon request of the Symbol index mapping. A Binary zero in any field (including ASCII) unless specified represents that the information is not currently available.</p>
 */
public final class SymbolIndexMappingMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 34;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Symbol Index Mapping Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 15, 1 };

    /**
     * This field identifies the numerical representation of the symbol.
     */
    private final SymbolIndexField symbolIndex = new SymbolIndexField();

    /**
     * This field contains the full symbol in NYSE Symbology. A sequence of characters representing the symbol, padded with NULLs.
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * ID of the Originating Market
     */
    private final MarketIdField marketId = new MarketIdField();

    /**
     * ID of the Originating System. This field is not yet applicable to the NYSE &amp; NYSE MKT equities market
     */
    private final SystemIdField systemId = new SystemIdField();

    /**
     * Exchanges where it is listed
     */
    private final ExchangeCodeField exchangeCode = new ExchangeCodeField();

    /**
     * Price scale for price conversion of the symbol.
     */
    private final PriceScaleCodeField priceScaleCode = new PriceScaleCodeField();

    /**
     * Type of Security
     */
    private final SecurityTypeField securityType = new SecurityTypeField();

    /**
     * Lot Size requirement.
     */
    private final UotField uot = new UotField();

    /**
     * This field contains the previous day's closing price for the security.
     */
    private final PrevClosePriceField prevClosePrice = new PrevClosePriceField();

    /**
     * This field contains the previous day's closing volume for the security.
     */
    private final PrevCloseVolumeField prevCloseVolume = new PrevCloseVolumeField();

    /**
     * All Penny, Penny/Nickel, Nickel/Dime
     */
    private final PriceResolutionField priceResolution = new PriceResolutionField();

    /**
     * Round Lot Accepted
     */
    private final RoundLotField roundLot = new RoundLotField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(symbolIndex, symbol, marketId, systemId, exchangeCode, priceScaleCode, securityType, uot, prevClosePrice, prevCloseVolume, priceResolution, roundLot);

    private byte[] buffer;

    private boolean decoded;

    /**
     * This field identifies the numerical representation of the symbol.
     *
     * @return the SymbolIndex field
     */
    public SymbolIndexField symbolIndex() {
        return symbolIndex;
    }

    /**
     * This field contains the full symbol in NYSE Symbology. A sequence of characters representing the symbol, padded with NULLs.
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
    }

    /**
     * ID of the Originating Market
     *
     * @return the MarketId field
     */
    public MarketIdField marketId() {
        return marketId;
    }

    /**
     * ID of the Originating System. This field is not yet applicable to the NYSE &amp; NYSE MKT equities market
     *
     * @return the SystemId field
     */
    public SystemIdField systemId() {
        return systemId;
    }

    /**
     * Exchanges where it is listed
     *
     * @return the ExchangeCode field
     */
    public ExchangeCodeField exchangeCode() {
        return exchangeCode;
    }

    /**
     * Price scale for price conversion of the symbol.
     *
     * @return the PriceScaleCode field
     */
    public PriceScaleCodeField priceScaleCode() {
        return priceScaleCode;
    }

    /**
     * Type of Security
     *
     * @return the SecurityType field
     */
    public SecurityTypeField securityType() {
        return securityType;
    }

    /**
     * Lot Size requirement.
     *
     * @return the Uot field
     */
    public UotField uot() {
        return uot;
    }

    /**
     * This field contains the previous day's closing price for the security.
     *
     * @return the PrevClosePrice field
     */
    public PrevClosePriceField prevClosePrice() {
        return prevClosePrice;
    }

    /**
     * This field contains the previous day's closing volume for the security.
     *
     * @return the PrevCloseVolume field
     */
    public PrevCloseVolumeField prevCloseVolume() {
        return prevCloseVolume;
    }

    /**
     * All Penny, Penny/Nickel, Nickel/Dime
     *
     * @return the PriceResolution field
     */
    public PriceResolutionField priceResolution() {
        return priceResolution;
    }

    /**
     * Round Lot Accepted
     *
     * @return the RoundLot field
     */
    public RoundLotField roundLot() {
        return roundLot;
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
        if (!symbol.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!marketId.parse(data, cursor)) {
            return false;
        }
        cursor += MarketIdField.BYTE_LENGTH;
        if (!systemId.parse(data, cursor)) {
            return false;
        }
        cursor += SystemIdField.BYTE_LENGTH;
        if (!exchangeCode.parse(data, cursor)) {
            return false;
        }
        cursor += ExchangeCodeField.BYTE_LENGTH;
        if (!priceScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += PriceScaleCodeField.BYTE_LENGTH;
        if (!securityType.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityTypeField.BYTE_LENGTH;
        if (!uot.parse(data, cursor)) {
            return false;
        }
        cursor += UotField.BYTE_LENGTH;
        if (!prevClosePrice.parse(data, cursor)) {
            return false;
        }
        cursor += PrevClosePriceField.BYTE_LENGTH;
        if (!prevCloseVolume.parse(data, cursor)) {
            return false;
        }
        cursor += PrevCloseVolumeField.BYTE_LENGTH;
        if (!priceResolution.parse(data, cursor)) {
            return false;
        }
        cursor += PriceResolutionField.BYTE_LENGTH;
        return roundLot.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = symbolIndex.encode(data, cursor);
        cursor = symbol.encode(data, cursor);
        if (buffer != null && buffer.length >= 16) {
            System.arraycopy(buffer, 15, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = marketId.encode(data, cursor);
        cursor = systemId.encode(data, cursor);
        cursor = exchangeCode.encode(data, cursor);
        cursor = priceScaleCode.encode(data, cursor);
        cursor = securityType.encode(data, cursor);
        cursor = uot.encode(data, cursor);
        cursor = prevClosePrice.encode(data, cursor);
        cursor = prevCloseVolume.encode(data, cursor);
        cursor = priceResolution.encode(data, cursor);
        cursor = roundLot.encode(data, cursor);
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
            case "Symbol" -> Optional.of(symbol);
            case "MarketId" -> Optional.of(marketId);
            case "SystemId" -> Optional.of(systemId);
            case "ExchangeCode" -> Optional.of(exchangeCode);
            case "PriceScaleCode" -> Optional.of(priceScaleCode);
            case "SecurityType" -> Optional.of(securityType);
            case "Uot" -> Optional.of(uot);
            case "PrevClosePrice" -> Optional.of(prevClosePrice);
            case "PrevCloseVolume" -> Optional.of(prevCloseVolume);
            case "PriceResolution" -> Optional.of(priceResolution);
            case "RoundLot" -> Optional.of(roundLot);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SymbolIndexMappingMessage message)) {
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
        if (!(other instanceof SymbolIndexMappingMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
