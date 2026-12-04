package omi.siac.cts.input.cta.v2_8_b.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.siac.cts.input.cta.v2_8_b.fields.CancelErrorActionField;
import omi.siac.cts.input.cta.v2_8_b.fields.FractionalTradeVolumeField;
import omi.siac.cts.input.cta.v2_8_b.fields.InstrumentTypeField;
import omi.siac.cts.input.cta.v2_8_b.fields.SaleConditionField;
import omi.siac.cts.input.cta.v2_8_b.fields.SecuritySymbolField;
import omi.siac.cts.input.cta.v2_8_b.fields.SellersSaleDaysField;
import omi.siac.cts.input.cta.v2_8_b.fields.ShortSaleRestrictionIndicatorField;
import omi.siac.cts.input.cta.v2_8_b.fields.StopStockIndicatorField;
import omi.siac.cts.input.cta.v2_8_b.fields.TradePriceField;
import omi.siac.cts.input.cta.v2_8_b.fields.TradeReportingFacilityIdField;
import omi.siac.cts.input.cta.v2_8_b.fields.TradeThroughExemptIndicatorField;
import omi.siac.cts.input.cta.v2_8_b.structs.PriorDayTradeDateAndTime;
import omi.siac.cts.input.cta.v2_8_b.types.Field;
import omi.siac.cts.input.cta.v2_8_b.types.Message;
import omi.siac.cts.input.cta.v2_8_b.types.PrintOptions;

/**
 * Represents the FractionalPriorDayTradeCancelErrorMessage message from the Input protocol.
 *
 * <p>Reports the cancellation or error of a fractional trade or correction originally reported earlier than the current day.</p>
 */
public final class FractionalPriorDayTradeCancelErrorMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 46;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Fractional Prior Day Trade Cancel Error Message";

    /**
     * Left justified, space-filled. Root symbol may be 1 to 6 characters with remaining characters available for possible suffixes
     */
    private final SecuritySymbolField securitySymbol = new SecuritySymbolField();

    /**
     * Identifies the instrument type relevant to the trade
     */
    private final InstrumentTypeField instrumentType = new InstrumentTypeField();

    /**
     * Sale Condition for Long-form messages. Four positional Category levels per Sale Condition table
     */
    private final SaleConditionField saleCondition = new SaleConditionField();

    /**
     * Monetary value of an individual share at the time of the trade. Implied 6 decimal places. Optional set to zero
     */
    private final TradePriceField tradePrice = new TradePriceField();

    /**
     * Total number of shares (represented in fraction) traded in a single transaction. Implied 6 decimal places. Optional set to zero
     */
    private final FractionalTradeVolumeField fractionalTradeVolume = new FractionalTradeVolumeField();

    /**
     * Number of days that may elapse before delivery of the security. Allowed values 2 through 60. Optional set to zero
     */
    private final SellersSaleDaysField sellersSaleDays = new SellersSaleDaysField();

    /**
     * Identifies whether a trade is considered a stop stock at the time of the trade
     */
    private final StopStockIndicatorField stopStockIndicator = new StopStockIndicatorField();

    /**
     * Denotes whether or not a trade is exempt (Rule 611) and, when used jointly with certain Sale Conditions, describes the characteristics of a particular trade
     */
    private final TradeThroughExemptIndicatorField tradeThroughExemptIndicator = new TradeThroughExemptIndicatorField();

    /**
     * Identifies whether or not a Short Sale Restriction is in effect by the Primary Listing Market for a security
     */
    private final ShortSaleRestrictionIndicatorField shortSaleRestrictionIndicator = new ShortSaleRestrictionIndicatorField();

    /**
     * Identifies the Participant with whom a Trade Reporting Facility (TRF) has been formed. Space-filled when TRF Not Applicable
     */
    private final TradeReportingFacilityIdField tradeReportingFacilityId = new TradeReportingFacilityIdField();

    /**
     * Denotes whether the referenced transaction is to be cancelled or errored
     */
    private final CancelErrorActionField cancelErrorAction = new CancelErrorActionField();

    /**
     * Prior Day Trade Date and Time
     */
    private final PriorDayTradeDateAndTime priorDayTradeDateAndTime = new PriorDayTradeDateAndTime();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(securitySymbol), List.<Field>of(instrumentType), List.<Field>of(saleCondition), List.<Field>of(tradePrice), List.<Field>of(fractionalTradeVolume), List.<Field>of(sellersSaleDays), List.<Field>of(stopStockIndicator), List.<Field>of(tradeThroughExemptIndicator), List.<Field>of(shortSaleRestrictionIndicator), List.<Field>of(tradeReportingFacilityId), priorDayTradeDateAndTime.fields(), List.<Field>of(cancelErrorAction)).flatMap(List::stream).toList();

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
     * Identifies the instrument type relevant to the trade
     *
     * @return the InstrumentType field
     */
    public InstrumentTypeField instrumentType() {
        return instrumentType;
    }

    /**
     * Sale Condition for Long-form messages. Four positional Category levels per Sale Condition table
     *
     * @return the SaleCondition field
     */
    public SaleConditionField saleCondition() {
        return saleCondition;
    }

    /**
     * Monetary value of an individual share at the time of the trade. Implied 6 decimal places. Optional set to zero
     *
     * @return the TradePrice field
     */
    public TradePriceField tradePrice() {
        return tradePrice;
    }

    /**
     * Total number of shares (represented in fraction) traded in a single transaction. Implied 6 decimal places. Optional set to zero
     *
     * @return the FractionalTradeVolume field
     */
    public FractionalTradeVolumeField fractionalTradeVolume() {
        return fractionalTradeVolume;
    }

    /**
     * Number of days that may elapse before delivery of the security. Allowed values 2 through 60. Optional set to zero
     *
     * @return the SellersSaleDays field
     */
    public SellersSaleDaysField sellersSaleDays() {
        return sellersSaleDays;
    }

    /**
     * Identifies whether a trade is considered a stop stock at the time of the trade
     *
     * @return the StopStockIndicator field
     */
    public StopStockIndicatorField stopStockIndicator() {
        return stopStockIndicator;
    }

    /**
     * Denotes whether or not a trade is exempt (Rule 611) and, when used jointly with certain Sale Conditions, describes the characteristics of a particular trade
     *
     * @return the TradeThroughExemptIndicator field
     */
    public TradeThroughExemptIndicatorField tradeThroughExemptIndicator() {
        return tradeThroughExemptIndicator;
    }

    /**
     * Identifies whether or not a Short Sale Restriction is in effect by the Primary Listing Market for a security
     *
     * @return the ShortSaleRestrictionIndicator field
     */
    public ShortSaleRestrictionIndicatorField shortSaleRestrictionIndicator() {
        return shortSaleRestrictionIndicator;
    }

    /**
     * Identifies the Participant with whom a Trade Reporting Facility (TRF) has been formed. Space-filled when TRF Not Applicable
     *
     * @return the TradeReportingFacilityId field
     */
    public TradeReportingFacilityIdField tradeReportingFacilityId() {
        return tradeReportingFacilityId;
    }

    /**
     * Denotes whether the referenced transaction is to be cancelled or errored
     *
     * @return the CancelErrorAction field
     */
    public CancelErrorActionField cancelErrorAction() {
        return cancelErrorAction;
    }

    /**
     * Prior Day Trade Date and Time
     *
     * @return the PriorDayTradeDateAndTime record
     */
    public PriorDayTradeDateAndTime priorDayTradeDateAndTime() {
        return priorDayTradeDateAndTime;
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
        if (!saleCondition.parse(data, cursor)) {
            return false;
        }
        cursor += SaleConditionField.BYTE_LENGTH;
        if (!tradePrice.parse(data, cursor)) {
            return false;
        }
        cursor += TradePriceField.BYTE_LENGTH;
        if (!fractionalTradeVolume.parse(data, cursor)) {
            return false;
        }
        cursor += FractionalTradeVolumeField.BYTE_LENGTH;
        if (!sellersSaleDays.parse(data, cursor)) {
            return false;
        }
        cursor += SellersSaleDaysField.BYTE_LENGTH;
        if (!stopStockIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += StopStockIndicatorField.BYTE_LENGTH;
        if (!tradeThroughExemptIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += TradeThroughExemptIndicatorField.BYTE_LENGTH;
        if (!shortSaleRestrictionIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += ShortSaleRestrictionIndicatorField.BYTE_LENGTH;
        if (!tradeReportingFacilityId.parse(data, cursor)) {
            return false;
        }
        cursor += TradeReportingFacilityIdField.BYTE_LENGTH;
        if (!priorDayTradeDateAndTime.parseFrom(data, cursor, end - 1)) {
            return false;
        }
        cursor += priorDayTradeDateAndTime.byteLength();
        return cancelErrorAction.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = securitySymbol.encode(data, cursor);
        cursor = instrumentType.encode(data, cursor);
        cursor = saleCondition.encode(data, cursor);
        cursor = tradePrice.encode(data, cursor);
        cursor = fractionalTradeVolume.encode(data, cursor);
        cursor = sellersSaleDays.encode(data, cursor);
        cursor = stopStockIndicator.encode(data, cursor);
        cursor = tradeThroughExemptIndicator.encode(data, cursor);
        cursor = shortSaleRestrictionIndicator.encode(data, cursor);
        cursor = tradeReportingFacilityId.encode(data, cursor);
        cursor = priorDayTradeDateAndTime.encode(data, cursor);
        cursor = cancelErrorAction.encode(data, cursor);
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
        priorDayTradeDateAndTime.clear();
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
            case "SaleCondition" -> Optional.of(saleCondition);
            case "TradePrice" -> Optional.of(tradePrice);
            case "FractionalTradeVolume" -> Optional.of(fractionalTradeVolume);
            case "SellersSaleDays" -> Optional.of(sellersSaleDays);
            case "StopStockIndicator" -> Optional.of(stopStockIndicator);
            case "TradeThroughExemptIndicator" -> Optional.of(tradeThroughExemptIndicator);
            case "ShortSaleRestrictionIndicator" -> Optional.of(shortSaleRestrictionIndicator);
            case "TradeReportingFacilityId" -> Optional.of(tradeReportingFacilityId);
            case "CancelErrorAction" -> Optional.of(cancelErrorAction);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof FractionalPriorDayTradeCancelErrorMessage message)) {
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
        if (!(other instanceof FractionalPriorDayTradeCancelErrorMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
