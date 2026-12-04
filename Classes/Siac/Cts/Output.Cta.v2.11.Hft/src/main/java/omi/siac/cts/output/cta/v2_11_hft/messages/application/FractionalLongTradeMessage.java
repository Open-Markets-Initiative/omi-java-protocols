package omi.siac.cts.output.cta.v2_11_hft.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.siac.cts.output.cta.v2_11_hft.fields.ConsolidatedHighLowLastIndicatorField;
import omi.siac.cts.output.cta.v2_11_hft.fields.FinancialStatusIndicatorField;
import omi.siac.cts.output.cta.v2_11_hft.fields.FractionalTradeVolumeField;
import omi.siac.cts.output.cta.v2_11_hft.fields.HeldTradeIndicatorField;
import omi.siac.cts.output.cta.v2_11_hft.fields.InstrumentTypeField;
import omi.siac.cts.output.cta.v2_11_hft.fields.ParticipantOpenHighLowLastIndicatorField;
import omi.siac.cts.output.cta.v2_11_hft.fields.PrimaryListingMarketParticipantIdField;
import omi.siac.cts.output.cta.v2_11_hft.fields.SecuritySymbolField;
import omi.siac.cts.output.cta.v2_11_hft.fields.SellersSaleDaysField;
import omi.siac.cts.output.cta.v2_11_hft.fields.ShortSaleRestrictionIndicatorField;
import omi.siac.cts.output.cta.v2_11_hft.fields.StopStockIndicatorField;
import omi.siac.cts.output.cta.v2_11_hft.fields.TradePriceField;
import omi.siac.cts.output.cta.v2_11_hft.fields.TradeReportingFacilityIdField;
import omi.siac.cts.output.cta.v2_11_hft.fields.TradeThroughExemptIndicatorField;
import omi.siac.cts.output.cta.v2_11_hft.structs.SaleCondition;
import omi.siac.cts.output.cta.v2_11_hft.structs.Timestamp;
import omi.siac.cts.output.cta.v2_11_hft.types.Field;
import omi.siac.cts.output.cta.v2_11_hft.types.Message;
import omi.siac.cts.output.cta.v2_11_hft.types.PrintOptions;

/**
 * Represents the FractionalLongTradeMessage message from the Output protocol.
 *
 * <p>Used to report trade information for CTA eligible Equity, Local Issue or Bonds. Volume is represented as a fractional value</p>
 */
public final class FractionalLongTradeMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 50;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Fractional Long Trade Message";

    /**
     * Identifies the Security Symbol. Left justified, space-filled
     */
    private final SecuritySymbolField securitySymbol = new SecuritySymbolField();

    /**
     * Identifies the instrument type relevant to the trade
     */
    private final InstrumentTypeField instrumentType = new InstrumentTypeField();

    /**
     * Represents the monetary value of an individual share of security at the time of the trade. Has implied 6 decimal places
     */
    private final TradePriceField tradePrice = new TradePriceField();

    /**
     * Contains the total number of shares which traded in a single transaction for an individual security. Has implied 6 decimal places
     */
    private final FractionalTradeVolumeField fractionalTradeVolume = new FractionalTradeVolumeField();

    /**
     * Specifies the number of days that may elapse before delivery of the security. Allowed values 2 through 60 days
     */
    private final SellersSaleDaysField sellersSaleDays = new SellersSaleDaysField();

    /**
     * Identifies whether the transaction constituted a stopped order
     */
    private final StopStockIndicatorField stopStockIndicator = new StopStockIndicatorField();

    /**
     * Denotes whether or not a trade is exempt (Rule 611)
     */
    private final TradeThroughExemptIndicatorField tradeThroughExemptIndicator = new TradeThroughExemptIndicatorField();

    /**
     * Identifies the Participant with whom a Trade Reporting Facility (TRF) has been formed. Space-filled
     */
    private final TradeReportingFacilityIdField tradeReportingFacilityId = new TradeReportingFacilityIdField();

    /**
     * Identifies whether or not a Short Sale Restriction is in effect for a security
     */
    private final ShortSaleRestrictionIndicatorField shortSaleRestrictionIndicator = new ShortSaleRestrictionIndicatorField();

    /**
     * Identifies the Primary Listing Market of the security symbol
     */
    private final PrimaryListingMarketParticipantIdField primaryListingMarketParticipantId = new PrimaryListingMarketParticipantIdField();

    /**
     * Identifies the financial status of the security
     */
    private final FinancialStatusIndicatorField financialStatusIndicator = new FinancialStatusIndicatorField();

    /**
     * Reflects whether a held trade qualifies for the Participant or Consolidated Last Price at the time it is disseminated
     */
    private final HeldTradeIndicatorField heldTradeIndicator = new HeldTradeIndicatorField();

    /**
     * Identifies the Consolidated High/Low/Last Price applicable to the trade
     */
    private final ConsolidatedHighLowLastIndicatorField consolidatedHighLowLastIndicator = new ConsolidatedHighLowLastIndicatorField();

    /**
     * Identifies the Participant Open/High/Low/Last applicable to the transaction
     */
    private final ParticipantOpenHighLowLastIndicatorField participantOpenHighLowLastIndicator = new ParticipantOpenHighLowLastIndicatorField();

    /**
     * Sale Condition 4
     */
    private final SaleCondition saleCondition = new SaleCondition();

    /**
     * Timestamp 2
     */
    private final Timestamp timestampField = new Timestamp();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(securitySymbol), List.<Field>of(instrumentType), saleCondition.fields(), List.<Field>of(tradePrice), List.<Field>of(fractionalTradeVolume), List.<Field>of(sellersSaleDays), List.<Field>of(stopStockIndicator), List.<Field>of(tradeThroughExemptIndicator), List.<Field>of(tradeReportingFacilityId), timestampField.fields(), List.<Field>of(shortSaleRestrictionIndicator), List.<Field>of(primaryListingMarketParticipantId), List.<Field>of(financialStatusIndicator), List.<Field>of(heldTradeIndicator), List.<Field>of(consolidatedHighLowLastIndicator), List.<Field>of(participantOpenHighLowLastIndicator)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Identifies the Security Symbol. Left justified, space-filled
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
     * Represents the monetary value of an individual share of security at the time of the trade. Has implied 6 decimal places
     *
     * @return the TradePrice field
     */
    public TradePriceField tradePrice() {
        return tradePrice;
    }

    /**
     * Contains the total number of shares which traded in a single transaction for an individual security. Has implied 6 decimal places
     *
     * @return the FractionalTradeVolume field
     */
    public FractionalTradeVolumeField fractionalTradeVolume() {
        return fractionalTradeVolume;
    }

    /**
     * Specifies the number of days that may elapse before delivery of the security. Allowed values 2 through 60 days
     *
     * @return the SellersSaleDays field
     */
    public SellersSaleDaysField sellersSaleDays() {
        return sellersSaleDays;
    }

    /**
     * Identifies whether the transaction constituted a stopped order
     *
     * @return the StopStockIndicator field
     */
    public StopStockIndicatorField stopStockIndicator() {
        return stopStockIndicator;
    }

    /**
     * Denotes whether or not a trade is exempt (Rule 611)
     *
     * @return the TradeThroughExemptIndicator field
     */
    public TradeThroughExemptIndicatorField tradeThroughExemptIndicator() {
        return tradeThroughExemptIndicator;
    }

    /**
     * Identifies the Participant with whom a Trade Reporting Facility (TRF) has been formed. Space-filled
     *
     * @return the TradeReportingFacilityId field
     */
    public TradeReportingFacilityIdField tradeReportingFacilityId() {
        return tradeReportingFacilityId;
    }

    /**
     * Identifies whether or not a Short Sale Restriction is in effect for a security
     *
     * @return the ShortSaleRestrictionIndicator field
     */
    public ShortSaleRestrictionIndicatorField shortSaleRestrictionIndicator() {
        return shortSaleRestrictionIndicator;
    }

    /**
     * Identifies the Primary Listing Market of the security symbol
     *
     * @return the PrimaryListingMarketParticipantId field
     */
    public PrimaryListingMarketParticipantIdField primaryListingMarketParticipantId() {
        return primaryListingMarketParticipantId;
    }

    /**
     * Identifies the financial status of the security
     *
     * @return the FinancialStatusIndicator field
     */
    public FinancialStatusIndicatorField financialStatusIndicator() {
        return financialStatusIndicator;
    }

    /**
     * Reflects whether a held trade qualifies for the Participant or Consolidated Last Price at the time it is disseminated
     *
     * @return the HeldTradeIndicator field
     */
    public HeldTradeIndicatorField heldTradeIndicator() {
        return heldTradeIndicator;
    }

    /**
     * Identifies the Consolidated High/Low/Last Price applicable to the trade
     *
     * @return the ConsolidatedHighLowLastIndicator field
     */
    public ConsolidatedHighLowLastIndicatorField consolidatedHighLowLastIndicator() {
        return consolidatedHighLowLastIndicator;
    }

    /**
     * Identifies the Participant Open/High/Low/Last applicable to the transaction
     *
     * @return the ParticipantOpenHighLowLastIndicator field
     */
    public ParticipantOpenHighLowLastIndicatorField participantOpenHighLowLastIndicator() {
        return participantOpenHighLowLastIndicator;
    }

    /**
     * Sale Condition 4
     *
     * @return the SaleCondition record
     */
    public SaleCondition saleCondition() {
        return saleCondition;
    }

    /**
     * Timestamp 2
     *
     * @return the Timestamp record
     */
    public Timestamp timestampField() {
        return timestampField;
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
        if (!saleCondition.parseFrom(data, cursor, end - 34)) {
            return false;
        }
        cursor += saleCondition.byteLength();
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
        if (!tradeReportingFacilityId.parse(data, cursor)) {
            return false;
        }
        cursor += TradeReportingFacilityIdField.BYTE_LENGTH;
        if (!timestampField.parseFrom(data, cursor, end - 6)) {
            return false;
        }
        cursor += timestampField.byteLength();
        if (!shortSaleRestrictionIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += ShortSaleRestrictionIndicatorField.BYTE_LENGTH;
        if (!primaryListingMarketParticipantId.parse(data, cursor)) {
            return false;
        }
        cursor += PrimaryListingMarketParticipantIdField.BYTE_LENGTH;
        if (!financialStatusIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += FinancialStatusIndicatorField.BYTE_LENGTH;
        if (!heldTradeIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += HeldTradeIndicatorField.BYTE_LENGTH;
        if (!consolidatedHighLowLastIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += ConsolidatedHighLowLastIndicatorField.BYTE_LENGTH;
        return participantOpenHighLowLastIndicator.parse(data, cursor);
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
        cursor = tradeReportingFacilityId.encode(data, cursor);
        cursor = timestampField.encode(data, cursor);
        cursor = shortSaleRestrictionIndicator.encode(data, cursor);
        cursor = primaryListingMarketParticipantId.encode(data, cursor);
        cursor = financialStatusIndicator.encode(data, cursor);
        cursor = heldTradeIndicator.encode(data, cursor);
        cursor = consolidatedHighLowLastIndicator.encode(data, cursor);
        cursor = participantOpenHighLowLastIndicator.encode(data, cursor);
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
        saleCondition.clear();
        timestampField.clear();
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
            case "TradePrice" -> Optional.of(tradePrice);
            case "FractionalTradeVolume" -> Optional.of(fractionalTradeVolume);
            case "SellersSaleDays" -> Optional.of(sellersSaleDays);
            case "StopStockIndicator" -> Optional.of(stopStockIndicator);
            case "TradeThroughExemptIndicator" -> Optional.of(tradeThroughExemptIndicator);
            case "TradeReportingFacilityId" -> Optional.of(tradeReportingFacilityId);
            case "ShortSaleRestrictionIndicator" -> Optional.of(shortSaleRestrictionIndicator);
            case "PrimaryListingMarketParticipantId" -> Optional.of(primaryListingMarketParticipantId);
            case "FinancialStatusIndicator" -> Optional.of(financialStatusIndicator);
            case "HeldTradeIndicator" -> Optional.of(heldTradeIndicator);
            case "ConsolidatedHighLowLastIndicator" -> Optional.of(consolidatedHighLowLastIndicator);
            case "ParticipantOpenHighLowLastIndicator" -> Optional.of(participantOpenHighLowLastIndicator);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof FractionalLongTradeMessage message)) {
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
        if (!(other instanceof FractionalLongTradeMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
