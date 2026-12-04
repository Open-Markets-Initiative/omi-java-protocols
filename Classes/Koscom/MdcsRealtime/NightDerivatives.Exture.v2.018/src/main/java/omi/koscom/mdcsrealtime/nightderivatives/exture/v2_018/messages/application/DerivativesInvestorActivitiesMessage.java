package omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.AskTradingValueField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.AskTradingVolumeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.BidTradingValueField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.BidTradingVolumeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.CalculationTimeActivitiesField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.DateField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.FuturesOptionsTypeCodeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.InvestorCodeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.ProductIdField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.SpreadAskTradingValueField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.SpreadAskTradingVolumeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.SpreadBidTradingValueField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.SpreadBidTradingVolumeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.TransactionStatusTypeCodeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.types.Field;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.types.Message;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.types.PrintOptions;

/**
 * Represents the DerivativesInvestorActivitiesMessage message from the NightDerivatives protocol.
 *
 * <p>Investor Activities per Derivatives. Aggregated bid/ask volumes and values by investor category per derivatives product.</p>
 */
public final class DerivativesInvestorActivitiesMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 161;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Derivatives Investor Activities Message";

    /**
     * A date of creation of data.
     */
    private final DateField date = new DateField();

    /**
     * Calculation Time (HHMMSS).
     */
    private final CalculationTimeActivitiesField calculationTimeActivities = new CalculationTimeActivitiesField();

    /**
     * Transaction Status Type Code 00: Data occurred on the previous day 01: Data occurred during the regular session 02: Confirmed Data E1: Transmission completed regular session data E2: Transmission comp.
     */
    private final TransactionStatusTypeCodeField transactionStatusTypeCode = new TransactionStatusTypeCodeField();

    /**
     * Product ID.
     */
    private final ProductIdField productId = new ProductIdField();

    /**
     * 0: N/A C: Call Options F: Futures P: Put Options.
     */
    private final FuturesOptionsTypeCodeField futuresOptionsTypeCode = new FuturesOptionsTypeCodeField();

    /**
     * Investor Code 1000: Financial Investors 2000: Insurance Company 3000: Asset Management Company and Investment Trust Company 3100: Private Equity Fund 4000: Banks 5000: Other Financial Institutions 600.
     */
    private final InvestorCodeField investorCode = new InvestorCodeField();

    /**
     * Bid Trading Volume.
     */
    private final BidTradingVolumeField bidTradingVolume = new BidTradingVolumeField();

    /**
     * Ask Trading Volume.
     */
    private final AskTradingVolumeField askTradingVolume = new AskTradingVolumeField();

    /**
     * Bid Trading Value(trading price*trading volume).
     */
    private final BidTradingValueField bidTradingValue = new BidTradingValueField();

    /**
     * Ask Trading Value(Trading price*trading volume).
     */
    private final AskTradingValueField askTradingValue = new AskTradingValueField();

    /**
     * Spread_Bid Trading volume.
     */
    private final SpreadBidTradingVolumeField spreadBidTradingVolume = new SpreadBidTradingVolumeField();

    /**
     * Spread_Ask Trading volume.
     */
    private final SpreadAskTradingVolumeField spreadAskTradingVolume = new SpreadAskTradingVolumeField();

    /**
     * Spread_Bid Trading value.
     */
    private final SpreadBidTradingValueField spreadBidTradingValue = new SpreadBidTradingValueField();

    /**
     * Spread_Ask Trading value.
     */
    private final SpreadAskTradingValueField spreadAskTradingValue = new SpreadAskTradingValueField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(date, calculationTimeActivities, transactionStatusTypeCode, productId, futuresOptionsTypeCode, investorCode, bidTradingVolume, askTradingVolume, bidTradingValue, askTradingValue, spreadBidTradingVolume, spreadAskTradingVolume, spreadBidTradingValue, spreadAskTradingValue, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * A date of creation of data.
     *
     * @return the Date field
     */
    public DateField date() {
        return date;
    }

    /**
     * Calculation Time (HHMMSS).
     *
     * @return the CalculationTimeActivities field
     */
    public CalculationTimeActivitiesField calculationTimeActivities() {
        return calculationTimeActivities;
    }

    /**
     * Transaction Status Type Code 00: Data occurred on the previous day 01: Data occurred during the regular session 02: Confirmed Data E1: Transmission completed regular session data E2: Transmission comp.
     *
     * @return the TransactionStatusTypeCode field
     */
    public TransactionStatusTypeCodeField transactionStatusTypeCode() {
        return transactionStatusTypeCode;
    }

    /**
     * Product ID.
     *
     * @return the ProductId field
     */
    public ProductIdField productId() {
        return productId;
    }

    /**
     * 0: N/A C: Call Options F: Futures P: Put Options.
     *
     * @return the FuturesOptionsTypeCode field
     */
    public FuturesOptionsTypeCodeField futuresOptionsTypeCode() {
        return futuresOptionsTypeCode;
    }

    /**
     * Investor Code 1000: Financial Investors 2000: Insurance Company 3000: Asset Management Company and Investment Trust Company 3100: Private Equity Fund 4000: Banks 5000: Other Financial Institutions 600.
     *
     * @return the InvestorCode field
     */
    public InvestorCodeField investorCode() {
        return investorCode;
    }

    /**
     * Bid Trading Volume.
     *
     * @return the BidTradingVolume field
     */
    public BidTradingVolumeField bidTradingVolume() {
        return bidTradingVolume;
    }

    /**
     * Ask Trading Volume.
     *
     * @return the AskTradingVolume field
     */
    public AskTradingVolumeField askTradingVolume() {
        return askTradingVolume;
    }

    /**
     * Bid Trading Value(trading price*trading volume).
     *
     * @return the BidTradingValue field
     */
    public BidTradingValueField bidTradingValue() {
        return bidTradingValue;
    }

    /**
     * Ask Trading Value(Trading price*trading volume).
     *
     * @return the AskTradingValue field
     */
    public AskTradingValueField askTradingValue() {
        return askTradingValue;
    }

    /**
     * Spread_Bid Trading volume.
     *
     * @return the SpreadBidTradingVolume field
     */
    public SpreadBidTradingVolumeField spreadBidTradingVolume() {
        return spreadBidTradingVolume;
    }

    /**
     * Spread_Ask Trading volume.
     *
     * @return the SpreadAskTradingVolume field
     */
    public SpreadAskTradingVolumeField spreadAskTradingVolume() {
        return spreadAskTradingVolume;
    }

    /**
     * Spread_Bid Trading value.
     *
     * @return the SpreadBidTradingValue field
     */
    public SpreadBidTradingValueField spreadBidTradingValue() {
        return spreadBidTradingValue;
    }

    /**
     * Spread_Ask Trading value.
     *
     * @return the SpreadAskTradingValue field
     */
    public SpreadAskTradingValueField spreadAskTradingValue() {
        return spreadAskTradingValue;
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the EndKeyword field
     */
    public EndKeywordField endKeyword() {
        return endKeyword;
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
        if (!date.parse(data, cursor)) {
            return false;
        }
        cursor += DateField.BYTE_LENGTH;
        if (!calculationTimeActivities.parse(data, cursor)) {
            return false;
        }
        cursor += CalculationTimeActivitiesField.BYTE_LENGTH;
        if (!transactionStatusTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += TransactionStatusTypeCodeField.BYTE_LENGTH;
        if (!productId.parse(data, cursor)) {
            return false;
        }
        cursor += ProductIdField.BYTE_LENGTH;
        if (!futuresOptionsTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += FuturesOptionsTypeCodeField.BYTE_LENGTH;
        if (!investorCode.parse(data, cursor)) {
            return false;
        }
        cursor += InvestorCodeField.BYTE_LENGTH;
        if (!bidTradingVolume.parse(data, cursor)) {
            return false;
        }
        cursor += BidTradingVolumeField.BYTE_LENGTH;
        if (!askTradingVolume.parse(data, cursor)) {
            return false;
        }
        cursor += AskTradingVolumeField.BYTE_LENGTH;
        if (!bidTradingValue.parse(data, cursor)) {
            return false;
        }
        cursor += BidTradingValueField.BYTE_LENGTH;
        if (!askTradingValue.parse(data, cursor)) {
            return false;
        }
        cursor += AskTradingValueField.BYTE_LENGTH;
        if (!spreadBidTradingVolume.parse(data, cursor)) {
            return false;
        }
        cursor += SpreadBidTradingVolumeField.BYTE_LENGTH;
        if (!spreadAskTradingVolume.parse(data, cursor)) {
            return false;
        }
        cursor += SpreadAskTradingVolumeField.BYTE_LENGTH;
        if (!spreadBidTradingValue.parse(data, cursor)) {
            return false;
        }
        cursor += SpreadBidTradingValueField.BYTE_LENGTH;
        if (!spreadAskTradingValue.parse(data, cursor)) {
            return false;
        }
        cursor += SpreadAskTradingValueField.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = date.encode(data, cursor);
        cursor = calculationTimeActivities.encode(data, cursor);
        cursor = transactionStatusTypeCode.encode(data, cursor);
        cursor = productId.encode(data, cursor);
        cursor = futuresOptionsTypeCode.encode(data, cursor);
        cursor = investorCode.encode(data, cursor);
        cursor = bidTradingVolume.encode(data, cursor);
        cursor = askTradingVolume.encode(data, cursor);
        cursor = bidTradingValue.encode(data, cursor);
        cursor = askTradingValue.encode(data, cursor);
        cursor = spreadBidTradingVolume.encode(data, cursor);
        cursor = spreadAskTradingVolume.encode(data, cursor);
        cursor = spreadBidTradingValue.encode(data, cursor);
        cursor = spreadAskTradingValue.encode(data, cursor);
        cursor = endKeyword.encode(data, cursor);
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
            case "Date" -> Optional.of(date);
            case "CalculationTimeActivities" -> Optional.of(calculationTimeActivities);
            case "TransactionStatusTypeCode" -> Optional.of(transactionStatusTypeCode);
            case "ProductId" -> Optional.of(productId);
            case "FuturesOptionsTypeCode" -> Optional.of(futuresOptionsTypeCode);
            case "InvestorCode" -> Optional.of(investorCode);
            case "BidTradingVolume" -> Optional.of(bidTradingVolume);
            case "AskTradingVolume" -> Optional.of(askTradingVolume);
            case "BidTradingValue" -> Optional.of(bidTradingValue);
            case "AskTradingValue" -> Optional.of(askTradingValue);
            case "SpreadBidTradingVolume" -> Optional.of(spreadBidTradingVolume);
            case "SpreadAskTradingVolume" -> Optional.of(spreadAskTradingVolume);
            case "SpreadBidTradingValue" -> Optional.of(spreadBidTradingValue);
            case "SpreadAskTradingValue" -> Optional.of(spreadAskTradingValue);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof DerivativesInvestorActivitiesMessage message)) {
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
        if (!(other instanceof DerivativesInvestorActivitiesMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
