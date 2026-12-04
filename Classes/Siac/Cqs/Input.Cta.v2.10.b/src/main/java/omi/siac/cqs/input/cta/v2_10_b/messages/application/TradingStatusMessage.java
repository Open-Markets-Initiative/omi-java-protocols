package omi.siac.cqs.input.cta.v2_10_b.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.siac.cqs.input.cta.v2_10_b.fields.BuyVolumeField;
import omi.siac.cqs.input.cta.v2_10_b.fields.HaltReasonField;
import omi.siac.cqs.input.cta.v2_10_b.fields.HighIndicationPriceUpperLimitPriceBandField;
import omi.siac.cqs.input.cta.v2_10_b.fields.InstrumentTypeField;
import omi.siac.cqs.input.cta.v2_10_b.fields.LastPriceOpeningReopeningLuldReferencePriceField;
import omi.siac.cqs.input.cta.v2_10_b.fields.LowIndicationPriceLowerLimitPriceBandField;
import omi.siac.cqs.input.cta.v2_10_b.fields.SecurityStatusField;
import omi.siac.cqs.input.cta.v2_10_b.fields.SecuritySymbolField;
import omi.siac.cqs.input.cta.v2_10_b.fields.SellVolumeField;
import omi.siac.cqs.input.cta.v2_10_b.fields.ShortSaleRestrictionIndicatorField;
import omi.siac.cqs.input.cta.v2_10_b.fields.TradingStatusIdField;
import omi.siac.cqs.input.cta.v2_10_b.types.Field;
import omi.siac.cqs.input.cta.v2_10_b.types.Message;
import omi.siac.cqs.input.cta.v2_10_b.types.PrintOptions;

/**
 * Represents the TradingStatusMessage message from the Input protocol.
 *
 * <p>Allows a Participant that is the listing exchange to notify CQS of Trading Halts, Resumes, Indications, Imbalances, Short Sale Restriction Indicators and LULD Reference Prices. Bidirectional. Supported on both CQS and CTS input lines for redundancy.</p>
 */
public final class TradingStatusMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 51;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Trading Status Message";

    /**
     * Left justified, space-filled. Root symbol may be 1 to 6 characters with remaining characters available for possible suffixes
     */
    private final SecuritySymbolField securitySymbol = new SecuritySymbolField();

    /**
     * Identifies the instrument type relevant to the quote
     */
    private final InstrumentTypeField instrumentType = new InstrumentTypeField();

    /**
     * Last price for a security; when Security Status is set to LULD Reference Price, contains the Opening (Reopening) LULD Reference Price reported by the listing exchange. Implied 6 decimal places. Optional set to zero
     */
    private final LastPriceOpeningReopeningLuldReferencePriceField lastPriceOpeningReopeningLuldReferencePrice = new LastPriceOpeningReopeningLuldReferencePriceField();

    /**
     * High Indication Price for trading range or, when paired with LULD Trading Pause, the Upper Limit Price Band. Implied 6 decimal places. Optional set to zero
     */
    private final HighIndicationPriceUpperLimitPriceBandField highIndicationPriceUpperLimitPriceBand = new HighIndicationPriceUpperLimitPriceBandField();

    /**
     * Low Indication Price for trading range or, when paired with LULD Trading Pause, the Lower Limit Price Band. Implied 6 decimal places. Optional set to zero
     */
    private final LowIndicationPriceLowerLimitPriceBandField lowIndicationPriceLowerLimitPriceBand = new LowIndicationPriceLowerLimitPriceBandField();

    /**
     * Reported imbalance of buy orders without matching sell orders for the security for a Participant. Optional set to zero
     */
    private final BuyVolumeField buyVolume = new BuyVolumeField();

    /**
     * Reported imbalance of sell orders without matching buy orders for the security for a Participant
     */
    private final SellVolumeField sellVolume = new SellVolumeField();

    /**
     * Trading action on the Trading Status (Category T Type S) message
     */
    private final SecurityStatusField securityStatus = new SecurityStatusField();

    /**
     * Reason for a Trading Halt
     */
    private final HaltReasonField haltReason = new HaltReasonField();

    /**
     * Identifies whether or not a Short Sale Restriction is in effect
     */
    private final ShortSaleRestrictionIndicatorField shortSaleRestrictionIndicator = new ShortSaleRestrictionIndicatorField();

    /**
     * Unique identifier for each Trading Status Message; used to eliminate duplicate Trading Status messages received over CQS and CTS input lines
     */
    private final TradingStatusIdField tradingStatusId = new TradingStatusIdField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(securitySymbol, instrumentType, lastPriceOpeningReopeningLuldReferencePrice, highIndicationPriceUpperLimitPriceBand, lowIndicationPriceLowerLimitPriceBand, buyVolume, sellVolume, securityStatus, haltReason, shortSaleRestrictionIndicator, tradingStatusId);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Left justified, space-filled. Root symbol may be 1 to 6 characters with remaining characters available for possible suffixes
     *
     * @return the SecuritySymbol field
     */
    public SecuritySymbolField securitySymbol() {
        return securitySymbol;
    }

    /**
     * Identifies the instrument type relevant to the quote
     *
     * @return the InstrumentType field
     */
    public InstrumentTypeField instrumentType() {
        return instrumentType;
    }

    /**
     * Last price for a security; when Security Status is set to LULD Reference Price, contains the Opening (Reopening) LULD Reference Price reported by the listing exchange. Implied 6 decimal places. Optional set to zero
     *
     * @return the LastPriceOpeningReopeningLuldReferencePrice field
     */
    public LastPriceOpeningReopeningLuldReferencePriceField lastPriceOpeningReopeningLuldReferencePrice() {
        return lastPriceOpeningReopeningLuldReferencePrice;
    }

    /**
     * High Indication Price for trading range or, when paired with LULD Trading Pause, the Upper Limit Price Band. Implied 6 decimal places. Optional set to zero
     *
     * @return the HighIndicationPriceUpperLimitPriceBand field
     */
    public HighIndicationPriceUpperLimitPriceBandField highIndicationPriceUpperLimitPriceBand() {
        return highIndicationPriceUpperLimitPriceBand;
    }

    /**
     * Low Indication Price for trading range or, when paired with LULD Trading Pause, the Lower Limit Price Band. Implied 6 decimal places. Optional set to zero
     *
     * @return the LowIndicationPriceLowerLimitPriceBand field
     */
    public LowIndicationPriceLowerLimitPriceBandField lowIndicationPriceLowerLimitPriceBand() {
        return lowIndicationPriceLowerLimitPriceBand;
    }

    /**
     * Reported imbalance of buy orders without matching sell orders for the security for a Participant. Optional set to zero
     *
     * @return the BuyVolume field
     */
    public BuyVolumeField buyVolume() {
        return buyVolume;
    }

    /**
     * Reported imbalance of sell orders without matching buy orders for the security for a Participant
     *
     * @return the SellVolume field
     */
    public SellVolumeField sellVolume() {
        return sellVolume;
    }

    /**
     * Trading action on the Trading Status (Category T Type S) message
     *
     * @return the SecurityStatus field
     */
    public SecurityStatusField securityStatus() {
        return securityStatus;
    }

    /**
     * Reason for a Trading Halt
     *
     * @return the HaltReason field
     */
    public HaltReasonField haltReason() {
        return haltReason;
    }

    /**
     * Identifies whether or not a Short Sale Restriction is in effect
     *
     * @return the ShortSaleRestrictionIndicator field
     */
    public ShortSaleRestrictionIndicatorField shortSaleRestrictionIndicator() {
        return shortSaleRestrictionIndicator;
    }

    /**
     * Unique identifier for each Trading Status Message; used to eliminate duplicate Trading Status messages received over CQS and CTS input lines
     *
     * @return the TradingStatusId field
     */
    public TradingStatusIdField tradingStatusId() {
        return tradingStatusId;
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
        if (!securitySymbol.parse(data, cursor)) {
            return false;
        }
        cursor += SecuritySymbolField.BYTE_LENGTH;
        if (!instrumentType.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentTypeField.BYTE_LENGTH;
        if (!lastPriceOpeningReopeningLuldReferencePrice.parse(data, cursor)) {
            return false;
        }
        cursor += LastPriceOpeningReopeningLuldReferencePriceField.BYTE_LENGTH;
        if (!highIndicationPriceUpperLimitPriceBand.parse(data, cursor)) {
            return false;
        }
        cursor += HighIndicationPriceUpperLimitPriceBandField.BYTE_LENGTH;
        if (!lowIndicationPriceLowerLimitPriceBand.parse(data, cursor)) {
            return false;
        }
        cursor += LowIndicationPriceLowerLimitPriceBandField.BYTE_LENGTH;
        if (!buyVolume.parse(data, cursor)) {
            return false;
        }
        cursor += BuyVolumeField.BYTE_LENGTH;
        if (!sellVolume.parse(data, cursor)) {
            return false;
        }
        cursor += SellVolumeField.BYTE_LENGTH;
        if (!securityStatus.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityStatusField.BYTE_LENGTH;
        if (!haltReason.parse(data, cursor)) {
            return false;
        }
        cursor += HaltReasonField.BYTE_LENGTH;
        if (!shortSaleRestrictionIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += ShortSaleRestrictionIndicatorField.BYTE_LENGTH;
        return tradingStatusId.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = securitySymbol.encode(data, cursor);
        cursor = instrumentType.encode(data, cursor);
        cursor = lastPriceOpeningReopeningLuldReferencePrice.encode(data, cursor);
        cursor = highIndicationPriceUpperLimitPriceBand.encode(data, cursor);
        cursor = lowIndicationPriceLowerLimitPriceBand.encode(data, cursor);
        cursor = buyVolume.encode(data, cursor);
        cursor = sellVolume.encode(data, cursor);
        cursor = securityStatus.encode(data, cursor);
        cursor = haltReason.encode(data, cursor);
        cursor = shortSaleRestrictionIndicator.encode(data, cursor);
        cursor = tradingStatusId.encode(data, cursor);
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
            case "SecuritySymbol" -> Optional.of(securitySymbol);
            case "InstrumentType" -> Optional.of(instrumentType);
            case "LastPriceOpeningReopeningLuldReferencePrice" -> Optional.of(lastPriceOpeningReopeningLuldReferencePrice);
            case "HighIndicationPriceUpperLimitPriceBand" -> Optional.of(highIndicationPriceUpperLimitPriceBand);
            case "LowIndicationPriceLowerLimitPriceBand" -> Optional.of(lowIndicationPriceLowerLimitPriceBand);
            case "BuyVolume" -> Optional.of(buyVolume);
            case "SellVolume" -> Optional.of(sellVolume);
            case "SecurityStatus" -> Optional.of(securityStatus);
            case "HaltReason" -> Optional.of(haltReason);
            case "ShortSaleRestrictionIndicator" -> Optional.of(shortSaleRestrictionIndicator);
            case "TradingStatusId" -> Optional.of(tradingStatusId);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof TradingStatusMessage message)) {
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
        if (!(other instanceof TradingStatusMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
