package omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.fields.FarIndicativeClosingPriceField;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.fields.ImbalanceReferencePriceField;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.fields.ImbalanceSideField;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.fields.ImbalanceVolumeField;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.fields.MarketOrderImbalanceSideField;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.fields.MarketOrderImbalanceVolumeField;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.fields.NearIndicativeClosingPriceField;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.fields.PairedVolumeField;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.fields.PriceVariationField;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.fields.SymbolField;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.fields.TradingSystemTimeStampField;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.types.Field;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.types.Message;
import omi.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6.types.PrintOptions;

/**
 * Represents the MocImbalanceMessage message from the QuantumFeedLevel2Recovery protocol.
 */
public final class MocImbalanceMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'F';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 62;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Moc Imbalance Message";

    /**
     * A Unique Alphanumeric Identifier For A Security
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * Marker To Indicate Which Side Has An Imbalance Volume For Market On Close
     */
    private final ImbalanceSideField imbalanceSide = new ImbalanceSideField();

    /**
     * Identifies The Volume Of Shares Of The Imbalance Side For Market On Close
     */
    private final ImbalanceVolumeField imbalanceVolume = new ImbalanceVolumeField();

    /**
     * The Time At Which The Event Being Reported Occurred In The Trading Engine
     */
    private final TradingSystemTimeStampField tradingSystemTimeStamp = new TradingSystemTimeStampField();

    /**
     * The Price That Determines If A Given Limit Priced Market On Close Loc Order Can Contribute To The Moc Imbalance All Loc Orders That Are Priced Equal To Or More Aggressively Than This Price Will Contribute To The Moc Imbalance
     */
    private final ImbalanceReferencePriceField imbalanceReferencePrice = new ImbalanceReferencePriceField();

    /**
     * The Number Of Moc And Loc Shares That Are Able Be Matched At The Reference Price
     */
    private final PairedVolumeField pairedVolume = new PairedVolumeField();

    /**
     * Indicates The Share Imbalance When Considering Moc Orders Only Note This Will Not Change From Freeze Period As Moc Orders Are Not Allowed After This Time
     */
    private final MarketOrderImbalanceVolumeField marketOrderImbalanceVolume = new MarketOrderImbalanceVolumeField();

    /**
     * Side Buy Or Sell Of The Market Order Imbalance Volume
     */
    private final MarketOrderImbalanceSideField marketOrderImbalanceSide = new MarketOrderImbalanceSideField();

    /**
     * The Calculated Closing Price That Will Maximize The Number Of Shares Matched Based On On Close Orders Moc Loc And Visible Continuous Market Orders Effectively This Is The Price At Which The Closing Print Would Occur At The Time Of Publication
     */
    private final NearIndicativeClosingPriceField nearIndicativeClosingPrice = new NearIndicativeClosingPriceField();

    /**
     * The Calculated Closing Price That Will Maximize The Number Of Shares Matched Based On Closing Interest Only Moc Loc This Calculation Excludes Continuous Market Orders
     */
    private final FarIndicativeClosingPriceField farIndicativeClosingPrice = new FarIndicativeClosingPriceField();

    /**
     * This Field Indicates The Absolute Value Of The Percentage Of Deviation Of The Near Indicative Closing Price From The Reference Price
     */
    private final PriceVariationField priceVariation = new PriceVariationField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(symbol, imbalanceSide, imbalanceVolume, tradingSystemTimeStamp, imbalanceReferencePrice, pairedVolume, marketOrderImbalanceVolume, marketOrderImbalanceSide, nearIndicativeClosingPrice, farIndicativeClosingPrice, priceVariation);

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
     * Marker To Indicate Which Side Has An Imbalance Volume For Market On Close
     *
     * @return the ImbalanceSide field
     */
    public ImbalanceSideField imbalanceSide() {
        return imbalanceSide;
    }

    /**
     * Identifies The Volume Of Shares Of The Imbalance Side For Market On Close
     *
     * @return the ImbalanceVolume field
     */
    public ImbalanceVolumeField imbalanceVolume() {
        return imbalanceVolume;
    }

    /**
     * The Time At Which The Event Being Reported Occurred In The Trading Engine
     *
     * @return the TradingSystemTimeStamp field
     */
    public TradingSystemTimeStampField tradingSystemTimeStamp() {
        return tradingSystemTimeStamp;
    }

    /**
     * The Price That Determines If A Given Limit Priced Market On Close Loc Order Can Contribute To The Moc Imbalance All Loc Orders That Are Priced Equal To Or More Aggressively Than This Price Will Contribute To The Moc Imbalance
     *
     * @return the ImbalanceReferencePrice field
     */
    public ImbalanceReferencePriceField imbalanceReferencePrice() {
        return imbalanceReferencePrice;
    }

    /**
     * The Number Of Moc And Loc Shares That Are Able Be Matched At The Reference Price
     *
     * @return the PairedVolume field
     */
    public PairedVolumeField pairedVolume() {
        return pairedVolume;
    }

    /**
     * Indicates The Share Imbalance When Considering Moc Orders Only Note This Will Not Change From Freeze Period As Moc Orders Are Not Allowed After This Time
     *
     * @return the MarketOrderImbalanceVolume field
     */
    public MarketOrderImbalanceVolumeField marketOrderImbalanceVolume() {
        return marketOrderImbalanceVolume;
    }

    /**
     * Side Buy Or Sell Of The Market Order Imbalance Volume
     *
     * @return the MarketOrderImbalanceSide field
     */
    public MarketOrderImbalanceSideField marketOrderImbalanceSide() {
        return marketOrderImbalanceSide;
    }

    /**
     * The Calculated Closing Price That Will Maximize The Number Of Shares Matched Based On On Close Orders Moc Loc And Visible Continuous Market Orders Effectively This Is The Price At Which The Closing Print Would Occur At The Time Of Publication
     *
     * @return the NearIndicativeClosingPrice field
     */
    public NearIndicativeClosingPriceField nearIndicativeClosingPrice() {
        return nearIndicativeClosingPrice;
    }

    /**
     * The Calculated Closing Price That Will Maximize The Number Of Shares Matched Based On Closing Interest Only Moc Loc This Calculation Excludes Continuous Market Orders
     *
     * @return the FarIndicativeClosingPrice field
     */
    public FarIndicativeClosingPriceField farIndicativeClosingPrice() {
        return farIndicativeClosingPrice;
    }

    /**
     * This Field Indicates The Absolute Value Of The Percentage Of Deviation Of The Near Indicative Closing Price From The Reference Price
     *
     * @return the PriceVariation field
     */
    public PriceVariationField priceVariation() {
        return priceVariation;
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
        if (!imbalanceSide.parse(data, cursor)) {
            return false;
        }
        cursor += ImbalanceSideField.BYTE_LENGTH;
        if (!imbalanceVolume.parse(data, cursor)) {
            return false;
        }
        cursor += ImbalanceVolumeField.BYTE_LENGTH;
        if (!tradingSystemTimeStamp.parse(data, cursor)) {
            return false;
        }
        cursor += TradingSystemTimeStampField.BYTE_LENGTH;
        if (!imbalanceReferencePrice.parse(data, cursor)) {
            return false;
        }
        cursor += ImbalanceReferencePriceField.BYTE_LENGTH;
        if (!pairedVolume.parse(data, cursor)) {
            return false;
        }
        cursor += PairedVolumeField.BYTE_LENGTH;
        if (!marketOrderImbalanceVolume.parse(data, cursor)) {
            return false;
        }
        cursor += MarketOrderImbalanceVolumeField.BYTE_LENGTH;
        if (!marketOrderImbalanceSide.parse(data, cursor)) {
            return false;
        }
        cursor += MarketOrderImbalanceSideField.BYTE_LENGTH;
        if (!nearIndicativeClosingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += NearIndicativeClosingPriceField.BYTE_LENGTH;
        if (!farIndicativeClosingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += FarIndicativeClosingPriceField.BYTE_LENGTH;
        return priceVariation.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = symbol.encode(data, cursor);
        cursor = imbalanceSide.encode(data, cursor);
        cursor = imbalanceVolume.encode(data, cursor);
        cursor = tradingSystemTimeStamp.encode(data, cursor);
        cursor = imbalanceReferencePrice.encode(data, cursor);
        cursor = pairedVolume.encode(data, cursor);
        cursor = marketOrderImbalanceVolume.encode(data, cursor);
        cursor = marketOrderImbalanceSide.encode(data, cursor);
        cursor = nearIndicativeClosingPrice.encode(data, cursor);
        cursor = farIndicativeClosingPrice.encode(data, cursor);
        cursor = priceVariation.encode(data, cursor);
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
            case "ImbalanceSide" -> Optional.of(imbalanceSide);
            case "ImbalanceVolume" -> Optional.of(imbalanceVolume);
            case "TradingSystemTimeStamp" -> Optional.of(tradingSystemTimeStamp);
            case "ImbalanceReferencePrice" -> Optional.of(imbalanceReferencePrice);
            case "PairedVolume" -> Optional.of(pairedVolume);
            case "MarketOrderImbalanceVolume" -> Optional.of(marketOrderImbalanceVolume);
            case "MarketOrderImbalanceSide" -> Optional.of(marketOrderImbalanceSide);
            case "NearIndicativeClosingPrice" -> Optional.of(nearIndicativeClosingPrice);
            case "FarIndicativeClosingPrice" -> Optional.of(farIndicativeClosingPrice);
            case "PriceVariation" -> Optional.of(priceVariation);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof MocImbalanceMessage message)) {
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
        if (!(other instanceof MocImbalanceMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
