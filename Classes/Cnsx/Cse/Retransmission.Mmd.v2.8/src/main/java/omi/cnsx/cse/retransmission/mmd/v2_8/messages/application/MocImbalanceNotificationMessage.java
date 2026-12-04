package omi.cnsx.cse.retransmission.mmd.v2_8.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.cnsx.cse.retransmission.mmd.v2_8.fields.ExchangeTimestampField;
import omi.cnsx.cse.retransmission.mmd.v2_8.fields.MarketOrderImbalanceSideField;
import omi.cnsx.cse.retransmission.mmd.v2_8.fields.MarketOrderImbalanceVolumeField;
import omi.cnsx.cse.retransmission.mmd.v2_8.fields.MocAndLocOnlyClosingPriceField;
import omi.cnsx.cse.retransmission.mmd.v2_8.fields.MocAndLocOnlyImbalanceSideField;
import omi.cnsx.cse.retransmission.mmd.v2_8.fields.MocAndLocOnlyImbalanceVolumeField;
import omi.cnsx.cse.retransmission.mmd.v2_8.fields.MocAndLocOnlyPairedVolumeField;
import omi.cnsx.cse.retransmission.mmd.v2_8.fields.MocImbalanceReferencePriceField;
import omi.cnsx.cse.retransmission.mmd.v2_8.fields.MocIndicativeClosingPriceField;
import omi.cnsx.cse.retransmission.mmd.v2_8.fields.PriceVariationField;
import omi.cnsx.cse.retransmission.mmd.v2_8.fields.SymbolField;
import omi.cnsx.cse.retransmission.mmd.v2_8.fields.TimeOffsetField;
import omi.cnsx.cse.retransmission.mmd.v2_8.types.Field;
import omi.cnsx.cse.retransmission.mmd.v2_8.types.Message;
import omi.cnsx.cse.retransmission.mmd.v2_8.types.PrintOptions;

/**
 * Represents the MocImbalanceNotificationMessage message from the Retransmission protocol.
 *
 * <p>The market-on-close imbalance for a symbol, disseminated at regular intervals from the beginning of the MOC Imbalance state until 10 seconds before the close.</p>
 */
public final class MocImbalanceNotificationMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'M';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 67;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Moc Imbalance Notification Message";

    /**
     * Nanoseconds since last Timestamp-Seconds message.
     */
    private final TimeOffsetField timeOffset = new TimeOffsetField();

    /**
     * Symbol.
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * Marker to indicate which side has a Volume Imbalance for Market-on-Close (MOC).
     */
    private final MocAndLocOnlyImbalanceSideField mocAndLocOnlyImbalanceSide = new MocAndLocOnlyImbalanceSideField();

    /**
     * The MOC Reference Price (MRP).
     */
    private final MocImbalanceReferencePriceField mocImbalanceReferencePrice = new MocImbalanceReferencePriceField();

    /**
     * Identifies the volume of shares of the Imbalance side of MOC.
     */
    private final MocAndLocOnlyImbalanceVolumeField mocAndLocOnlyImbalanceVolume = new MocAndLocOnlyImbalanceVolumeField();

    /**
     * The number of MOC and LOC shares that can be matched at the MRP.
     */
    private final MocAndLocOnlyPairedVolumeField mocAndLocOnlyPairedVolume = new MocAndLocOnlyPairedVolumeField();

    /**
     * The buy or sell side of the Market Order Only Imbalance Volume.
     */
    private final MarketOrderImbalanceSideField marketOrderImbalanceSide = new MarketOrderImbalanceSideField();

    /**
     * Indicates the volume of shares on the Imbalance based on MOC orders only.
     */
    private final MarketOrderImbalanceVolumeField marketOrderImbalanceVolume = new MarketOrderImbalanceVolumeField();

    /**
     * This price is what the closing price would be if it occurred at that moment in time.
     */
    private final MocIndicativeClosingPriceField mocIndicativeClosingPrice = new MocIndicativeClosingPriceField();

    /**
     * The closing price based on MOC and LOC orders only.
     */
    private final MocAndLocOnlyClosingPriceField mocAndLocOnlyClosingPrice = new MocAndLocOnlyClosingPriceField();

    /**
     * Indicates the absolute value of the percent deviation of the MOC Indicative Closing Price to the MRP. Format NNNDD, three digits before and two after the decimal place. Disseminated as 999.99 if the calculated value exceeds 999.99.
     */
    private final PriceVariationField priceVariation = new PriceVariationField();

    /**
     * Official exchange time. Milliseconds since EPOCH (Jan 1, 0:0:0, 1970).
     */
    private final ExchangeTimestampField exchangeTimestamp = new ExchangeTimestampField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(timeOffset, symbol, mocAndLocOnlyImbalanceSide, mocImbalanceReferencePrice, mocAndLocOnlyImbalanceVolume, mocAndLocOnlyPairedVolume, marketOrderImbalanceSide, marketOrderImbalanceVolume, mocIndicativeClosingPrice, mocAndLocOnlyClosingPrice, priceVariation, exchangeTimestamp);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Nanoseconds since last Timestamp-Seconds message.
     *
     * @return the TimeOffset field
     */
    public TimeOffsetField timeOffset() {
        return timeOffset;
    }

    /**
     * Symbol.
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
    }

    /**
     * Marker to indicate which side has a Volume Imbalance for Market-on-Close (MOC).
     *
     * @return the MocAndLocOnlyImbalanceSide field
     */
    public MocAndLocOnlyImbalanceSideField mocAndLocOnlyImbalanceSide() {
        return mocAndLocOnlyImbalanceSide;
    }

    /**
     * The MOC Reference Price (MRP).
     *
     * @return the MocImbalanceReferencePrice field
     */
    public MocImbalanceReferencePriceField mocImbalanceReferencePrice() {
        return mocImbalanceReferencePrice;
    }

    /**
     * Identifies the volume of shares of the Imbalance side of MOC.
     *
     * @return the MocAndLocOnlyImbalanceVolume field
     */
    public MocAndLocOnlyImbalanceVolumeField mocAndLocOnlyImbalanceVolume() {
        return mocAndLocOnlyImbalanceVolume;
    }

    /**
     * The number of MOC and LOC shares that can be matched at the MRP.
     *
     * @return the MocAndLocOnlyPairedVolume field
     */
    public MocAndLocOnlyPairedVolumeField mocAndLocOnlyPairedVolume() {
        return mocAndLocOnlyPairedVolume;
    }

    /**
     * The buy or sell side of the Market Order Only Imbalance Volume.
     *
     * @return the MarketOrderImbalanceSide field
     */
    public MarketOrderImbalanceSideField marketOrderImbalanceSide() {
        return marketOrderImbalanceSide;
    }

    /**
     * Indicates the volume of shares on the Imbalance based on MOC orders only.
     *
     * @return the MarketOrderImbalanceVolume field
     */
    public MarketOrderImbalanceVolumeField marketOrderImbalanceVolume() {
        return marketOrderImbalanceVolume;
    }

    /**
     * This price is what the closing price would be if it occurred at that moment in time.
     *
     * @return the MocIndicativeClosingPrice field
     */
    public MocIndicativeClosingPriceField mocIndicativeClosingPrice() {
        return mocIndicativeClosingPrice;
    }

    /**
     * The closing price based on MOC and LOC orders only.
     *
     * @return the MocAndLocOnlyClosingPrice field
     */
    public MocAndLocOnlyClosingPriceField mocAndLocOnlyClosingPrice() {
        return mocAndLocOnlyClosingPrice;
    }

    /**
     * Indicates the absolute value of the percent deviation of the MOC Indicative Closing Price to the MRP. Format NNNDD, three digits before and two after the decimal place. Disseminated as 999.99 if the calculated value exceeds 999.99.
     *
     * @return the PriceVariation field
     */
    public PriceVariationField priceVariation() {
        return priceVariation;
    }

    /**
     * Official exchange time. Milliseconds since EPOCH (Jan 1, 0:0:0, 1970).
     *
     * @return the ExchangeTimestamp field
     */
    public ExchangeTimestampField exchangeTimestamp() {
        return exchangeTimestamp;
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
        if (!timeOffset.parse(data, cursor)) {
            return false;
        }
        cursor += TimeOffsetField.BYTE_LENGTH;
        if (!symbol.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolField.BYTE_LENGTH;
        if (!mocAndLocOnlyImbalanceSide.parse(data, cursor)) {
            return false;
        }
        cursor += MocAndLocOnlyImbalanceSideField.BYTE_LENGTH;
        if (!mocImbalanceReferencePrice.parse(data, cursor)) {
            return false;
        }
        cursor += MocImbalanceReferencePriceField.BYTE_LENGTH;
        if (!mocAndLocOnlyImbalanceVolume.parse(data, cursor)) {
            return false;
        }
        cursor += MocAndLocOnlyImbalanceVolumeField.BYTE_LENGTH;
        if (!mocAndLocOnlyPairedVolume.parse(data, cursor)) {
            return false;
        }
        cursor += MocAndLocOnlyPairedVolumeField.BYTE_LENGTH;
        if (!marketOrderImbalanceSide.parse(data, cursor)) {
            return false;
        }
        cursor += MarketOrderImbalanceSideField.BYTE_LENGTH;
        if (!marketOrderImbalanceVolume.parse(data, cursor)) {
            return false;
        }
        cursor += MarketOrderImbalanceVolumeField.BYTE_LENGTH;
        if (!mocIndicativeClosingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += MocIndicativeClosingPriceField.BYTE_LENGTH;
        if (!mocAndLocOnlyClosingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += MocAndLocOnlyClosingPriceField.BYTE_LENGTH;
        if (!priceVariation.parse(data, cursor)) {
            return false;
        }
        cursor += PriceVariationField.BYTE_LENGTH;
        return exchangeTimestamp.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = timeOffset.encode(data, cursor);
        cursor = symbol.encode(data, cursor);
        cursor = mocAndLocOnlyImbalanceSide.encode(data, cursor);
        cursor = mocImbalanceReferencePrice.encode(data, cursor);
        cursor = mocAndLocOnlyImbalanceVolume.encode(data, cursor);
        cursor = mocAndLocOnlyPairedVolume.encode(data, cursor);
        cursor = marketOrderImbalanceSide.encode(data, cursor);
        cursor = marketOrderImbalanceVolume.encode(data, cursor);
        cursor = mocIndicativeClosingPrice.encode(data, cursor);
        cursor = mocAndLocOnlyClosingPrice.encode(data, cursor);
        cursor = priceVariation.encode(data, cursor);
        cursor = exchangeTimestamp.encode(data, cursor);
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
            case "TimeOffset" -> Optional.of(timeOffset);
            case "Symbol" -> Optional.of(symbol);
            case "MocAndLocOnlyImbalanceSide" -> Optional.of(mocAndLocOnlyImbalanceSide);
            case "MocImbalanceReferencePrice" -> Optional.of(mocImbalanceReferencePrice);
            case "MocAndLocOnlyImbalanceVolume" -> Optional.of(mocAndLocOnlyImbalanceVolume);
            case "MocAndLocOnlyPairedVolume" -> Optional.of(mocAndLocOnlyPairedVolume);
            case "MarketOrderImbalanceSide" -> Optional.of(marketOrderImbalanceSide);
            case "MarketOrderImbalanceVolume" -> Optional.of(marketOrderImbalanceVolume);
            case "MocIndicativeClosingPrice" -> Optional.of(mocIndicativeClosingPrice);
            case "MocAndLocOnlyClosingPrice" -> Optional.of(mocAndLocOnlyClosingPrice);
            case "PriceVariation" -> Optional.of(priceVariation);
            case "ExchangeTimestamp" -> Optional.of(exchangeTimestamp);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof MocImbalanceNotificationMessage message)) {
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
        if (!(other instanceof MocImbalanceNotificationMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
