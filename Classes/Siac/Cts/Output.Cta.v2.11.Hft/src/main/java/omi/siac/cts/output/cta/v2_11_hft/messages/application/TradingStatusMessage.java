package omi.siac.cts.output.cta.v2_11_hft.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.siac.cts.output.cta.v2_11_hft.fields.BuyVolumeField;
import omi.siac.cts.output.cta.v2_11_hft.fields.FinancialStatusIndicatorField;
import omi.siac.cts.output.cta.v2_11_hft.fields.HaltReasonField;
import omi.siac.cts.output.cta.v2_11_hft.fields.HighIndicationPriceUpperLimitPriceBandField;
import omi.siac.cts.output.cta.v2_11_hft.fields.InstrumentTypeField;
import omi.siac.cts.output.cta.v2_11_hft.fields.LastPriceField;
import omi.siac.cts.output.cta.v2_11_hft.fields.LimitUpLimitDownLuldIndicatorField;
import omi.siac.cts.output.cta.v2_11_hft.fields.LowIndicationPriceLowerLimitPriceBandField;
import omi.siac.cts.output.cta.v2_11_hft.fields.PrimaryListingMarketParticipantIdField;
import omi.siac.cts.output.cta.v2_11_hft.fields.SecurityStatusField;
import omi.siac.cts.output.cta.v2_11_hft.fields.SecuritySymbolField;
import omi.siac.cts.output.cta.v2_11_hft.fields.SellVolumeField;
import omi.siac.cts.output.cta.v2_11_hft.fields.ShortSaleRestrictionIndicatorField;
import omi.siac.cts.output.cta.v2_11_hft.types.Field;
import omi.siac.cts.output.cta.v2_11_hft.types.Message;
import omi.siac.cts.output.cta.v2_11_hft.types.PrintOptions;

/**
 * Represents the TradingStatusMessage message from the Output protocol.
 *
 * <p>Transmitted when a Participant in a CTA eligible security, Local Issue or a Bond elects to notify CTS of a Trading Halt, a Trading Resume, a Price Indication or a Market Imbalance</p>
 */
public final class TradingStatusMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 50;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Trading Status Message";

    /**
     * Identifies the Security Symbol. Left justified, space-filled
     */
    private final SecuritySymbolField securitySymbol = new SecuritySymbolField();

    /**
     * Identifies the instrument type relevant to the trade
     */
    private final InstrumentTypeField instrumentType = new InstrumentTypeField();

    /**
     * Represents the last price for that security either on a Consolidated or an individual Participant basis at the time it is disseminated. Has implied 6 decimal places
     */
    private final LastPriceField lastPrice = new LastPriceField();

    /**
     * Represents an approximation of what the high end Offer price of a security's trading range may be, or the upper price band value for a security. Has implied 6 decimal places
     */
    private final HighIndicationPriceUpperLimitPriceBandField highIndicationPriceUpperLimitPriceBand = new HighIndicationPriceUpperLimitPriceBandField();

    /**
     * Represents an approximation of what the low end Bid price of a security's trading range may be, or the lower price band value for a security. Has implied 6 decimal places
     */
    private final LowIndicationPriceLowerLimitPriceBandField lowIndicationPriceLowerLimitPriceBand = new LowIndicationPriceLowerLimitPriceBandField();

    /**
     * Represents the reported imbalance of buy orders without matching sell orders for the security for a Participant
     */
    private final BuyVolumeField buyVolume = new BuyVolumeField();

    /**
     * Represents the reported imbalance of sell orders without matching buy orders for the security for a Participant
     */
    private final SellVolumeField sellVolume = new SellVolumeField();

    /**
     * Identifies the trading status applicable to the transaction
     */
    private final SecurityStatusField securityStatus = new SecurityStatusField();

    /**
     * Denotes the reason for the Trading Halt
     */
    private final HaltReasonField haltReason = new HaltReasonField();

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
     * Identifies the Limit Up-Limit Down action related to a security
     */
    private final LimitUpLimitDownLuldIndicatorField limitUpLimitDownLuldIndicator = new LimitUpLimitDownLuldIndicatorField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(securitySymbol, instrumentType, lastPrice, highIndicationPriceUpperLimitPriceBand, lowIndicationPriceLowerLimitPriceBand, buyVolume, sellVolume, securityStatus, haltReason, shortSaleRestrictionIndicator, primaryListingMarketParticipantId, financialStatusIndicator, limitUpLimitDownLuldIndicator);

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
     * Represents the last price for that security either on a Consolidated or an individual Participant basis at the time it is disseminated. Has implied 6 decimal places
     *
     * @return the LastPrice field
     */
    public LastPriceField lastPrice() {
        return lastPrice;
    }

    /**
     * Represents an approximation of what the high end Offer price of a security's trading range may be, or the upper price band value for a security. Has implied 6 decimal places
     *
     * @return the HighIndicationPriceUpperLimitPriceBand field
     */
    public HighIndicationPriceUpperLimitPriceBandField highIndicationPriceUpperLimitPriceBand() {
        return highIndicationPriceUpperLimitPriceBand;
    }

    /**
     * Represents an approximation of what the low end Bid price of a security's trading range may be, or the lower price band value for a security. Has implied 6 decimal places
     *
     * @return the LowIndicationPriceLowerLimitPriceBand field
     */
    public LowIndicationPriceLowerLimitPriceBandField lowIndicationPriceLowerLimitPriceBand() {
        return lowIndicationPriceLowerLimitPriceBand;
    }

    /**
     * Represents the reported imbalance of buy orders without matching sell orders for the security for a Participant
     *
     * @return the BuyVolume field
     */
    public BuyVolumeField buyVolume() {
        return buyVolume;
    }

    /**
     * Represents the reported imbalance of sell orders without matching buy orders for the security for a Participant
     *
     * @return the SellVolume field
     */
    public SellVolumeField sellVolume() {
        return sellVolume;
    }

    /**
     * Identifies the trading status applicable to the transaction
     *
     * @return the SecurityStatus field
     */
    public SecurityStatusField securityStatus() {
        return securityStatus;
    }

    /**
     * Denotes the reason for the Trading Halt
     *
     * @return the HaltReason field
     */
    public HaltReasonField haltReason() {
        return haltReason;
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
     * Identifies the Limit Up-Limit Down action related to a security
     *
     * @return the LimitUpLimitDownLuldIndicator field
     */
    public LimitUpLimitDownLuldIndicatorField limitUpLimitDownLuldIndicator() {
        return limitUpLimitDownLuldIndicator;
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
        if (!lastPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LastPriceField.BYTE_LENGTH;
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
        if (!primaryListingMarketParticipantId.parse(data, cursor)) {
            return false;
        }
        cursor += PrimaryListingMarketParticipantIdField.BYTE_LENGTH;
        if (!financialStatusIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += FinancialStatusIndicatorField.BYTE_LENGTH;
        return limitUpLimitDownLuldIndicator.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = securitySymbol.encode(data, cursor);
        cursor = instrumentType.encode(data, cursor);
        cursor = lastPrice.encode(data, cursor);
        cursor = highIndicationPriceUpperLimitPriceBand.encode(data, cursor);
        cursor = lowIndicationPriceLowerLimitPriceBand.encode(data, cursor);
        cursor = buyVolume.encode(data, cursor);
        cursor = sellVolume.encode(data, cursor);
        cursor = securityStatus.encode(data, cursor);
        cursor = haltReason.encode(data, cursor);
        cursor = shortSaleRestrictionIndicator.encode(data, cursor);
        cursor = primaryListingMarketParticipantId.encode(data, cursor);
        cursor = financialStatusIndicator.encode(data, cursor);
        cursor = limitUpLimitDownLuldIndicator.encode(data, cursor);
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
            case "LastPrice" -> Optional.of(lastPrice);
            case "HighIndicationPriceUpperLimitPriceBand" -> Optional.of(highIndicationPriceUpperLimitPriceBand);
            case "LowIndicationPriceLowerLimitPriceBand" -> Optional.of(lowIndicationPriceLowerLimitPriceBand);
            case "BuyVolume" -> Optional.of(buyVolume);
            case "SellVolume" -> Optional.of(sellVolume);
            case "SecurityStatus" -> Optional.of(securityStatus);
            case "HaltReason" -> Optional.of(haltReason);
            case "ShortSaleRestrictionIndicator" -> Optional.of(shortSaleRestrictionIndicator);
            case "PrimaryListingMarketParticipantId" -> Optional.of(primaryListingMarketParticipantId);
            case "FinancialStatusIndicator" -> Optional.of(financialStatusIndicator);
            case "LimitUpLimitDownLuldIndicator" -> Optional.of(limitUpLimitDownLuldIndicator);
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
